package edu.mce.ashwini.MobileShop.services;


import edu.mce.ashwini.MobileShop.models.Mobile;
import edu.mce.ashwini.MobileShop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;

public class MobileService {
    private MobileRepository repo;
    private Scanner scan;

    public MobileService() {
        repo = new MobileRepository();
        scan = new Scanner(System.in);
    }
    public void readMobiles() {
        List<Mobile> mobiles = repo.readMobiles();
        System.out.printf("%-10s%-15s%-25s%-10s%-15s\n", "Id", "Brand", "Model", "Year", "Price");
        for (Mobile mobile : mobiles)
            System.out.println(mobile);
    }

    public void createMobile() {
        Mobile mobile = new Mobile();
        System.out.println("Entre Mobile Brand:");
        mobile.setBrand(scan.nextLine());
        System.out.println("Enter Mobile Model:");
        mobile.setModel(scan.nextLine());
        System.out.println("Enter Mobile Year Launched:");
        mobile.setYEAR_launched(scan.nextInt());
        scan.nextLine();
        System.out.println("Enter Mobile price:");
        mobile.setPrice(scan.nextDouble());
        scan.nextLine();
        repo.createMobile(mobile);
        System.out.println("Mobile Created Successfully");
    }

    }
