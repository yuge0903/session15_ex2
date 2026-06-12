import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SubjectManager<Subject> manager =
                new SubjectManager<>();

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Hiển thị môn học");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm kiếm theo tên");
            System.out.println("5. Lọc môn học tín chỉ > 3");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    manager.displaySubjects();
                    break;

                case 2:

                    try {

                        System.out.print("Mã môn học: ");
                        String code = sc.nextLine();

                        System.out.print("Tên môn học: ");
                        String name = sc.nextLine();

                        int credits;

                        while (true) {

                            try {

                                System.out.print(
                                        "Số tín chỉ: ");

                                credits =
                                        Integer.parseInt(
                                                sc.nextLine());

                                if (credits < 0
                                        || credits > 10) {

                                    throw new Exception(
                                            "Số tín chỉ phải từ 0 đến 10");
                                }

                                break;

                            } catch (NumberFormatException e) {

                                System.out.println(
                                        "Lỗi: Vui lòng nhập số nguyên!");

                            } catch (Exception e) {

                                System.out.println(
                                        e.getMessage());
                            }
                        }

                        System.out.print(
                                "Ngày bắt đầu (dd/MM/yyyy): ");
                        String startDate =
                                sc.nextLine();

                        Subject subject =
                                new Subject(
                                        code,
                                        name,
                                        credits,
                                        startDate);

                        manager.addSubject(subject);

                    } catch (Exception e) {

                        System.out.println(
                                "Có lỗi xảy ra: "
                                        + e.getMessage());
                    }

                    break;

                case 3:

                    System.out.print(
                            "Nhập mã môn học cần xóa: ");
                    String code =
                            sc.nextLine();

                    manager.removeSubject(code);

                    break;

                case 4:

                    System.out.print(
                            "Nhập tên môn học cần tìm: ");

                    String keyword =
                            sc.nextLine();

                    manager.searchByName(keyword);

                    break;

                case 5:

                    manager.filterByCredits();

                    break;

                case 0:

                    System.out.println(
                            "Thoát chương trình!");

                    break;

                default:

                    System.out.println(
                            "Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);

        sc.close();
    }
}