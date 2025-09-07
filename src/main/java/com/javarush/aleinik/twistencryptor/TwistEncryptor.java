package com.javarush.aleinik.twistencryptor;

import com.javarush.aleinik.twistencryptor.application.Application;
import com.javarush.aleinik.twistencryptor.entity.Result;
import com.javarush.aleinik.twistencryptor.view.ConsoleView;
import com.javarush.aleinik.twistencryptor.view.View;


public class TwistEncryptor {
    public static void main(String[] args) {
        View view = new ConsoleView();
        Application application = new Application(view);
        Result result = application.run();
        application.printResult(result);
    }
}
