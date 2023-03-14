package com.banqtech.config.core;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.resource.PathResourceResolver;

import java.io.IOException;

@Configuration
@EnableWebMvc
public class StaticResourceConfiguration implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addRedirectViewController("/", "index.html");
    }
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("*");
    }
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
      // All resources go to where they should go
      registry
        .addResourceHandler("/**/*.css", "/**/*.html", "/**/*.js", "/**/*.jsx", "/**/*.jpg","/**/*.svg","/**/*.png", "/**/*.ttf", "/**/*.woff","/**/*.mp4","/**/*.mp3", "/**/*.woff2")
        .setCachePeriod(Integer.MAX_VALUE)
        .addResourceLocations("classpath:/public/","classpath:/static/");

      registry.addResourceHandler("/", "/**")
        .setCachePeriod(Integer.MAX_VALUE)
        .addResourceLocations("classpath:/public/index.html")
        .resourceChain(true)
        .addResolver(new PathResourceResolver() {
          @Override
          protected Resource getResource(String resourcePath, Resource location) throws IOException {
            if (resourcePath.startsWith("/") || resourcePath.startsWith("/".substring(1))) {
              return null;
            }
            return location.exists() && location.isReadable() ? location : null;

          }
        });
    }


    

}