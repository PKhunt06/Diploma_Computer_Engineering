const express = require('express');
const router = express.Router();

const products = require('./controllers/product.controller');
const response = require('./middleware/response');

// Get all products
router.get('/', products.getProducts, response.response);

// Search products
router.get('/search', products.searchProduct, response.response);

module.exports = router;
