package sm.nit.OrderService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
public class OrderService {
@Autowired
RestTemplate restTemplate;
public String doPayment() {
	log.info("OrderService.doPayment() method called");
	String res=restTemplate.getForObject("http://localhost:9090/", String.class);
   return res;
}
}
