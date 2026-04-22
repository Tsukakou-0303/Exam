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

public class StudentCreateAction extends Action {

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        HttpSession session = request.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        // ログインチェック
        if (teacher == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // パラメータ取得
        String no = request.getParameter("no");
        String name = request.getParameter("name");
        String entYearStr = request.getParameter("ent_year");
        String classNum = request.getParameter("class_num");
        String isAttendStr = request.getParameter("is_attend");

        int entYear = 0;
        boolean isAttend = false;

        Map<String, String> errors = new HashMap<>();

        // 入学年度リスト
        LocalDate today = LocalDate.now();
        int year = today.getYear();
        List<Integer> entYearSet = new ArrayList<>();
        for (int i = year - 10; i <= year; i++) {
            entYearSet.add(i);
        }

        // クラス番号リスト
        ClassNumDao cNumDao = new ClassNumDao();
        List<String> classNumSet = cNumDao.filter(teacher.getSchool());

        // POST のときだけ登録処理
        if ("POST".equals(request.getMethod())) {

            // バリデーション
            if (no == null || no.isEmpty()) {
                errors.put("no", "学生番号を入力してください");
            }

            if (name == null || name.isEmpty()) {
                errors.put("name", "氏名を入力してください");
            }

            if (entYearStr == null || entYearStr.equals("0")) {
                errors.put("ent_year", "入学年度を選択してください");
            } else {
                entYear = Integer.parseInt(entYearStr);
            }

            if (classNum == null || classNum.equals("0")) {
                errors.put("class_num", "クラスを選択してください");
            }

            if ("t".equals(isAttendStr)) {
                isAttend = true;
            }

            // 学生番号重複チェック
            StudentDao sDao = new StudentDao();
            Student exist = sDao.get(no);
            if (exist != null) {
                errors.put("no", "この学生番号は既に登録されています");
            }

            // エラーなし → 登録して student_create_done.jsp へ
            if (errors.isEmpty()) {

                Student student = new Student();
                student.setNo(no);
                student.setName(name);
                student.setEntYear(entYear);
                student.setClassNum(classNum);
                student.setAttend(isAttend);
                student.setSchool(teacher.getSchool());

                sDao.save(student);

                // ★ 完了画面へ forward
                request.getRequestDispatcher("student_create_done.jsp").forward(request, response);
                return;
            }
        }

        // エラー時 or 初回表示
        request.setAttribute("errors", errors);
        request.setAttribute("no", no);
        request.setAttribute("name", name);
        request.setAttribute("ent_year", entYearStr);
        request.setAttribute("class_num", classNum);
        request.setAttribute("is_attend", isAttendStr);

        request.setAttribute("ent_year_set", entYearSet);
        request.setAttribute("class_num_set", classNumSet);

        request.getRequestDispatcher("student_create.jsp").forward(request, response);
    }
}
