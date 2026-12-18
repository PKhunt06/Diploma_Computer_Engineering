// P-9 Develop IoT based application using Arduino board and PIR sensor to detect presence/movement and turn on an LED automatically.

// C++ code
//
int motion = 0;

void setup()
{
  pinMode(4, INPUT);
  pinMode(6, OUTPUT);
  Serial.begin(9600);
}

void loop()
{
  motion = digitalRead(4);
  if (motion == 1) {
    digitalWrite(6, HIGH);
    Serial.println("1");
    delay(1000); // Wait for 1000 millisecond(s)
  } else {
    digitalWrite(6, LOW);
    Serial.println("0");
    delay(1000); // Wait for 1000 millisecond(s)
  }
}
