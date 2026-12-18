// P-11 Develop IoT based application using Arduino board to print "Hello IoT" on 16x2 LCD display.

#include <LiquidCrystal.h>

// Initialize LCD pins (RS, EN, D4, D5, D6, D7)
LiquidCrystal lcd(12, 11, 5, 4, 3, 2);

void setup()
{
    lcd.begin(16, 2);

    lcd.setCursor(0, 0);
    lcd.print("Hello IoT");
}

void loop()
{
    // No repeated operation required
}
