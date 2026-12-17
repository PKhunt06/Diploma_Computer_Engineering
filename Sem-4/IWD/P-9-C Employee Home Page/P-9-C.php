<!-- P-9-C After an employee logs in, create a Home web page that displays basic employee information. -->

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

if ($count > 0)
{
    while ($row = $result_1->fetch_assoc())
    {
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
}
else
{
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
            if (isset($welcome))
            {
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
