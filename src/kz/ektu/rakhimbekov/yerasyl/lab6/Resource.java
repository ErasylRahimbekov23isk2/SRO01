package kz.ektu.rakhimbekov.yerasyl.lab6;

import java.time.LocalDate;

public class Resource {

    private String resourceId;
    private String resourceName;
    private String resourceType;
    private int quantity;
    private LocalDate acquisitionDate;
    private String vendor;
    private boolean isAvailable;

    public Resource(String resourceId, String resourceName, String resourceType, int quantity,
                    LocalDate acquisitionDate, String vendor, boolean isAvailable) {
        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.resourceType = resourceType;
        this.quantity = quantity;
        this.acquisitionDate = acquisitionDate;
        this.vendor = vendor;
        this.isAvailable = isAvailable;
    }

    public String getResourceId() { return resourceId; }
    public String getResourceName() { return resourceName; }
    public String getResourceType() { return resourceType; }
    public int getQuantity() { return quantity; }
    public LocalDate getAcquisitionDate() { return acquisitionDate; }
    public String getVendor() { return vendor; }
    public boolean isAvailable() { return isAvailable; }

    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return String.format("%s (%s, кол-во: %d, поставщик: %s, доступен: %b)",
                resourceName, resourceType, quantity, vendor, isAvailable);
    }
}
