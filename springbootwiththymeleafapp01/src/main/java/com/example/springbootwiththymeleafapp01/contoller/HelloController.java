package com.example.springbootwiththymeleafapp01.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.springbootwiththymeleafapp01.repo.UserRepo;

@Controller
public class HelloController {

	@Autowired
	UserRepo userRepo;

	@GetMapping("/test")
	public String userInfo(Model model) {
		model.addAttribute("userInfo", userRepo.findAll());
		return "index";
	}

}
