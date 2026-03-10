import pandas as pd
from sqlalchemy import create_engine, MetaData, Table, Column, Integer, String, Float, BigInteger, Text
import psycopg2
from psycopg2.extensions import ISOLATION_LEVEL_AUTOCOMMIT

def create_database_if_not_exists(db_name, db_user, db_password, db_host='localhost', db_port='5432'):
    """
    Checks if a PostgreSQL database exists; creates it if it doesn't.
    """
    con = psycopg2.connect(dbname='postgres', user=db_user, password=db_password, host=db_host, port=db_port)
    con.set_isolation_level(ISOLATION_LEVEL_AUTOCOMMIT)
    cur = con.cursor()

    cur.execute("SELECT 1 FROM pg_database WHERE datname = %s;", (db_name,))
    exists = cur.fetchone()

    if not exists:
        cur.execute(f'CREATE DATABASE "{db_name}";')
        print(f"Database '{db_name}' created.")
    else:
        print(f"Database '{db_name}' already exists.")

    cur.close()
    con.close()

def map_dtype(dtype):
    """
    Maps pandas/numpy dtypes to SQLAlchemy types
    """
    if pd.api.types.is_integer_dtype(dtype):
        return Integer
    elif pd.api.types.is_float_dtype(dtype):
        return Float
    elif pd.api.types.is_string_dtype(dtype):
        return Text
    else:
        return Text  # default fallback

from sqlalchemy import ForeignKey

from sqlalchemy import text

def save_dataframe_to_postgres(df, table_name, db_name, db_user, db_password,
                               db_host='localhost', db_port='5432',
                               primary_key=None, foreign_keys=None, if_exists='replace'):
    create_database_if_not_exists(db_name, db_user, db_password, db_host, db_port)
    engine = create_engine(f'postgresql+psycopg2://{db_user}:{db_password}@{db_host}:{db_port}/{db_name}')
    metadata = MetaData()

    # Define columns without FKs for now
    columns = []
    for col_name in df.columns:
        col_type = map_dtype(df[col_name].dtype)

        if primary_key == col_name:
            columns.append(Column(col_name, col_type, primary_key=True))
        else:
            columns.append(Column(col_name, col_type))

    table = Table(table_name, metadata, *columns)

    if if_exists == 'replace':
        metadata.drop_all(engine, tables=[table], checkfirst=True)
        metadata.create_all(engine)
    elif if_exists == 'fail':
        if engine.dialect.has_table(engine.connect(), table_name):
            raise ValueError(f"Table '{table_name}' already exists in '{db_name}'.")
        else:
            metadata.create_all(engine)
    elif if_exists == 'append':
        metadata.create_all(engine, checkfirst=True)
    else:
        raise ValueError("Invalid value for if_exists. Use 'replace', 'append', or 'fail'.")

    # Insert data
    df.to_sql(table_name, engine, if_exists='append', index=False)
    print(f"Data saved to table '{table_name}' in database '{db_name}' (mode: {if_exists}).")

    # Add foreign key constraints (after data is inserted and table exists)
    if foreign_keys:
        with engine.begin() as conn:
            for col, (ref_table, ref_col) in foreign_keys.items():
                constraint_name = f"{table_name}_{col}_fkey"
                sql = f"""
                ALTER TABLE {table_name}
                ADD CONSTRAINT {constraint_name}
                FOREIGN KEY ({col}) REFERENCES {ref_table}({ref_col})
                ON DELETE CASCADE;
                """
                conn.execute(text(sql))
                print(f"Added foreign key: {constraint_name}")