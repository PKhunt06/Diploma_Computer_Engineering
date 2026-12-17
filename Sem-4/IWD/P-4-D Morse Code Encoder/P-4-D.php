<!-- P-4-D Write a script to encode a given message into equivalent Morse code.-->


<html>
<head>
    <title>P-4-D</title>
</head>
<body>
    Morse Code Encoder

    <form method="post">
        <input type="text" name="Message" id="Message">
        <input type="button" value="Encode">
    </form>

    <?php
    if ($_SERVER["REQUEST_METHOD"] == "POST")
    {
        $morse_alphabet = array
        (
            'a' => '.-',
            'b' => '-...',
            'c' => '-.-.',
            'd' => '-..',
            'e' => '.',
            'f' => '..-.',
            'g' => '--.',
            'h' => '....',
            'i' => '..',
            'j' => '.---',
            'k' => '-.-',
            'l' => '.-..',
            'm' => '--',
            'n' => '-.',
            'o' => '---',
            'p' => '.--.',
            'q' => '--.-',
            'r' => '.-.',
            's' => '...',
            't' => '-',
            'u' => '..-',
            'v' => '...-',
            'w' => '.--',
            'x' => '-..-',
            'y' => '-.--',
            'z' => '--..',
            '0' => '-----',
            '1' => '.----',
            '2' => '..---',
            '3' => '...--',
            '4' => '....-',
            '5' => '.....',
            '6' => '-....',
            '7' => '--...',
            '8' => '---..',
            '9' => '----.'
        );

        $message = $_POST["Message"];
        $message_chars = str_split(strtolower($message));
        $morse_code = '';

        foreach ($message_chars as $char)
        {
            if (array_key_exists($char, $morse_alphabet))
            {
                $morse_code .= $morse_alphabet[$char] . "";
            }
            else
            {
                $morse_code .= "/ ";
            }
        }

        echo "<p>Encoded Message :- </p>";
        echo "<p>$morse_code</p>";
    }
    ?>
</body>
</html>
