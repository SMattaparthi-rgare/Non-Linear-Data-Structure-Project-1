package models;

public class Resource {

    private int resourceId;
    private String resourceName;
    private int quantity;

    /*
     * Constructor
     */
    public Resource(int resourceId, String resourceName, int quantity) {
        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.quantity = quantity;
    }

    /*
     * Getters and Setters
     */
    public int getResourceId() {
        return resourceId;
    }

    public void setResourceId(int resourceId) {
        this.resourceId = resourceId;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /*
     * toString() method
     */
    @Override
    public String toString() {
        return "Resource [ID=" + resourceId +
                ", Name=" + resourceName +
                ", Quantity=" + quantity + "]";
    }
}