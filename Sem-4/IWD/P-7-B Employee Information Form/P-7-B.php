<!-- P-7-B Create a web page using a form to collect employee information. -->


<html>
<head>
    <title>P-7-B</title>
</head>
<body>
    <div class="container">
        <h1>Enter Employee Information</h1>

        <form method="POST">
            <label for='emp_id'>Enter Employee ID: </label>
            <input type="number" name="emp_id" required><br>

            <label for='name'>Enter Employee Name: </label>
            <input type="text" name="name" required><br>

            <label for='email'>Enter Email: </label>
            <input type="text" name="email" required><br>

            <label for='mobile'>Enter Mobile Number: </label>
            <input type="text" name="mobile" required><br>

            <label>Enter Your Gender: </label>
            <input type="radio" name="gender" value="male">Male
            <input type="radio" name="gender" value="female">Female
            <input type="radio" name="gender" value="other">Other
            <br><br>

            <label for='hobby'>Enter Hobby: </label>
            <input type="text" name="hobby"><br>

            <label for='qualification'>Enter Qualification: </label>
            <input type="text" name="qualification"><br>

            <label for='designation'>Enter Designation: </label>
            <input type="text" name="designation"><br>

            <label for='salary'>Enter Salary: </label>
            <input type="text" name="salary"><br>

            <label for='experience'>Enter Experience: </label>
            <input type="text" name="experience"><br>

            <label for='nationality'>Enter Nationality: </label>
            <input type="text" name="nationality"><br>

            <button type="submit">Submit</button>
        </form>

        <?php
        if ($_SERVER['REQUEST_METHOD'] == 'POST')
        {
            $emp_id = $_POST['emp_id'];
            $name = $_POST['name'];
            $email = $_POST['email'];
            $mobile = $_POST['mobile'];
            $gender = $_POST['gender'];
            $hobby = $_POST['hobby'];
            $qualification = $_POST['qualification'];
            $designation = $_POST['designation'];
            $salary = $_POST['salary'];
            $experience = $_POST['experience'];
            $nationality = $_POST['nationality'];

            echo "<div class='container'><h1>Employee Information</h1>";

            echo "<p><strong>Employee ID:</strong> $emp_id</p>";
            echo "<p><strong>Name:</strong> $name</p>";
            echo "<p><strong>Email:</strong> $email</p>";
            echo "<p><strong>Mobile:</strong> $mobile</p>";
            echo "<p><strong>Gender:</strong> $gender</p>";
            echo "<p><strong>Hobby:</strong> $hobby</p>";
            echo "<p><strong>Qualification:</strong> $qualification</p>";
            echo "<p><strong>Designation:</strong> $designation</p>";
            echo "<p><strong>Salary:</strong> $salary</p>";
            echo "<p><strong>Experience:</strong> $experience</p>";
            echo "<p><strong>Nationality:</strong> $nationality</p></div>";
        }
        ?>
    </div>
</body>
</html>
