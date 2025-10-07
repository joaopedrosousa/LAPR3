#include <DHT.h>

#define dht_opin 28       // DHT sensor pin
#define type DHT11        // DHT sensor type

#define amarelo 8        // LED para temperatura
#define verde 9        // LED para humidade

#define fan_in 6        // Ventilador de exaustão
#define fan_out 7        // Ventilador de ventilação

#define mq2_pin 27       // Sensor MQ-2 (pino analógico)

DHT maria(dht_opin, type);

float temp;               // Temperatura atual
float hum;                // Humidade atual
float gas;                // Valor atual do gás
float tempInicial;        // Temperatura inicial
float humInicial;         // Humidade inicial
float gasInicial;         // Valor inicial do gás

unsigned long lastSensorReadTime = 0;  // Tempo da última leitura para mudanças bruscas
float lastTemp = 0, lastHum = 0, lastGas = 0;

void setup() {
  Serial.begin(9600);
  delay(500);

  Serial.println("Inicializando sensores...\n");

  maria.begin();

  pinMode(amarelo, OUTPUT);
  pinMode(verde, OUTPUT);
  pinMode(fan_in, OUTPUT);
  pinMode(fan_out, OUTPUT);

  digitalWrite(amarelo, LOW);
  digitalWrite(verde, LOW);
  digitalWrite(fan_in, LOW);
  digitalWrite(fan_out, LOW);

  delay(2000);

  tempInicial = maria.readTemperature();
  humInicial = maria.readHumidity();
  gasInicial = analogRead(mq2_pin);

  if (isnan(tempInicial) || isnan(humInicial)) {
    Serial.println("Erro ao ler os valores iniciais do sensor!");
    tempInicial = 0;
    humInicial = 0;
    gasInicial = 0;
  } else {
    Serial.print("Temperatura inicial: ");
    Serial.print(tempInicial);
    Serial.println(" ºC");

    Serial.print("Humidade inicial: ");
    Serial.print(humInicial);
    Serial.println(" %");

    Serial.print("Nível inicial de gás: ");
    Serial.print(gasInicial);
    Serial.println(" (valor analógico)");
  }

  delay(10000);
}

void loop() {
  temp = maria.readTemperature();
  hum = maria.readHumidity();
  gas = analogRead(mq2_pin);

  if (isnan(temp) || isnan(hum)) {
    Serial.println("Erro ao ler os valores do sensor!");
  } else {
    Serial.print("Humidade atual: ");
    Serial.print(hum);
    Serial.print("% ");

    Serial.print("Temperatura atual: ");
    Serial.print(temp);
    Serial.println(" ºC");

    Serial.print("Nível atual de gás: ");
    Serial.print(gas);
    Serial.println(" (valor analógico)");

    // Controle baseado na temperatura
    if (temp > tempInicial + 5) {
      Serial.println("Temperatura excedeu o limite.");
      digitalWrite(fan_in, HIGH);
      delay(5000);
      digitalWrite(fan_out, HIGH);
      delay(5000);
      digitalWrite(fan_in, LOW);
      digitalWrite(fan_out, LOW);
    }

    // Controle baseado na humidade
    if (hum > humInicial + 5) {
      Serial.println("Humidade excedeu o limite.");
      digitalWrite(fan_out, HIGH);
      delay(10000);
      digitalWrite(fan_in, HIGH);
      delay(10000);
      digitalWrite(fan_out, LOW);
      digitalWrite(fan_in, LOW);
    }

    // Controle baseado no gás
    if (gas > gasInicial * 1.02) {
      Serial.println("Nível de gás excedeu o limite.");
      digitalWrite(fan_in, HIGH);
      digitalWrite(fan_out, HIGH);
      delay(10000);
      digitalWrite(fan_in, LOW);
      digitalWrite(fan_out, LOW);
    }

    // Controle para mudanças bruscas (>30% por minuto)
    unsigned long currentTime = millis();
    if (currentTime - lastSensorReadTime >= 60000) {
      if (abs(temp - lastTemp) > lastTemp * 0.3 ||
          abs(hum - lastHum) > lastHum * 0.3 ||
          abs(gas - lastGas) > lastGas * 0.3) {
        Serial.println("Mudança brusca detectada!");
        digitalWrite(fan_in, HIGH);
        digitalWrite(fan_out, HIGH);
        delay(10000);
        digitalWrite(fan_in, LOW);
        digitalWrite(fan_out, LOW);
      }


      lastTemp = temp;
      lastHum = hum;
      lastGas = gas;
      lastSensorReadTime = currentTime;
    }
  }

  delay(1000);
}
