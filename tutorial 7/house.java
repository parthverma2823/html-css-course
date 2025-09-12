class House {
    private String safeCode = "12345";                // Only the class can access this
    String houseNumber = "123A";                     // Default access, accessible within the same package
    protected String familyPassword = "fam123";      // Accessible within the same package and by subclasses
    public String address = "Oak Street";            // Accessible from anywhere

    private void openSafe() {                        // Private method: only the class itself can call it
        System.out.println("🔐 Safe opened!");
    }

    void talkToNeighbor() {                          // Default access method
        System.out.println("🏡 Hello neighbor!");
    }

    protected void familyMeeting() {                 // Protected method
        System.out.println("👪 Family meeting started.");
    }

    public void welcomeVisitor() {                  // Public method: accessible from anywhere
        System.out.println("🏠 Welcome to " + address);
    }
}
