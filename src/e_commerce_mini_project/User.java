package e_commerce_mini_project;

public class User implements Authenticatable {
    private String userId;
    private String name;
    private String mail;
    private String password = "Kalia123";
    private boolean isLoggedIn = false;

    public User(String userId, String name, String mail) {
        this.userId = userId;
        this.name = name;
        this.mail = mail;
    }

    @Override
    public boolean login(String password) {
        if(password.equals(this.password)) {
            isLoggedIn = true;
            System.out.println("Login successful!");
            return true;
        } else {
            System.err.println("Please Correct Your Password !!");
            return false;
        }
    }

    @Override
    public boolean logout() {
        if(isLoggedIn) {
            isLoggedIn = false;
            System.out.println("Successfully logged out");
            return true;
        } else {
            System.out.println("You are already logged out");
            return false;
        }
    }

    public void setMail(String mail) {
        if(mail.contains("@")) {
            this.mail = mail;
        } else {
            System.out.println("Invalid email format");
        }
    }

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isLoggedIn() {
		return isLoggedIn;
	}

	public void setLoggedIn(boolean isLoggedIn) {
		this.isLoggedIn = isLoggedIn;
	}

	public String getMail() {
		return mail;
	}

}