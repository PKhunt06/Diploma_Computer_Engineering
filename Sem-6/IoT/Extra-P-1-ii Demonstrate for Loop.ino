// Extra-P-1-ii To develop a Arduino program to demonstrate the use of for loop.

int led = 7;

void setup()
{
  pinMode(led, OUTPUT);
}

void loop()
{
  for (int i = 0; i < 5; i++)
  {
    digitalWrite(led, HIGH);
    delay(500);

    digitalWrite(led, LOW);
    delay(500);
  }
}
