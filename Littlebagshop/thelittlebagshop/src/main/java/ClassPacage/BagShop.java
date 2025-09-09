
package ClassPacage;

import java.io.BufferedReader;
import java.io.IOException;


public class BagShop {
    
    
    private String BagID;
    private String BagName;
    private String BagCategory;
    private double BagPrice;
    private int BagQuantity;
    
     private int BagCount;

    Filesystem fs = new Filesystem("BagInfo.txt");

    public BagShop() {}

    public BagShop(String BagID, String BagName, String BagCategory, double BagPrice, 
            int BagQuantity) {
        this.BagID = BagID;
        this.BagName = BagName;
        this.BagCategory = BagCategory;
        this.BagPrice = BagPrice;
        this.BagQuantity = BagQuantity;
        
    }

    public String getBagID() {
        return BagID;
    }

    public void setBagID(String BagID) {
        this.BagID = BagID;
    }

    public String getBagName() {
        return BagName;
    }

    public void setBagName(String BagName) {
        this.BagName = BagName;
    }

    public String getBagCategory() {
        return BagCategory;
    }

    public void setBagCategory(String Category) {
        this.BagCategory = Category;
    }

    public double getBagPrice() {
        return BagPrice;
    }

    public void seBagtPrice(double Price) {
        this.BagPrice = Price;
    }

    public int getBagQuantity() {
        return BagQuantity;
    }

    public void setBagQuantity(int SQuantity) {
        this.BagQuantity = BagQuantity;
    }

    public int getBagCount() {
        return BagCount;
    }

    public void setBagCount(int BagCount) {
        this.BagCount = BagCount;
    }

    public boolean addNewBag() {
        if(!fs.create_NewFile()) {
            String record = BagID + " " + BagName + " " + BagCategory + " "
                    + BagPrice + " " + BagQuantity;
            return fs.writeDataToFile(record);
        }
        return false;
    }



}


    

