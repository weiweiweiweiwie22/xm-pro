package com.weiwei.xmservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.weiwei.xmservice.mapper")
@SpringBootApplication
public class XmServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(XmServiceApplication.class, args);
	}

}
