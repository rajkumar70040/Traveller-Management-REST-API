package com.nit.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="REST_TRAVELEER")
@Data
@NoArgsConstructor
@RequiredArgsConstructor

public class TravellerEntity {

	@Id
	@SequenceGenerator(name = "gen1",sequenceName = "TID_SEQ",initialValue=100,allocationSize=1)
	@GeneratedValue(generator = "gen1" ,strategy = GenerationType.SEQUENCE)
	private Integer tid;
	@Column(length=30)
	@NonNull
	private String name;
	@Column(length=30)
	@NonNull
	private String country;
	@NonNull
	private Long mobileno;
	@NonNull
	private LocalDate dob;
	@Column(length=30)
	@NonNull
	private String currentLocation;
	@Column(length=30)
	@NonNull
	private String headingTo;

	@Column(name = "COUNTRY_NAME")
	@ElementCollection
	@CollectionTable( name = "TRAVELLER_VISITED_COUNTRIES",  //table name for the collection
	                     joinColumns = @JoinColumn(name = "TRAVELEER_ID",referencedColumnName = "tid"))
	
	@NonNull
	private List<String> visistedCountries;
	
	//metadata properties
	@Version
	private Integer updateCount;
	@CreationTimestamp
	private LocalDateTime registeredOn;
	@UpdateTimestamp
	private LocalDateTime lastUpdatedOn;
	//private String active_SW;
	@Column(length=30)
	private String createBy;
	@Column(length=30)
	private String updatedBy;
	
	
	
	
	

}
