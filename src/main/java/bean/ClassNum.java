package bean;

import java.io.Serializable;

public class ClassNum implements Serializable {

    // クラス番号
    private String class_num;

    // 所属校コード（School → String に変更）
    private String school;

    // ゲッター
    public String getClass_num() {
        return class_num;
    }

    public String getSchool() {
        return school;
    }

    // セッター
    public void setClass_num(String class_num) {
        this.class_num = class_num;
    }

    public void setSchool(String school) {
        this.school = school;
    }
}
