package com.example.demo.convotor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.demo.dto.Routedto;
import com.example.demo.entity.RouteEntity;

@Service
public class RouteMapper {
	
	private final ModelMapper mapper;
	
	public RouteMapper() {
		this.mapper = new ModelMapper();
		
	}
	
	
	public RouteEntity convertEntity(Routedto routedto) {
		return mapper.map(routedto, RouteEntity.class);
	}
	
	public Routedto convertdto(RouteEntity routeentity) {
		return mapper.map(routeentity, Routedto.class);
	}


}
