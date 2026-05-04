package com.rikkie.hcmk24cntt1_tranhoangthanh_005.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.rikkie.hcmk24cntt1_tranhoangthanh_005")
public class AppConfig implements WebMvcConfigurer {

        @Bean
        public SpringResourceTemplateResolver templateResolver() {
                SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
                resolver.setPrefix("/WEB-INF/templates/");
                resolver.setSuffix(".html");
                resolver.setCharacterEncoding("UTF-8");
                return resolver;
        }

        @Bean
        public SpringTemplateEngine templateEngine() {
                SpringTemplateEngine engine = new SpringTemplateEngine();
                engine.setTemplateResolver(templateResolver());
                return engine;
        }

        @Bean
        public ThymeleafViewResolver viewResolver() {
                ThymeleafViewResolver resolver = new ThymeleafViewResolver();
                resolver.setTemplateEngine(templateEngine());
                resolver.setCharacterEncoding("UTF-8");
                return resolver;
        }


}
