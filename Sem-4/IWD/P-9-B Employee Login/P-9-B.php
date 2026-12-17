<!-- P-9-B Create a web page for employee log-in. -->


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

if ($count > 0)
{
    // header("Location: front.html");
    echo "logged in";
}
else
{
    echo "Invalid username or password";
}

mysqli_close($conn);
?>
