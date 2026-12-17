<!-- P-6-F Write a script to demonstrate a simple abstract class. -->

<?php
abstract class ABSClass
{
    abstract public function ABSMethod();

    public function MyABS()
    {
        echo "This function is written in abstract class <br><br>";
    }
}

class MyClass extends ABSClass
{
    public function ABSMethod()
    {
        echo "Hello Everyone <br><br>";
    }
}

$obj = new MyClass();

$obj->ABSMethod();
$obj->MyABS();
?>
