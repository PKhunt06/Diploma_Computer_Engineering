<!-- P-6-C Write a script to demonstrate single, multiple and multilevel inheritance. -->


<?php
echo "This is Single level inheritance";
echo "<br><br>";

class ParentClass
{
    function ParentMethod()
    {
        echo "This is Parent class";
    }
}

class Child extends Parentclass
{
    function ChildMethod()
    {
        echo "This is Child class";
    }
}

$obj = new child();

$obj->ParentMethod();
echo "<br>";

$obj->ChildMethod();
echo "<br><br>";

echo "This is Multilevel inheritance";
echo "<br><br>";

class Child1 extends Child
{
    function ChildMethod1()
    {
        echo "This second child class";
    }
}

$obj1 = new Child1();

$obj1->ParentMethod();
echo "<br>";

$obj1->ChildMethod();
echo "<br>";

$obj1->ChildMethod1();
echo "<br><br>";

echo "This is Multiple inheritance";
echo "<br><br>";

class Multiple
{
    function Multi()
    {
        echo "This is class 1";
        echo "<br>";
    }
}

trait second
{
    function Multi1()
    {
        echo "This is class 2";
        echo "<br>";
    }
}

class third extends Multiple
{
    use second;

    function main()
    {
        echo "This is class 3";
    }
}

$obj2 = new third();

$obj2->Multi();
$obj2->Multi1();
$obj2->main();
?>
