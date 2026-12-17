<!-- P-7-C Extend practical - 7(i) to validate user information using regular expressions. -->


<html>
<head>
    <title>P-7-C</title>
</head>
<body>
    <?php
    if ($_SERVER['REQUEST_METHOD'] == 'POST')
    {
        $name = $_POST['name'];
        $email = $_POST['email'];
        $mobile = $_POST['mobile'];
        $gender = $_POST['gender'];
        $qualification = $_POST['qualification'];
        $WorkingExperience = $_POST['WorkingExperience'];
        $Designation = $_POST['Designation'];
        $Salary = $_POST['Salary'];
        $hobby = $_POST['hobby'];

        echo "<h1><b>Employee Information</b></h1>";

        if (empty($_POST['name']))
        {
            echo "Employee Name : Error!! You Didn't Enter The Name<br>";
        }
        else
        {
            echo "Employee Name : $name <br>";
        }

        $Email = "^[_a-z0-9-]+(\.[_a-z0-9-]+)*@[a-z0-9-]+(\.[a-z0-9-]+)*(\.[a-z]{2,3})$^";

        if (!preg_match($Email, $email))
        {
            $ErrMsg = "Email : Enter Email-ID in Valid Format<br>";
            echo $ErrMsg;
        }
        else
        {
            echo "Employee Email address is: $email <br>";
        }

        $number = ("/^[0-9]*$/");

        if (!preg_match($number, $mobile))
        {
            $ErrMsg = "Mobile no :- Only numeric value is allowed.<br>";
            echo $ErrMsg;
        }
        else
        {
            echo "Employee Mobile no :- $mobile<br>";
        }

        echo "<b>Gender:</b> $gender <br>";
        echo "Qualification: $qualification <br>";
        echo "Working Experience: $WorkingExperience <br>";
        echo "Designation: $Designation <br>";
        echo "Salary: $Salary <br>";
        echo "hobby: $hobby <br>";
    }
    else
    {
        echo '<h1><b>Enter Employee Information</b></h1>';

        echo '<form method="POST">';

        echo '<label for="">Enter Name :- </label>';
        echo '<input type="text" name="name"><br><br>';

        echo '<label for="">Enter Email :- </label>';
        echo '<input type="text" name="email"><br><br>';

        echo '<label for="">Enter Mobile no :- </label>';
        echo '<input type="text" name="mobile"><br><br>';

        echo '<label for="">Select Gender :- </label>';
        echo '<input type="radio" name="gender" value="Male">Male';
        echo '<input type="radio" name="gender" value="Female">Female';
        echo '<input type="radio" name="gender" value="other">Other<br><br>';

        echo '<label for="">Enter Qualification :- </label>';
        echo '<input type="text" name="qualification"><br><br>';

        echo '<label for="">Enter Working Experience :- </label>';
        echo '<input type="text" name="WorkingExperience"><br><br>';

        echo '<label for="">Enter Designation :- </label>';
        echo '<input type="text" name="Designation"><br><br>';

        echo '<label for="">Enter Salary :- </label>';
        echo '<input type="text" name="Salary"><br><br>';

        echo '<label for="">Enter hobby :- </label>';
        echo '<input type="text" name="hobby"><br><br>';

        echo '<button type="submit">Submit</button>';

        echo '</form><br>';
    }
    ?>
</body>
</html>
