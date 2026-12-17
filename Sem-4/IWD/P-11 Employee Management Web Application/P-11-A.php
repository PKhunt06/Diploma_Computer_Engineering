<!-- P-11-A Create a simple web application for Employee Management with 3-4 web pages and host it using cPanel and Filezilla. -->

1. Code to Read Employee Information (P-9-A.php)

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee Information</title>
</head>
<body>
    <div class="form">
        <h1>Enter Employee Information</h1>

        <form method="post">
            Name: <input type="textbox" name="name"><br>
            Work E-mail: <input type="mail" name="e-mail"><br>
            Mobile No: <input type="number" name="number"><br>
            Age: <input type="number" name="age"><br>

            Gender:
            <input type="radio" name="gender" value="male">Male
            <input type="radio" name="gender" value="female">Female<br>

            Designation: <input type="textbox" name="designation"><br>
            Salary: <input type="number" name="salary"><br>
            Education: <input type="textbox" name="edu"><br>

            <input type="submit" name="submit">
        </form>
    </div>

    <?php
    $host = 'localhost';
    $user = 'root';
    $pass = '';
    $database = 'Parikshit86';

    $conn = mysqli_connect($host, $user, $pass, $database);

    if (!$conn) {
        echo "Error: " . mysqli_error($conn);
    } else {
        echo "Connection Success";
    }

    if ($_SERVER['REQUEST_METHOD'] == "POST") {
        $name = $_POST['name'];
        $mail = $_POST['e-mail'];
        $num = $_POST['number'];
        $age = $_POST['age'];
        $gender = $_POST['gender'];
        $desg = $_POST['designation'];
        $salary = $_POST['salary'];
        $edu = $_POST['edu'];

        // $create = "create table emp(name varchar(20),email varchar(20),mobile_no int(10),age int(3),gender varchar(6),desg varchar(8),salary int(10),edu varchar(9))";
        // mysqli_query($conn,$create);

        $insert = "insert into emp(name,email,mobile_no,age,gender,desg,salary,edu) values ('$name','$mail',$num,$age,'$gender','$desg',$salary,'$edu')";

        if (mysqli_query($conn, $insert)) {
            echo "Data inserted";
        }
    }

    mysqli_close($conn);
    ?>
</body>
</html>



2. Code for Employee Login (File 1:- P-9-B.html)

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>P-9-B</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
            flex-direction: column;
        }

        h2 {
            text-align: center;
            font-size: 24px;
            font-weight: bold;
            margin-bottom: 20px;
        }

        .container {
            width: 350px;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            text-align: center;
        }

        label {
            font-weight: bold;
            display: block;
            text-align: left;
            margin-top: 10px;
        }

        input {
            width: calc(100% - 20px);
            padding: 10px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-size: 16px;
        }

        button {
            width: 100%;
            background-color: #007bff;
            color: white;
            padding: 12px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            margin-top: 15px;
            font-size: 16px;
        }

        button:hover {
            background-color: #0056b3;
        }
    </style>
</head>

<body>
    <h2>Login</h2>

    <form method="POST" action="P-9-B.php">
        <div class="container">
            <label for="uname"><b>Username</b></label>
            <input type="text" placeholder="Enter Username" name="uname" required>

            <label for="psw"><b>Password</b></label>
            <input type="password" placeholder="Enter Password" name="psw" required>

            <button type="submit">Login</button>
        </div>
    </form>
</body>
</html>


(File 2:- P-9-B.php)


<?php
$host = 'localhost';
$user = 'root';
$pass = '';
$db = 'Parikshit86';

$conn = mysqli_connect($host, $user, $pass, $db);

$username = $_POST['uname'];
$password = $_POST['psw'];

$query = "SELECT * FROM login_data WHERE Username = '$username' AND Pass = '$password'";

$result = mysqli_query($conn, $query);
$count = mysqli_num_rows($result);

if ($count > 0) {
    // header("Location: front.html");
    echo "logged in";
} else {
    echo "Invalid username or password";
}

mysqli_close($conn);
?>


3. Code to Display Basic Employee Information (P-9-C.php)


<html>
<head>
    <title>P-9-C</title>
</head>
<body>
    <h2>Login</h2>

    <form method="POST">
        <div class="container">
            <label for="uname"><b>Username</b></label>
            <input type="text" placeholder="Enter Username" name="uname" required>

            <label for="psw"><b>Password</b></label>
            <input type="password" placeholder="Enter Password" name="psw" required>

            <button type="submit">Login</button>
        </div>
    </form>
</body>
</html>

<?php
$host = 'localhost';
$user = 'root';
$pass = '';
$db = 'Parikshit86';

