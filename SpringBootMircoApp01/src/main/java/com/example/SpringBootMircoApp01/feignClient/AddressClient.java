package com.example.SpringBootMircoApp01.feignClient;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="addressService" ,url="http://localhost:8080",path="/addressService")
public class AddressClient  {
	
	@GetMapping("/address/{id}")
	public ResponseEntity<AddressResponse> getAddressByEmployeeId(@Pathvariable("id") int id);

}
