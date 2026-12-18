// P-5 Develop IoT based application using Arduino board to implement automated traffic signal system using different colour LED.

int yellowLED = 2;
int greenLED  = 3;
int redLED    = 4;

void setup()
{
  pinMode(yellowLED, OUTPUT);
  pinMode(greenLED, OUTPUT);
  pinMode(redLED, OUTPUT);
}

void loop()
{
  // RED light ON
  digitalWrite(redLED, HIGH);
  digitalWrite(greenLED, LOW);
  digitalWrite(yellowLED, LOW);
  delay(5000);   // 5 seconds

  // GREEN light ON
  digitalWrite(redLED, LOW);
  digitalWrite(greenLED, HIGH);
  digitalWrite(yellowLED, LOW);
  delay(5000);   // 5 seconds

  // YELLOW light BLINK
  digitalWrite(redLED, LOW);
  digitalWrite(greenLED, LOW);

  for (int i = 0; i < 4; i++) {      // blink for ~2 seconds
    digitalWrite(yellowLED, HIGH);
    delay(250);
    digitalWrite(yellowLED, LOW);
    delay(250);
  }
}
