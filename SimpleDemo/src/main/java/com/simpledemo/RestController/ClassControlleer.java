package com.simpledemo.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseBody;
@RestController
public class ClassControlleer {
	@GetMapping("/getName")
   public String getName(@RequestParam(name="user")String name) {
	   System.out.println("My name is harsha");
	return "Hello"+ name ;
	   
   }@GetMapping("/getResults")
	public String getResults(@RequestParam(defaultValue="98") int telugu,
			@RequestParam(defaultValue="78")int hindi, 
			@RequestParam(defaultValue="95") int english, 
			@RequestParam(defaultValue="70") int maths, 
			@RequestParam(defaultValue="92") int science, 
			@RequestParam(defaultValue="89") int social) {
	   int total=telugu+hindi+english+maths+science+social;
		if(telugu>=35&&hindi>=35&&english>=35&&maths>=35&&science>=35&&social>=35) {
			System.out.println("Successfully fassed all subjects and you got total marks:"+total);
			return "Congratulations, You got total marks:"+total;
		}
		else {
		return "Sorry bhai, konni subjects miss ayyayi. Total Marks: " + total + " (Fail)";
	 }
   }
}
