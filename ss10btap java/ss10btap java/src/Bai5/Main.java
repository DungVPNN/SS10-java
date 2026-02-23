package Bai5;

public class Main {
    public static void main(String[] args) {

        Employee staff = new OfficeStaff("Nguyễn Văn A", 8000);

        Employee manager = new Manager("Trần Văn B", 15000, 5000);

        System.out.println("===== BẢNG LƯƠNG NHÂN SỰ =====\n");

        System.out.println("---- Nhân viên văn phòng ----");
        staff.displayInfo();
        System.out.println("Thưởng KPI: Không có");
        System.out.println("Lương cuối cùng: " + staff.calculateSalary());

        System.out.println();

        System.out.println("---- Quản lý ----");
        manager.displayInfo();
        System.out.println("Thưởng KPI: " + ((Manager) manager).getBonus());
        System.out.println("Lương cuối cùng: " + manager.calculateSalary());
    }
}
