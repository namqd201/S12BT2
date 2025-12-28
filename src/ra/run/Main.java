package ra.run;

import ra.business.AppointmentBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("******************** QUẢN LÝ LỊCH HẸN ********************");
            System.out.println("1. Thêm lịch hẹn");
            System.out.println("2. Hiển thị danh sách lịch hẹn");
            System.out.println("3. Tìm kiếm lịch hẹn theo tên bệnh nhân");
            System.out.println("4. Cập nhật lịch hẹn theo mã lịch hẹn");
            System.out.println("5. Xóa lịch hẹn theo mã lịch hẹn");
            System.out.println("6. Thống kê");
            System.out.println("7. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> AppointmentBusiness.addAppointment(scanner);
                case 2 -> AppointmentBusiness.displayAppointments();
                case 3 -> AppointmentBusiness.searchByPatientName(scanner);
                case 4 -> AppointmentBusiness.updateAppointment(scanner);
                case 5 -> AppointmentBusiness.deleteAppointment(scanner);
                case 6 -> AppointmentBusiness.statistics();
                case 7 -> System.out.println("Thoát chương trình!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 7);
    }
}
