
package furthercollections;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * An email storage class using a Set to guarantee uniqueness.
 *
 * Task 1 (Issue #1):
 * Complete addEmail(), hasEmail(), and displayEmails().
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class EmailStore {

    /**
     * A Set of unique email addresses.
     */
    private final Set<String> emailAddresses = new HashSet<>();

    /**
     * Adds the given email to the store.
     *
     * @param email the email address to be added
     * @return true if the email was added, false if duplicate or null/blank
     */
    public boolean addEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return emailAddresses.add(email);
    }

    /**
     * Checks if the given email address is currently stored.
     *
     * @param email the email address to be checked
     * @return true if the email address is present, else false
     */
    public boolean hasEmail(String email) {
        return emailAddresses.contains(email);
    }

    /**
     * Returns an unmodifiable view of stored email addresses.
     *
     * @return set of stored emails
     */
    public Set<String> getEmailAddresses() {
        return Collections.unmodifiableSet(emailAddresses);
    }

    /**
     * Displays all of the stored emails to System.out.
     */
    public void displayEmails() {
        System.out.println("\nStored email addresses :\n----------------------\n");

        for (String email : emailAddresses) {
            System.out.println(email);
        }
    }
}
