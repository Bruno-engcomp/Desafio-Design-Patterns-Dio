package validation.rules;

import domain.User;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Component;
import validation.chain.ValidationHandler;
import java.time.LocalDate;

@Component
public class AgeValidation extends ValidationHandler {
    @Override
    protected void check(User user) {


        if(user.getBirthday() == null || user.getBirthday().isAfter(LocalDate.now().minusYears(18)) )
        {
            throw new ValidationException("Usuário deve ser maior de 18 anos");
        }
    }
}
