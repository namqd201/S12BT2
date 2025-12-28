package ra.business;

import ra.entity.Appointment;

import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class AppointmentBusiness {
    private static List<Appointment> appointments = new ArrayList<>();

    // Regex SĐT VN
    private static final Pattern PHONE_REGEX =
            Pattern.compile("^(03|05|07|08|09)\\d{8}$");

    // Thêm lịch hẹn
    public static void addAppointment(Scanner scanner) {
        Appointment a = new Appointment();

        while (true) {
            a.inputData(scanner);

            // Validate ID
            if (a.getAppointmentId().length() != 6 ||
                    appointments.stream().anyMatch(ap ->
                            ap.getAppointmentId().equals(a.getAppointmentId()))) {
                System.out.println("Mã lịch hẹn không hợp lệ hoặc bị trùng!");
                continue;
            }

            // Validate tên
            if (a.getPatientName().length() < 10 || a.getPatientName().length() > 50) {
                System.out.println("Tên bệnh nhân không hợp lệ!");
                continue;
            }

            // Validate phone
            if (!PHONE_REGEX.matcher(a.getPhoneNumber()).matches()) {
                System.out.println("Số điện thoại không hợp lệ!");
                continue;
            }

            // Validate bác sĩ
            if (a.getDoctor().length() > 200) {
                System.out.println("Tên bác sĩ quá dài!");
                continue;
            }

            break;
        }

        appointments.add(a);
        System.out.println("Thêm lịch hẹn thành công!");
    }

    // Hiển thị danh sách (sắp xếp theo ngày tăng dần)
    public static void displayAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("Danh sách lịch hẹn trống.");
            return;
        }

        appointments.stream()
                .sorted(Comparator.comparing(Appointment::getAppointmentDate))
                .forEach(System.out::println);
    }

    // Tìm kiếm theo tên bệnh nhân (stream + filter)
    public static void searchByPatientName(Scanner scanner) {
        System.out.print("Nhập tên bệnh nhân cần tìm: ");
        String keyword = scanner.nextLine().toLowerCase();

        List<Appointment> result = appointments.stream()
                .filter(a -> a.getPatientName().toLowerCase().contains(keyword))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy lịch hẹn!");
        } else {
            result.forEach(System.out::println);
        }
    }

    // Cập nhật theo mã (Optional + ifPresentOrElse)
    public static void updateAppointment(Scanner scanner) {
        System.out.print("Nhập mã lịch hẹn cần cập nhật: ");
        String id = scanner.nextLine();

        Optional<Appointment> opt = appointments.stream()
                .filter(a -> a.getAppointmentId().equals(id))
                .findFirst();

        opt.ifPresentOrElse(a -> {
            System.out.print("Tên bệnh nhân mới: ");
            a.setPatientName(scanner.nextLine());

            System.out.print("SĐT mới: ");
            a.setPhoneNumber(scanner.nextLine());

            System.out.print("Ngày hẹn mới (dd/MM/yyyy): ");
            a.setAppointmentDate(
                    java.time.LocalDate.parse(scanner.nextLine(),
                            DateTimeFormatter.ofPattern("dd/MM/yyyy")));

            System.out.print("Bác sĩ mới: ");
            a.setDoctor(scanner.nextLine());

            System.out.println("Cập nhật thành công!");
        }, () -> System.out.println("Không tìm thấy mã lịch hẹn!"));
    }

    // Xóa lịch hẹn (có xác nhận)
    public static void deleteAppointment(Scanner scanner) {
        System.out.print("Nhập mã lịch hẹn cần xóa: ");
        String id = scanner.nextLine();

        Optional<Appointment> opt = appointments.stream()
                .filter(a -> a.getAppointmentId().equals(id))
                .findFirst();

        opt.ifPresentOrElse(a -> {
            System.out.print("Bạn có chắc chắn muốn xóa? (Y/N): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("Y")) {
                appointments.remove(a);
                System.out.println("Đã xóa lịch hẹn!");
            } else {
                System.out.println("Hủy xóa!");
            }
        }, () -> System.out.println("Không tìm thấy mã lịch hẹn!"));
    }

    // Thống kê
    public static void statistics() {
        System.out.println("Tổng số lịch hẹn: " + appointments.size());

        Map<String, Long> statByDoctor = appointments.stream()
                .collect(Collectors.groupingBy(
                        Appointment::getDoctor, Collectors.counting()));

        statByDoctor.forEach((doctor, count) ->
                System.out.println("Bác sĩ " + doctor + ": " + count + " lịch hẹn"));
    }
}
