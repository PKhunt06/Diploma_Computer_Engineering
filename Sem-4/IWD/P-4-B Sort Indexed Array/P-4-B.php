<!-- P-4-B Write a script to sort a given indexed array. -->


<html>
<head>
    <title>P-4-B</title>
</head>
<body>
    <?php
    $number = array(6, 4, 2, 3, 1, 5);

    echo "Original :- ";
    print_r($number);
    echo "<br><br>";

    for ($i = 0; $i <= count($number); $i++)
    {
        for ($j = $i + 1; $j < count($number); $j++)
        {
            if ($number[$i] > $number[$j])
            {
                $temp = $number[$i];
                $number[$i] = $number[$j];
                $number[$j] = $temp;
            }
        }
    }

    echo "Sorted :- ";
    print_r($number);
    ?>
</body>
</html>
