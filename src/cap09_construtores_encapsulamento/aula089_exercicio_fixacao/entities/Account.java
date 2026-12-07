package cap09_construtores_encapsulamento.aula089_exercicio_fixacao.entities;

public class Account {

    private static final double WITHDRAW_FEE = 5.00;

    private final int number;
    private String holder;
    private double balance = 0.0;

    public Account(int number, String holder) {
        this.number = number;
        this.holder = holder;
    }

    public Account(int number, String holder, double initialDeposit) {
        this.number = number;
        this.holder = holder;
        deposit(initialDeposit);
    }

    public int getNumber() {
        return number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= (amount + WITHDRAW_FEE);
    }

    @Override
    public String toString() {
        return "Account " + number
                + ", Holder: " + holder
                + String.format(", Balance: $ %.2f", balance);
    }

}
