<!-- P-5-A Write scripts using string functions:
a)to check if the given string is lowercase or not.
b)to reverse the given string.
c)to remove white spaces from the given string.
d)to replace the given word from the given string. -->


<html>
<head>
    <title>P-5-A</title>
</head>
<body>
    <form method="post">
        Enter the string :-
        <input type="text" name="string"><br><br>

        <button type="submit" name="string_lowercase">Lowercase</button>
        <button type="submit" name="string_reverse">Reverse</button>
        <button type="submit" name="string_space">Space</button>
        <button type="submit" name="string_replace">Replace</button><br>
    </form>

    <?php
    if (isset($_POST['string']))
    {
        $string = $_POST['string'];

        if (isset($_POST['string_lowercase']))
        {
            if (ctype_lower($string))
            {
                echo "The string is in Lowercase.";
            }
            else
            {
                echo "The string is in Uppercase.";
            }
        }
        elseif (isset($_POST['string_reverse']))
        {
            $reverse_string = strrev($string);
            echo "The reversed string is $reverse_string";
        }
        elseif (isset($_POST['string_space']))
        {
            $remove_space = str_replace(" ", "", $string);
            echo "The string without space is $remove_space";
        }
        elseif (isset($_POST['string_replace']))
        {
            $replace_string = str_replace("a", "A", $string);
            echo "The new string is $replace_string";
        }
    }
    ?>
</body>
</html>
