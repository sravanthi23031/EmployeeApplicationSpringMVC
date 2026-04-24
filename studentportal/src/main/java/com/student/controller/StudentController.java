package com.emp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.emp.dao.EmployeeDao;
import com.emp.model.Employee;

@Controller
public class StudentController {

	@Autowired
	EmployeeDao dao;

	@RequestMapping("/index")
	public String home(Model model) {
		List<Student> list = dao.getStudents();
		model.addAttribute("list", list);
		return "index";
	}

	@RequestMapping("/studentform")
	public String showForm(Model model) {
		model.addAttribute("student", new Student());
		return "add_student";
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public String addStudent(@ModelAttribute("student") Student student) {
		dao.save(emp);
		return "redirect:/index";
	}

}
