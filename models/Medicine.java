package models;

import java.io.Serializable;
import java.time.LocalDate;

public class Medicine implements Serializable {
    private static final long serialVersionUID = 1L;
    private String   medicineId;
    private String   medicineName;
    private String   category;
    private String   manufacturer;
    private int      quantityInStock;
    private double   unitPrice;
    private double   sellingPrice;
    private LocalDate expiryDate;

    public Medicine(String medicineId, String medicineName, String category, String manufacturer,
                    int quantityInStock, double unitPrice, double sellingPrice, LocalDate expiryDate) {
        this.medicineId      = medicineId;
        this.medicineName    = medicineName;
        this.category        = category;
        this.manufacturer    = manufacturer;
        this.quantityInStock = quantityInStock;
        this.unitPrice       = unitPrice;
        this.sellingPrice    = sellingPrice;
        this.expiryDate      = expiryDate;
    }

    public String   getMedicineId()                   { return medicineId; }
    public void     setMedicineId(String id)          { this.medicineId = id; }
    public String   getMedicineName()                 { return medicineName; }
    public void     setMedicineName(String n)         { this.medicineName = n; }
    public String   getCategory()                     { return category; }
    public void     setCategory(String c)             { this.category = c; }
    public String   getManufacturer()                 { return manufacturer; }
    public void     setManufacturer(String m)         { this.manufacturer = m; }
    public int      getQuantityInStock()              { return quantityInStock; }
    public void     setQuantityInStock(int q)         { this.quantityInStock = q; }
    public double   getUnitPrice()                    { return unitPrice; }
    public void     setUnitPrice(double p)            { this.unitPrice = p; }
    public double   getSellingPrice()                 { return sellingPrice; }
    public void     setSellingPrice(double p)         { this.sellingPrice = p; }
    public LocalDate getExpiryDate()                  { return expiryDate; }
    public void     setExpiryDate(LocalDate d)        { this.expiryDate = d; }
    public boolean  isExpired()                       { return LocalDate.now().isAfter(expiryDate); }
    public boolean  isLowStock()                      { return quantityInStock < 20; }
}
