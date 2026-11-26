public class Student extends LibraryMember {
    private String department;
    private int year;
    public Student(int id, String name, String contact,String department, int year) {
        super(id,name,contact);
        this.department=department;
        this.year=year;
    }
    @Override
    public void displayMemberDetails() {
        super.displayMemberDetails();
        System.out.println("Department:"+department);
        System.out.println("Year:"+year);
    }
}