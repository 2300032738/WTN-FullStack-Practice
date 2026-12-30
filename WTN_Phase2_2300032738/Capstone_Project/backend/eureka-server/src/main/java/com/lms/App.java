package com.lms;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication @org.springframework.cloud.netflix.eureka.server.EnableEurekaServer
public class App { public static void main(String[] a) { SpringApplication.run(App.class, a); } }
