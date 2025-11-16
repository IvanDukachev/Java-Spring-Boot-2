package com.example.demo.service;

import com.example.demo.model.Request;
import com.example.demo.model.Systems;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ModifySystemNameRequestService implements ModifyRequestService{
    @Override
    public void modify(Request request) {
        request.setSystemName(Systems.S1);

//        HttpEntity<Request> httpEntity = new HttpEntity<>(request);
//
//        System.out.println(httpEntity);
//
//        new RestTemplate().exchange("http://localhost:8084/feedback",
//                HttpMethod.POST,
//                httpEntity,
//                new ParameterizedTypeReference<>() {
//                });
    }
}
