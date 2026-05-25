package com.example.demo.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.EmployeeEntity;

@Repository
public class EmployeeDao {

	private final JdbcTemplate jdbcTemplate;

	public EmployeeDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// 登録処理
	public void insertDb(EmployeeEntity employeeEntity) {

		jdbcTemplate.update(
			"INSERT INTO employee (employee_name, department_id, mail_address) VALUES (?, ?, ?)",
			employeeEntity.getEmployeeName(),
			employeeEntity.getDepartmentId(),
			employeeEntity.getMailAddress()
		);
	}

	//ページ数取得
	public int countDb() {
		String sql = "select count(*) from employee";
		int page = jdbcTemplate.queryForObject(sql,Integer.class);
		return page;
	}
		
	// 全件検索
	public List<EmployeeEntity> searchDb(int page) {
		final int limit = 5;
		int offset = (page -1) * limit;

		String sql = "select " +
				"a.employee_id, " +
				"a.employee_name, " +
				"a.department_id, " +
				"b.department_name, " +
				"a.mail_address " +
				"from "  +
				"employee a " +
				"left outer join department_m b " +
				"on a.department_id = b.department_id " +
				"order by a.employee_id " +
				"limit ? offset ?";

		List<Map<String, Object>> resultDb1 = jdbcTemplate.queryForList(sql, limit, offset);

		List<EmployeeEntity> resultDb2 = new ArrayList<EmployeeEntity>();

		for (Map<String, Object> result1 : resultDb1) {

			EmployeeEntity employeeDb = new EmployeeEntity();

			employeeDb.setEmployeeId((int) result1.get("employee_id"));
			employeeDb.setEmployeeName((String) result1.get("employee_name"));
			employeeDb.setDepartmentId((int) result1.get("department_id"));
			employeeDb.setDepartmentName((String) result1.get("department_name"));
			employeeDb.setMailAddress((String) result1.get("mail_address"));

			resultDb2.add(employeeDb);
		}

		return resultDb2;
	}

	// 削除処理
	public void deleteDb(Long id) {

		System.out.println("削除しました");

		jdbcTemplate.update("DELETE FROM employee WHERE employee_id = ?", id);
	}

	// 1件検索
	public List<EmployeeEntity> selectOne(Long id) {
		
		String sql = "select " +
				"a.employee_id, " +
				"a.employee_name, " +
				"a.department_id, " +
				"b.department_name, " +
				"a.mail_address " +
				"from "  +
				"employee a " +
				"left outer join department_m b " +
				"on a.department_id = b.department_id " +
				"where a.employee_id = ?";	
		
		List<Map<String, Object>> resultDb1 =
				jdbcTemplate.queryForList(sql, id);

		List<EmployeeEntity> resultDb2 = new ArrayList<EmployeeEntity>();

		for (Map<String, Object> result1 : resultDb1) {

			EmployeeEntity employeeDb = new EmployeeEntity();

			employeeDb.setEmployeeId((int) result1.get("employee_id"));
			employeeDb.setEmployeeName((String) result1.get("employee_name"));
			employeeDb.setDepartmentId((int) result1.get("department_id"));
			employeeDb.setDepartmentName((String) result1.get("department_name"));
			employeeDb.setMailAddress((String) result1.get("mail_address"));

			resultDb2.add(employeeDb);
		}

		return resultDb2;
	}

	// 更新処理
	public void updateDb(Long id, EmployeeEntity employeeEntity) {

		System.out.println("編集の実行");

		jdbcTemplate.update(
			"UPDATE employee SET employee_name = ?, department_id = ?, mail_address = ? WHERE employee_id = ?",
			employeeEntity.getEmployeeName(),
			employeeEntity.getDepartmentId(),
			employeeEntity.getMailAddress(),
			id
		);
	}
	
	//条件検索
	public int countSearchDb(String employeeName, Integer departmentId, String searchType) {

		String sql = "select count(*) " +
				"from employee a " +
				"left outer join department_m b " +
				"on a.department_id = b.department_id " +
				"where 1 = 1 ";

		List<Object> params = new ArrayList<Object>();

		if (employeeName != null && !employeeName.isEmpty()) {

			if (searchType.equals("prefix")) {
				sql += "and a.employee_name like ? ";
				params.add(employeeName + "%");

			} else if (searchType.equals("partial")) {
				sql += "and a.employee_name like ? ";
				params.add("%" + employeeName + "%");

			} else if (searchType.equals("exact")) {
				sql += "and a.employee_name = ? ";
				params.add(employeeName);
			}
		}

		if (departmentId != null) {
			sql += "and a.department_id = ? ";
			params.add(departmentId);
		}

		return jdbcTemplate.queryForObject(sql, Integer.class, params.toArray());
	}
	
	//追加機能検索
	public List<EmployeeEntity> searchDb(int page, String employeeName, Integer departmentId, String searchType) {

		int limit = 5;
		int offset = (page - 1) * limit;

		String sql = "select " +
				"a.employee_id, " +
				"a.employee_name, " +
				"a.department_id, " +
				"b.department_name, " +
				"a.mail_address " +
				"from employee a " +
				"left outer join department_m b " +
				"on a.department_id = b.department_id " +
				"where 1 = 1 ";

		List<Object> params = new ArrayList<Object>();

		if (employeeName != null && !employeeName.isEmpty()) {

			if (searchType.equals("prefix")) {
				sql += "and a.employee_name like ? ";
				params.add(employeeName + "%");

			} else if (searchType.equals("partial")) {
				sql += "and a.employee_name like ? ";
				params.add("%" + employeeName + "%");

			} else if (searchType.equals("exact")) {
				sql += "and a.employee_name = ? ";
				params.add(employeeName);
			}
		}

		if (departmentId != null) {
			sql += "and a.department_id = ? ";
			params.add(departmentId);
		}

		sql += "order by a.employee_id limit ? offset ?";

		params.add(limit);
		params.add(offset);

		List<Map<String, Object>> resultDb1 =
				jdbcTemplate.queryForList(sql, params.toArray());

		List<EmployeeEntity> resultDb2 = new ArrayList<EmployeeEntity>();

		for (Map<String, Object> result1 : resultDb1) {
			EmployeeEntity employeedb = new EmployeeEntity();

			employeedb.setEmployeeId((int) result1.get("employee_id"));
			employeedb.setEmployeeName((String) result1.get("employee_name"));
			employeedb.setDepartmentId((int) result1.get("department_id"));
			employeedb.setDepartmentName((String) result1.get("department_name"));
			employeedb.setMailAddress((String) result1.get("mail_address"));

			resultDb2.add(employeedb);
		}

		return resultDb2;
	}
}