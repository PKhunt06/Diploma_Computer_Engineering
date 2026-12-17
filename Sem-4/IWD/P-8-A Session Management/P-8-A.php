<!-- P-8-A Create web pages to demonstrate passing information using Session. -->


<html>
<head>
    <title>P-8-A</title>
</head>
<body>
    <?php
    session_start();
    ?>

    <?php
    if (!isset($_SESSION['counter']))
    {
        $_SESSION['counter'] = 1;
    }
    else
    {
        $_SESSION['counter']++;
    }

    echo "Total views of page : " . $_SESSION['counter'];
    ?>
</body>
</html>
