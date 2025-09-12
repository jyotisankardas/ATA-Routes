package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Routedto;
import com.example.demo.service.RouteService;

/**
 * @author jyotisda
 * 
 */

@RestController
@RequestMapping("/route")
public class RouteController {
	
	@Autowired
	private RouteService routeservice;

	/**
	 * @author jyotisda
	 * @apiNote : Add Route
	 */
	@PostMapping("/create")
	@PreAuthorize("hasAuthority('Administrator')")
	public ResponseEntity<Routedto> createRoute(@RequestBody Routedto routedto){
		Routedto route = routeservice.createRoute(routedto);
		
		return new ResponseEntity<Routedto>(route,HttpStatus.CREATED);
	}
	
	/**
	 * @author jyotisda
	 * @apiNote : Delete Route by id
	 */
	@DeleteMapping("/delete")
	@PreAuthorize("hasAuthority('Administrator')")
	public ResponseEntity<String> deleteRoute(@RequestParam("rid") Long routeid){
		String deleteRoute = routeservice.deleteRoute(routeid);
		
		return new ResponseEntity<String>(deleteRoute,HttpStatus.OK);
	}
	
	
	/**
	 * @author jyotisda
	 * @apiNote : View All Route 
	 */
	
	@GetMapping("/getAll")
	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
	public ResponseEntity<List<Routedto>> getAllRoute(){
		List<Routedto> allRoute = routeservice.getAllRoute();
		
		return new ResponseEntity<List<Routedto>>(allRoute,HttpStatus.OK);
	}
	/**
	 * @author jyotisda
	 * @apiNote : View  Route by id
	 */
	
	@GetMapping("/getroute/{bookingId}")//here bookingid is userid
	@PreAuthorize("hasAuthority('customer') or hasAuthority('Administrator')")
	public ResponseEntity<Routedto> getroute(@PathVariable("bookingId")Long bookingId){
		Routedto getroute = routeservice.getroute(bookingId);
		return new ResponseEntity<Routedto>(getroute,HttpStatus.OK);
	}
	
	
	/**
	 * @author jyotisda
	 * @apiNote : Modify Route
	 */
	@PutMapping("/update")
	@PreAuthorize("hasAuthority('Administrator')")
	public ResponseEntity<Routedto>updateRoute(@RequestParam("id") Long routeid,@RequestBody Routedto routedto){
		Routedto updateRoute = routeservice.updateRoute(routeid,routedto);
		return new ResponseEntity<Routedto>(updateRoute,HttpStatus.OK);
	}

	
	
	
	
	
	
	
	
	
}
