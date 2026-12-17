<!-- P-9-A Create a web page that reads employee information using a form and stores it in the database. -->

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
            Name:
            <input type="textbox" name="name">
            <br>

            Work E-mail:
            <input type="mail" name="e-mail">
            <br>

            Mobile No:
            <input type="number" name="number">
            <br>

            Age:
            <input type="number" name="age">
            <br>

            Gender:
            <input type="radio" name="gender" value="male">Male
            <input type="radio" name="gender" value="female">Female
            <br>

            Designation:
            <input type="textbox" name="designation">
            <br>

            Salary:
            <input type="number" name="salary">
            <br>

            Education:
            <input type="textbox" name="edu">
            <br>

            <input type="submit" name="submit">
        </form>
    </div>

    <?php
    $host = 'localhost';
    $user = 'root';
    $pass = '';
    $database = 'Parikshit86';

    $conn = mysqli_connect($host, $user, $pass, $database);

    if (!$conn)
    {
        echo "Error: " . mysqli_error();
    }
    else
    {
        echo "Connection Success";
    }

    if ($_SERVER['REQUEST_METHOD'] == "POST")
    {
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

        if (mysqli_query($conn, $insert))
        {
            echo "Data inserted";
        }
    }

    mysqli_close($conn);
    ?>
</body>
</html>
