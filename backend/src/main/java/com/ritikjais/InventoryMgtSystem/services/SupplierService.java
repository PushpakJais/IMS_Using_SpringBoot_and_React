package com.ritikjais.InventoryMgtSystem.services;

import com.ritikjais.InventoryMgtSystem.dtos.Response;
import com.ritikjais.InventoryMgtSystem.dtos.SupplierDTO;

public interface SupplierService {

    Response addSupplier(SupplierDTO supplierDTO);

    Response updateSupplier(Long id, SupplierDTO supplierDTO);

    Response getAllSupplier();

    Response getSupplierById(Long id);

    Response deleteSupplier(Long id);

}
