package com.pluralsight;

import java.math.BigDecimal;
import java.time.Year;

public class Vehicle extends Asset {

    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description,
                   String dateAcquired,
                   BigDecimal originalCost,
                   String makeModel,
                   int year,
                   int odometer) {

        super(description, dateAcquired, originalCost);

        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public int getYear() {
        return year;
    }

    @Override
    public BigDecimal getValue() {

        double value = getOriginalCost().doubleValue();

        int age = Year.now().getValue() - year;

        if (age <= 3) {
            value *= (1 - (0.03 * age));
        }
        else if (age <= 6) {
            value *= (1 - (0.06 * age));
        }
        else if (age <= 10) {
            value *= (1 - (0.08 * age));
        }
        else {
            value = 1000;
        }

        if (odometer > 100000) {

            String lower = makeModel.toLowerCase();

            if (!lower.contains("honda") &&
                    !lower.contains("toyota")) {

                value *= 0.75;
            }
        }

        return BigDecimal.valueOf(value);
    }
}