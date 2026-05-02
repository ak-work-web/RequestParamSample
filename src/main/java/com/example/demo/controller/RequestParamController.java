package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

//import ch.qos.logback.core.model.Model;
import org.springframework.ui.Model;

@Controller
public class RequestParamController {
	
	//Getかつ[URL:/show]
	@GetMapping("show")
	public String showView() {
		//表示するビュー名
		return "input";
	}
	
	//Getかつ[URL:/result]
	@GetMapping("result")
	public String showResultGet(@RequestParam(value = "val") String val, Model model) {
		//モデルに送られてきた値を設定
		model.addAttribute("value", val);
		//表示するビュー名
		return "output";
	}
	
	//Postかつ[URL:/result]
	@PostMapping("result")
	public String showResultPost(@RequestParam(value = "val") String val, Model model) {
		//モデルに送られてきた値を設定
		model.addAttribute("value", val);
		//表示するビュー名
		return "output";
	}
	
}
