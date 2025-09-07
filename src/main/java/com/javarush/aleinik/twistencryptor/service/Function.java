package com.javarush.aleinik.twistencryptor.service;

import com.javarush.aleinik.twistencryptor.entity.Result;
import com.javarush.aleinik.twistencryptor.entity.UserParameters;
import com.javarush.aleinik.twistencryptor.view.View;

public interface Function {
    Result execute(UserParameters param, View view);
}
