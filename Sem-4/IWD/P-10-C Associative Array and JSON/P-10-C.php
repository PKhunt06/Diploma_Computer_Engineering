<!-- P-10-C Write a script to convert an associative array into JSON string format and vice versa. -->

<?php
$Student = array
(
    "name" => "Parikshit Khunt",
    "Enrollment No." => "236470307086",
    "Age" => "18",
    "University" => "Gujarat Technological University"
);

$a = json_encode($Student);

echo "JSON Format :-" . $a;
echo "<br><br>";

$b = json_decode($a, true);

echo "Array Format :-";
print_r($b);
?>
