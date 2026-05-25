package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dao.EmployeeDao;
import com.example.demo.entity.EmployeeEntity;

@Controller
public class EmployeeController {

	private final EmployeeDao employeeDao;

	public EmployeeController(EmployeeDao employeeDao) {
		this.employeeDao = employeeDao;
	}

	// メニュー画面
	@RequestMapping("/")
	public String menu1() {
		return "menu";
	}
	
	// メニュー画面
	@RequestMapping("/menu")
	public String menu2() {
		return "menu";
	}

	// 登録画面
	@RequestMapping("/input")
	public String input(Model model) {
		model.addAttribute("employeeEntity", new EmployeeEntity());
		return "input";
	}

	// 登録処理
	@RequestMapping("/complete")
	public String complete(@Validated EmployeeEntity employeeEntity, BindingResult result) {
		if(result.hasErrors()) {
			return "input";
		}

		employeeDao.insertDb(employeeEntity);

		return "menu";
	}

	// 一覧表示
	/*@RequestParamを使用
	 * RequestParam→URLの?以降を取得　例）locahost:8080/view?param=あああ　あああをparamで取得
	 * 
	 * PathVariableとの違い
	 * URLの一部を取得　例）localhost:8080/edit/1　1を取得
	 * 
	*/
	@RequestMapping("/view")
	public String view(@RequestParam(name = "page", defaultValue = "1") int page,
			@RequestParam(name = "employeeName", required = false) String employeeName,
			@RequestParam(name = "departmentId", required = false) Integer departmentId,
			@RequestParam(name = "searchType", defaultValue = "prefix") String searchType,
			Model model) {
		
		int totalCount = employeeDao.countSearchDb(employeeName, departmentId, searchType);
		int limit = 5;
		int totalPage = (int)Math.ceil((double) totalCount / limit);
		
		
		List<EmployeeEntity> list = employeeDao.searchDb(page, employeeName, departmentId,searchType);

		model.addAttribute("employeeList", list);
		model.addAttribute("totalCount", totalCount);
		model.addAttribute("page", page);
		model.addAttribute("totalPage", totalPage);
		model.addAttribute("employeeName", employeeName);
		model.addAttribute("departmentId", departmentId);
		model.addAttribute("searchType", searchType);

		if (list.size() == 0) {
			model.addAttribute("message", "該当データがありません。");
		} else {
			model.addAttribute("message", "");
		}

		return "view";
	}

	// 削除処理
	@RequestMapping("/del/{id}")
	public String destroy(@PathVariable Long id, Model model) {

		employeeDao.deleteDb(id);

		return "redirect:/view";
	}

	// 変更画面表示
	@RequestMapping("/edit/{id}")
	public String editView(@PathVariable Long id, Model model) {

		List<EmployeeEntity> list = employeeDao.selectOne(id);

		EmployeeEntity employeedb = list.get(0);

		model.addAttribute("employee", employeedb);

		return "edit";
	}

	// 変更処理
	@RequestMapping("/edit/{id}/exe")
	public String editExe(@PathVariable Long id, EmployeeEntity employee) {
		
		employeeDao.updateDb(id, employee);

		return "menu";
	}
		
}