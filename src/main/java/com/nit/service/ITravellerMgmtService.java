package com.nit.service;

import java.util.List;

import com.nit.vo.TravellerVO;

public interface ITravellerMgmtService {
   
	public String registerTraveller(TravellerVO vo);
    
    public String registerGroupTravellers(List<TravellerVO>listVO);
    
    public List<TravellerVO> showAllTravellers();
    
    public TravellerVO showTravellerById(int id);
    
    public List<TravellerVO> showTravellerByCountries(List<String>contries);
    
    public String updateHeadingToByCurrentLocation(String currentLocation , String newDestination);
    
    public String updateTraveller(TravellerVO vo );
    
    public String deleteTravellerById(int id);
    
	public String deleteTravellersByCountries(List<String> countries);
    

}
