<!-- P-7-D Create two distinct web pages to demonstrate using URL – Get method. -->


<html>
<head>
    <title>P-7-D</title>
</head>
<body>
    <form method="get">
        <h2>Login</h2>

        Enter Username :-
        <input type="textbox" name="user">
        <br><br>

        Enter Password :-
        <input type="textbox" name="pass">
        <br><br>

        <input type="submit" value="Submit">
    </form>

    <?php
    if ($_SERVER['REQUEST_METHOD'] == "GET")
    {
        $username = $_GET['user'];
        $password = $_GET['pass'];

        echo "<br>Username :-" . $username;
        echo "<br>Password :-" . $password;
    }
    ?>
</body>
</html>
