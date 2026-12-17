<!-- P-8-B Write a script to demonstrate storing and retrieving information from cookies. -->


<html>
<head>
    <title>P-8-B</title>
</head>
<body>
    <?php
    setcookie("user", "Cookie is working !");
    ?>

    <?php
    if (!isset($_COOKIE['user']))
    {
        echo "Sorry, cookie not found";
    }
    else
    {
        echo "Cookie found :-" . $_COOKIE['user'];
    }
    ?>
</body>
</html>
