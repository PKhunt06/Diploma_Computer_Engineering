<!-- P-9-D Create a web page to delete employee profiles from the database. -->


<html>
<head>
    <title>P-9-D</title>
</head>
<body>
    <h3>Enter Name of Employee you want to remove</h3>

    <form method="post">
        Name:
        <input type="text" name="name">
        <br>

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

$query = "DELETE FROM emp WHERE Username = '$name'";

$result = mysqli_query($conn, $query);

if (!$result)
{
    echo "Employee Deleted";
}
?>
