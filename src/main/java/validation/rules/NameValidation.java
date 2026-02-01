package validation.rules;

import domain.User;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Component;
import validation.chain.ValidationHandler;

@Component
public class NameValidation extends ValidationHandler {
    @Override
    protected void check(User user) {
        if(user.getName() == null || !user.getName().matches("\\p{L}+"))
        {
            throw new ValidationException("Nome deve conter apenas letras");
        }
    }
}
