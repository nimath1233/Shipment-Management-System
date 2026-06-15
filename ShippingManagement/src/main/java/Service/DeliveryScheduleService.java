package Service;

import Dao.DeliveryScheduleDAO;
import model.DeliverySchedule;

import java.util.List;

public class DeliveryScheduleService {
    private DeliveryScheduleDAO dao = new DeliveryScheduleDAO();

    public boolean addSchedule(DeliverySchedule schedule) {
        // You can add extra validation/business logic here if needed
        return dao.addSchedule(schedule);
    }

    public List<DeliverySchedule> getAllSchedules() {
        return dao.getAllSchedules();
    }

    public boolean updateStatus(int scheduleId, String newStatus) {
        // Possible extra checks or logs here
        return dao.updateStatus(scheduleId, newStatus);
    }

    public boolean deleteSchedule(int scheduleId) {
        return dao.deleteSchedule(scheduleId);
    }
}
