<?php
$number1 = $_POST["Number1"];
$operator = $_POST['Operator'];
$number2 = $_POST['Number2'];

if ($operator == '+')
{
    $result = $number1 + $number2;
}
elseif ($operator == '-')
{
    $result = $number1 - $number2;
}
elseif ($operator == '*')
{
    $result = $number1 * $number2;
}
elseif ($operator == '/')
{
    if ($number2 == 0)
    {
        echo "Number cannot be divided by 0";
    }
    else
    {
        $result = $number1 / $number2;
    }
}

echo 'Result :' . $result;
?>
