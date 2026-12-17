<!-- P-10-A write a script to generate a salary slip for an employee in PDF format. -->


<?php
require('fpdf/fpdf.php');

if ($_SERVER['REQUEST_METHOD'] == 'POST')
{
    $name = $_POST['name'];
    $designation = $_POST['designation'];
    $department = $_POST['department'];
    $salary_month = $_POST['salary_month'];
    $basic_salary = $_POST['basic_salary'];
    $hra = $_POST['hra'];
    $special_allowance = $_POST['special_allowance'];
    $deductions = $_POST['deductions'];
    $net_salary = $_POST['net_salary'];

    $employee = [
        'name' => $name,
        'designation' => $designation,
        'department' => $department,
        'salary_month' => $salary_month,
        'basic_salary' => $basic_salary,
        'hra' => $hra,
        'special_allowance' => $special_allowance,
        'deductions' => $deductions,
        'net_salary' => $net_salary
    ];

    $pdf = new FPDF();
    $pdf->AddPage();
    $pdf->SetTitle('Employee Salary Slip');

    $pdf->SetFont('Arial', 'B', 14);
    $pdf->Cell(190, 10, 'Employee Salary Slip', 0, 1, 'C');

    $pdf->Ln(10);
    $pdf->SetFont('Arial', '', 12);

    $pdf->Cell(40, 10, 'Employee Name:', 0, 0);
    $pdf->Cell(150, 10, $employee['name'], 0, 1);

    $pdf->Cell(40, 10, 'Designation:', 0, 0);
    $pdf->Cell(150, 10, $employee['designation'], 0, 1);

    $pdf->Cell(40, 10, 'Department:', 0, 0);
    $pdf->Cell(150, 10, $employee['department'], 0, 1);

    $pdf->Cell(40, 10, 'Salary Month:', 0, 0);
    $pdf->Cell(150, 10, $employee['salary_month'], 0, 1);

    $pdf->Ln(5);

    $pdf->SetFont('Arial', 'B', 12);
    $pdf->Cell(120, 10, 'Salary Component', 1, 0, 'C');
    $pdf->Cell(60, 10, 'Amount (INR)', 1, 1, 'C');

    $pdf->SetFont('Arial', '', 12);

    $pdf->Cell(120, 10, 'Basic Salary', 1, 0, 'L');
    $pdf->Cell(60, 10, number_format($employee['basic_salary'], 2), 1, 1, 'R');

    $pdf->Cell(120, 10, 'HRA', 1, 0, 'L');
    $pdf->Cell(60, 10, number_format($employee['hra'], 2), 1, 1, 'R');

    $pdf->Cell(120, 10, 'Special Allowance', 1, 0, 'L');
    $pdf->Cell(60, 10, number_format($employee['special_allowance'], 2), 1, 1, 'R');

    $pdf->Cell(120, 10, 'Deductions', 1, 0, 'L');
    $pdf->Cell(60, 10, '-' . number_format($employee['deductions'], 2), 1, 1, 'R');

    $pdf->SetFont('Arial', 'B', 12);
    $pdf->Cell(120, 10, 'Net Salary', 1, 0, 'L');
    $pdf->Cell(60, 10, number_format($employee['net_salary'], 2), 1, 1, 'R');

    $pdf->Ln(5);

    $pdf->SetFont('Arial', 'I', 10);
    $pdf->MultiCell(0, 10, 'This is an automatically generated salary slip. Please contact HR for any
discrepancies.', 0, 'C');

    $pdf->Output('I', 'salary_slip_' . $employee['name'] . '.pdf');
}
?>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Salary Slip Form</title>

    <style>
        .myClass {
            border: 2px solid black;
            padding: 20px;
        }

        input {
            display: flex;
        }
    </style>
</head>
<body>
    <h2>Employee Salary Slip Form</h2>

    <center>
        <form action="" method="POST" class="myClass">
            <label for="name">Employee Name:</label>
            <br>
            <input type="text" id="name" name="name" required>
            <br><br>

            <label for="designation">Designation:</label>
            <br>
            <input type="text" id="designation" name="designation" required>
            <br><br>

            <label for="department">Department:</label>
            <br>
            <input type="text" id="department" name="department" required>
            <br><br>

            <label for="salary_month">Salary Month:</label>
            <br>
            <input type="text" id="salary_month" name="salary_month" required>
            <br><br>

            <label for="basic_salary">Basic Salary:</label>
            <br>
            <input type="number" id="basic_salary" name="basic_salary" required>
            <br><br>

            <label for="hra">HRA:</label>
            <br>
            <input type="number" id="hra" name="hra" required>
            <br><br>

            <label for="special_allowance">Special Allowance:</label>
            <br>
            <input type="number" id="special_allowance" name="special_allowance" required>
            <br><br>

            <label for="deductions">Deductions:</label>
            <br>
            <input type="number" id="deductions" name="deductions" required>
            <br><br>

            <label for="net_salary">Net Salary:</label>
            <br>
            <input type="number" id="net_salary" name="net_salary" required>
            <br><br>

            <input type="submit" value="Generate Salary Slip">
        </form>
    </center>
</body>
</html>
