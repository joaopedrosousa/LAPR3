#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <fcntl.h>
#include <termios.h>
#include <time.h>
#include "machManager.h"
#include "file.h"

Machine* selectMachine(int id) {
    for (int i = 0; i < machine_count; i++) {  // Percorre até machine_count, não MAX_MACHINES
        if (machines[i].id == id) {
            return &machines[i];
        }
    }
    return NULL;  // Retorna NULL se a máquina não for encontrada
}

// Configuração da porta serial
int configureSerialPort(const char *port) {
    int fd = open(port, O_RDWR | O_NOCTTY | O_SYNC);
    if (fd < 0) {
        perror("Erro ao abrir a porta serial");
        exit(EXIT_FAILURE);
    }

    struct termios tty;
    if (tcgetattr(fd, &tty) != 0) {
        perror("Erro ao obter atributos da porta serial");
        exit(EXIT_FAILURE);
    }

    cfsetospeed(&tty, B9600);
    cfsetispeed(&tty, B9600);

    tty.c_cflag = (tty.c_cflag & ~CSIZE) | CS8; 
    tty.c_cflag &= ~PARENB;                    
    tty.c_cflag &= ~CSTOPB;                    
    tty.c_cflag |= CREAD | CLOCAL;             

    tty.c_lflag &= ~ICANON;
    tty.c_lflag &= ~ECHO;   
    tty.c_lflag &= ~ECHOE;
    tty.c_lflag &= ~ISIG;   

    tty.c_iflag &= ~(IXON | IXOFF | IXANY);
    tty.c_oflag &= ~OPOST;

    if (tcsetattr(fd, TCSANOW, &tty) != 0) {
        perror("Erro ao configurar a porta serial");
        exit(EXIT_FAILURE);
    }

    return fd;
}

void sendCommandToMachine(int fd, const char *command) {
    write(fd, command, strlen(command));
    write(fd, "\n", 1);
}

int processCommand(const char *op, int n, char *cmd) {
    return format_command((char *)op, n, cmd); // Chama a função Assembly
}

void readSensorData(int fd, Machine* machine) {
    char buffer[200];
    int n = read(fd, buffer, sizeof(buffer) - 1);

    if (n > 0) {
        buffer[n] = '\0'; 

        char unit[20];      
        int value;

        if (extract_data(buffer, "TEMP", unit, &value)) {
            machine->current_temp = value;
        }

        if (extract_data(buffer, "HUM", unit, &value)) {
            machine->current_hum = value;
        }

        printf("Máquina %d - Temperatura: %f, Humidade: %f\n", 
            machine->id, machine->current_temp, machine->current_hum);
    }
    
    // Chama a função de verificação de alertas
	checkAlerts(machine);
}

// Função para verificar se a temperatura e a humidade estão dentro dos limites
void checkAlerts(Machine* machine) {
    if (machine->current_temp < machine->temp_min) {
        printf("ALERTA! A temperatura está abaixo do limite mínimo (%.2f). Temperatura atual: %.2f\n", machine->temp_min, machine->current_temp);
    } else if (machine->current_temp > machine->temp_max) {
        printf("ALERTA! A temperatura está acima do limite máximo (%.2f). Temperatura atual: %.2f\n", machine->temp_max, machine->current_temp);
    }

    if (machine->current_hum < machine->hum_min) {
        printf("ALERTA! A humidade está abaixo do limite mínimo (%.2f). Humidade atual: %.2f\n", machine->hum_min, machine->current_hum);
    } else if (machine->current_hum > machine->hum_max) {
        printf("ALERTA! A humidade está acima do limite máximo (%.2f). Humidade atual: %.2f\n", machine->hum_max, machine->current_hum);
    }
}
