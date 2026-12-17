exports.response = (req, res) => {

    const response = res.body;

    res.status(response.statusCode).json(response);

};
