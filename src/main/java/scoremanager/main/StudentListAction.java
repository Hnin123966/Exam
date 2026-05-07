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
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		HttpSession session =req.getSession();
		Teacher teacher=(Teacher)session.getAttribute("user");
		
		String entYearStr = "";
		String classNum = "";
		String isAttendStr = "";

		int entYear = 0;
		boolean isAttend =false;
		LocalDate todayDate = LocalDate.now();
		int year = todayDate.getYear(); 
		
		List<Student> students = null;
		StudentDao studentDao = new StudentDao();

		
		List<String> list = null;
		ClassNumDao classNumDao = new ClassNumDao();
		list = classNumDao.filter(teacher.getSchool());

		Map<String,String>errors=new HashMap<>();

		
		entYearStr =req.getParameter("f1");
		classNum =req.getParameter("f2");
		isAttendStr =req.getParameter("f3");

		if(entYearStr != null) {
			entYear = Integer.parseInt(entYearStr);
		}
		
		if(isAttendStr != null) {
			isAttend = true;
		}
		
		List<Integer> entYearSet = new ArrayList<>();
		for(int i = year - 10; i < year + 1; i++) {
			entYearSet.add(i);
		}
		
		
		if(entYear != 0 && !classNum.equals("0")) {
			//入学年度とクラス番号がある場合
			students = studentDao.filter(teacher.getSchool(),entYear,classNum,isAttend);
		}
		else if(entYear != 0 && classNum.equals("0")) {
			//入学年度のみがある場合
			students = studentDao.filter(teacher.getSchool(),entYear,isAttend);
		}
		else if (entYear == 0 && classNum == null || entYear == 0 && classNum.equals("0")){
			//条件がない場合（全情報を取得）
			students = studentDao.filter(teacher.getSchool(),isAttend);			
		}
		else {
			errors.put("f1","クラスを設定する場合は入学年度も指定してください");
			req.setAttribute("errors", errors);
			students = studentDao.filter(teacher.getSchool(),isAttend);			
		}
		
		req.setAttribute("f1", entYear);
		req.setAttribute("f2", classNum);
		if(isAttendStr != null) {
			isAttend=true;
			req.setAttribute("f3", isAttendStr);
		}

		req.setAttribute("students", students);
		req.setAttribute("class_num_set", list);
		req.setAttribute("ent_year_set", entYearSet);

		req.getRequestDispatcher("student_list.jsp").forward(req, res);;

		
	}

}
