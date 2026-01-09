package Test;

public class LoginValidator {

    public LoginValidator(){

    }
    public boolean validateLogin(String username,String password){
        return username.equals("The Boss")&&password.equals("TheBoss1970");
    }

}
