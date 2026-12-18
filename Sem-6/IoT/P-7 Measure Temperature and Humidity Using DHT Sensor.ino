// P-7 Develop IoT based application using Arduino board from DHT sensor to measure temperature and humidity.

int tempPin = A0;   
int humPin  = A1;   

void setup()
{
  Serial.begin(9600);
}

void loop()
{
  // -------- TEMPERATURE SECTION --------
  int rawValue = analogRead(tempPin);
  float voltage = rawValue * (5.0 / 1023.0);
  float milliVolts = voltage * 1000;

  float temperatureC = (voltage - 0.5) * 100;      
  float temperatureF = (temperatureC * 9.0 / 5.0) + 32;

  // -------- HUMIDITY SECTION --------
  int humRaw = analogRead(humPin);                 
  float humidity = map(humRaw, 0, 1023, 0, 100);

  // -------- SINGLE LINE OUTPUT --------
  Serial.print("Raw Value = ");
  Serial.print(rawValue);
  Serial.print("  ");

  Serial.print("Milli Volts = ");
  Serial.print(milliVolts);
  Serial.print("  ");

  Serial.print("Temperature in C = ");
  Serial.print(temperatureC);
  Serial.print("  ");

  Serial.print("Temperature in F = ");
  Serial.print(temperatureF);
  Serial.print("  ");

  Serial.print("Humidity = ");
  Serial.print(humidity);
  Serial.println(" %");

  delay(2000);
}
