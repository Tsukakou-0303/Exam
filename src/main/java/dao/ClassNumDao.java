package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.ClassNum;

public class ClassNumDao extends Dao{
    
    // クラス番号と学校コードを指定して1件取得
    public ClassNum get(String class_num, String schoolCd) throws Exception {
        // クラス番号インスタンスを初期化
        ClassNum classNum = new ClassNum();
        // データベースへのコネクションを確立
        Connection connection = getConnection();
        // プリペアードステートメント
        PreparedStatement statement = null;
        try {
            // プリペアードステートメントにSQL文をセット
            statement = connection.prepareStatement(
                "select * from class_num where class_num = ? and school_cd = ?"
            );
            // プリペアードステートメントに値をバインド
            statement.setString(1, class_num);
            statement.setString(2, schoolCd);
            // プリペアードステートメントを実行
            ResultSet rSet = statement.executeQuery();

            if (rSet.next()) {
                // リザルトセットが存在する場合
                // クラス番号インスタンスに検索結果をセット
                classNum.setClass_num(rSet.getString("class_num"));
                classNum.setSchool(rSet.getString("school_cd")); // ← School → String に変更
            } else {
                // リザルトセットが存在しない場合
                // クラス番号インスタンスにnullをセット
                classNum = null;
            }
        } catch (Exception e) {
            throw e;
        } finally {
            // プリペアードステートメントを閉じる
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException sqle) {
                    throw sqle;
                }
            }
            // コネクションを閉じる
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException sqle) {
                    throw sqle;
                }
            }
        }
        return classNum;
    }
    
    // 学校コードを指定してクラス番号一覧を取得
    public List<String> filter(String schoolCd) throws Exception {
        // リストを初期化
        List<String> list = new ArrayList<>();
        // データベースへのコネクションを確立
        Connection connection = getConnection();
        // プリペアードステートメント
        PreparedStatement statement = null;
        
        try {
            // プリペアードステートメントにSQL文をセット
            statement = connection.prepareStatement(
                "select class_num from class_num where school_cd=? order by class_num"
            );
            // プリペアードステートメントに学校コードをバインド
            statement.setString(1, schoolCd);
            // プリペアードステートメントを実行
            ResultSet rSet = statement.executeQuery();
            
            // リザルトセットを全件走査
            while (rSet.next()) {
                // リストにクラス番号を追加
                list.add(rSet.getString("class_num"));
            }
        } catch (Exception e) {
            throw e;
        } finally {
            // プリペアードステートメントを閉じる
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException sqle) {
                    throw sqle;
                }
            } 
            // コネクションを閉じる
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException sqle) {
                    throw sqle;
                }
            }
        }
        return list;
    }
    
    public boolean save(ClassNum classNum) throws Exception {
        return false; // 追加課題なので未実装のまま
    }
    
    public boolean save(ClassNum classNum, String newClassNum) throws Exception {
        return false; // 追加課題なので未実装のまま
    }
}
