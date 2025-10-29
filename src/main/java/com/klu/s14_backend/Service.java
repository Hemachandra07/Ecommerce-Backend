package com.klu.s14_backend;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

@org.springframework.stereotype.Service
public class Service {
	
	@Autowired
	UserRepo repo1;
	
	@Autowired
	ElectronicsRepo repo2;
	
	@Autowired
	VegetablesRepo repo3;
	
	@Autowired
	GrossoriesRepo repo4;
	
	public String insertData(User user) {
		System.out.println(user);
		repo1.save(user);
		return "Inserted Suuessfully";
	}
	
	public String insertElectronics(Electronics electronics) {
		repo2.save(electronics);
		return "Inserted Suuessfully";
	}
	
	public List<Electronics> retrieveElectronics(){
		return repo2.findAll();
	}
	
	public String insertVegetables(Vegetables vegetables) {
		repo3.save(vegetables);
		return "Inserted Suuessfully";
	}
	
	public List<Vegetables> retrieveVegetables(){
		return repo3.findAll();
	}
	
	public String insertGrossories(Grossories grossories) {
		repo4.save(grossories);
		return "Inserted Suuessfully";
	}
	
	public List<Grossories> retrieveGrossories(){
		return repo4.findAll();
	}

	public User loginCheck(User user) {
		User user2 = repo1.findByEmail(user.getEmail());
		if(user2 == null) {
			return user;
		}
		else {
			if(new Cyptography().decryptData(user2.getPassword()).equals(user.getPassword())) {
				return user2;
			}
			else {
				return user;
			}
		}
	}

	public String updateElectronics(Electronics electronics) {
		repo2.save(electronics);
		
		return "Updated";
	}

	public String updateVegetables(Vegetables vegetables) {
		repo3.save(vegetables);
		return "Updated";
	}

	public String updateGrossories(Grossories grossories) {
		repo4.save(grossories);
		return "Updated";
	}

	public String deleteElectronics(int pid) {
		if(repo2.findById(pid).get()!=null) {
		repo2.deleteById(pid);
		
		return "Deleted";
		}else {
			return"Element Not Present";
		}
	}

	public String deleteVegetables(int pid) {
		if(repo3.findById(pid).get()!=null) {
			repo3.deleteById(pid);
			
			return "Deleted";
			}else {
				return"Element Not Present";
			}
	}

	public String deleteGrossories(int pid) {
		if(repo4.findById(pid).get()!=null) {
			repo4.deleteById(pid);
			
			return "Deleted";
			}else {
				return"Element Not Present";
			}
	}

}
