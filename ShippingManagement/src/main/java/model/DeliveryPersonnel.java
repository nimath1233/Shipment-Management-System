package model;

public class DeliveryPersonnel {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String assignedRoute;
    private String availabilityStatus;

    public DeliveryPersonnel() {}

    public DeliveryPersonnel(String name, String email, String phone, String assignedRoute, String availabilityStatus) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.assignedRoute = assignedRoute;
        this.availabilityStatus = availabilityStatus;
    }

    public DeliveryPersonnel(int id, String name, String email, String phone, String assignedRoute, String availabilityStatus) {
        this(name, email, phone, assignedRoute, availabilityStatus);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAssignedRoute() {
        return assignedRoute;
    }

    public void setAssignedRoute(String assignedRoute) {
        this.assignedRoute = assignedRoute;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}
