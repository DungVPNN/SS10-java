package payment;
public class CreditCard extends PaymentMethod implements Payable {
    private String cardNumber;
    private String cvv;
    private double creditLimit;

    public CreditCard(String accountName, String paymentId,
                      String cardNumber, String cvv, double creditLimit) {

        super(accountName, paymentId);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.creditLimit = creditLimit;
    }

    @Override
    public void validate() {
        if (cardNumber.matches("\\d{16}")) {
            System.out.println("CreditCard hợp lệ");
        } else {
            System.out.println("CreditCard không hợp lệ (Phải đủ 16 chữ số)");
        }
    }

    @Override
    public void pay(double money) {

        System.out.println("\n--- Thanh toán bằng CreditCard ---");

        validate();

        if (money <= creditLimit) {
            creditLimit -= money;
            System.out.println(accountName + " thanh toán " + money + " bằng thẻ tín dụng.");
            System.out.println("Hạn mức còn lại: " + creditLimit);
        } else {
            System.out.println("Thanh toán thất bại! Vượt hạn mức.");
        }
    }
}
