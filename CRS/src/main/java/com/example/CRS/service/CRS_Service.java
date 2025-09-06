package com.example.CRS.service;


import java.util.List;

import com.example.CRS.entity.CRS_Entity;

public interface CRS_Service {
CRS_Entity saveCrs(CRS_Entity crs_Entity);
List<CRS_Entity>getCrs();
CRS_Entity getCrsById(Long id);
CRS_Entity updateCrs(Long id,CRS_Entity crs_Entity);
void deleteCrs(Long id);
}
