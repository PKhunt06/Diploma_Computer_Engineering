<!-- P-6-A Write a script to:
i) Define a class with constructor and destructor. -->


<?php
class newClass
{
    public function __construct()
    {
        echo "Constructor created <br><br>";
    }

    public function function1()
    {
        echo "Function1 is called <br><br>";
    }

    public function __destruct()
    {
        echo "Destructor is created <br><br>";
    }
}

$obj = new newClass();
$obj -> function1();
?>
