class LoginCheck{
    public static void main(String[] args){
        String username = "Vaishali@gmail.com";
        int password = 0;
        if(username != null && !username.isEmpty()){
            if(password != 0){
                System.out.println("The Username is " + username + "and password is " + password);
            }
            else{
                System.out.println("Password is required");
            }
        }
        else{
            System.out.println("Username is required");
        }
    }
}