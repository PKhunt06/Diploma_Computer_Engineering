<!-- P-6-A-ii Create an object of a class and access its public properties and methods. -->


<?php
class myClass
{
    public static $myObj = "Hello World!";

    public function fun()
    {
        echo "method() called";
    }
}

$obj = new myClass();

echo myClass::$myObj;
echo "<br><br>";

$obj->fun();
?>
