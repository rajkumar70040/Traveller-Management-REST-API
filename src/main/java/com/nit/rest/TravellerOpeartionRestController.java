package com.nit.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.service.ITravellerMgmtService;
import com.nit.vo.TravellerVO;

@RestController
@RequestMapping("/traveller-api")
public class TravellerOpeartionRestController {
	
	@Autowired
	private ITravellerMgmtService travellerSevice;
	
	@PostMapping("/save")
	public ResponseEntity<String> registerTraveller(@RequestBody TravellerVO vo){
		try {
			//use service
			String msg=travellerSevice.registerTraveller(vo);
			return new ResponseEntity<String>(msg, HttpStatus.CREATED);
		}
		catch(Exception e)
		{
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	@PostMapping("/save-group")
	public ResponseEntity<String> registerGroupTraveller(@RequestBody List<TravellerVO> listVo){
		try {
			//use service
			String msg=travellerSevice.registerGroupTravellers(listVo);
			return new ResponseEntity<String>(msg, HttpStatus.CREATED);
		}
		catch(Exception e)
		{
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/findAll")
	public ResponseEntity<?> displayAllTravellers(){
		//use service
		try {
		List<TravellerVO> listVO = travellerSevice.showAllTravellers();
		return new ResponseEntity<List<TravellerVO>>(listVO,HttpStatus.OK);
		}
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
		
	}
	
	@GetMapping("/find/{id}")
	public ResponseEntity<Object> showTravellerById(@PathVariable Integer id){
		try {
		//use service
		
		TravellerVO vo=travellerSevice.showTravellerById(id);
		return new ResponseEntity<Object>(vo,HttpStatus.OK);
		}
		catch(Exception e) {
			return new  ResponseEntity<Object>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	@GetMapping("/find/{country1}/{country2}/{country3}")
	public ResponseEntity<List<TravellerVO>> showTravellerById(@PathVariable String country1,
			                                             @PathVariable String country2,
			                                             @PathVariable String country3){
		
		//use service
		List<TravellerVO> listVO=travellerSevice.showTravellerByCountries(List.of( country2, country3));
		return new ResponseEntity<List<TravellerVO>>(listVO,HttpStatus.OK);
		
	}
	
	@PatchMapping("/update/{currentLocation}/{headingTo}")
	public ResponseEntity<String> updateHeadingToByCurrentLocation(@PathVariable String currentLocation ,@PathVariable String headingTo){
		//use service
		String msg=travellerSevice.updateHeadingToByCurrentLocation(currentLocation, headingTo);
		return new ResponseEntity<String>(msg,HttpStatus.OK);
		
	}
	
	@PutMapping("/update")
	public ResponseEntity<String> modifyTraveller(@RequestBody TravellerVO vo){
		//use service
		String msg=travellerSevice.updateTraveller(vo);
		return new ResponseEntity<String>(msg , HttpStatus.OK);
		
		
	}
	
	@DeleteMapping("/remove/{id}")
	public ResponseEntity<String> removeTravellerById(@PathVariable int id){
		//use service
		String msg=travellerSevice.deleteTravellerById(id);
		return new ResponseEntity<String>(msg,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/removeAll/{countries}")
	public ResponseEntity<String> removeTravellerByCountries(@PathVariable List<String> countries){
		//use service
		String msg=travellerSevice.deleteTravellersByCountries(countries);
		return new ResponseEntity<String>(msg,HttpStatus.OK);
		
	}

}
