package com.nit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nit.entity.TravellerEntity;

import jakarta.transaction.Transactional;

public interface ITravellerRepository extends JpaRepository<TravellerEntity, Integer> {
	
	@Query("select distinct te from TravellerEntity te inner join te.visistedCountries vc  where vc in  :countries order by te.name")
	public List<TravellerEntity> fetchTravellerByCountries(List<String> countries);
	public List<TravellerEntity> findByCurrentLocation(String location);
	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM TRAVELLER_VISITED_COUNTRIES WHERE COUNTRY_NAME IN (:countries)", nativeQuery = true)
	public int deleteTravellerByCountries(@Param("countries") List<String> countries);

	
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM REST_TRAVELEER WHERE tid NOT IN (SELECT TRAVELEER_ID FROM TRAVELLER_VISITED_COUNTRIES)", nativeQuery = true)
	public int deleteOrphanTravellers();



}
