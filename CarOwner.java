/**
 * Represents a car owner extending Citizen with license plate and registration month and year.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/13/2026
 */
public class CarOwner extends Citizen 
{

    private String license;
    private int month;
    private int year;

    /**
     * Default constructor that sets name fields to "No Name", license to "Not Assigned", and month and year to 0.
     */
    public CarOwner() 
    {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Constructor with parameters that sets name, license number, and registration month and year.
     *
     * @param inFirst   The owner's first name.
     * @param inLast    The owner's last name.
     * @param inLicense The vehicle license plate number.
     * @param inMonth   The registration month.
     * @param inYear    The registration year.
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear) 
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the vehicle license plate number.
     *
     * @param inLicense The license plate to assign.
     */
    public void setLicense(String inLicense) 
    {
        license = inLicense;
    }

    /**
     * Gets the vehicle license plate number.
     *
     * @return The license plate number.
     */
    public String getLicense() 
    {
        return license;
    }

    /**
     * Sets the registration month.
     *
     * @param inMonth The month value to assign.
     */
    public void setMonth(int inMonth) 
    {
        month = inMonth;
    }

    /**
     * Gets the registration month.
     *
     * @return The registration month.
     */
    public int getMonth() 
    {
        return month;
    }

    /**
     * Sets the registration year.
     *
     * @param inYear The year value to assign.
     */
    public void setYear(int inYear) 
    {
        year = inYear;
    }

    /**
     * Gets the registration year.
     *
     * @return The registration year.
     */
    public int getYear() 
    {
        return year;
    }

    /**
     * Returns formatted owner details including name, license, and month/year aligned with tabs.
     *
     * @return Formatted string representation of the car owner.
     */
    @Override
    public String toString() 
    {
        return super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
    }
}