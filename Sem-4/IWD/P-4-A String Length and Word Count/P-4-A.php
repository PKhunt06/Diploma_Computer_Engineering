<!-- P-4-A Write a script to calculate the length of a string and count the number of words in the given string without using string functions.  -->


<html>
<head>
    <title>P-4-A</title>
</head>
<body>
    <form method="post">
        Enter the string :-
        <input type="text" name="str">

        <input type="button" value="Submit">
    </form>

    <?php
    if (isset($_POST['str']))
    {
        $string = $_POST['str'];
        $Words = 1;
        $Char = 0;

        for ($i = 0; isset($string[$i]); $i++)
        {
            if ($string[$i] == ' ')
            {
                $Words++;
            }
            else
            {
                $Char++;
            }
        }

        echo "<h4> The number of words are :" . $Words . "</h4>";
        echo "<h4> The number of char are :" . $Char . "</h4>";
    }
    ?>
</body>
</html>
