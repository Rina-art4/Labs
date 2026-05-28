# Лабораторная работа №4: Обработка исключений (Вариант 8)

## Задания

### ArrayAverage.java
Вычисление среднего арифметического элементов массива.

**Обрабатываемые исключения:**
- `NumberFormatException` – введено не число
- `ArrayIndexOutOfBoundsException` – введено меньше элементов, чем нужно

### FileCopy.java
Копирование файла `source.txt` → `destination.txt`.

**Обрабатываемые исключения:**
- `FileNotFoundException` – исходный файл не найден
- `IOException` – ошибки ввода-вывода при чтении/записи/закрытии

### Calculator.java + CustomUnsupportedOperationException.java (Вариант 8)
Калькулятор с поддержкой операций `+`, `-`, `*`, `/`.

**Особенности:**
- При делении на ноль выбрасывается `ArithmeticException`
- При неизвестной операции выбрасывается `CustomUnsupportedOperationException`

### CustomUnsupportedOperationException.java
Собственное исключение для неподдерживаемых операций.

## Запуск
```bash
# Задание 1
javac ArrayAverage.java
java ArrayAverage

# Задание 2
javac FileCopy.java
java FileCopy

# Задание 3
javac *.java
java Main