public class User {
    private int userId;
    private int balance;

    public User(int userId, int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.userId = userId;
        this.balance = balance;
    }

    public int getUserId() {
        return userId;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) throws IllegalArgumentException {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        this.balance = balance;
    }

    public void deductBalance(int amount) throws IllegalArgumentException {
        if(amount > balance) throw new IllegalArgumentException("Not enough balance.");
        this.balance -= amount;
    }

    @Override
    public String toString() {
        return "User " + userId + " [Balance: " + balance + "]";
    }
}
