package com.example.soap.ws;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import com.example.soap.ws.stub.Acknowledgement;
import com.example.soap.ws.stub.CustomerRequest;

@Service
public class SoapClient {

    @Autowired
    private WebServiceTemplate webServiceTemplate;

    public Acknowledgement getLoanStatus(CustomerRequest request) {

        return (Acknowledgement) webServiceTemplate.marshalSendAndReceive(
                "http://localhost:8081/ws",
                request
        );
    }
    
    
}