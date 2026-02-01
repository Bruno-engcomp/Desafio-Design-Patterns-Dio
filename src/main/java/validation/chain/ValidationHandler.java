package validation.chain;


import domain.User;

public abstract class ValidationHandler {

    private ValidationHandler next;

    public ValidationHandler setNext  (ValidationHandler next)
    {
        this.next = next;
        return next;
    }

    public void validate(User user)
    {
        //executa a validacao especifica
        check(user);

        // Se existir um proximo, continua a chain
        if (next != null)
        {
            next.validate(user);
        }
    }

    // Cada validacao concreta implementa isso
    protected abstract void check(User user);

}
