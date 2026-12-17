<!-- Extra-P-2 Write a PHP program to swap two variables. -->


<!DOCTYPE html>
<html>
<head>
    <title>Swap</title>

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
            width: 300px;
        }

        input {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border-radius: 5px;
            border: 1px solid #ccc;
        }

        input[type="submit"] {
            background: #007bff;
            color: white;
            border: none;
        }
    </style>
</head>

<body>
    <div class="container">
        <h3>Swap Variables</h3>

        <form method="post">
            <input type="number" name="a" placeholder="Enter A" required>
            <input type="number" name="b" placeholder="Enter B" required>
            <input type="submit" name="swap" value="Swap">
        </form>

        <?php
        if (isset($_POST['swap'])) {
            $a = $_POST['a'];
            $b = $_POST['b'];

            echo "<p>Before: A=$a, B=$b</p>";

            $temp = $a;
            $a = $b;
            $b = $temp;

            echo "<p>After: A=$a, B=$b</p>";
        }
        ?>
    </div>
</body>
</html>
