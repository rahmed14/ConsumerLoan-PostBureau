package com.example.dto;


public class BureauResponse {
    private String ssnMasked;
    private Integer creditScore;
    private Integer delinquencies;
    private Integer openAccounts;

    public String getSsnMasked() { return ssnMasked; }
    public void setSsnMasked(String ssnMasked) { this.ssnMasked = ssnMasked; }

    public Integer getCreditScore() { return creditScore; }
    public void setCreditScore(Integer creditScore) { this.creditScore = creditScore; }

    public Integer getDelinquencies() { return delinquencies; }
    public void setDelinquencies(Integer delinquencies) { this.delinquencies = delinquencies; }

    public Integer getOpenAccounts() { return openAccounts; }
    public void setOpenAccounts(Integer openAccounts) { this.openAccounts = openAccounts; }
}
