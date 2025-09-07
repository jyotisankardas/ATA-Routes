package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.convotor.RouteMapper;
import com.example.demo.dto.Routedto;
import com.example.demo.entity.RouteEntity;
import com.example.demo.repo.RouteRepo;

@Service
public class RouteServiceimpl implements RouteService {
	
	@Autowired
	private RouteRepo routerepo;
	
	@Autowired
	private RouteMapper routemapper;

	@Override
	public Routedto createRoute(Routedto routedto) {
		RouteEntity save = routerepo.save(routemapper.convertEntity(routedto));
		
		return routemapper.convertdto(save);
	}

	@Override
	public String deleteRoute(Long routeid) {
		int count=0;
		if(routerepo.findById(routeid)!=null) {
			routerepo.deleteById(routeid);
			count++;
		}
		return count>0? routeid+" Sucessfully route deleted": routeid+"  route is not deleted";
	}

	@Override
	public List<Routedto> getAllRoute() {
		List<Routedto> routelist=new ArrayList<>();
		Iterable<RouteEntity> all = routerepo.findAll();
		for(RouteEntity routeentity:all) {
			routelist.add(routemapper.convertdto(routeentity));
		}
		return routelist;
	}

	@Override
	public Routedto getroute(Long bookingId) {
		Optional<RouteEntity> routeByBookingID = routerepo.getRouteByBookingID(bookingId);
		return routemapper.convertdto(routeByBookingID.get());
	}

	@Override
	public Routedto updateRoute(Long routeid, Routedto routedto) {
		RouteEntity save=null;
		if(routerepo.findById(routeid)!=null) {
			RouteEntity convertEntity = routemapper.convertEntity(routedto);
			convertEntity.setRouteID(routeid);
			 save = routerepo.save(convertEntity);
		}
		return routemapper.convertdto(save);
	}

}
