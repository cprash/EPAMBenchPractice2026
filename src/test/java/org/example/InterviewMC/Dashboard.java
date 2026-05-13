package org.example.InterviewMC;

public class Dashboard {
    private int purchaseAmount;
    private String website;

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public int getPurchaseAmount() {
        return purchaseAmount;
    }

    public void setPurchaseAmount(int purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
    }

    @Override
    public String toString() {
        return "Dashboard{" +
                "purchaseAmount=" + purchaseAmount +
                ", website='" + website + '\'' +
                '}';
    }
}
