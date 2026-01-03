import java.util.Date;

/**
 * Donation model class
 * Represents a donation record
 */
public class Donation {
    private int donationId;
    private String donorName;
    private String donationType;
    private double amount;
    private Date donationDate;
    private String contactInfo;
    private String notes;
    
    // Constructor for new donations (without ID)
    public Donation(String donorName, String donationType, double amount, 
                   Date donationDate, String contactInfo, String notes) {
        this.donorName = donorName;
        this.donationType = donationType;
        this.amount = amount;
        this.donationDate = donationDate;
        this.contactInfo = contactInfo;
        this.notes = notes;
    }
    
    // Constructor for existing donations (with ID)
    public Donation(int donationId, String donorName, String donationType, 
                   double amount, Date donationDate, String contactInfo, String notes) {
        this.donationId = donationId;
        this.donorName = donorName;
        this.donationType = donationType;
        this.amount = amount;
        this.donationDate = donationDate;
        this.contactInfo = contactInfo;
        this.notes = notes;
    }
    
    // Getters and Setters
    public int getDonationId() { return donationId; }
    public void setDonationId(int donationId) { this.donationId = donationId; }
    
    public String getDonorName() { return donorName; }
    public void setDonorName(String donorName) { this.donorName = donorName; }
    
    public String getDonationType() { return donationType; }
    public void setDonationType(String donationType) { this.donationType = donationType; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    public Date getDonationDate() { return donationDate; }
    public void setDonationDate(Date donationDate) { this.donationDate = donationDate; }
    
    public String getContactInfo() { return contactInfo; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
