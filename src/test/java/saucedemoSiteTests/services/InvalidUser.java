package saucedemoSiteTests.services;

import com.github.javafaker.Faker;
import saucedemoSiteTests.interfaces.IInvalidUser;
import saucedemoSiteTests.views.User;

import java.util.List;
import java.util.Locale;
import java.util.function.Function;


public class InvalidUser extends InvalidUserBase implements IInvalidUser {
    private static final Faker DEFAULT_FAKER = new Faker(Locale.getDefault());

    private final List<User> logins;

    InvalidUser(List<User> logins) {
        super(DEFAULT_FAKER);
        this.logins = List.copyOf(logins);
    }

    public IInvalidUser WithLocale(Locale locale){
        setFaker(locale);
        return this;
    }

    public User user(){
        return getInvalid(x -> x ,
                _ -> new User(login(), password(), firstName(), lastName(), postalCode()));

    }
    public String login(){
        return getInvalid(User::login, x -> x.name().username());
    }

    public String password(){
        return getInvalid(User::password, x -> x.internet().password());
    }

    public String firstName(){
        return getInvalid(User::firstName, x ->x.name().firstName());
    }

    public String postalCode(){
        return getInvalid(User::postalCode, x ->x.numerify(DIGIT_PATTERN.repeat(6)));
    }

    public String lastName(){
        return getInvalid(User::lastName, x -> x.name().lastName());
    }

    private <T2> T2 getInvalid(Function<User, T2> selector, Function<Faker, T2> generator) {
        T2 randomPropertyValue = generator.apply(faker);

        List<T2> existentProperties = logins.stream().map(selector).toList();
        if(existentProperties.contains(randomPropertyValue)){
            return getInvalid(selector, generator);
        }
        return  randomPropertyValue;
    }
}
