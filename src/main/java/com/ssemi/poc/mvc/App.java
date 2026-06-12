package com.ssemi.poc.mvc;

import com.ssemi.poc.mvc.controller.SampleController;
import com.ssemi.poc.mvc.view.ConsoleView;

public class App {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        SampleController controller = new SampleController(view);
        controller.run();
    }
}
