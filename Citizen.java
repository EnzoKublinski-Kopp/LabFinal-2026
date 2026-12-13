/**
 * Represents a citizen in the registration system with a first and last name.
 *
 * @author Enzo Kublinski Kopp
 * @version v1.0
 * @since 12/13/2026
 */
public class Citizen 
{

    private String firstName;
    private String lastName;

    /**
     * Default constructor that initializes firstName and lastName to "No Name".
     */
    public Citizen() 
    {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Constructor with parameters that sets firstName and lastName.
     *
     * @param inFirst The citizen's first name.
     * @param inLast  The citizen's last name.
     */
    public Citizen(String inFirst, String inLast) 
    {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the citizen's first name.
     *
     * @param inFirst The first name to assign.
     */
    public void setFirstName(String inFirst) 
    {
        firstName = inFirst;
    }

    /**
     * Gets the citizen's first name.
     *
     * @return The citizen's first name.
     */
    public String getFirstName() 
    {
        return firstName;
    }

    /**
     * Sets the citizen's last name.
     *
     * @param inLast The last name to assign.
     */
    public void setLastName(String inLast) 
    {
        lastName = inLast;
    }

    /**
     * Gets the citizen's last name.
     *
     * @return The citizen's last name.
     */
    public String getLastName() 
    {
        return lastName;
    }

    /**
     * Returns the citizen's full name formatted as first name, space, and last name.
     *
     * @return Formatted full name string.
     */
    @Override
    public String toString() 
    {
        return firstName + " " + lastName;
    }
}