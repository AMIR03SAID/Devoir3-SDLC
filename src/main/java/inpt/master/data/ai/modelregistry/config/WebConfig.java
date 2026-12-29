package inpt.master.data.ai.modelregistry.config;

import inpt.master.data.ai.modelregistry.web.ApiLocaleResolver;
import inpt.master.data.ai.modelregistry.web.ApiVersionInterceptor;
import inpt.master.data.ai.modelregistry.web.TextExportConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.filter.ShallowEtagHeaderFilter;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    /** Clients autorisés (CORS), configurables : app.cors.allowed-origins (liste séparée par des virgules). */
    @Value("${app.cors.allowed-origins:http://localhost:3000,http://localhost:5173}")
    private String[] allowedOrigins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("Content-Type", "Accept", "Accept-Language", "Accept-Encoding", "X-API-Version", "If-None-Match")
                .exposedHeaders("ETag", "Link", "Content-Language", "X-API-Version", "Cache-Control")
                .maxAge(3600);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new ApiVersionInterceptor()).addPathPatterns("/api/**");
    }

    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.add(new TextExportConverter());
    }

    @Bean
    public LocaleResolver localeResolver() {
        return new ApiLocaleResolver();
    }

    /** ETag (faible) calculé sur le corps : permet les requêtes conditionnelles If-None-Match -> 304. */
    @Bean
    public ShallowEtagHeaderFilter shallowEtagHeaderFilter() {
        ShallowEtagHeaderFilter filter = new ShallowEtagHeaderFilter();
        filter.setWriteWeakETag(true);
        return filter;
    }
}
