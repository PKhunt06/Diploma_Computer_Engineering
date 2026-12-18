// Extra-P-5 Develop IoT based application using Arduino board to implement smart gate sensor application using servo motor and ultrasonic sensor.

#include <Servo.h>

int sigPin = 7;
int servoPin = 9;

Servo gate;

void setup()
{
  gate.attach(servoPin);
  Serial.begin(9600);
}

void loop()
{
  long duration;
  int distance;

  pinMode(sigPin, OUTPUT);
  digitalWrite(sigPin, LOW);
  delayMicroseconds(2);

  digitalWrite(sigPin, HIGH);
  delayMicroseconds(10);
  digitalWrite(sigPin, LOW);

  pinMode(sigPin, INPUT);
  duration = pulseIn(sigPin, HIGH);

  distance = duration * 0.034 / 2;

  Serial.print("Distance: ");
  Serial.println(distance);

  if (distance < 20)
  {
    gate.write(90);
  }
  else
  {
    gate.write(0);
  }

  delay(500);
}
