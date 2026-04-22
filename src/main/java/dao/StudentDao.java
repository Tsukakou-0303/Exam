package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.Student;

public class StudentDao extends Dao {
    
    private String baseSql = "select * from student where school_cd=? ";
    
    //getメソッド
    public Student get(String no) throws Exception {
        //学生インスタンスを初期化
        Student student = new Student();
        //データベースへのコネクションを確立
        Connection connection = getConnection();
        //プリペアードステートメント
        PreparedStatement statement = null;
        
        try {
            //プリペアードステートメントにSQL文をセット
            statement = connection.prepareStatement("select * from student where no=?");
            //プリペアードステートメントに学生番号をバインド
            statement.setString(1, no);
            //プリペアードステートメントを実行
            ResultSet rSet = statement.executeQuery();
            
            if (rSet.next()) {
                //リザルトセットが存在する場合
                //学生インスタンスを検索結果にセット
                student.setNo(rSet.getString("no"));
                student.setName(rSet.getString("name"));
                student.setEntYear(rSet.getInt("ent_year"));
                student.setClassNum(rSet.getString("class_num"));
                student.setAttend(rSet.getBoolean("is_attend"));
                // 学校フィールドには学校コードをセット（School → String）
                student.setSchool(rSet.getString("school_cd"));
            } else {
                //リザルトセットが存在しない場合
                //学生インスタンスにnullをセット
                student = null;
            }
        } catch (Exception e) {
            throw e;
        } finally {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        }
        
        return student;
    }
    
    //postFilterメソッド
    private List<Student> postFilter(ResultSet rSet, String schoolCd) throws Exception {
        //リストを初期化
        List<Student> list = new ArrayList<>();
        try {
            //リザルトセットを全件走査
            while(rSet.next()) {
                //学生インスタンスを初期化
                Student student = new Student();
                //学生インスタンスに検索結果をセット
                student.setNo(rSet.getString("no"));
                student.setName(rSet.getString("name"));
                student.setEntYear(rSet.getInt("ent_year"));
                student.setClassNum(rSet.getString("class_num"));
                student.setAttend(rSet.getBoolean("is_attend"));
                student.setSchool(schoolCd); // ← School → String に変更
                //リストに追加
                list.add(student);
            }
        } catch (SQLException | NullPointerException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    //filterメソッド（学校・入学年度・クラス番号・在学フラグ）
    public List<Student> filter(String schoolCd, int entYear, String classNum, boolean isAttend) throws Exception {
        List<Student> list = new ArrayList<>();
        Connection connection = getConnection();
        PreparedStatement statement = null;
        ResultSet rSet = null;

        String condition = "and ent_year=? and class_num=?";
        String order = "order by no asc";
        
        String conditionIsAttend = "";
        if (isAttend) {
            conditionIsAttend = " and is_attend=true ";
        }
        
        try {
            statement = connection.prepareStatement(baseSql + condition + conditionIsAttend + order);
            statement.setString(1, schoolCd);
            statement.setInt(2, entYear);
            statement.setString(3, classNum);
            rSet = statement.executeQuery();
            
            list = postFilter(rSet, schoolCd);
        } finally {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        }
        return list;
    }
    
    //filterメソッド（学校・入学年度・在学フラグ）
    public List<Student> filter(String schoolCd, int entYear, boolean isAttend) throws Exception {
        List<Student> list = new ArrayList<>();
        Connection connection = getConnection();
        PreparedStatement statement = null;
        ResultSet rSet = null;

        String condition = "and ent_year=? ";
        String order = "order by no asc";
        
        String conditionIsAttend = "";
        if (isAttend) {
            conditionIsAttend = " and is_attend=true ";
        }
        
        try {
            statement = connection.prepareStatement(baseSql + condition + conditionIsAttend + order);
            statement.setString(1, schoolCd);
            statement.setInt(2, entYear);
            rSet = statement.executeQuery();
            
            list = postFilter(rSet, schoolCd);
        } finally {
            if (statement != null) statement.close();
            if (connection != null) connection.close();
        }
        return list;
    }
    
    //filterメソッド（学校・在学フラグ）
    public List<Student> filter(String schoolCd, boolean isAttend) throws Exception {
        List<Student> list = new ArrayList<>();
        Connection connection = getConnection();
        PreparedStatement statement = null;
        ResultSet rSet = null;

        String order = "order by no asc";
        
        String conditionIsAttend = "";
        if (isAttend) {
            conditionIsAttend = " and is_attend=true ";
        }
        
        try {
            statement = connection.prepareStatement(baseSql + conditionIsAttend + order);
            statement.setString(1, schoolCd);
            rSet = statement.executeQuery();
            
            list = postFilter(rSet, schoolCd);
        } finally {
            if(statement != null) statement.close();
            if (connection != null) connection.close();
        }
        return list;
    }
    
    //saveメソッド
    public boolean save(Student student) throws Exception {    
        Connection connection = getConnection();
        PreparedStatement statement = null;
        int count = 0;
        
        try {
            Student old = get(student.getNo());
            if (old == null) {
                statement = connection.prepareStatement(
                    "insert into student(no, name, ent_year, class_num, is_attend, school_cd) values(?, ?, ?, ?, ?, ?)"
                );
                statement.setString(1, student.getNo());
                statement.setString(2, student.getName());
                statement.setInt(3, student.getEntYear());
                statement.setString(4, student.getClassNum());
                statement.setBoolean(5, student.isAttend());
                statement.setString(6, student.getSchool()); // ← String に変更
            } else {
                statement = connection.prepareStatement(
                    "update student set name=?, ent_year=?, class_num=?, is_attend=? where no=?"
                );
                statement.setString(1, student.getName());
                statement.setInt(2, student.getEntYear());
                statement.setString(3, student.getClassNum());
                statement.setBoolean(4, student.isAttend());
                statement.setString(5, student.getNo());
            }
            
            count = statement.executeUpdate();
        } finally {
            if(statement != null) statement.close();
            if (connection != null) connection.close();
        }
        
        return count > 0;
    }
}
