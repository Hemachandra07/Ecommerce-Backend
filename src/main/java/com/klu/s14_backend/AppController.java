package com.klu.s14_backend;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class AppController {
	
	@Autowired
	Service obj;
	
	Cyptography cryp = new Cyptography();
	
	@GetMapping("/home")
	public String fun1() {
		return "welcome to backend";
	}
	
	@PostMapping("/user")
	public String fun2(@RequestBody User user) {
		System.out.println(user);
		user.setPassword(cryp.encryptData(user.getPassword()));
		System.out.println(user);
		return obj.insertData(user);
	}
	
	@PostMapping("/electronics")
	public String fun3(@RequestBody Electronics electronics) {
		return obj.insertElectronics(electronics);
	}
	
	@GetMapping("/electronics")
	public List<Electronics> fun4(){
		return obj.retrieveElectronics();
	}
	
	@PostMapping("/vegetables")
	public String fun5(@RequestBody Vegetables vegetables) {
		return obj.insertVegetables(vegetables);
	}
	
	@GetMapping("/vegetables")
	public List<Vegetables> fun6(){
		return obj.retrieveVegetables();
	}
	
	@PostMapping("/grossories")
	public String fun7(@RequestBody Grossories grossories) {
		return obj.insertGrossories(grossories);
	}
	
	@GetMapping("/grossories")
	public List<Grossories> fun8(){
		return obj.retrieveGrossories();
	}
	
	@PostMapping("/check")
	public User fun9(@RequestBody User user) {
		return obj.loginCheck(user);
	}
	
	@PostMapping("/product/e")
	public String fun10(@RequestBody Electronics electronics) {
		return obj.insertElectronics(electronics);
	}
	@PostMapping("/product/v")
	public String fun11(@RequestBody Vegetables vegetables) {
		return obj.insertVegetables(vegetables);
		
	}
	@PostMapping("/product/g")
	public String fun12(@RequestBody Grossories  grossories ) {
		return obj.insertGrossories( grossories);
		
	}
	
	@PutMapping("/product/e")
	public String fun13(@RequestBody Electronics electronics) {
		return obj.updateElectronics(electronics);
		
	}
	@PutMapping("/product/v")
	public String fun14(@RequestBody Vegetables vegetables) {
		return obj.updateVegetables(vegetables);
		
	}
	@PutMapping("/product/g")
	public String fun15(@RequestBody Grossories  grossories) {
		return obj.updateGrossories(grossories);
		
	}
	
	@DeleteMapping("/product/e")
	public String fun16(@RequestParam("pid" ) int pid) {
		return obj.deleteElectronics(pid);
		
	}
	@DeleteMapping("/product/v")
	public String fun17(@RequestParam("pid") int pid) {
		return obj.deleteVegetables(pid);
		
	}
	@DeleteMapping("/product/g")
	public String fun18(@RequestParam("pid") int pid) {
		return obj.deleteGrossories(pid);
		
	}
}