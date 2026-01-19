#include "DHT.h"

#define DHTPIN 2
#define DHTTYPE DHT22

#define MQ5_PIN A0
#define LED_ROUGE 8
#define LED_VERTE 9

DHT dht(DHTPIN, DHTTYPE);

void setup() {
  Serial.begin(9600);

  pinMode(LED_ROUGE, OUTPUT);
  pinMode(LED_VERTE, OUTPUT);

  dht.begin();
}

void loop() {
  float temp = dht.readTemperature();
  float hum = dht.readHumidity();
  int pollution = analogRead(MQ5_PIN);

  // Sécurité lecture
  if (isnan(temp) || isnan(hum)) {
    Serial.println("ERREUR_DHT");
    return;
  }

  // Condition LED
  if (pollution > 400 || temp > 40) {
    digitalWrite(LED_ROUGE, HIGH);
    digitalWrite(LED_VERTE, LOW);
  } else {
    digitalWrite(LED_VERTE, HIGH);
    digitalWrite(LED_ROUGE, LOW);
  }

  // Envoi vers Java
   Serial.print("Temperature: ");
  Serial.println(temp);
  
  Serial.print("Humidite: ");
  Serial.println(hum);
  Serial.print("Pollution: ");
  Serial.println(pollution);

  delay(15000);
}
