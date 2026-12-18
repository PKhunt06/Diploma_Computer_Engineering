// Extra-P-1-i To write an Arduino program to demonstrate the use of if-else condition.

int led = 7;

void setup()
{
  pinMode(led, OUTPUT);
}

void loop()
{
  int value = 1;

  if (value == 1)
  {
    digitalWrite(led, HIGH);
  }
  else
  {
    digitalWrite(led, LOW);
  }
}
