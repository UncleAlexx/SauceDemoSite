package saucedemoSiteTests.services;

import com.github.javafaker.Faker;
import saucedemoSiteTests.interfaces.IInvalidPostalCode;
import saucedemoSiteTests.interfaces.IInvalidPostalCodeContainer;

import java.util.Locale;

public abstract class InvalidUserBase implements IInvalidPostalCodeContainer {
    public final static String DIGIT_PATTERN = "#";

    protected Faker faker;

    public InvalidUserBase(Faker faker) {
        this.faker = faker;
    }
    protected void setFaker(Locale locale){
        faker = new Faker(locale);
    }

    @Override
    public IInvalidPostalCode postalCodeWith(){
        return new InvalidPostalCodeBase();
    }

    private class InvalidPostalCodeBase implements IInvalidPostalCode{

        public final static String POSTAL_CODE_WITH_LETTER_PATTERN = "#####?";
        public final static String POSTAL_CODE_WITH_SPECIAL_CHAR_PATTERN = "[!\"#$%&'()*+,\\-./:;<=>?@\\[\\\\\\]^_`{|}~]{1}[0-9]{5}";

         @Override
        public String length(int length) {
            return faker.numerify(DIGIT_PATTERN.repeat(length));
        }

        @Override
        public String letter() {
            return faker.bothify(POSTAL_CODE_WITH_LETTER_PATTERN);
        }

        @Override
        public String specialChar() {
            return faker.regexify(POSTAL_CODE_WITH_SPECIAL_CHAR_PATTERN);
        }
    }
}
