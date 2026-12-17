<!-- P-7-E Create two different web pages to demonstrate information passing between web pages using Hidden variables – Post method. -->


<html>
<head>
    <title>P-7-E</title>
</head>
<body>
    <form method="post">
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
    if ($_SERVER['REQUEST_METHOD'] == "POST")
    {
        $username = $_POST['user'];
        $password = $_POST['pass'];

        echo "<br>Username :-" . $username;
        echo "<br>Password :-" . $password;
    }
    ?>
</body>
</html>
