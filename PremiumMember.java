/**
 * This is the PremiumMember class and the subclass of the GymMember
 *
 * @author(Anuma Rawal)
 */
//creating class PremiumMember inherited from super class GymMember
public class PremiumMember extends GymMember{
    //declaring variables
    final double premiumCharge = 50000;
    String personalTrainer;
    boolean isFullPayment = false;
    double paidAmount = 0;
    double discountAmount = 0;

    //creating parameterized constructor
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer){
        super(id, name, location, phone, email,gender, DOB, membershipStartDate);

        this.isFullPayment = isFullPayment;
        this.paidAmount = paidAmount;
        this.discountAmount = discountAmount;
        this.personalTrainer = personalTrainer;

    }

    //creating accessor method
    public final double getPremiumCharge(){
        return premiumCharge;
    }

    public String getPersonalTrainer(){
        return personalTrainer;
    }

    public boolean getIsFullPayment(){
        return isFullPayment;
    }

    public double getPaidAmount(){
        return paidAmount;
    }

    public double getDiscountAmount(){
        return discountAmount;
    }

    public void markAttendance(){
        int attendance;
    }

    //creating setter method
    /**
     * If the payment is full, a suitable message is displayed and returned,
     * If the payment is more than premium charge, a suitable message is displayed and returned,
     * If the payment is not full, we made a variable named as remainingAmount which will stored the value of the remaining amount to be paid,
     * If the payment is equal to premium charge then isFullPayment is set to true otherwise false.
     */
    public String payDueAmount(double paidAmount){
        double newPaidAmount = this.paidAmount + paidAmount;
        if(this.isFullPayment==true){
            return("The full payment is done");
        }
        else if(newPaidAmount>premiumCharge){
            return("The paid amount exceeds more than the due amount");
        }
        else{
            this.paidAmount = newPaidAmount;
            double remainingAmount = this.premiumCharge - this.paidAmount;
            if(this.paidAmount==premiumCharge){
                this.isFullPayment=true;
            }
            else{
                this.isFullPayment=false;
            }
            return("The payment has been successful. The remaining amount is "+ remainingAmount);
        }
    }

    /**
     * Here we created a method named as calculateDiscount which calculates the discount amount based on the payment status,
     * If payment is full the premium member gets 10% discount,
     * After calculating discount, the value of discountAmount attribute is updated and suitable message is displayed.
     */
    public void calculateDiscount(){
        if(this.isFullPayment){
            this.discountAmount = 0.1*this.premiumCharge;
            System.out.println("The discount amount you will get is "+ this.discountAmount);
        }
    }
    //creating revertPremiumMember() method
    public void revertPremiumMember(){
        super.resetMember(); // calls the super class resetMember() method
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    //creating display method to display output
    public String display(){
        String display = super.display(); // get parent class details

        display += "\nPersonal Trainer: " + getPersonalTrainer();
        display += "\nThe paid amount is: " + getPaidAmount();
        display += "\nIs full payment made? " + getIsFullPayment();

        double remainingAmount = this.premiumCharge - this.paidAmount;
        display += "\nThe remaining amount to be paid: " + remainingAmount;

        // Append discount only if full payment is done
        if (this.isFullPayment) {
            display += "\nThe discount amount: " + this.discountAmount;
        }

        return display;
    }
}