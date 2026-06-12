package com.ssemi.poc.mvc.controller;

import com.ssemi.poc.mvc.model.Sample;
import com.ssemi.poc.mvc.view.ConsoleView;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Controller: View로부터 입력을 받아 Model을 조작하고 결과를 View에 전달.
 */
public class SampleController {

    private final Map<String, Sample> store = new LinkedHashMap<>();
    private final ConsoleView view;

    public SampleController(ConsoleView view) {
        this.view = view;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = view.showMainMenu();
            switch (choice) {
                case 1 -> addSample();
                case 2 -> listSamples();
                case 3 -> searchSamples();
                case 4 -> updateSample();
                case 5 -> deleteSample();
                case 0 -> running = false;
                default -> view.showError("잘못된 선택입니다.");
            }
        }
        view.showMessage("시스템을 종료합니다.");
    }

    private void addSample() {
        try {
            Sample sample = view.readSampleInput();
            if (store.containsKey(sample.getId())) {
                view.showError("이미 존재하는 ID입니다: " + sample.getId());
                return;
            }
            store.put(sample.getId(), sample);
            view.showMessage("시료가 등록되었습니다: " + sample.getId());
        } catch (NumberFormatException e) {
            view.showError("숫자 형식이 잘못되었습니다.");
        }
    }

    private void listSamples() {
        view.showSampleList(new ArrayList<>(store.values()));
    }

    private void searchSamples() {
        String keyword = view.readSearchKeyword();
        List<Sample> result = store.values().stream()
                .filter(s -> s.getName().contains(keyword))
                .collect(Collectors.toList());
        view.showSampleList(result);
    }

    private void updateSample() {
        String id = view.readId("수정할 시료");
        if (!store.containsKey(id)) {
            view.showError("존재하지 않는 ID입니다: " + id);
            return;
        }
        view.showMessage("현재 정보: " + store.get(id));
        try {
            Sample updated = view.readSampleInput();
            store.put(id, updated);
            view.showMessage("수정 완료: " + id);
        } catch (NumberFormatException e) {
            view.showError("숫자 형식이 잘못되었습니다.");
        }
    }

    private void deleteSample() {
        String id = view.readId("삭제할 시료");
        if (store.remove(id) != null) {
            view.showMessage("삭제 완료: " + id);
        } else {
            view.showError("존재하지 않는 ID입니다: " + id);
        }
    }
}
