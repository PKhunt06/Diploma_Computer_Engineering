<!-- Extra-P-1 Check if a number is an Armstrong number or not. -->


<!DOCTYPE html>
<html>
<head>
    <title>Armstrong</title>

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
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        input[type="submit"] {
            background: #28a745;
            color: #fff;
            border: none;
        }
    </style>
</head>

<body>
    <div class="container">
        <h3>Armstrong Number</h3>

        <form method="post">
            <input type="number" name="num" placeholder="Enter number" required>
            <input type="submit" name="check" value="Check">
        </form>

        <?php
        if (isset($_POST['check'])) {
            $num = $_POST['num'];
            $sum = 0;
            $temp = $num;

            $len = strlen($num);

            while ($temp != 0) {
                $digit = $temp % 10;
                $sum += pow($digit, $len);
                $temp = (int)($temp / 10);
            }

            echo "<p><b>$num</b> is " . ($sum == $num ? "" : "not ") . "an Armstrong number.</p>";
        }
        ?>
    </div>
</body>
</html>
