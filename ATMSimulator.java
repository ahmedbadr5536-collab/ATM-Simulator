import java.util.Scanner;

public class ATMSimulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int CORRECT_PIN = 1234;
        final int MAX_ATTEMPTS = 3;

        int attemptsUsed = 0;
        boolean isLoggedIn = false;

        do {
            System.out.print("Enter your 4-digit PIN: ");
            int enteredPin = input.nextInt();
            attemptsUsed++;

            if (enteredPin == CORRECT_PIN) {
                isLoggedIn = true;
                System.out.println("Login successful.");
            } else if (attemptsUsed < MAX_ATTEMPTS) {
                System.out.println("Wrong PIN. Attempts left: " + (MAX_ATTEMPTS - attemptsUsed));
            }
        } while (!isLoggedIn && attemptsUsed < MAX_ATTEMPTS);

        if (!isLoggedIn) {
            System.out.println("Your account has been locked.");
            input.close();
            return;
        }

        double balance = 2500.75;
        int transactionCount = 0;

        while (true) {
            System.out.println();
            System.out.println("========= ATM =========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Account Status");
            System.out.println("5. Exit");
            System.out.println("=======================");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();

            if (choice == 5) {
                System.out.println("Thank you for using our ATM.");
                System.out.println("Total successful transactions: " + transactionCount);
                break;
            }

            switch (choice) {
                case 1 -> System.out.println("Your balance is: " + balance);

                case 2 -> {
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = input.nextDouble();

                    if (depositAmount > 0) {
                        balance += depositAmount;
                        transactionCount++;
                        System.out.println("Deposit successful. New balance: " + balance);
                    } else {
                        System.out.println("Invalid amount.");
                    }
                }

                case 3 -> {
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = input.nextDouble();

                    if (withdrawAmount == 0) {
                        System.out.println("Transaction cancelled.");
                    } else if (withdrawAmount < 0) {
                        System.out.println("Invalid amount.");
                    } else if (withdrawAmount > balance) {
                        System.out.println("Insufficient balance.");
                    } else {
                        balance -= withdrawAmount;
                        transactionCount++;
                        System.out.println("Withdrawal successful. New balance: " + balance);

                        if (balance == 0) {
                            System.out.println("Warning: Your account is empty.");
                        }
                    }
                }

                case 4 -> {
                    if (balance >= 5000) {
                        System.out.println("Account Status: VIP Customer");
                    } else if (balance >= 1000) {
                        System.out.println("Account Status: Regular Customer");
                    } else {
                        System.out.println("Account Status: Low Balance");
                    }
                }

                default -> System.out.println("Invalid option.");
            }
        }

        input.close();
    }
}
