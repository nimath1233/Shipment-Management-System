package Service;

import Dao.DriverDAO;
import model.Driver;
import EmailUtil.EmailUtil;

import java.util.List;

public class DriverService {
    private DriverDAO driverDAO = new DriverDAO();

    public boolean addDriver(Driver driver) {
        boolean result = driverDAO.addDriver(driver);
        if (result) {
            EmailUtil.sendEmail(driver.getEmail(), "Welcome Driver", "You have been added as a driver.");
        }
        return result;
    }

    public boolean updateDriver(Driver driver) {
        boolean result = driverDAO.updateDriver(driver);
        if (result) {
            String subject = "Your Driver Profile has been updated";
            String message = "Hello " + driver.getName() + ",\n\n" +
                    "Your driver profile information has been successfully updated.";
            EmailUtil.sendEmail(driver.getEmail(), subject, message);
        }
        return result;
    }

    public boolean deleteDriver(int driverId) {
        // Fetch driver info before deletion to send email notification
        Driver driver = driverDAO.getDriverById(driverId);
        boolean result = driverDAO.deleteDriver(driverId);
        if (result && driver != null) {
            String subject = "Driver Profile Deleted";
            String message = "Hello " + driver.getName() + ",\n\n" +
                    "Your driver profile has been deleted from our system.";
            EmailUtil.sendEmail(driver.getEmail(), subject, message);
        }
        return result;
    }

    public Driver getDriverById(int driverId) {
        return driverDAO.getDriverById(driverId);
    }

    public List<Driver> getAllDrivers() {
        return driverDAO.getAllDrivers();
    }

    public boolean assignShipment(int driverId, int shipmentId) {
        boolean result = driverDAO.assignShipmentToDriver(driverId, shipmentId);
        if (result) {
            Driver driver = driverDAO.getDriverById(driverId);
            if (driver != null) {
                String subject = "New Shipment Assigned";
                String message = "Hello " + driver.getName() + ",\n\n" +
                        "You have been assigned a new shipment with ID: " + shipmentId + ". Please proceed accordingly.";
                EmailUtil.sendEmail(driver.getEmail(), subject, message);
            }
        }
        return result;
    }

    public boolean unassignShipment(int driverId) {
        boolean result = driverDAO.unassignShipmentFromDriver(driverId);
        if (result) {
            Driver driver = driverDAO.getDriverById(driverId);
            if (driver != null) {
                String subject = "Shipment Unassigned";
                String message = "Hello " + driver.getName() + ",\n\n" +
                        "Your assigned shipment has been unassigned. You are now available for new assignments.";
                EmailUtil.sendEmail(driver.getEmail(), subject, message);
            }
        }
        return result;
    }
}
