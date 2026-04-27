public class UserInputValidator {

    public static String checkName(String name) throws InvalidInputException {
       
        if (name == null || name.trim().equals("")) {
            throw new InvalidInputException("Name can't be empty");
        }

        return name;
    }

    public static int checkAge(String ageText) throws InvalidInputException {
        int age;

        try {
            age = Integer.parseInt(ageText);
        } catch (Exception e) {
            throw new InvalidInputException("Age must be a number");
        }

        if (age < 0) {
            throw new InvalidInputException("Age must be 0 or more");
        }

        return age;
    }

    public static String checkEmail(String email) throws InvalidInputException {
        
        if (email.contains("@") == false) {
            throw new InvalidInputException("Email needs @");
        }

        if (!(email.endsWith(".com") || email.endsWith(".edu"))) {
            throw new InvalidInputException("Email must end with .com or .edu");
        }

        return email;
    }

    public static String checkPhone(String phone) throws InvalidInputException {
        if (phone.length() != 10) {
            throw new InvalidInputException("Phone must be 10 digits");
        }

        
        for (int i = 0; i < phone.length(); i++) {
            char c = phone.charAt(i);

            if (Character.isDigit(c) == false) {
                throw new InvalidInputException("Phone must be numbers only");
            }
        }

        return phone;
    }
}
