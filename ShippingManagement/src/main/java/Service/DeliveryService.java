package Service;

import Dao.DeliveryPersonnelDAO;
import model.DeliveryPersonnel;
import EmailUtil.EmailUtil; // Correctly imported as per your class
import java.util.List;

public class DeliveryService {
    private DeliveryPersonnelDAO deliveryDAO = new DeliveryPersonnelDAO();

    public boolean addPersonnel(DeliveryPersonnel personnel) {
        boolean success = deliveryDAO.addPersonnel(personnel);
        if (success) {
            String subject = "Welcome to Florophile Delivery Team";
            String body = "Dear " + personnel.getName() + ",\n\n" +
                    "You have been successfully added as a delivery personnel.\n\n" +
                    "Assigned Route: " + personnel.getAssignedRoute() + "\n" +
                    "Availability Status: " + personnel.getAvailabilityStatus() + "\n" +
                    "Phone Number: " + personnel.getPhone() + "\n\n" +
                    "Thank you,\nFlorophile Logistics Team";
            EmailUtil.sendEmail(personnel.getEmail(), subject, body);
        }
        return success;
    }

    public boolean updatePersonnel(DeliveryPersonnel personnel) {
        boolean success = deliveryDAO.updatePersonnel(personnel);
        if (success) {
            String subject = "Your Delivery Personnel Profile Has Been Updated";
            String body = "Dear " + personnel.getName() + ",\n\n" +
                    "Your details have been updated in our system.\n\n" +
                    "Updated Route: " + personnel.getAssignedRoute() + "\n" +
                    "Availability Status: " + personnel.getAvailabilityStatus() + "\n" +
                    "Phone Number: " + personnel.getPhone() + "\n\n" +
                    "Regards,\nFlorophile Logistics Team";
            EmailUtil.sendEmail(personnel.getEmail(), subject, body);
        }
        return success;
    }

    public boolean deletePersonnel(int id) {
        // First get the person before deleting for email details
        DeliveryPersonnel personnel = deliveryDAO.getPersonnelById(id);
        if (personnel == null) {
            return false;
        }

        boolean success = deliveryDAO.deletePersonnel(id);
        if (success) {
            String subject = "Notice of Removal from Florophile Team";
            String body = "Dear " + personnel.getName() + ",\n\n" +
                    "We would like to inform you that you have been removed from the delivery personnel list.\n" +
                    "If this is unexpected, please contact the admin.\n\n" +
                    "Best regards,\nFlorophile Logistics Team";
            EmailUtil.sendEmail(personnel.getEmail(), subject, body);
        }
        return success;
    }

    public List<DeliveryPersonnel> getAllPersonnel() {
        return deliveryDAO.getAllPersonnel();
    }

    public DeliveryPersonnel getPersonnelById(int id) {
        return deliveryDAO.getPersonnelById(id);
    }
}
