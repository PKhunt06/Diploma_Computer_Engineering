const mongoose = require('mongoose');
const express = require('express');
const bodyParser = require('body-parser');

const app = express();
const port = 3000;

// Database Connection
mongoose.connect('YOUR_MONGODB_CONNECTION_STRING')
.then(() => {
    console.log("Connection Success");
})
.catch(err => {
    console.log("Connection Failed", err);
    process.exit(1);
});

// Create Schema
const userSchema = new mongoose.Schema({
    name: String,
    email: String,
    age: Number
});

// Create Model Based on Schema
const User = mongoose.model('User', userSchema);

// Middleware
app.use(bodyParser.json());

// POST Route - Insert User
app.post('/user', async (req, res) => {

    try {

        const user = new User(req.body);

        const savedUser = await user.save();

        res.status(201).send({
            message: "User Created Successfully",
            data: savedUser
        });

    } catch (err) {

        res.status(400).send(err);

    }

});

// GET Route - Retrieve All Users
app.get('/user', async (req, res) => {

    try {

        const users = await User.find();

        res.status(200).send(users);

    } catch (err) {

        res.status(500).send(err);

    }

});

// Root Route
app.get('/', (req, res) => {

    res.send("This Is Root Path");

});

// Start Server
app.listen(port, () => {

    console.log(`Listening On Port ${port}`);

});
