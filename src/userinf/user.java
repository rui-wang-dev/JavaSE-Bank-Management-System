package userinf;


//管理用户信息
public class user {
    private String name;
    private String password;
    private String id;
    private  int mon;

    public user() {
    }

    public user(String name, String password, String id, int mon) {
        this.name = name;
        this.password = password;
        this.id = id;
        this.mon = mon;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getMon() {
        return mon;
    }

    public void setMon(int mon) {
        this.mon = mon;
    }
}
