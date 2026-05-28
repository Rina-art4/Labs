import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

class Product {
    String name;
    int weight;

    Product(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return name + "(" + weight + "кг)";
    }
}

class Warehouse {
    List<Product> products = new ArrayList<>();

    void addProduct(Product p) {
        products.add(p);
    }

    List<Product> getProducts() {
        return products;
    }
}

class LoaderTask extends RecursiveAction {
    private static final int MAX_WEIGHT = 150;

    private List<Product> remaining;      // ещё не разобранные товары
    private List<Product> currentLoad;    // текущий груз грузчика
    private int currentWeight;            // вес текущего груза

    public LoaderTask(List<Product> remaining) {
        this(remaining, new ArrayList<>(), 0);
    }

    private LoaderTask(List<Product> remaining, List<Product> currentLoad, int currentWeight) {
        this.remaining = remaining;
        this.currentLoad = currentLoad;
        this.currentWeight = currentWeight;
    }

    @Override
    protected void compute() {
        if (remaining.isEmpty()) {
            if (!currentLoad.isEmpty()) {
                deliver(); // увозим то, что набрали
            }
            return;
        }

        Product product = remaining.remove(0);

        if (currentWeight + product.weight <= MAX_WEIGHT) {
            List<Product> newLoad = new ArrayList<>(currentLoad);
            newLoad.add(product);
            LoaderTask continueTask = new LoaderTask(remaining, newLoad, currentWeight + product.weight);
            continueTask.compute(); 
        }

        else {
            LoaderTask deliverTask = new LoaderTask(remaining, currentLoad, currentWeight);
            List<Product> newLoad = new ArrayList<>();
            newLoad.add(product);
            LoaderTask newLoadTask = new LoaderTask(remaining, newLoad, product.weight);

            invokeAll(deliverTask, newLoadTask);
        }
    }

    private void deliver() {
        System.out.println(Thread.currentThread().getName() + " везёт: " + currentLoad
                + " (общий вес: " + currentWeight + " кг)");
        try {
            Thread.sleep(100); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " разгрузил товары");
    }
}

public class WarehouseMove {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        warehouse.addProduct(new Product("Телевизор", 50));
        warehouse.addProduct(new Product("Холодильник", 80));
        warehouse.addProduct(new Product("Микроволновка", 20));
        warehouse.addProduct(new Product("Пылесос", 30));
        warehouse.addProduct(new Product("Чайник", 10));
        warehouse.addProduct(new Product("Стиралка", 60));
        warehouse.addProduct(new Product("Утюг", 15));
        warehouse.addProduct(new Product("Фен", 5));

        ForkJoinPool pool = new ForkJoinPool(3);

        LoaderTask mainTask = new LoaderTask(warehouse.getProducts());

        pool.invoke(mainTask);

        pool.shutdown();
    }
}