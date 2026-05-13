package com.itgreenhand;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.itgreenhand.mapper")
public class AiFinflowApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiFinflowApplication.class, args);
    }

}
