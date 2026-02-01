package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import validation.chain.ValidationHandler;
import validation.rules.AgeValidation;
import validation.rules.EmailValidation;
import validation.rules.NameValidation;
import validation.rules.PasswordValidation;

@Configuration
public class ValidationChainConfig {
    @Bean
    public ValidationHandler signUpValidation(){
        ValidationHandler name = new NameValidation();
        ValidationHandler email = new EmailValidation();
        ValidationHandler age = new AgeValidation();
        ValidationHandler password = new PasswordValidation();


        name.setNext(email);
        email.setNext(age);
        age.setNext(password);

        return name;
    }
}
