package dto.utilisateur;

public class User {
    private int u_id;
    private String name;
    private String email;
    private String password;

    public User() {
    }

    public User(int u_id, String name, String email, String password) {
        this.u_id = u_id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public int getU_id() {
        return u_id;
    }

    public boolean checPasword(String check) {
        return password.equals(check);
    }

    @Override
    public String toString() {
        return "User [u_id=" + u_id + ", name=" + name + ", email=" + email + "]";
    }

}
