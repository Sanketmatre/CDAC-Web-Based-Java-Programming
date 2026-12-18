
package example.spring.mvc;

public class UserValidator {

    public static boolean isValid(User appUser) {

        String currentUserId = appUser.getUserId();
        String currentpwd = appUser.getPassword();

        if ("admin".equals(currentUserId) &&
            "asAdmin".equals(currentpwd)) {

            return true;
        }

        return false;
    }
}
