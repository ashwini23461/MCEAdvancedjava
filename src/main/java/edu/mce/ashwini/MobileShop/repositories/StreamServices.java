package edu.mce.ashwini.MobileShop.repositories;

import edu.mce.ashwini.MobileShop.models.Mobile;

import java.util.List;
import java.util.Scanner;

import static jdk.internal.org.jline.utils.Colors.s;

public class StreamServices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices() {

        repo = new MobileRepository();

        scan = new Scanner(System.in);

        mobiles = repo.readMobiles();

    }

    public void showAllMobile() {
        for (int index = 0; index < mobiles.size(); index++ >
                System.out.println(mobile) s.get(index));
    }
}

   public void filterMobilesByBrand() {

      String brand;

       System.out.println("Enter Brand to Filter:");

                                                                                                                                                                                       brand = scan.nextLine();

