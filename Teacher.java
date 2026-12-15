/**
 * The one built-in teacher (ID 0). Inherits from User and overrides showProfile().
 */
public class Teacher extends User {

    public Teacher() {
        super(0, "Class Teacher");
    }

    @Override
    public void showProfile() {
        System.out.println("Role   : Teacher");
        System.out.println("ID     : " + getId());
        System.out.println("Name   : " + getName());
    }
}
