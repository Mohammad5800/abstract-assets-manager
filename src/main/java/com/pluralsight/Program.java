package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {

        ArrayList<Asset> assets = new ArrayList<>();

        assets.add(
                new House(
                        "My House",
                        "2020-01-01",
                        new BigDecimal("250000"),
                        "123 Main St",
                        1,
                        2000,
                        8000));

        assets.add(
                new House(
                        "Vacation Home",
                        "2022-05-10",
                        new BigDecimal("180000"),
                        "456 Beach Rd",
                        2,
                        1500,
                        5000));

        assets.add(
                new Vehicle(
                        "Tom's Truck",
                        "2021-03-15",
                        new BigDecimal("40000"),
                        "Ford F150",
                        2021,
                        120000));

        assets.add(
                new Vehicle(
                        "Family Car",
                        "2023-01-01",
                        new BigDecimal("30000"),
                        "Toyota Camry",
                        2023,
                        80000));

        for (Asset asset : assets) {

            System.out.println("--------------------");
            System.out.println("Description: " + asset.getDescription());
            System.out.println("Date Acquired: " + asset.getDateAcquired());
            System.out.println("Original Cost: $" + asset.getOriginalCost());
            System.out.println("Current Value: $" + asset.getValue());

            if (asset instanceof House) {

                House house = (House) asset;

                System.out.println("Address: "
                        + house.getAddress());

            } else if (asset instanceof Vehicle) {

                Vehicle vehicle = (Vehicle) asset;

                System.out.println("Vehicle: "
                        + vehicle.getYear()
                        + " "
                        + vehicle.getMakeModel());
            }
        }
    }
}