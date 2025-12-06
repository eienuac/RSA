public class Main {
    public static void main(String[] args) {
        // These values are provided by the teacher in the lab
        String receivedMessage = "Exam will be on Friday at 10:00.";
        int receivedSignature = 330; // teacher's signature for the message above

        System.out.println("=== STUDENT SIDE ===");
        System.out.println("Received message  : " + receivedMessage);
        System.out.println("Received signature: " + receivedSignature);

        boolean isValid = StudentVerifierFull.verifyMessage(receivedMessage, receivedSignature);

        System.out.println("\nIs the message valid (from the real teacher)? " + isValid);

        // OPTIONAL: you can also test what happens if the message is changed
        String tamperedMessage = "Exam will be on Monday at 10:00.";
        boolean isValidTampered = StudentVerifierFull.verifyMessage(tamperedMessage, receivedSignature);
        System.out.println("\nIf someone changes the message to:");
        System.out.println(tamperedMessage);
        System.out.println("Is it still valid with the same signature? " + isValidTampered);
    }
}