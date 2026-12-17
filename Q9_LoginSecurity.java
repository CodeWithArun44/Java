class LoginSecurity {
    String username;
    int attempts;
    boolean locked;
    static final int MAX_ATTEMPTS = 3;

    static {
        System.out.println("Login security policy loaded. Maximum attempts: " + MAX_ATTEMPTS);
    }

    LoginSecurity(String username) {
        this.username = username;
        attempts = 0;
        locked = false;
    }

    static boolean canLogin(LoginSecurity user) {
        return !user.locked && user.attempts < MAX_ATTEMPTS;
    }

    void login(boolean correctPassword) {
        if (!canLogin(this)) {
            System.out.println(username + " account is locked.");
        } else if (correctPassword) {
            System.out.println(username + " login successful.");
            attempts = 0;
        } else {
            attempts++;
            System.out.println("Incorrect password for " + username
                    + ". Attempts: " + attempts);
            if (attempts == MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + " account is now locked.");
            }
        }
    }

    public static void main(String[] args) {
        LoginSecurity u1 = new LoginSecurity("Arun");
        LoginSecurity u2 = new LoginSecurity("Bala");
        LoginSecurity u3 = new LoginSecurity("Charan");

        u1.login(true);
        u2.login(false);
        u2.login(false);
        u2.login(false);
        u2.login(true);
        u3.login(false);

        System.out.println("Can Arun login? " + LoginSecurity.canLogin(u1));
        System.out.println("Can Bala login? " + LoginSecurity.canLogin(u2));
        System.out.println("Can Charan login? " + LoginSecurity.canLogin(u3));
    }
}
