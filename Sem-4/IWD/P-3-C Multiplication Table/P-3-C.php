<!-- P-3-C Write a script to display a multiplication table for the given number. -->


<html>
<head>
    <title>P-3-C</title>
</head>
<body>
    <form method="post">
        Enter the number =
        <input type="text" name="number" id="number">

        <input type="button" value="Submit">
    </form>

    <?php
    if (isset($_POST['number']))
    {
        $number = $_POST['number'];

        echo "<h2>Multiplication table of $number</h2>";

        for ($i = 1; $i <= 10; $i++)
        {
            echo "$number" . " x " . "$i = " . ($number * $i) . "<br>";
        }
    }
    ?>
</body>
</html>
