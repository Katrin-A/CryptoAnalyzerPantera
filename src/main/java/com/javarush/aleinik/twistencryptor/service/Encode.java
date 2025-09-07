package com.javarush.aleinik.twistencryptor.service;

import com.javarush.aleinik.twistencryptor.entity.Result;
import com.javarush.aleinik.twistencryptor.entity.UserParameters;
import com.javarush.aleinik.twistencryptor.enums.Language;
import com.javarush.aleinik.twistencryptor.enums.ResultCode;
import com.javarush.aleinik.twistencryptor.exception.ApplicationException;
import com.javarush.aleinik.twistencryptor.view.View;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Encode extends CaesarCipher implements Function {


    @Override
    public Result execute(UserParameters param, View view) {

        Path outputPath = param.getPath().getParent().resolve("encodeResult.txt");


        try (BufferedReader reader = Files.newBufferedReader(param.getPath());
             BufferedWriter writer = Files.newBufferedWriter(outputPath)) {

            while (reader.ready()) {
                writer.write(encode(param, reader.readLine()));
                writer.newLine();
            }

        } catch (IOException e) {
            return new Result(ResultCode.ERROR, new ApplicationException());
        }

        return new Result(ResultCode.OK);
    }


    private String encode(UserParameters params, String input) {
        Language language = params.getLanguage();
        int key = params.getKey();
        return transform(input, language, key);
    }
}
