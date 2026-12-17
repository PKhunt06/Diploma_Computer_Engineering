<!-- Extra-P-5 Write PHP script to demonstrate file function. -->

<!DOCTYPE html>
<html>
<head>
    <title>File Functions</title>

    <style>
        body {
            margin: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: #f4f4f4;
            font-family: Arial;
        }

        .container {
            background: #fff;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
            width: 420px;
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
        <h3>File Functions</h3>

        <pre>
<?php
$filename = "example.txt";

$file = fopen($filename, "w");
fwrite($file, "Hello, this is a sample file content.\n");
fclose($file);

echo "File created and written successfully.\n\n";

$file = fopen($filename, "r");
echo "File Content:\n" . fread($file, filesize($filename)) . "\n";
fclose($file);

if (unlink($filename)) {
    echo "\nFile deleted successfully.\n";
} else {
    echo "\nError deleting file.\n";
}
?>
        </pre>
    </div>
</body>
</html>
