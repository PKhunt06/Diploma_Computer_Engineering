// Extra-P-3 Develop an IoT-based application utilizing Arduino board and a light sensor to automatically control the on/off operation
// of a light source based on ambient brightness and darkness levels.

int ldrPin = A0;
int ledPin = 7;

void setup()
{
  pinMode(ledPin, OUTPUT);
  Serial.begin(9600);
}

void loop()
{
  int lightValue = analogRead(ldrPin);

  Serial.print("Light Value = ");
  Serial.println(lightValue);

  if (lightValue < 500)
  {
    digitalWrite(ledPin, HIGH);
    Serial.println("Light ON");
  }
  else
  {
    digitalWrite(ledPin, LOW);
    Serial.println("Light OFF");
  }

  delay(1000);
}
