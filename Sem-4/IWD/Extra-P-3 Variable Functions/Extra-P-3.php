<!-- Extra-P-3 Write PHP script to demonstrate variable function. -->


<!DOCTYPE html>
<html>
<head>
    <title>Variable Function</title>

    <style>
        body {
            margin: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            font-family: Arial;
            background: #f4f4f4;
        }

        .container {
            background: #fff;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
            width: 320px;
        }
    </style>
</head>

<body>
    <div class="container">
        <h3>Variable Function</h3>

        <?php
        function greet() {
            echo "<p>Hello from a variable function!</p>";
        }

        $func = "greet";
        $func(); // Calls greet()
        ?>
    </div>
</body>
</html>
