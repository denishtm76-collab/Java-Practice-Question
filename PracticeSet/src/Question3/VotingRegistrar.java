package Question3;
//Business Logic Class
class VotingRegistrar {

    /**
     * Checks if a user is eligible to register to vote.
     * @param age The age of the applicant
     * @throws InvalidAgeException if the applicant is under 18
     */
    public void checkEligibility(int age) throws InvalidAgeException {
        if (age < 18) {
            // Explicitly throw our custom exception with a helpful message
            throw new InvalidAgeException("Registration Failed: Applicant age (" + age + ") is under the legal limit of 18.");
        }
        System.out.println("Registration Successful! Age " + age + " is valid.");
    }
}