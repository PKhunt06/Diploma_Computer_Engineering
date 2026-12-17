<!-- P-3-A Write a script that reads the name of the car and displays the name of the company the car belongs to as per the below table: 
     Car                              Company
     Safari, Nexon, Tigor, Tiago      TaTa
     XUV700, XUV300, Bolero           Mahindra
     I20, Verna, Venue, Creta         Hyundai
     Swift, Alto, Baleno, Brezza      Suzuki    -->


<html>
<head>
    <title>P-3-A</title>
</head>
<body>
    <h1>Enter the car name</h1>

    <form method="post">
        Enter the model of car =
        <input type="text" name="Carname" id="Carname"><br>

        <input type="submit" value="Lookup">
    </form>

    <?php
    if (isset($_POST['Carname']))
    {
        $Carname = $_POST['Carname'];

        $Carcompany = array(
            "TATA" => array('Safari', 'Nexon', 'Tigor', 'Tiago'),
            "Mahindra" => array('XUV700', 'XUV300', 'Bolero'),
            "Hyundai" => array('i20', 'Verna', 'Venue', 'Creta'),
            "Suzuki" => array('Swift', 'Alto', 'Baleno', 'Brezza')
        );

        foreach ($Carcompany as $Company => $models)
        {
            if (in_array($Carname, $models))
            {
                echo "The $Carname belongs to $Company.";
                break;
            }
        }

        if (!in_array($Carname, array_merge(...array_values($Carcompany))))
        {
            echo "Car not found $Carname";
        }
    }
    ?>
</body>
</html>
