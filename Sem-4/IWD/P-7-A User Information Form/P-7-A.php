<!-- P-7-A Create a web page that collects user information using a form and displays it when the user clicks the submit button. -->


<html>
<head>
    <title>P-7-A</title>
</head>
<body>
    <h1>User Information</h1>

    <form method="post">
        Name :
        <input type="text" name="name"><br><br>

        Address :
        <input type="text" name="Address"><br><br>

        DOB :
        <input type="date" name="DOB"><br><br>

        Gender :
        <input type="radio" name="gender" value="Male">Male
        <input type="radio" name="gender" value="Female">Female<br><br>

        Age :
        <input type="number" name="age"><br><br>

        Mobile No. :
        <input type="tel" name="number"><br><br>

        Email :
        <input type="Email" name="Email"><br><br>

        Hobby :
        <input type="textbox" name="hobby"><br><br>

        <input type="submit" value="Submit"><br><br>
    </form>

    <?php
    if ($_SERVER['REQUEST_METHOD'] == "POST")
    {
        $name = $_POST['name'];
        $address = $_POST['Address'];
        $dob = $_POST['DOB'];
        $gender = $_POST['gender'];
        $age = $_POST['age'];
        $mobileno = $_POST['number'];
        $email = $_POST['Email'];
        $hobby = $_POST['hobby'];

        echo "<h1>User Information</h1>";

        echo "<br>Name : " . $name;
        echo "<br>Address : " . $address;
        echo "<br>DOB : " . $dob;
        echo "<br>Gender : " . $gender;
        echo "<br>Age : " . $age;
        echo "<br>Mobile No. : " . $mobileno;
        echo "<br>Email : " . $email;
        echo "<br>Hobby : " . $hobby;
    }
    ?>
</body>
</html>
