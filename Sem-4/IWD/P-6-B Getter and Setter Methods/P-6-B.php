<!-- P-6-B Write a script that uses the set attribute and get attribute methods to access a class’s private attributes of a class. -->


<?php
class myClass
{
    private $myvar;

    public function __set($name, $value)
    {
        echo "Setting $name to $value";
        $this->$name = $value;
    }

    public function __get($name)
    {
        echo "Getting $name";
        echo "<br><br>";

        return $this->$name;
    }
}

$a = new myClass();

$a->myvar = "Hello World!";

echo $a->myvar . "\n";
?>
