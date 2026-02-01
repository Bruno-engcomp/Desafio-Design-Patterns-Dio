package application;

import domain.User;
import org.springframework.stereotype.Service;
import validation.chain.ValidationHandler;

@Service
public class SingUpService {

    private final ValidationHandler validationChain;

    public SingUpService(ValidationHandler validationChain)
    {
        this.validationChain = validationChain;
    }

    public void approve (User user)
    {
        validationChain.validate(user);
    }

}
