package validation.rules;

import domain.User;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Component;
import validation.chain.ValidationHandler;

@Component
public class EmailValidation extends ValidationHandler {
    @Override
    protected void check(User user) {
        if(user.getEmail() == null || !(user.getEmail().contains("@")))
        {
            throw new ValidationException("Formato de email inválido");
        }
    }
}
