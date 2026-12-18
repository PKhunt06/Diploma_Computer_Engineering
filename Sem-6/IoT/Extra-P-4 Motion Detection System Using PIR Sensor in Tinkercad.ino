// Extra-P-4 To design a motion detection system using a PIR sensor and Arduino in Tinkercad that activates an alarm (LED/buzzer) upon detecting movement, 
// demonstrating the working of IoT-based security systems.

int pirPin = 4;
int alarm = 7;

void setup()
{
  pinMode(pirPin, INPUT);
  pinMode(alarm, OUTPUT);
  Serial.begin(9600);
}

void loop()
{
  int motion = digitalRead(pirPin);

  if (motion == HIGH)
  {
    digitalWrite(alarm, HIGH);
    Serial.println("Motion Detected");
  }
  else
  {
    digitalWrite(alarm, LOW);
    Serial.println("No Motion");
  }

  delay(500);
}
