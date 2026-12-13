import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Handles file input and output, registration parsing, and expiration flagging
 * for vehicle registration records.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/13/2026
 */
public class RegistrationMethods 
{

    private String inputFileName;
    private String outputFileName;

    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    /**
     * Prompts the user for a valid input CSV file path and an output file path.
     *
     * @throws IOException If an input or file error occurs.
     */
    public void setFileNames() throws IOException 
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
        String path = keyboard.nextLine();
        File file = new File(path);

        while (!file.exists()) 
        {
            System.out.print("File not found. Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
            path = keyboard.nextLine();
            file = new File(path);
        }
        inputFileName = path;

        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();
    }

    /**
     * Counts and returns the number of data rows in the input CSV file, skipping the header line.
     *
     * @return The number of registration records in the file.
     * @throws IOException If the file cannot be opened or read.
     */
    public int getArraySize() throws IOException 
    {
        int count = 0;
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);

        if (input.hasNextLine()) 
        {
            input.nextLine(); 
        }

        while (input.hasNextLine()) 
        {
            input.nextLine();
            count++;
        }

        input.close();
        return count;
    }

    /**
     * Reads records from the CSV file and populates the provided CarOwner array.
     *
     * @param inArray The array to populate with CarOwner objects.
     * @throws IOException If the file cannot be opened or read.
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException 
    {
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        int element = 0;

        if (input.hasNextLine()) 
        {
            input.nextLine(); 
        }

        while (input.hasNextLine()) 
        {
            String line = input.nextLine();
            if (!line.trim().isEmpty()) 
            {
                String[] parts = line.split(",");
                String last = parts[0].trim();
                String first = parts[1].trim();
                String license = parts[2].trim();
                int month = Integer.parseInt(parts[3].trim());
                int year = Integer.parseInt(parts[4].trim());

                inArray[element] = new CarOwner(first, last, license, month, year);
                element++;
            }
        }

        input.close();
    }

    /**
     * Appends a section header and all CarOwner entries in the array to the output file.
     *
     * @param inMsg   The header message to print before the list.
     * @param inArray The array of CarOwner objects to write.
     * @throws IOException If an error occurs while writing to the output file.
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException 
    {
        FileWriter fw = new FileWriter(outputFileName, true);
        PrintWriter out = new PrintWriter(fw);

        out.println(inMsg);
        for (CarOwner owner : inArray) 
        {
            out.println(owner.toString());
        }
        out.println();

        out.close();
    }

    /**
     * Returns an array of owners whose registration is more than 12 months old
     * relative to REG_YEAR and REG_MONTH.
     *
     * @param inArray The full array of CarOwner records.
     * @return Array of CarOwner objects with expired registrations.
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) 
    {
        int totalMonths = REG_YEAR * 12 + REG_MONTH;
        int count = 0;

        for (int i = 0; i < inArray.length; i++) 
        {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            if (totalMonths - ownerMonths > 12) 
            {
                count++;
            }
        }

        CarOwner[] overdue = new CarOwner[count];
        int index = 0;

        for (int i = 0; i < inArray.length; i++) 
        {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            if (totalMonths - ownerMonths > 12) 
            {
                overdue[index] = inArray[i];
                index++;
            }
        }

        return overdue;
    }

    /**
     * Returns an array of owners whose registration expires in 3 months or lessand is not already over 12 months old.
     *
     * @param inArray The full array of CarOwner records.
     * @return Array of CarOwner objects with registrations expiring soon.
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) 
    {
        int totalMonths = REG_YEAR * 12 + REG_MONTH;
        int count = 0;

        for (int i = 0; i < inArray.length; i++) 
        {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 9 && diff <= 12) 
            {
                count++;
            }
        }

        CarOwner[] almostDue = new CarOwner[count];
        int index = 0;

        for (int i = 0; i < inArray.length; i++) 
        {
            int ownerMonths = inArray[i].getYear() * 12 + inArray[i].getMonth();
            int diff = totalMonths - ownerMonths;
            if (diff > 9 && diff <= 12) 
             {
                almostDue[index] = inArray[i];
                index++;
            }
        }

        return almostDue;
    }

    /**
     * Returns the output file path.
     *
     * @return The output file name or path.
     */
    public String getOutputFileName() 
    {
        return outputFileName;
    }
}