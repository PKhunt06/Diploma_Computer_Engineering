<!-- Write a script to display Fibonacci numbers up to a given term.    -->


<html>
<head>
    <title>P-3-B</title>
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
        $a = 0;
        $b = 1;

        echo "<p>The fibonacci series is :-</p>";
        echo '<ul>';
        echo '<li>', $a;
        echo '<li>', $b;

        for ($i = 3; $i <= $number; $i++)
        {
            $c = $a + $b;
            echo '<li>' . $c;

            $a = $b;
            $b = $c;
        }
    }
    ?>
</body>
</html>
