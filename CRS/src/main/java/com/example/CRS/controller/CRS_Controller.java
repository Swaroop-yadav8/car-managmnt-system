package com.example.CRS.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CRS.entity.CRS_Entity;
import com.example.CRS.service.CRS_Service;

@RestController
@RequestMapping("/api/Recording")
public class CRS_Controller {
private final CRS_Service crs_Service;
public CRS_Controller(CRS_Service crs_Service) {
	this.crs_Service=crs_Service;
}
@PostMapping 
public CRS_Entity createCrs(@RequestBody CRS_Entity crs_Entity) {
	return crs_Service.saveCrs(crs_Entity);
}
@GetMapping("/{id}")
public CRS_Entity getCrsById(@PathVariable Long id) {
	return crs_Service.getCrsById(id);
}
@PutMapping("/{id}")
public CRS_Entity updateCrs(@PathVariable Long id,@RequestBody CRS_Entity crs_Entity) {
	return crs_Service.updateCrs(id,crs_Entity);
}
@DeleteMapping("/{id}")
public void deleteCrs(@PathVariable Long id) {
	crs_Service.deleteCrs(id);
}
}
