package com.example.demo.service;

import com.example.demo.model.Request;
import com.example.demo.model.Systems;
import org.springframework.context.annotation.Primary;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Primary
@Service
public class ModifySourceRequestService implements ModifyRequestService{
    @Override
    public void modify(Request request) {
        request.setSource("Service 1");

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
