package org.springframework.samples.petclinic.service;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Collection;

@Controller
public class ClinicServiceController {

	private final ClinicServiceRepository clinicServices;

	public ClinicServiceController(ClinicServiceRepository clinicServices) {
		this.clinicServices = clinicServices;
	}

	@GetMapping("/services")
	public String showServiceList(Model model) {
		Collection<ClinicService> services = this.clinicServices.findAll();
		model.addAttribute("services", services);
		return "services/serviceList";
	}

	@GetMapping("/services/{serviceId}")
	public String showService(@PathVariable("serviceId") int serviceId, Model model) {
		ClinicService service = this.clinicServices.findById(serviceId);
		model.addAttribute("service", service);
		return "services/serviceDetails";
	}

	@PostMapping("/services/{serviceId}/book")
	public String initiateBooking(@PathVariable("serviceId") int serviceId, jakarta.servlet.http.HttpSession session) {
		session.setAttribute("bookedServiceId", serviceId);
		return "redirect:/owners/find";
	}

}
