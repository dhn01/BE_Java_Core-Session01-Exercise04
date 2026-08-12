package vn.edu.rikkei.session01.ex04;

import java.util.Scanner;

public class LogisticsFleetSafetyCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("--- HỆ THỐNG KIỂM ĐỊNH AN TOÀN ĐỘI XE LOGISTICS ---");

        // Nhập dữ liệu
        // Nhập mã xe tải
        System.out.print("Nhập mã xe tải                   : ");
        String truckId = sc.nextLine();

        // Nhập lượng nhiên liệu
        System.out.print("Nhập lượng nhiên liệu hiện có (L): ");
        double currentFuel = sc.nextDouble();
        sc.nextLine();

        // Nhập hiệu suất
        System.out.print("Nhập mức hiệu suất (km/L)        : ");
        double efficiency = sc.nextDouble();
        sc.nextLine();

        // Nhập tải trọng thực tế
        System.out.print("Nhập tải trọng thực tế (Tấn)     : ");
        double currentWeight = sc.nextDouble();
        sc.nextLine();

        // Nhập tải trọng tối đa
        System.out.print("Nhập tải trọng tối đa (Tấn)      : ");
        double maxWeight = sc.nextDouble();
        sc.nextLine();

        // Nhập trạng thái bảo dưỡng
        System.out.print("Nhập trạng thái bảo dưỡng (true/false): ");
        boolean isMaintained = sc.nextBoolean();
        sc.nextLine();

        // Tính quãng đường tối đa có thể đi
        double maxDistance = currentFuel * efficiency;

        // Kiểm tra nhiên liệu
        boolean isFuelOk = maxDistance >= 200;

        // Kiểm tra tải trọng
        boolean isWeightOk = currentWeight <= maxWeight;

        // Kiểm tra Đạt chuẩn Xuất bến tổng hợp
        boolean isReadyToDepart = isFuelOk && isWeightOk && isMaintained;

        // Cờ Cảnh báo khẩn cấp
        boolean isWarning = (currentWeight > maxWeight) || (currentFuel < 30);

        // Kiểm thử toán tử
        int inspectionCount = 1;

        // Hiển thị kết quả
        System.out.printf("""
                =====================================================================
                            BÁO CÁO KIỂM ĐỊNH XUẤT BẾN XE LOGISTICS
                =====================================================================
                Mã phương tiện               : %s
                Quãng đường tối đa khả thi   : %.2f km
                ---------------------------------------------------------------------
                CỜ ĐÁNH GIÁ TIÊU CHÍ (BOOLEAN FLAGS):
                - Tiêu chí Nhiên liệu (>=200km) : %b
                - Tiêu chí Tải trọng (<=15 Tấn) : %b
                - Tiêu chí Bảo dưỡng định kỳ    : %b
                ---------------------------------------------------------------------
                CẢNH BÁO KHẨN CẤP (OR CHECK) : %b
                =====================================================================
                QUYẾT ĐỊNH XUẤT BẾN (AND CHECK): %b
                =====================================================================
                [Kiểm thử toán tử ++]: Lần kiểm định hậu tố (count++) : %d
                [Kiểm thử toán tử ++]: Lần kiểm định tiền tố (++count) : %d
                =====================================================================
                %n""",
                truckId,
                maxDistance,
                isFuelOk,
                isWeightOk,
                isMaintained,
                isWarning,
                isReadyToDepart,
                inspectionCount++,
                ++inspectionCount);

        sc.close();

    }
}
