package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentListAction extends Action {

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        // セッション
        HttpSession session = request.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        // ログインチェック
        if (teacher == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // リクエストパラメータ
        String entYearStr = request.getParameter("f1");
        String classNum = request.getParameter("f2");
        String isAttendStr = request.getParameter("f3");

        if (classNum == null || classNum.equals("")) {
            classNum = "0";
        }

        // ★ 在学フラグ（検索前にセット）
        boolean isAttend = false;
        if ("t".equals(isAttendStr)) {
            isAttend = true;
            request.setAttribute("f3", "t");
        }

        // 入学年度
        int entYear = 0;
        if (entYearStr != null && !entYearStr.equals("") && !entYearStr.equals("0")) {
            entYear = Integer.parseInt(entYearStr);
        }

        // 入学年度リスト
        LocalDate today = LocalDate.now();
        int year = today.getYear();
        List<Integer> entYearSet = new ArrayList<>();
        for (int i = year - 10; i <= year; i++) {
            entYearSet.add(i);
        }

        // DAO
        StudentDao sDao = new StudentDao();
        ClassNumDao cNumDao = new ClassNumDao();

        // エラー
        Map<String, String> errors = new HashMap<>();

        // 学生リスト
        List<Student> students = null;

        // ★ 検索ロジック
        if (entYear != 0 && !classNum.equals("0")) {
            students = sDao.filter(teacher.getSchool(), entYear, classNum, isAttend);

        } else if (entYear != 0 && classNum.equals("0")) {
            students = sDao.filter(teacher.getSchool(), entYear, isAttend);

        } else if (entYear == 0 && classNum.equals("0")) {
            students = sDao.filter(teacher.getSchool(), isAttend);

        } else {
            errors.put("f1", "クラスを指定する場合は入学年度も指定してください");
            request.setAttribute("errors", errors);
            students = sDao.filter(teacher.getSchool(), isAttend);
        }

        // JSP へ渡す値
        request.setAttribute("f1", entYear);
        request.setAttribute("f2", classNum);
        request.setAttribute("students", students);
        request.setAttribute("class_num_set", cNumDao.filter(teacher.getSchool()));
        request.setAttribute("ent_year_set", entYearSet);

        // JSP へフォワード
        request.getRequestDispatcher("student_list.jsp").forward(request, response);
    }
}
