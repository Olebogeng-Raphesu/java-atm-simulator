public class ATMSimulator {

    static double balance = 5000.00;
    static double[] transactions = new double[10];
    static int transCount = 0;

    static void deposit(double amount){
        if(amount <= 0){
            System.out.println("Invalid Amount");
        }
        else{
            balance += amount;
            transactions[transCount] = amount;
            System.out.println("Deposited:\t\tR" + String.format("%.2f", amount));
            transCount++;
        }
    }

    static void deposit(int amount){
        deposit((double)amount);
    }

    static boolean withdraw(double amount){
        if (amount <= 0 ){
            System.out.println("Invalid Amount");
            return false;
        }
        if(amount > balance){
            System.out.println("Insufficient funds.");
            System.out.println("---------------------------");
            System.out.println("Available:\t\tR" + String.format("%.2f", getBalance()));
            System.out.println("---------------------------");
            return false;
        }
        balance -= amount;
        transactions[transCount] = -amount;
        transCount++;
        System.out.println("Withdrawn:\t\tR" + String.format("%.2f" ,amount));
        return true;
    }

    static double getBalance(){
        return balance;
    }

    static void printStatement(double [] transactions){

        for(int i = 0;  i < transCount; i++){
            if(transactions[i] > 0 ){
                System.out.println("CREDIT\t\t\tR" + String.format("%.2f", transactions[i]));
            }
            else{
                System.out.println("DEBIT\t\t\tR" + String.format("%.2f", Math.abs(transactions[i])));
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("==== ATM SESSION START ====");

        deposit(1500.00);
        deposit(500);
        withdraw(200.00);
        withdraw(9000.00);
        withdraw(-50.00);
        deposit(-100.00);

        System.out.println("\n----- Mini Statement ------");
        printStatement(transactions);

        System.out.println("\nFinal balance: R" +
                String.format("%.2f" , getBalance()));
        System.out.println("======= SESSION END =======");
    }
}