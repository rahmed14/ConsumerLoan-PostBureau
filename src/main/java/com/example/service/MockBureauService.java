package com.example.service;


import org.springframework.stereotype.Service;

import com.example.dto.BureauResponse;

@Service
public class MockBureauService {

    public BureauResponse getBySsn(String ssn) {
        BureauResponse r = new BureauResponse();
        r.setSsnMasked(mask(ssn));

        int lastDigit = getLastDigit(ssn);

        if (lastDigit <= 3) {
            r.setCreditScore(760);
            r.setDelinquencies(0);
            r.setOpenAccounts(6);
        } else if (lastDigit <= 6) {
            r.setCreditScore(680);
            r.setDelinquencies(1);
            r.setOpenAccounts(9);
        } else {
            r.setCreditScore(590);
            r.setDelinquencies(3);
            r.setOpenAccounts(12);
        }

        return r;
    }

    private int getLastDigit(String ssn) {
        if (ssn == null || ssn.isEmpty()) return 0;
        char c = ssn.charAt(ssn.length() - 1);
        return Character.isDigit(c) ? (c - '0') : 0;
    }

    private String mask(String ssn) {
        if (ssn == null || ssn.length() < 4) return "***-**-****";
        String last4 = ssn.substring(ssn.length() - 4);
        return "***-**-" + last4;
    }
}
