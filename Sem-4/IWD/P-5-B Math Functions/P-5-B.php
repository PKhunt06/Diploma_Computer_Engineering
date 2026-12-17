<!-- P-5-B Write scripts using math functions:
a) to generate a random number between the given range.
B) to display the binary, octal and hexadecimal of a given decimal number.
C) to display the sin, cos and tan of the given angle. -->


<html>
<head>
    <title>P-5-B</title>
</head>
<body>
    <h3>Generate the random number in given range</h3>

    <form method="post">
        Enter the starting value of range :-
        <input type="number" value="number" id="range1" name="range1"><br><br>

        Enter the ending value of range :-
        <input type="number" value="number" id="range2" name="range2"><br><br>

        <input type="submit" value="Generate the random number in given range" name="range"><br>
    </form>

    <hr></hr>

    <h3>Display the binary, octal and hexadecimal in given number</h3>

    <form method="post">
        Enter the number :-
        <input type="number" value="number" id="num" name="num"><br><br>

        <input type="submit" value="Display the random number in given range" name="number"><br>
    </form>

    <hr></hr>

    <h3>Display sin, cos and tan in given angle</h3>

    <form method="post">
        Enter the value :-
        <input type="number" value="number" id="angle" name="angle"><br><br>

        <input type="submit" value="Display sin, cos and tan in given angle" name="angle1"><br>
    </form>

    <hr></hr>

    <?php
    if (isset($_POST['range1'], $_POST['range2']))
    {
        $range1 = $_POST['range1'];
        $range2 = $_POST['range2'];

        $x = rand($range1, $range2);

        echo "Rand number between $range1 and $range2 range :- $x<br>";
    }

    if (isset($_POST['num']))
    {
        $num = $_POST['num'];

        $a = decbin($num);
        $b = decoct($num);
        $c = dechex($num);

        echo "$num is in Binary number :- $a<br>";
        echo "$num is in Octal number :- $b<br>";
        echo "$num is in Hexadecimal number :- $c<br>";
    }

    if (isset($_POST['angle']))
    {
        $angle = $_POST['angle'];

        $p = sin(deg2rad($angle));
        $q = cos(deg2rad($angle));
        $r = tan(deg2rad($angle));

        echo "$angle sin value is :- $p<br>";
        echo "$angle cos value is :- $q<br>";
        echo "$angle tan value is :- $r<br>";
    }
    ?>
</body>
</html>
