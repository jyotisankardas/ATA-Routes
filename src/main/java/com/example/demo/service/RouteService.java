package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.Routedto;

public interface RouteService {
	
	
	public Routedto createRoute(Routedto routedto);
	
	public String deleteRoute( Long routeid);
	
	public List<Routedto> getAllRoute();
	
	public Routedto getroute(Long bookingId);
	
	public Routedto updateRoute(Long routeid, Routedto routedto);

}
