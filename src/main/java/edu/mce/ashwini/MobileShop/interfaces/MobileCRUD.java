package edu.mce.ashwini.MobileShop.interfaces;


import edu.mce.ashwini.MobileShop.models.Mobile;

import java.util.List;


public interface MobileCRUD {
    int createMobile(Mobile mobile);
    List<Mobile> readMobiles();
    int updateMobile(Mobile mobile);
    int deleteMobile(Long id);
    Mobile readMobile(Long id);
}
