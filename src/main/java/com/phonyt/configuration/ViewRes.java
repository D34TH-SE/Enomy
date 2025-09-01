package com.phonyt.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;


@EnableWebMvc
@Configuration
@ComponentScan("com.phonyt")

public class ViewRes implements WebMvcConfigurer{ 
	
	@Bean(name = "viewResolver")
	public InternalResourceViewResolver getViewResolver() {
		InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
		viewResolver.setPrefix("/WEB-INF/forView/");
		viewResolver.setSuffix(".jsp");
		return viewResolver;
	}

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) 
	{
		// TODO Auto-generated method stub
		registry.addResourceHandler("/css/**")
			.addResourceLocations("/WEB-INF/resources/css/");
		registry.addResourceHandler("/js/**")
			.addResourceLocations("/WEB-INF/resources/js/");
		registry.addResourceHandler("/img/**")
		.addResourceLocations("/WEB-INF/resources/img/");
		registry.addResourceHandler("/lib/**")
		.addResourceLocations("/WEB-INF/resources/lib/");
		registry.addResourceHandler("/scss/**")
		.addResourceLocations("/WEB-INF/resources/scss/");
		
	}
	
	
}
