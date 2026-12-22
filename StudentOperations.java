public interface StudentOperations {
    void enrolStudent(Student student);
    void assignGrade(int id, String grade);
    void searchStudent(int id);
    void generateReport();
    void saveData();
    void loadData();
}
