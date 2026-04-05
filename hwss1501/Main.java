package hwss1501;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    static MovieManager manage = new MovieManager();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
        System.out.println("Chọn chức năng:");
        System.out.println("1. Thêm phim");
        System.out.println("2. Xóa phim");
        System.out.println("3. Sửa phim");
        System.out.println("4. Hiển thị phim");
        System.out.println("5. Tìm kiếm phim theo tên");
        System.out.println("6. Lọc phim theo rating");
        System.out.println("7. Thoát");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    int id1 = 0;
                    try {
                        System.out.println("Nhập ID phim:");
                        id1 = Integer.parseInt(sc.nextLine());
                        if (!isExistID(id1)) {
                            System.out.println("ID đã tồn tại!");
                            break;
                        }
                    } catch (Exception e) {
                        System.out.println("ID phải là dạng số nguyên!");
                    }
                    System.out.println("Nhập tiêu đề phim:");
                    String title1 = sc.nextLine();
                    System.out.println("Nhập đạo diễn:");
                    String director1 = sc.nextLine();
                    LocalDate releaseDate1 = null;
                    try {
                        System.out.println("Nhập ngày phát hành (dd-MM-yyyy):");
                        releaseDate1 = LocalDate.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                    } catch (DateTimeParseException e) {
                        System.out.println(e.getMessage());
                    }
                    double rating1 = 0;
                    try {
                        System.out.println("Nhập rating:");
                        rating1 = Double.parseDouble(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("Nhập sai rating (chỉ bao gồm các chữ số)!");
                    }
                    manage.add(new Movie(id1, title1, director1, releaseDate1, rating1));
                    System.out.println("Phim đã được thêm thành công !");
                    break;
                case 2:
                    int id2 = 0;
                    try {
                        System.out.println("Nhập ID phim cần xóa:");
                        id2 = Integer.parseInt(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("ID phải là dạng số nguyên!");
                    }
                    boolean flag = false;
                    for (Movie m : manage.list) {
                        if (m.getId() == id2) {
                            manage.list.remove(m);
                            flag = true;
                            break;
                        }
                    }
                    if (!flag) {
                        System.out.println("Không tìm thấy phim với id = " + id2);
                        break;
                    }
                    System.out.println("Phim đã được xóa thành công.");
                    break;
                case 3:
                    int id3 = 0;
                    try {
                        System.out.println("Nhập ID phim cần sửa:");
                        id3 = Integer.parseInt(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("ID phải là dạng số nguyên!");
                    }
                    boolean flag1 = false;
                    for (Movie m : manage.list) {
                        if (m.getId() == id3) {
                            System.out.println("Nhập tiêu đề phim:");
                            String title3 = sc.nextLine();
                            System.out.println("Nhập đạo diễn:");
                            String director3 = sc.nextLine();
                            LocalDate releaseDate3 = null;
                            try {
                                System.out.println("Nhập ngày phát hành (dd-MM-yyyy):");
                                releaseDate3 = LocalDate.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                            } catch (DateTimeParseException e) {
                                System.out.println(e.getMessage());
                            }
                            double rating3 = 0;
                            try {
                                System.out.println("Nhập rating:");
                                rating3 = Double.parseDouble(sc.nextLine());
                            } catch (Exception e) {
                                System.out.println("Nhập sai rating (chỉ bao gồm các chữ số)!");
                            }
                            m.setTitle(title3);
                            m.setDirector(director3);
                            m.setReleaseDate(releaseDate3);
                            m.setRating(rating3);
                            flag1 = true;
                            break;
                        }
                    }
                    if (!flag1) {
                        System.out.println("Không tìm thấy phim với id = " + id3);
                        break;
                    }
                    System.out.println("Cập nhật phim thành công !");
                    break;
                case 4:
                    System.out.println("Danh sách phim:");
                    manage.display();
                    break;
                case 5:
                    System.out.println("Nhập tiêu đề phim để tìm kiếm:");
                    String title4 = sc.nextLine();
                    System.out.println("Phim tìm thấy:");
                    boolean flag2 = false;
                    for (int i = 0; i < manage.list.size(); i++) {
                        if (manage.list.get(i).getTitle().contains(title4)) {
                            manage.find(i);
                            flag2 = true;
                        }
                    }
                    if (!flag2) {
                        System.out.println("Không tìm thấy!");
                    }
                    break;
                case 6:
                    System.out.println("Nhập rating tối thiểu để lọc:");
                    double rating6 = Double.parseDouble(sc.nextLine());
                    System.out.printf("Phim có rating lớn hơn %.1f:\n", rating6);
                    boolean flag3 = false;
                    for (int i = 0; i < manage.list.size(); i++) {
                        if (manage.list.get(i).getRating() >= rating6) {
                            manage.filter(i);
                            flag3 = true;
                        }
                    }
                    if (!flag3) {
                        System.out.println("Không tìm thấy!");
                    }
                    break;
                case 7:
                    System.out.println("Thoát chương trình.");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice.");
                    break;
            }
        }
    }
    private static boolean isExistID(int id) {
        for (Movie m : manage.list) {
            if (m.getId() == id) {
                return false;
            }
        }
        return true;
    }
}
