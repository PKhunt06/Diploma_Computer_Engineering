// P-4 Develop IoT based application using Arduino board to turnON and OFF the 3 LEDs(Red,Green, Blue) based on the 3 Pushbutton switches.

// LED pins
int led[3] = {7, 6, 5};
// Button pins
int btn[3] = {4, 3, 2};

// LED states
bool ledState[3] = {LOW, LOW, LOW};
// Previous button states
bool lastBtn[3] = {LOW, LOW, LOW};

void setup()
{
  for (int i = 0; i < 3; i++) {
    pinMode(led[i], OUTPUT);
    digitalWrite(led[i], LOW);      // LEDs OFF at start
    pinMode(btn[i], INPUT_PULLUP);  // buttons with pull-up
  }
}

void loop()
{
  for (int i = 0; i < 3; i++) {
    bool btnState = digitalRead(btn[i]);

    if (btnState == LOW && lastBtn[i] == HIGH) {
      ledState[i] = !ledState[i];           // toggle LED
      digitalWrite(led[i], ledState[i]);
      delay(200);                            // debounce
    }

    lastBtn[i] = btnState;
  }
}
