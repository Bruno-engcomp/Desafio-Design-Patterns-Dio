package validation.rules;

import domain.User;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Component;
import validation.chain.ValidationHandler;

@Component
public class PasswordValidation extends ValidationHandler {
    @Override
    protected void check(User user) {
        if(user.getPassword() == null || user.getPassword().length() < 8)
        {
            throw new ValidationException("Senha invalida");
        }
    }
}
