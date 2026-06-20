package sm.nit.PaymentService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@RestController
public class PaymentController {
@GetMapping
public String payment() {
	log.info("PaymentController.payment() method called");
	return "Payment Done Successfully";
}
}
