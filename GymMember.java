/**
 * This is a GymMember class which is the parent class of RegularMember and PremiumMember.
 *
 * @author(Anuma Rawal)
 */

public abstract class GymMember{  //creating GymMember class
    //declaring variables
    protected int id;
    protected int attendance=0;
    protected String name, location, phone, email, gender, DOB, membershipStartDate;
    protected double loyaltyPoints = 0;
    protected boolean activeStatus = false;

    //This is a constructor of GymMember class
    public GymMember(int id, String name,String location, String phone, String email, String gender, String DOB, String membershipStartDate){
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
    }

    //creating accessor method
    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getLocation(){
        return location;
    }

    public String getPhone(){
        return phone;
    }

    public String getEmail(){
        return email;
    }

    public String getGender(){
        return gender;
    }

    public String getDOB(){
        return DOB;
    }

    public String getMembershipStartDate(){
        return membershipStartDate;
    }

    public int getAttendance(){
        return attendance;
    }

    public double getLoyaltyPoints(){
        return loyaltyPoints;
    }

    public boolean getActiveStatus(){
        return activeStatus;
    }

    /*An abstract method which don't have a body
     * This abstract method tracks attendance of the gym member.
     */

    public abstract void markAttendance();

    public void activateMembership(){
        activeStatus = true;
    }

    public String deactivateMembership(){
        if(activeStatus){
            activeStatus = false;
            return ("Your account has been deactivated");
        }
        else{
            return ("Your account is already deactivated");
        }
    }

    /*This resetMember method set activeStatus to false,
     * attendance to zero and loyaltyPoints to zero.
     */
    public void resetMember(){
        activeStatus = false;
        attendance = 0;
        loyaltyPoints = 0;
    }

    //Display method displays the output//
    public String display(){
        return "ID: " + getId() + "\n" +
                "Name: " + getName() + "\n" +
                "Location: " + getLocation() + "\n" +
                "Phone: " + getPhone() + "\n" +
                "Email: " + getEmail() + "\n" +
                "Gender: " + getGender() + "\n" +
                "Date of Birth: " + getDOB() + "\n" +
                "Membership Start: " + getMembershipStartDate() + "\n" +
                "Attendance: " + getAttendance() + "\n" +
                "Loyalty Points: " + getLoyaltyPoints() + "\n" +
                "Active Status: " + getActiveStatus();
    }
}