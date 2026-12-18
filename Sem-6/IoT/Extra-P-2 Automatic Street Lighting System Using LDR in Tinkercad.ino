// Extra-P-2 To develop and simulate an automatic street lighting system using Arduino and LDR in Tinkercad that controls light intensity based on 
// surrounding environmental conditions, illustrating an energy-efficient IoT application.

int ldr = A0;
int led = 9;

void setup()
{
  pinMode(led, OUTPUT);
}

void loop()
{
  int light = analogRead(ldr);

  if (light < 500)
  {
    digitalWrite(led, HIGH);
  }
  else
  {
    digitalWrite(led, LOW);
  }
}
