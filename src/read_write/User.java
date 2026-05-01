package read_write;

public class User {
    private String username;
    private String password;
    private int age;
    private boolean isMarried;

    public User(String username, String password, int age, boolean isMarried) {
        this.username = username;
        this.password = password;
        this.age = age;
        this.isMarried = isMarried;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isMarried() {
        return isMarried;
    }

    public void setMarried(boolean married) {
        isMarried = married;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
