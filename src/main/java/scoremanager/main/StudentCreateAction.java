package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bean.Teacher;
import dao.ClassNumDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentCreateAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        HttpSession session = req.getSession(); // セッション
        Teacher teacher = (Teacher) session.getAttribute("user");

        // ローカル変数の指定 1
        ClassNumDao classNumDao = new ClassNumDao(); // クラス番号Dao
        LocalDate todaysDate = LocalDate.now();      // 今日の日付
        int year = todaysDate.getYear();             // 現在の年

        // リクエストパラメーターの取得 2
        // なし

        // DBからデータ取得 3
        // ログインユーザーの学校コードをもとにクラス番号一覧を取得
        List<String> list = classNumDao.filter(teacher.getSchool());

        // ビジネスロジック 4
        // 入学年度リストを作成
        List<Integer> entYearSet = new ArrayList<>();
        // 10年前から10年後まで
        for (int i = year - 10; i < year + 11; i++) {
            entYearSet.add(i);
        }

        // レスポンス値をセット 6
        req.setAttribute("class_num_set", list);
        req.setAttribute("ent_year_set", entYearSet);

        // JSPへフォワード 7
        req.getRequestDispatcher("student_create.jsp").forward(req, res);
    }
}
