# Лабораторная работа №5: Регулярные выражения

## NumberFinder.java
Поиск всех чисел в тексте.

**Регулярное выражение:** `-?\d+(?:[.,]\d+)?`
- `-?` – необязательный знак минуса
- `\d+` – одна или более цифр
- `(?:[.,]\d+)?` – необязательная дробная часть (точка или запятая + цифры)

## PasswordValidator.java
Проверка корректности пароля.

**Требования:**
- Только латинские буквы и цифры
- Длина от 8 до 16 символов
- Хотя бы одна заглавная буква
- Хотя бы одна цифра

**Регулярное выражение:** `^(?=.*[A-Z])(?=.*\d)[A-Za-z\d]{8,16}$`

## LowercaseUppercaseFinder.java
Поиск сочетаний "строчная буква + заглавная буква".

**Регулярное выражение:** `([a-zа-яё])([A-ZА-ЯЁ])`
**Замена:** `$1!$2!` – вставляет `!` между буквами и после заглавной

## IPAddressValidator.java
Проверка корректности IP-адреса.

**Условия:**
- 4 числа, разделённых точками
- Каждое число от 0 до 255
- Без ведущих нулей

## WordFinderByLetter.java
Поиск слов, начинающихся с заданной буквы.

**Регулярное выражение:** `\b\p{L}+\b`
- `\b` – граница слова
- `\p{L}` – любая буква любого алфавита

## Запуск
```bash
javac NumberFinder.java
java NumberFinder

javac PasswordValidator.java
java PasswordValidator

javac LowercaseUppercaseFinder.java
java LowercaseUppercaseFinder

javac IPAddressValidator.java
java IPAddressValidator

javac WordFinderByLetter.java
java WordFinderByLetter