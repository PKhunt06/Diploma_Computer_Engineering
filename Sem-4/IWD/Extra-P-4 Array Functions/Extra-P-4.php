<!-- Extra-P-4 Write PHP script to demonstrate Array function.  -->


<!DOCTYPE html>
<html>
<head>
    <title>Array Functions</title>

    <style>
        body {
            margin: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: #f4f4f4;
            font-family: Arial, sans-serif;
        }

        .container {
            background: white;
            padding: 20px;
            border-radius: 12px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            width: 450px;
        }

        pre {
            background: #eee;
            padding: 10px;
            border-radius: 6px;
            overflow-x: auto;
        }

        h3 {
            text-align: center;
        }
    </style>
</head>

<body>
    <div class="container">
        <h3>Array Function Demo</h3>

        <pre>
<?php
$cars = array("Toyota", "Honda", "Ford", "BMW", "Audi");

echo "Original Array:\n";
print_r($cars);

echo "\nTotal elements in array: " . count($cars) . "\n";

echo "\nReversed Array:\n";
print_r(array_reverse($cars));

sort($cars);

echo "\nSorted Array:\n";
print_r($cars);

$search = "BMW";

if (in_array($search, $cars)) {
    echo "\nValue '$search' found in array.\n";
} else {
    echo "\nValue '$search' not found in array.\n";
}
?>
        </pre>
    </div>
</body>
</html>
