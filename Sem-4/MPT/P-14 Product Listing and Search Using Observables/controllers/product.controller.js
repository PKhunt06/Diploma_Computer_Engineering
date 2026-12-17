require('../utils/constant');

const productServices = require('../services/product.services');

exports.getProducts = (req, res, next) => {

    try {

        const products = productServices.getProducts();

        res.body = {
            statusCode: SUCCESS,
            message: 'Product list retrieved successfully',
            data: products
        };

        next();

    } catch (err) {

        console.log('Error:', err);

        res.body = {
            statusCode: INTERNAL_SERVER_ERROR,
            message: INTERNAL_SERVER_MESSAGE,
            error: err.message
        };

        next();
    }
};

exports.searchProduct = (req, res, next) => {

    try {

        const { keyword } = req.query;

        const products = productServices.searchProduct(keyword);

        res.body = {
            statusCode: SUCCESS,
            message: 'Product search completed successfully',
            data: products
        };

        next();

    } catch (err) {

        console.log('Error:', err);

        res.body = {
            statusCode: INTERNAL_SERVER_ERROR,
            message: INTERNAL_SERVER_MESSAGE,
            error: err.message
        };

        next();
    }
};
