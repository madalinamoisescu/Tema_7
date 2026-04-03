public class Main {
    static void main() {
//● clasa Dog
        Dog zuko = new Dog("Zuko", 2);
        zuko.bark();

        System.out.println(zuko.getAgeInHumanYears());

        Dog rena = new Dog("Rena", 14);
        rena.bark();

        System.out.println(rena.getAgeInHumanYears());

// clasa BankAccount
        BankAccount newAccount = new BankAccount("Ana Lia", 1000);

        newAccount.deposit(500);
        newAccount.deposit(500);
        newAccount.withdraw(2000);
        newAccount.displayBalance();

// clasa Temperature
        Temperature temperature = new Temperature(15);

        temperature.toFahrenheit();
        temperature.toKelvin();
        temperature.displayValors();

// clasa Employee
        Employee newEmployee = new Employee("Ana Lia", 6000);
        Employee newEmployee2 = new Employee("Mia Pop", 4000);

        newEmployee2.increaseSalary(9);
        newEmployee2.getSalary();

// clasa ShoppingCart
         ShoppingCart firstProduct = new ShoppingCart();
         firstProduct.addProduct(200);
         firstProduct.addProduct(300);
         firstProduct.addProduct(1.5);
         firstProduct.removeProduct(400);
        System.out.println(firstProduct.getTotal());

    }
}

