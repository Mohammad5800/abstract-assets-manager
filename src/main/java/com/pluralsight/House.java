package com.pluralsight;

import java.math.BigDecimal;

public class House extends Asset {

    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;

    public House(String description, String dateAcquired,
                 BigDecimal originalCost,
                 String address,
                 int condition,
                 int squareFoot,
                 int lotSize) {

        super(description, dateAcquired, originalCost);

        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public BigDecimal getValue() {

        double pricePerFoot = 0;

        switch (condition) {
            case 1:
                pricePerFoot = 180;
                break;
            case 2:
                pricePerFoot = 130;
                break;
            case 3:
                pricePerFoot = 90;
                break;
            case 4:
                pricePerFoot = 80;
                break;
        }

        double value =
                (squareFoot * pricePerFoot) +
                        (lotSize * 0.25);

        return BigDecimal.valueOf(value);
    }
}