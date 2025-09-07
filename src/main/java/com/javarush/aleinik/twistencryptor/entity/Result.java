package com.javarush.aleinik.twistencryptor.entity;

import com.javarush.aleinik.twistencryptor.enums.ResultCode;
import com.javarush.aleinik.twistencryptor.exception.ApplicationException;

public class Result {
    private ResultCode resultCode;
    private ApplicationException applicationException;

    public Result(ResultCode resultCode) {
        this.resultCode = resultCode;
    }

    public Result(ResultCode resultCode, ApplicationException applicationException) {
        this.resultCode = resultCode;
        this.applicationException = applicationException;
    }


    public ResultCode getResultCode() {
        return resultCode;
    }

    public ApplicationException getApplicationException() {
        return applicationException;
    }
}
