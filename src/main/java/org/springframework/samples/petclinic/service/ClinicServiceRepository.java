package org.springframework.samples.petclinic.service;

import org.springframework.data.repository.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

public interface ClinicServiceRepository extends Repository<ClinicService, Integer> {

	@Transactional(readOnly = true)
	Collection<ClinicService> findAll();

	@Transactional(readOnly = true)
	ClinicService findById(Integer id);

	void save(ClinicService clinicService);

}
