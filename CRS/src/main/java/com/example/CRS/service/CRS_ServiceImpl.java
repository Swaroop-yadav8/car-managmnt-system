package com.example.CRS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CRS.entity.CRS_Entity;
import com.example.CRS.repository.CRS_Repository;

@Service
public class CRS_ServiceImpl implements CRS_Service{
@Autowired
private CRS_Repository crs_Repository;
@Override
public CRS_Entity saveCrs(CRS_Entity crs_Entity) {
	return crs_Repository.save(crs_Entity);
}
@Override
public CRS_Entity getCrsById(Long id) {
	return crs_Repository.findById(id)
			.orElseThrow(()->new RuntimeException("No Booking Available"));
}
@Override
public List<CRS_Entity>getCrs(){
	return crs_Repository.findAll();
}
@Override
public CRS_Entity updateCrs(Long id,CRS_Entity crs_Entity) {
	CRS_Entity existingCrs=crs_Repository.findById(id)
			.orElseThrow(()->new RuntimeException("No Booking Available"));
	existingCrs.setAval_Car(crs_Entity.getAval_Car());
	existingCrs.setCustomer(crs_Entity.getBooking());
	existingCrs.setBooking(crs_Entity.getBooking());
	return crs_Repository.save(existingCrs);
}
@Override
public void deleteCrs(Long id) {
	crs_Repository.deleteById(id);
}
}
