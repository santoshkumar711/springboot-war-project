package com.ninja.springboot_war_project;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
@RequestMapping("/test")
public String test () {
	return " this is war project deployment local successfull by jenkins  ";
}
}
