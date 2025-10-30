package com.pluralsight;

public class Cash extends Asset {
    private int Cash;
    private String mattress;


    public int getCash() {
        return Cash;
    }

    public String getMattress() {
        return mattress;
    }

    public void setCash(int cash) {
        Cash = cash;
    }

    public void setMattress(String mattress) {
        this.mattress = mattress;
    }

    public Asset(int Cash, String mattress) {
        this.Cash = Cash;
        this.mattress = mattress;

        public abstract double getValue();
    }

}

