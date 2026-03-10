const express = require('express');
const path = require('path');
const expressLayouts = require('express-ejs-layouts');
const moviesRouter = require('./routes/movie');
// const indexRouter = require('./routes/index');
const app = express();
//Swagger
const swaggerUi = require('swagger-ui-express');
const swaggerSpec = require('./swagger');
//
// // EJS configuration
// app.set('view engine', 'ejs');
// app.set('views', path.join(__dirname, 'views'));
app.use(express.json());

// Serve static files (like images and CSS) from the "public" folder
app.use(express.static(path.join(__dirname, 'public')));

app.use(expressLayouts);

//Swagger route
app.use('/api-docs', swaggerUi.serve, swaggerUi.setup(swaggerSpec));

app.use('/movies', moviesRouter);
// app.use('/', indexRouter);


// Middleware for handling 404 errors (page not found)
// after your routes, in app.js or server.js
app.use((req, res) => {
    res.status(404).render('error', {
        layout: 'layouts/base',
        title:  '404',
        message:`Cannot ${req.method} ${req.originalUrl}`
    });
});
// Replace both error handlers with this:
app.use((req, res) => {
    res.status(404).send(`Cannot ${req.method} ${req.originalUrl}`);
});

app.use((error, req, res, next) => {
    res.status(error.status || 500).send(`Error: ${error.message}`);
});


app.locals.h= require('./public/javascripts/ejsHelper.js')
app.set('layout', 'layouts/base');

module.exports = app;

