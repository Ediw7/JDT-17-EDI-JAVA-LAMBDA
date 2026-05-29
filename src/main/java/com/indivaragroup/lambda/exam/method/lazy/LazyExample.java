package com.indivaragroup.lambda.exam.method.lazy;

import java.util.function.Supplier;

public class LazyExample {

    static void log(boolean debug, Supplier<String> messageSupplier){
        if (debug){
            System.out.println("DEBUG: " + messageSupplier.get());
        }
    }

    static String heavyOperation(){
        System.out.println("operasi berat dijalankan...");
        return "hasil operasi berat";
    }

    public static void getLazyMethod(String[] args){
        boolean debugMode = true;

        log(debugMode, () -> heavyOperation());

        boolean debugMode2 = true;
        log(debugMode2, () -> heavyOperation());
    }
}
