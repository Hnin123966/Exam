package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Student;

public class StudentDao extends Dao {
	
	private String baseSql="select * from student where school_cd=?";
	
	public Student get(String no) throws Exception {
		
		// 学生番号インスタンスを初期化
		Student student = new Student();
		// データベースへのコネクションを確立
		Connection connection = getConnection();
		// プリペアードステートメント
		PreparedStatement statement = null;
		
		try {
			// プリペアードステートメントにSQL文をセット
			statement = connection.prepareStatement("select * from student where no = ?");
			// プリペアードステートメントに値をバインド
			statement.setString(1, no);
			// プリペアードステートメントを実行
			ResultSet rSet = statement.executeQuery();
			
			// 学校Daoを初期化
			SchoolDao sDao = new SchoolDao();

			if (rSet.next()) {
				// リザルトセットが存在する場合
				// クラス番号インスタンスに検索結果をセット
				student.setNo(rSet.getString("no"));
				student.setName(rSet.getString("name"));
				student.setEntYear(rSet.getInt("ent_year"));
				student.setClassNum(rSet.getString("class_num"));
				student.setAttend(rSet.getBoolean("is_attend"));
				student.setSchool(sDao.get(rSet.getString("school_cd")));
			} else {
				// リザルトセットが存在しない場合
				// クラス番号インスタンスにnullをセット
				student = null;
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
		return student;
	}
	
	private List<Student> postFilter(ResultSet resultSet,School school){
		
		List<Student> list = new ArrayList<>();

		try {
			while (resultSet.next()) {
				Student student = new Student();
				
				student.setNo(resultSet.getString("no"));
				student.setName(resultSet.getString("name"));
				student.setEntYear(resultSet.getInt("ent_year"));
				student.setClassNum(resultSet.getString("class_num"));
				student.setAttend(resultSet.getBoolean("is_attend"));
				student.setSchool(school);
				
				// リストに学生情報を追加
				list.add(student);
			}
		}catch(SQLException | NullPointerException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	public List<Student> filter(School school, int entYear, String classNum, boolean isAttend) throws Exception{

		// リストを初期化
		List<Student> list = new ArrayList<>();
		// データベースへのコネクションを確立
		Connection connection = getConnection();
		// プリペアードステートメント
		PreparedStatement statement = null;
		ResultSet resultset = null;
		String condition = "and ent_year = ? and class_num = ?";
		String order = "order by no asc";
		String conditionIsAttend ="";
		if(isAttend) {
			conditionIsAttend ="and is_attend = true";
		}

		try {
			// プリペアードステートメントにSQL文をセット
			statement = connection
					.prepareStatement(baseSql + condition + conditionIsAttend + order);
			// プリペアードステートメントに学校コードをバインド
			statement.setString(1, school.getCd());
			statement.setInt(2, entYear);
			statement.setString(3, classNum);
			// プリペアードステートメントを実行
			ResultSet rSet = statement.executeQuery();
				// リザルトセットを全件走査
			while (rSet.next()) {
				Student student = new Student();
				
				student.setNo(rSet.getString("no"));
				student.setName(rSet.getString("name"));
				student.setEntYear(rSet.getInt("ent_year"));
				student.setClassNum(rSet.getString("class_num"));
				student.setAttend(rSet.getBoolean("is_attend"));
				student.setSchool(school);
				
				// リストに学生情報を追加
				list.add(student);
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
	
	
	
	public List<Student> filter(School school, int entYear, boolean isAttend) throws Exception{
		// リストを初期化
		List<Student> list = new ArrayList<>();
		// データベースへのコネクションを確立
		Connection connection = getConnection();
		// プリペアードステートメント
		PreparedStatement statement = null;
		ResultSet resultset = null;
		String condition = "and ent_year = ?";
		String order="order by no asc";
		String conditionIsAttend ="";
		if(isAttend) {
			conditionIsAttend ="and is_attend = true";
		}

		try {
			// プリペアードステートメントにSQL文をセット
			statement = connection
					.prepareStatement(baseSql + condition + conditionIsAttend + order);
			// プリペアードステートメントに学校コードをバインド
			statement.setString(1, school.getCd());
			statement.setInt(2, entYear);
			// プリペアードステートメントを実行
			ResultSet rSet = statement.executeQuery();
			// リザルトセットを全件走査
			while (rSet.next()) {
				Student student = new Student();
				
				student.setNo(rSet.getString("no"));
				student.setName(rSet.getString("name"));
				student.setEntYear(rSet.getInt("ent_year"));
				student.setClassNum(rSet.getString("class_num"));
				student.setAttend(rSet.getBoolean("is_attend"));
				student.setSchool(school);
				
				// リストに学生情報を追加
				list.add(student);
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
	
	
	
	public List<Student> filter(School school, boolean isAttend) throws Exception{
		
		// リストを初期化
		List<Student> list = new ArrayList<>();
		// データベースへのコネクションを確立
		Connection connection = getConnection();
		// プリペアードステートメント
		PreparedStatement statement = null;
		String order="order by no asc";
		String conditionIsAttend ="";
		if(isAttend) {
			conditionIsAttend ="and is_attend = true";
		}

		try {
			// プリペアードステートメントにSQL文をセット
			statement = connection
					.prepareStatement(baseSql + conditionIsAttend + order);
			// プリペアードステートメントに学校コードをバインド
			statement.setString(1, school.getCd());
			// プリペアードステートメントを実行
			ResultSet rSet = statement.executeQuery();
				// リザルトセットを全件走査
			while (rSet.next()) {
				Student student = new Student();
				
				student.setNo(rSet.getString("no"));
				student.setName(rSet.getString("name"));
				student.setEntYear(rSet.getInt("ent_year"));
				student.setClassNum(rSet.getString("class_num"));
				student.setAttend(rSet.getBoolean("is_attend"));
				student.setSchool(school);
				
				// リストに学生情報を追加
				list.add(student);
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

	public void save(Student student) {
		// TODO 自動生成されたメソッド・スタブ
		
	}
}

