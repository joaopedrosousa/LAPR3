# Nome do executável final
TARGET = main

# Fontes
C_SRC = main.c
ASM_SRC = usac01.s usac05.s usac07.s usac02.s usac03.s usac04.s usac06.s usac08.s usac09.s usac10.s

# Objetos
C_OBJ = $(C_SRC:.c=.o)
ASM_OBJ = $(ASM_SRC:.s=.o)
OBJ = $(C_OBJ) $(ASM_OBJ)

# Compilador e flags
CC = gcc
CFLAGS = -g -Wall -Wextra -fanalyzer -c
ASMFLAGS = -g -Wall -Wextra -fanalyzer -c
LDFLAGS = -znoexecstack

# Alvo principal
$(TARGET): $(OBJ)
	$(CC) $(OBJ) $(LDFLAGS) -o $(TARGET)

# Regras para compilar arquivos C
%.o: %.c
	$(CC) $(CFLAGS) $< -o $@

# Regras para compilar arquivos Assembly
%.o: %.s
	$(CC) $(ASMFLAGS) $< -o $@

# Alvo para executar
run: $(TARGET)
	./$(TARGET)

# Limpeza
clean:
	rm -f *.o $(TARGET)
