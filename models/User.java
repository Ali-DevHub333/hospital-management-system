package models;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String  userId;
    private String  username;
    private String  password;
    private String  role;
    private String  fullName;
    private String  email;
    private boolean isActive;

    public User(String userId, String username, String password, String role,
                String fullName, String email, boolean isActive) {
        this.userId   = userId;
        this.username = username;
        this.password = password;
        this.role     = role;
        this.fullName = fullName;
        this.email    = email;
        this.isActive = isActive;
    }

    public String  getUserId()                  { return userId; }
    public void    setUserId(String id)         { this.userId = id; }
    public String  getUsername()                { return username; }
    public void    setUsername(String u)        { this.username = u; }
    public String  getPassword()                { return password; }
    public void    setPassword(String p)        { this.password = p; }
    public String  getRole()                    { return role; }
    public void    setRole(String r)            { this.role = r; }
    public String  getFullName()                { return fullName; }
    public void    setFullName(String n)        { this.fullName = n; }
    public String  getEmail()                   { return email; }
    public void    setEmail(String e)           { this.email = e; }
    public boolean isActive()                   { return isActive; }
    public void    setActive(boolean a)         { this.isActive = a; }
}
