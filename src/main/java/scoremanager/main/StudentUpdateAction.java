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

public class StudentUpdateAction extends Action {

    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        HttpSession session = request.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        if (teacher == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        StudentDao sDao = new StudentDao();
        ClassNumDao cNumDao = new ClassNumDao();

        String no = request.getParameter("no");
        String method = request.getMethod();

        Map<String, String> errors = new HashMap<>();

        // 入学年度リスト
        LocalDate today = LocalDate.now();
        int year = today.getYear();
        List<Integer> entYearSet = new ArrayList<>();
        for (int i = year - 10; i <= year; i++) {
            entYearSet.add(i);
        }

        // クラス番号リスト
        List<String> classNumSet = cNumDao.filter(teacher.getSchool());

        // GET → 初期表示
        if (!"POST".equals(method)) {
            Student student = sDao.get(no);
            request.setAttribute("student", student);
            request.setAttribute("ent_year_set", entYearSet);
            request.setAttribute("class_num_set", classNumSet);
            request.getRequestDispatcher("student_update.jsp").forward(request, response);
            return;
        }

        // POST → 更新処理
        String name = request.getParameter("name");
        String entYearStr = request.getParameter("ent_year");
        String classNum = request.getParameter("class_num");
        String isAttendStr = request.getParameter("is_attend");

        int entYear = Integer.parseInt(entYearStr);
        boolean isAttend = "t".equals(isAttendStr);

        // バリデーション
        if (name == null || name.isEmpty()) {
            errors.put("name", "氏名を入力してください");
        }

        if (errors.isEmpty()) {
            Student student = new Student();
            student.setNo(no);
            student.setName(name);
            student.setEntYear(entYear);
            student.setClassNum(classNum);
            student.setAttend(isAttend);
            student.setSchool(teacher.getSchool());

            sDao.save(student);

            request.getRequestDispatcher("student_update_done.jsp").forward(request, response);
            return;
        }

        // エラー時
        Student student = new Student();
        student.setNo(no);
        student.setName(name);
        student.setEntYear(entYear);
        student.setClassNum(classNum);
        student.setAttend(isAttend);

        request.setAttribute("errors", errors);
        request.setAttribute("student", student);
        request.setAttribute("ent_year_set", entYearSet);
        request.setAttribute("class_num_set", classNumSet);

        request.getRequestDispatcher("student_update.jsp").forward(request, response);
    }
}
