package hotel;

public class Guest {
    private String name;
    private int age;
    private String email;
    private boolean checkedIn;

    public Guest() {
        this("Unknown", 18, "Not provided", false);
    }

    public Guest(String name, int age, String email, boolean checkedIn) {
        this.name = name;
        setAge(age);
        this.email = email;
        this.checkedIn = checkedIn;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age >= 0 && age <= 120) this.age = age;
        else System.out.println("Invalid age!");
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isCheckedIn() { return checkedIn; }
    public void setCheckedIn(boolean checkedIn) { this.checkedIn = checkedIn; }

    public String getGuestInfo() {
        return "Name: " + name + ", Age: " + age + ", Email: " + email
                + ", Checked in: " + checkedIn;
    }

    public void checkIn() {
        this.checkedIn = true;
    }
}