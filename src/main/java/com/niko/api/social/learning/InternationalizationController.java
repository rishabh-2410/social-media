package com.niko.api.social.learning;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InternationalizationController {
	
	
	private MessageSource messageSource;
	
	
	public InternationalizationController(MessageSource messageSource) {
		this.messageSource = messageSource;
		
	}
	
	
	@GetMapping(path= "/international")
	public String testInternationalization()  {
		Locale locale = LocaleContextHolder.getLocale();
		return messageSource.getMessage("good.morning.message", null, "Default Message: ", locale);
		
	}
	
	
	
	

}
