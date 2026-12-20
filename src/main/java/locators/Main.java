package locators;

public class Main {

    static void main() {
        System.out.println(CssSelectors.allCssLocatorsExist() && PrimitiveSelectors.allPrimitiveLocatorsExist() &&
        XPathSelectors.allXpathLocatorsExist());
    }
}