$conn = mysqli_connect($host, $user, $pass, $db);

// if(isset($_POST['submit'])) {

$username = $_POST['uname'];
$password = $_POST['psw'];

$query = "SELECT * FROM login_data WHERE username = '$username' AND pass = '$password'";

$result = mysqli_query($conn, $query);
$count = mysqli_num_rows($result);

$query_1 = "SELECT * FROM emp WHERE Username = '$username'";
$result_1 = mysqli_query($conn, $query_1);

if ($count > 0) {
    while ($row = $result_1->fetch_assoc()) {
        $welcome = "Welcome";
        $name = "Hello, " . $row['Username'];
        $email = $row['email'];
        $mobile_no = $row['mobile_no'];
        $age = $row['age'];
        $gender = $row['gender'];
        $Designation = $row['desg'];
        $salary = $row['salary'];
        $edu = $row['edu'];
    }
} else {
    echo "Incorrect Username or Password";
}

// }
?>

<html>
<head>
    <title>Employee Information</title>
</head>
<body>
    <center>
        <h2>
            <?php
            if (isset($welcome)) {
                echo $welcome . "<br><br>";
                echo $name;
            }
            ?>
            <br><br>
        </h2>

        <table border='2'>
            <tr>
                <th>Employee Name</th>
                <td>
                    <?php if (isset($welcome)) { echo $name; } ?>
                    <br><br>
                </td>
            </tr>

            <tr>
                <th>Employee Email</th>
                <td>
                    <?php if (isset($welcome)) { echo $email; } ?>
                    <br><br>
                </td>
            </tr>

            <tr>
                <th>Employee Mobile No.</th>
                <td>
                    <?php if (isset($welcome)) { echo $mobile_no; } ?>
                    <br><br>
                </td>
            </tr>

            <tr>
                <th>Employee Age</th>
                <td>
                    <?php if (isset($welcome)) { echo $age; } ?>
                    <br><br>
                </td>
            </tr>

            <tr>
                <th>Employee Gender</th>
                <td>
                    <?php if (isset($welcome)) { echo $gender; } ?>
                    <br><br>
                </td>
            </tr>

            <tr>
                <th>Employee Designation</th>
                <td>
                    <?php if (isset($welcome)) { echo $Designation; } ?>
                    <br><br>
                </td>
            </tr>

            <tr>
                <th>Employee Salary</th>
                <td>
                    <?php if (isset($welcome)) { echo $salary; } ?>
                    <br><br>
                </td>
            </tr>

            <tr>
                <th>Employee Education</th>
                <td>
                    <?php if (isset($welcome)) { echo $edu; } ?>
                    <br><br>
                </td>
            </tr>
        </table>
    </center>
</body>
</html>


4. Code to Delete Employee Profiles (P-9-D.php)


<html>
<head>
    <title>P-9-D</title>
</head>
<body>
    <h3>Enter Name of Employee you want to remove</h3>

    <form method="post">
        Name: <input type="text" name="name"><br>
        <input type="submit" value="remove">
    </form>
</body>
</html>

<?php
$host = 'localhost';
$user = 'root';
$pass = '';
$db = 'Parikshit86';

$conn = mysqli_connect($host, $user, $pass, $db);

$name = $_POST['name'];

$query = "DELETE FROM emp WHERE Username ='$name' ";

$result = mysqli_query($conn, $query);

if (!$result) {
    echo "Employee Deleted";
}
?>


5. Code to Update Employee E-mail (P-9-E.php)


<?php
$servername = "localhost";
$username = "root";
$password = "";
$dbname = "Parikshit86";

// Create connection
$conn = new mysqli($servername, $username, $password, $dbname);

// Check connection
if ($conn->connect_error) {
    die("Connection failed: " . $conn->connect_error);
}

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $emp_name = $_POST['emp_name'];
    $new_email = $_POST['new_email'];

    // Update query
    $sql = "UPDATE emp SET email = ? WHERE username = ?";

    $stmt = $conn->prepare($sql);
    $stmt->bind_param("ss", $new_email, $emp_name);

    if ($stmt->execute()) {
        echo "Email updated successfully.";
    } else {
        echo "Error updating email: " . $conn->error;
    }

    $stmt->close();
}

$conn->close();
?>

<!DOCTYPE html>
<html>
<head>
    <title>P-9-E</title>
</head>
<body>
    <h2>Update Employee Email</h2>

    <form method="post">
        <label for="emp_name">Enter Employee Name:</label>
        <input type="text" name="emp_name" required>
        <br>

        <label for="new_email">Enter New Email:</label>
        <input type="email" name="new_email" required>
        <br>

        <button type="submit">Update Email</button>
    </form>
</body>
</html>
