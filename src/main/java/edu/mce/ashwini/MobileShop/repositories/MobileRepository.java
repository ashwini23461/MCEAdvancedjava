package edu.mce.ashwini.MobileShop.repositories;

import edu.mce.ashwini.MobileShop.interfaces.MobileCRUD;
import edu.mce.ashwini.MobileShop.models.Mobile;
import java.sql.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import java.util.List;

public class MobileRepository implements MobileCRUD {
    private List<Mobile> mobiles;

    public  MobileRepository(){
        mobiles = new ArrayList<Mobile>();
    }

    @Override
    public int updateMobile(Mobile mobile) {
         Connection con =null;
         PreparedStatement ps = null;
         String query ="UPDATE mobile SET brand=?,model=?,year_launched=? WHERE id =?";
         int rowsUpdated =0;
        try{
            con= DriverManager.getConnection("jdbc:mysql://localhost:3306/mobile_db",
                    "root","cse123");
            ps = con.prepareStatement(query);
            ps.setString(1,mobile.getBrand());
            ps.setString(2,mobile.getModel());
            ps.setInt(3,mobile.getYEAR_launched());
            ps.setDouble(4,mobile.getPrice());
            rowsUpdated = ps.executeUpdate();
                    ps.close();
                    con.close();

        }  catch (SQLException e) {
            System.err.println("Error while updating Mobiles: "+ e.getMessage());
        }
        return rowsUpdated;
    }

    @Override
    public int createMobile(Mobile mobile) {
        Connection con = null;

        PreparedStatement ps = null;

        String query = "INSERT INTO mobile (brand, model, year _launched, price) VALUES(? ? ? ?)";

        int rowsInserted = 0;
        try {

            con= DriverManager.getConnection( "jdbc:mysql://localhost:3306/mobile_db",

                    "root",  "Admin@123");

            ps=con.prepareStatement(query);

            ps.setString(1,mobile.getBrand());

            ps.setString(  2, mobile.getModel());

            ps.setInt( 3, mobile.getYEAR_launched());

            ps.setDouble( 4, mobile.getPrice());

            rowsInserted = ps.executeUpdate();

            ps.close();

            con.close();

        }catch (SQLException e) {

            System.err.println("Error while creating new Mobile: "+ e.getMessage());

            return rowsInserted;
    }

    @Override
    public List<Mobile> readMobiles() {
        mobiles.clear();
        Connection con =null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String query ="SELECT id,brand,model,year_launched,price FROM mobile";

        try{
            con= DriverManager.getConnection("jdbc:mysql://localhost:3306/mobile_db",
                    "root","cse123");
            ps = con.prepareStatement(query);
            rs= ps.executeQuery();

            while(rs.next()){
                Long id = rs.getLong(1);
                String brand = rs.getString(2);
                String model = rs.getString(3);
                Integer yearLaunched = rs.getInt(4);
                Double price = rs.getDouble(5);
                mobiles.add(new Mobile(id,brand,model,yearLaunched,price));
            }
            rs.close();
            ps.close();
            con.close();

        }  catch (SQLException e) {
            System.err.println("Error while reading all Mobiles: "+ e.getMessage());
        }
        return mobiles;
    }



    @Override
    public int deleteMobile(Long id) {
        return 0;
    }

    @Override
    public Mobile readMobile(Long id) {
        return null;
    }
}
