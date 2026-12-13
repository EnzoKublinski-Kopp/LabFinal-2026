import java.io.IOException;

/**
 * Driver application that runs the vehicle registration report workflow.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/13/2026
 */
public class RegDemo {

    /**
     * Registration methods demo that writes results to the output file.
     *
     * @param args Command-line arguments.
     * @throws IOException If a file input or output error occurs.
     */
    public static void main(String[] args) throws IOException {
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();

        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];

        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}