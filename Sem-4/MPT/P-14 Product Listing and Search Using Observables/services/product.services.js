const data = require('../product.json');

exports.getProducts = () => {
    return data.products;
};

exports.searchProduct = (keyword) => {

    if (!keyword || keyword.trim() === '') {
        return data.products;
    }

    return data.products.filter(product =>
        product.name.toLowerCase().includes(keyword.toLowerCase()) ||
        product.description.toLowerCase().includes(keyword.toLowerCase())
    );
};
