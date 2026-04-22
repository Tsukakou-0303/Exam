package bean;

import java.io.Serializable;

public class Teacher extends User implements Serializable {

    // 教員ID
    private String id;

    // パスワード
    private String password;

    // 教員名
    private String name;

    // 所属校コード（School ではなく String）
    private String school;

    // ゲッター
    public String getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getSchool() {
        return school;
    }

    // セッター
    public void setId(String id) {
        this.id = id;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSchool(String school) {
        this.school = school;
    }
}
