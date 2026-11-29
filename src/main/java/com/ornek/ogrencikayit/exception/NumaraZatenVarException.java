package com.ornek.ogrencikayit.exception;

/** Aynı öğrenci numarası ile ikinci kayıt eklenmeye çalışılırsa fırlatılır; HTTP 409'a çevrilir. */
public class NumaraZatenVarException extends RuntimeException {
    public NumaraZatenVarException(String numara) {
        super("Bu numara ile kayıtlı bir öğrenci zaten var: " + numara);
    }
}
