public record StudentRecord(String name, int rollNo, double marks) {
    
    // Canonical constructor for validation
    public StudentRecord {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Invalid marks assigned.");
        }
    }

    /**
     * Safety Print: Returns a formatted string snapshot.
     * Since records are immutable, this summary cannot be used 
     * to trace back and mutate the original object.
     */
    public void printSummary() {
        System.out.println("--- OFFICIAL EXAM SUMMARY ---");
        System.out.printf("Student: %s%n", name);
        System.out.printf("Roll No: %d%n", rollNo);
        System.out.printf("Marks:   %.2f%n", marks);
        System.out.println("Status:  PERMANENT RECORD");
        System.out.println("-----------------------------");
    }
}