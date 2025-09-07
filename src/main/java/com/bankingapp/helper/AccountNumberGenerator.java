package com.bankingapp.helper;

import java.time.Year;
import java.util.Random;

public class AccountNumberGenerator {

    public static String generateAccountNumber(String branchCode) {
        String year = String.valueOf(Year.now().getValue()); // Current year
        int randomNum = 10000 + new Random().nextInt(90000); // 5-digit random number
        return branchCode + year + randomNum;
    }
}

