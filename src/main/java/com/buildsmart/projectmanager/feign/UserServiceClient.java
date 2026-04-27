package com.buildsmart.projectmanager.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;


@FeignClient(
    name = "user-service",
    url = "${feign.client.user-service.url:http://localhost:8081}",
    configuration = FeignClientConfig.class
)
public interface UserServiceClient {

    @GetMapping("/api/users/{id}")
    Map<String, Object> getUserById(@PathVariable("id") Long id);

    @GetMapping("/api/users/{id}/role")
    Map<String, Object> getUserRole(@PathVariable("id") Long id);
}
