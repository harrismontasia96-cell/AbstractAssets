package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Asset> assets = new ArrayList<>();

        assets.add(new House("My main house", "2015-06-12", 350000,
                "123 Maple St", 1, 2500, 4000));
        assets.add(new House("Vacation home", "2018-03-25", 275000,
                "88 Ocean View Dr", 2, 1800, 3000));



        assets.add(new Vehicle("My car", "2020-09-01", 32000,
                "Toyota Camry", 2020, 45000));
        assets.add(new Vehicle("Tom's truck", "2016-05-15", 48000,
                "Ford F-150", 2016, 120000));
        assets.add(new Vehicle("my sailing boat","2019-21-04",2200,
                "marcedes",2025,130000));




        for (Asset asset : assets) {
            System.out.println("Description: " + asset.getDescription());
            System.out.println("Date Acquired: " + asset.getDateAcquired());
            System.out.printf("Original Cost: $%.2f%n", asset.getOriginalCost());
            System.out.printf("Current Value: $%.2f%n", asset.getValue());


            if (asset instanceof House) {
                House h = (House) asset;
                System.out.println("Address: " + h.getAddress());
            } else if (asset instanceof Vehicle) {
                Vehicle v = (Vehicle) asset;
                System.out.println("Year/Make: " + v.getYear() + " " + v.getMakeModel());
                System.out.println("Odometer: " + v.getOdometer() + " miles");
            }

            System.out.println("-------------------------------------------");
        }
    }
}

