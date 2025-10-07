#include <DHT.h>

#define dht_opin 2
#define type DHT11
#define amarelo 15
#define verde 26

DHT maria(dht_opin, type);

float temp;
float hum;
float tempInicial;
float humInicial;

void setup() {
  Serial.begin(9600);
  delay(500);

  Serial.println("DHT11 Humidity and Temperature Sensor\n");


  maria.begin();


  pinMode(amarelo, OUTPUT);
  pinMode(verde, OUTPUT);


  digitalWrite(amarelo, LOW);
  digitalWrite(verde, LOW);


  delay(2000);


  tempInicial = maria.readTemperature();
  humInicial = maria.readHumidity();
  delay(10000);


  if (isnan(tempInicial) || isnan(humInicial)) {
    Serial.println("Erro ao ler os valores iniciais do sensor!");
    tempInicial = 0;
    humInicial = 0;
  } else {

    Serial.print("Temperatura inicial: ");
    Serial.print(tempInicial);
    Serial.println(" ºC");

    Serial.print("Humidade inicial: ");
    Serial.print(humInicial);
    Serial.println(" %");
  }
}


void loop() {

  temp = maria.readTemperature();
  hum = maria.readHumidity();


  if (isnan(temp) || isnan(hum)) {
    Serial.println("Erro ao ler os valores do sensor!");
  } else {
    Serial.print("Humidade atual: ");
    Serial.print(hum);
    Serial.print("% ");

    Serial.print("Temperatura atual: ");
    Serial.print(temp);
    Serial.println(" ºC");


    if (temp > tempInicial + 5) {
      if (digitalRead(amarelo) == LOW) {
        Serial.println("\nRed LED On\n");
      }
      digitalWrite(amarelo, HIGH);
    } else {
      if (digitalRead(amarelo) == HIGH) {
        Serial.println("\nRed LED Off\n");
      }
      digitalWrite(amarelo, LOW);
    }

    if (hum > humInicial + 5) {
      if (digitalRead(verde) == LOW) {
        Serial.println("\nGreen LED On\n");
      }
      digitalWrite(verde, HIGH);
    } else {
      if (digitalRead(verde) == HIGH) {
        Serial.println("\nGreen LED Off\n");
      }
      digitalWrite(verde, LOW);
    }
  }

  delay(30000);
}
