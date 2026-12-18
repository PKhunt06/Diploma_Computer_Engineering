// P-12 Develop IoT based application using Arduino board and relay to implement smart appliance control

int pir = 0;
void setup()
{
  pinMode(11,INPUT);
  Serial.begin(9600);
  pinMode(3,OUTPUT);
}
void loop()
{
  pir = digitalRead(11);
  Serial.println(pir);
  if(pir == 1)
  {
    digitalWrite(3,HIGH);
    delay(1000);
  }
  else
  {
    digitalWrite(3,LOW);
    delay(1000);
  }
}ed
