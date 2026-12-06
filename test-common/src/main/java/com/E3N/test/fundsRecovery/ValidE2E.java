package com.E3N.test.fundsRecovery;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public final class ValidE2E {

    final static String ISPB = "12345678";

    public static String getE2E(){
        var formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
        var time = LocalDateTime.now().format(formatter);
        return "E" + ISPB + time + randomId();
    }

    private static String randomId(){
        return UUID.randomUUID().toString().replace("-", "")
                .substring(0, 11);
    }
}
