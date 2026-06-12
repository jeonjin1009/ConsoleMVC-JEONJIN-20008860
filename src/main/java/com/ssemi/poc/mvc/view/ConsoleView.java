package com.ssemi.poc.mvc.view;

import com.ssemi.poc.mvc.model.Sample;

import java.util.List;
import java.util.Scanner;

/**
 * View: 모든 콘솔 입출력을 담당. 비즈니스 로직 없음.
 */
public class ConsoleView {

    private final Scanner scanner = new Scanner(System.in);

    public int showMainMenu() {
        System.out.println("\n======================================");
        System.out.println("   반도체 시료 관리 시스템 (MVC PoC)");
        System.out.println("======================================");
        System.out.println("1. 시료 등록");
        System.out.println("2. 시료 목록 조회");
        System.out.println("3. 시료 검색");
        System.out.println("4. 시료 수정");
        System.out.println("5. 시료 삭제");
        System.out.println("0. 종료");
        System.out.print("선택: ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public Sample readSampleInput() {
        System.out.print("시료 ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("시료 이름: ");
        String name = scanner.nextLine().trim();
        System.out.print("평균 생산 시간 (ms): ");
        long time = Long.parseLong(scanner.nextLine().trim());
        System.out.print("수율 (0.0 ~ 1.0): ");
        double yield = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("초기 재고: ");
        int stock = Integer.parseInt(scanner.nextLine().trim());
        return new Sample(id, name, time, yield, stock);
    }

    public String readId(String label) {
        System.out.print(label + " ID: ");
        return scanner.nextLine().trim();
    }

    public String readSearchKeyword() {
        System.out.print("검색어 (이름): ");
        return scanner.nextLine().trim();
    }

    public void showSampleList(List<Sample> samples) {
        if (samples.isEmpty()) {
            System.out.println("조회된 시료가 없습니다.");
            return;
        }
        String fmt = "%-10s %-20s %16s %8s %8s";
        System.out.println(String.format(fmt, "ID", "이름", "평균생산시간(ms)", "수율", "재고"));
        System.out.println("-".repeat(66));
        for (Sample s : samples) {
            System.out.println(String.format("%-10s %-20s %16d %8.2f %8d",
                    s.getId(), s.getName(), s.getAvgProductionTimeMs(), s.getYield(), s.getStock()));
        }
        System.out.println("총 " + samples.size() + "건");
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showError(String message) {
        System.out.println("[오류] " + message);
    }
}
