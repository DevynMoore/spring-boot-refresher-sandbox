package xyz.oelderoth.springboot.demo.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.filter.UrlHandlerFilter;

@Configuration
public class WebConfig
{
	@Bean
	public FilterRegistrationBean<UrlHandlerFilter> trailingSlashUrlHandlerFilter() {
		var filter = UrlHandlerFilter.trailingSlashHandler("/**")
			.wrapRequest()
			.build();

		var registration = new FilterRegistrationBean<>(filter);
		registration.setOrder(Ordered.HIGHEST_PRECEDENCE);

		return registration;
	}
}
