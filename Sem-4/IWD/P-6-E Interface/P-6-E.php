<!-- P-6-E Write a script to demonstrate a simple interface. -->

<?php
interface MyInterface
{
    public function MyMethod();
}

class MyClass implements MyInterface
{
    public function MyMethod()
    {
        echo "Hello World! <br>";
    }
}

$obj = new MyClass();

$obj->MyMethod();
?>
