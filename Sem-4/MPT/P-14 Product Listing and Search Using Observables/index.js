const express = require('express');
const cors = require('cors');

const productRoute = require('./product.route');

const app = express();

app.use(cors());
app.use(express.json());

// Product API routes
app.use('/api/products', productRoute);

const PORT = 3000;

app.listen(PORT, () => {
    console.log(`Server running at http://localhost:${PORT}`);
});
