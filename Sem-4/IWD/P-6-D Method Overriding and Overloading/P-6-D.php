<!-- P-6-D Write a script to demonstrate method overriding and overloading based on the number of arguments. -->


<?php
class Class1
{
    public function __call($name, $arguments)
    {
        if ($name === "method1" && count($arguments))
        {
            echo "Name : " . $name . "Arguments : " . $arguments[0] . "<br>";
        }
        else if ($name === "method3" && count($arguments))
        {
            echo "Name : " . $name . "Arguments : " . $arguments[1] . "<br>";
        }
        else
        {
            echo "<br>Method not found";
        }
    }

    public function method2()
    {
        echo "This is parent class";
    }
}

class Class2 extends Class1
{
    public function method2()
    {
        echo "This is also parent class";
    }
}

$obj1 = new Class1;

$obj1->method1("Hello");
$obj1->method3("Hello", "World");

$obj2 = new Class2;

$obj2->method2();
$obj2->method4();
?>
