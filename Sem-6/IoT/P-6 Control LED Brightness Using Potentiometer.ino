// P-6 Develop IoT based application using Arduino board to read Analog input from a potentiometer and control the brightness of an LED.

int potVal=0;
int bright=0;

void setup()
{
  pinMode(11, OUTPUT);
}

void loop()
{
  potVal = analogRead(A1);
  bright = potVal/4;
  analogWrite(11,bright);
}
