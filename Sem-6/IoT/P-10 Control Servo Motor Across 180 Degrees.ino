// P-10 Develop IoT based application using Arduino board to control servo motor back and forth across 180 degrees.

#include <Servo.h>

Servo servo;

void setup() {
  servo.attach(9);
}

void loop() {
  servo.write(0);
  delay(2500);
  servo.write(180);
  delay(2500);
}
