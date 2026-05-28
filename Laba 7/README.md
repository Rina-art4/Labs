# Лабораторная работа №7: Многопоточность

## ArraySumExecutorService.java
Вычисление суммы элементов массива с использованием `ExecutorService`.

**Особенности:**
- Массив делится на 4 части
- Каждая часть обрабатывается в отдельном потоке
- Результаты суммируются в главном потоке

## MatrixMaxExecutorService.java
Поиск максимального элемента в матрице с использованием `ExecutorService`.

**Особенности:**
- Каждая строка матрицы обрабатывается в отдельном потоке
- `Future` используется для получения результатов
- Глобальный максимум определяется в главном потоке

## WarehouseMove.java
Перенос товаров со склада с использованием `ForkJoinPool`.

**Алгоритм:**
- Грузчики (потоки) набирают товары, пока общий вес не превышает 150 кг
- Когда товар не влезает, грузчик увозит текущий груз и начинает набирать новый
- `ForkJoinPool` управляет пулом потоков (3 грузчика)

## Запуск
```bash
javac ArraySumExecutorService.java
java ArraySumExecutorService

javac MatrixMaxExecutorService.java
java MatrixMaxExecutorService

javac WarehouseMove.java
java WarehouseMove