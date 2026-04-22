package scoremanager.main;

import bean.Teacher;
import dao.TeacherDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class LoginExecuteAction extends Action {

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        // パラメータ取得
        String id = request.getParameter("id");
        String password = request.getParameter("password");

        // 簡易入力チェック
        if (id == null || id.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "ID とパスワードを入力してください");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        // 認証
        TeacherDao dao = new TeacherDao();
        Teacher teacher = dao.get(id.trim(), password);

        if (teacher == null) {
            request.setAttribute("error", "ID またはパスワードが違います");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        HttpSession oldSession = request.getSession(false);
        if (oldSession != null) {
            oldSession.invalidate();
        }
        HttpSession session = request.getSession(true);
        session.setAttribute("user", teacher);

        // 認証成功はリダイレクト
        response.sendRedirect("menu.jsp");
    }
}
