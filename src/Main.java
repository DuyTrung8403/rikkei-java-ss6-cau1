import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float[] arrScore = new float[100];
        int currentIndex = 0;
        do {
            System.out.println("*************Quản lý điểm sinh viên*************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách nhập điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Nhập menu chức năng: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.print("Bạn muốn nhập điểm cho bao nhiêu sinh viên? ");
                    int n = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập điểm cho sinh viên thứ " + (currentIndex + 1) + ": ");
                        arrScore[currentIndex] = Float.parseFloat(sc.nextLine());
                        currentIndex++;
                    }
                    System.out.println("Đã nhập thành công!");
                    break;

                case 2:
                    System.out.println("--- DANH SÁCH ĐIỂM ---");
                    if (currentIndex == 0) {
                        System.out.println("Danh sách đang trống!");
                    } else {
                        for (int i = 0; i < currentIndex; i++) {
                            System.out.println("Sinh viên " + (i + 1) + ": " + arrScore[i]);
                        }
                    }
                    break;
                case 3:
                    float sum = 0;
                    if (currentIndex == 0) {
                        System.out.println("Danh sách đang trống!");
                    }else {
                        for (int i = 0; i < currentIndex; i++) {
                            sum += arrScore[i];
                        }
                        float avg = sum / currentIndex;
                        System.out.println("Điểm trung bình của các sinh viên: " + avg);
                    }
                    break;
                case 4:

                    if (currentIndex == 0) {
                        System.out.println("Danh sách đang trống!");
                    }else {
                        float maxScore = arrScore[0];
                        float minScore = arrScore[0];
                        for (int i = 0; i < currentIndex; i++) {
                            maxScore = Math.max(maxScore, arrScore[i]);
                            minScore = Math.min(minScore, arrScore[i]);
                        }
                        System.out.println("Điểm cao nhất: " + maxScore);
                        System.out.println("Điểm thấp nhất: "+ minScore);
                    }
                    break;
                case 5:
                    if (currentIndex == 0) {
                        System.out.println("Danh sách đang trống!");
                    }else {
                        int countStudentPass = 0;
                        for (int i = 0; i < currentIndex; i++) {
                            if(arrScore[i] >= 5) {
                                countStudentPass++;
                            }
                        }
                        System.out.println("Số sinh viên đạt: " + countStudentPass);
                        System.out.printf("\n Số sinh viên trượt: %d ", countStudentPass - currentIndex);
                    }
                    break;
                case 6:
                    if (currentIndex == 0) {
                        System.out.println("Danh sách đang trống!");
                    }else {
                        for (int i = 0; i < currentIndex - 1; i++){
                            for (int j = i+1; j < currentIndex; j++){
                                if(arrScore[i] > arrScore[j]) {
                                    float temp = arrScore[i];
                                    arrScore[i] = arrScore[j];
                                    arrScore[j] = temp;
                                }
                            }
                        }
                        System.out.println("Điểm đã được sắp xếp tăng dần");
                    }
                    break;
                case 7:
                    if (currentIndex == 0) {
                        System.out.println("Danh sách đang trống!");
                    }else {
                        int topStudentsCount = 0;
                        for (int i = 0; i < currentIndex; i++) {
                            if (arrScore[i] >= 8) {
                                topStudentsCount++;
                            }
                        }

                        System.out.println("Số lượng SV Giỏi và Xuất sắc: " + topStudentsCount);
                    }
                    break;
                case 8:
                    System.out.println("Đã thoát chương trình");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Cú pháp không hợp lệ");
            }
        } while (true);
    }
}