package com.javarush.aleinik.twistencryptor.enums;

import com.javarush.aleinik.twistencryptor.alphabet.Alphabet;
import com.javarush.aleinik.twistencryptor.alphabet.EnglishAlphabet;
import com.javarush.aleinik.twistencryptor.alphabet.RussianAlphabet;

public enum Language implements CodedEnum{
    RUSSIAN(1, new RussianAlphabet()),
    ENGLISH(2, new EnglishAlphabet());

    private final int code;
    private final Alphabet alphabet;

    Language(int code, Alphabet alphabet){
        this.code = code;
        this.alphabet = alphabet;
    }

    public int getCode() {

        return code;
    }

    public String getDisplayName(){

        return this.name();
    }

    public Alphabet getAlphabet(){

        return alphabet;
    }
}
