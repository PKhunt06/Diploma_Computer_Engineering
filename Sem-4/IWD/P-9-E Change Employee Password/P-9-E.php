<!-- P-9-E Create a web page that allows employees to change their password. -->


<?php
$servername = "localhost";
$username = "root";
$password = "";
$dbname = "Parikshit86";

// Create connection
$conn = new mysqli($servername, $username, $password, $dbname);

// Check connection
if ($conn->connect_error)
{
    die("Connection failed: " . $conn->connect_error);
}

if ($_SERVER["REQUEST_METHOD"] == "POST")
{
    $emp_name = $_POST['emp_name'];
    $new_email = $_POST['new_email'];

    // Update query
    $sql = "UPDATE emp SET email = ? WHERE username = ?";

    $stmt = $conn->prepare($sql);
    $stmt->bind_param("ss", $new_email, $emp_name);

    if ($stmt->execute())
    {
        echo "Email updated successfully.";
    }
    else
    {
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
