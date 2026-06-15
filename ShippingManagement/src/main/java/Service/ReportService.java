package Service;

import Dao.DriverDAO;
import Dao.ShipmentDAO;
import model.Driver;
import model.Shipment;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {

    private ShipmentDAO shipmentDAO = new ShipmentDAO();
    private DriverDAO driverDAO = new DriverDAO();

    public String generateSummaryReport() {
        StringBuilder report = new StringBuilder();

        List<Shipment> allShipments = shipmentDAO.getAllShipments();
        List<Driver> allDrivers = driverDAO.getAllDrivers();

        // Total shipments
        report.append("Total Shipments: ").append(allShipments.size()).append("\n\n");

        // Shipments count by status
        Map<String, Long> shipmentsByStatus = allShipments.stream()
                .collect(Collectors.groupingBy(Shipment::getStatus, Collectors.counting()));

        report.append("Shipments by Status:\n");
        for (Map.Entry<String, Long> entry : shipmentsByStatus.entrySet()) {
            report.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        report.append("\n");

        // Drivers availability
        long availableDrivers = allDrivers.stream().filter(Driver::isAvailable).count();
        long assignedDrivers = allDrivers.size() - availableDrivers;

        report.append("Drivers Summary:\n");
        report.append("  Available Drivers: ").append(availableDrivers).append("\n");
        report.append("  Assigned Drivers: ").append(assignedDrivers).append("\n\n");

        // List assigned drivers with shipment IDs
        report.append("Assigned Drivers and their Shipments:\n");
        for (Driver driver : allDrivers) {
            if (!driver.isAvailable() && driver.getShipmentId() != null) {
                report.append("  Driver: ").append(driver.getName())
                        .append(", Shipment ID: ").append(driver.getShipmentId()).append("\n");
            }
        }

        return report.toString();
    }
}
