package payment;
public class EWallet extends PaymentMethod implements Payable {
    private String phoneNumber;
    private double balance;

    public EWallet(String accountName, String paymentId,
                   String phoneNumber, double balance) {

        super(accountName, paymentId);
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    @Override
    public void validate() {
        if (phoneNumber.matches("\\d{10}")) {
            System.out.println("EWallet hợp lệ!");
        } else {
            System.out.println("EWallet không hợp lệ! (SĐT phải đủ 10 chữ số)");
        }
    }

    // Thanh toán trừ số dư
    @Override
    public void pay(double money) {

        System.out.println("\n--- Thanh toán bằng EWallet ---");

        validate();

        if (money <= balance) {
            balance -= money;

            System.out.println(accountName + " thanh toán " + money + " bằng ví điện tử.");
            System.out.println("Số dư còn lại: " + balance);
        } else {
            System.out.println("Thanh toán thất bại Không đủ số dư.");
        }
    }
}
