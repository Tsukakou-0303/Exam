package tool;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = { "*.action" })
public class FrontController extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response
			)throws ServletException, IOException {
		try {
		//パスを取得
		String path = request.getServletPath().substring(1);
		//ファイル名を取得しクラス名変換
		String name = path.replace(".action", "Action").replace('/', '.');

		// すでにパッケージが付いている場合は付けない
		if (!name.startsWith("scoremanager.main.")) {
		    name = "scoremanager.main." + name;
		}

		
		System.out.println("★ servlet path -> " + request.getServletPath());
		System.out.println("★ class name ->" + name);
		
		//アクションクラスのインスタンスを追加
		Action action = (Action) Class.forName(name).getDeclaredConstructor().newInstance();
		
		//遷移先URLを取得
		action.execute(request, response);
		//String url = action.execute(request, response);
		//request.getRequestDispatcher(url).forward(request, response);
		
	} catch (Exception e) {
		e.printStackTrace();
		//エラーページへリダイレクト
		request.getRequestDispatcher("error.jsp").forward(request, response);
	}
}	
	protected void doPost(HttpServletRequest request, HttpServletResponse response
		 )throws ServletException, IOException {
		doGet(request, response);
	}
}
