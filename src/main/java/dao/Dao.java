package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Dao {

	public Connection getConnection() throws Exception {
	    Class.forName("org.h2.Driver");
	    // Windows の絶対パス例（拡張子は不要）
	    return DriverManager.getConnection(
	        "jdbc:h2:tcp://localhost/C:/Users/k_tsukamoto/kaihatsu", "sa", "");
	}
}
