public class StudentMember extends Member {

    public StudentMember(int memberId, String name) {
        super(memberId, name);
    }

    // Polymorphism (Overriding)
    public double calculateFine(int daysLate) {
        return daysLate * 1.0;
    }
}