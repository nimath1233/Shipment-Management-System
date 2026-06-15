package Service;

import Dao.ShipmentDAO;
import model.Shipment;
import EmailUtil.EmailUtil;

import java.util.List;

public class ShipmentService {
    private ShipmentDAO shipmentDAO = new ShipmentDAO();

    public boolean addShipment(Shipment shipment) {
        boolean success = shipmentDAO.addShipment(shipment);
        if (success) {
            String subject = "Your Shipment #" + shipment.getTrackingNumber() + " has been created";
            String body = "Dear " + shipment.getCustomerName() + ",\n\n" +
                    "Your shipment with tracking number " + shipment.getTrackingNumber() +
                    " has been created and is currently " + shipment.getStatus() + ".\n\n" +
                    "Package: " + shipment.getPackageDescription() + "\n" +
                    "Thank you for using our service!";

            EmailUtil.sendEmail(shipment.getCustomerEmail(), subject, body);
        }
        return success;
    }

    public List<Shipment> getAllShipments() {
        return shipmentDAO.getAllShipments();
    }

    public boolean updateShipment(Shipment shipment) {
        // Load full shipment from DB before update to get full info for email
        Shipment existingShipment = shipmentDAO.getShipmentById(shipment.getId());
        if (existingShipment == null) {
            return false; // Shipment not found
        }

        // Update status in existingShipment object
        existingShipment.setStatus(shipment.getStatus());

        boolean success = shipmentDAO.updateShipment(existingShipment);
        if (success) {
            String subject = "Update on your Shipment #" + existingShipment.getTrackingNumber();
            String body = "Dear " + existingShipment.getCustomerName() + ",\n\n" +
                    "Your shipment status has been updated to: " + existingShipment.getStatus() + "\n\n" +
                    "Tracking Number: " + existingShipment.getTrackingNumber() + "\n" +
                    "Thank you for using our service!";

            EmailUtil.sendEmail(existingShipment.getCustomerEmail(), subject, body);
        }
        return success;
    }

    public boolean deleteShipment(int id) {
        // Get shipment first to send email notification
        Shipment shipment = shipmentDAO.getShipmentById(id);
        boolean success = shipmentDAO.deleteShipment(id);

        if (success && shipment != null) {
            String subject = "Your Shipment #" + shipment.getTrackingNumber() + " has been cancelled";
            String body = "Dear " + shipment.getCustomerName() + ",\n\n" +
                    "Your shipment with tracking number " + shipment.getTrackingNumber() +
                    " has been cancelled as per your request.\n\n" +
                    "If this was a mistake, please contact our support team immediately.";

            EmailUtil.sendEmail(shipment.getCustomerEmail(), subject, body);
        }
        return success;
    }

    public Shipment getShipmentById(int id) {
        return shipmentDAO.getShipmentById(id);
    }
}
