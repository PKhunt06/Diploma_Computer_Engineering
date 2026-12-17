<!-- P-4-C Write a script to perform 3 x 3 matrix Multiplication. -->


<html>
<head>
    <title>P-4-C</title>
</head>
<body>
    <?php
    $a = array
    (
        array(1, 2, 3),
        array(4, 5, 6),
        array(1, 2, 3)
    );

    $b = array
    (
        array(1, 2, 3),
        array(4, 5, 6),
        array(1, 2, 3)
    );

    $Rows = count($a);
    $Cols = count($b[0]);
    $m = count($b);

    if (count($a[0]) != $m)
    {
        echo "Incompitable matrices";
        exit(0);
    }

    for ($i = 0; $i < $Rows; $i++)
    {
        for ($j = 0; $j < $Cols; $j++)
        {
            $mul[$i][$j] = 0;

            for ($k = 0; $k < $m; $k++)
            {
                $mul[$i][$j] += $a[$i][$j] * $b[$i][$j];
            }
        }
    }

    echo("Multiplication of 2 matrices :- <br>");

    for ($i = 0; $i < $Rows; $i++)
    {
        for ($j = 0; $j < $Cols; $j++)
        {
            echo($mul[$i][$j] . " ");
            echo " ";
        }

        echo("</br>");
    }
    ?>
</body>
</html>
