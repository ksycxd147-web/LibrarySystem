package librarysystem;

public class Member extends Person {
    private String phone;

    public Member(int id, String name, String phone) {
        super(id, name);
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public void displayInfo() {
        System.out.println("Member ID: " + getId());
        System.out.println("Member Name: " + getName());
        System.out.println("Phone: " + phone);
    }
}