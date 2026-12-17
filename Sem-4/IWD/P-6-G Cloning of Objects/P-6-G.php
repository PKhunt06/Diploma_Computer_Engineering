<!-- P-6-G Write a script to demonstrate cloning of objects. -->


<?php
class MyClass
{
    public $variable;

    public function __construct($value)
    {
        $this->variable = $value;
    }

    public function __clone()
    {
        echo "Object is cloned <br><br>";
    }
}

$obj1 = new MyClass("Object created successfully <br><br>");

$obj2 = clone $obj1;

$obj2->variable = "Clone created successfully <br><br>";

echo "Original value :- <br>" . $obj1->variable;
echo "Cloned value :- <br>" . $obj2->variable;
?>
