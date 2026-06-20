package sm.nit.OrderService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import sm.nit.OrderService.service.OrderService;
@Slf4j
@RestController
public class OrderController {
	@Autowired
	OrderService orderService;
@GetMapping
public String order() {
	log.info("OrderController.order() method called");
	return orderService.doPayment();
}
}
