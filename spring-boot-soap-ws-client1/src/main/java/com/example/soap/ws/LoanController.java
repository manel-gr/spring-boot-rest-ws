package com.example.soap.ws;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.soap.ws.stub.Acknowledgement;
import com.example.soap.ws.stub.CustomerRequest;

@RestController
public class LoanController {

    @Autowired
    private SoapClient soapClient;

    @PostMapping("/getLoanStatus")
    public Acknowledgement getLoanStatus(@RequestBody CustomerRequest request) {
        return soapClient.getLoanStatus(request);
    }
}