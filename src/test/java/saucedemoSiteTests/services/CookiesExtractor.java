package saucedemoSiteTests.services;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Network;
import org.openqa.selenium.bidi.network.Header;
import saucedemoSiteTests.constants.TimeConstants;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.*;

public class CookiesExtractor {
    private static final String COOKIE_HEADER_NAME = "cookie";
    private static final String COLON = ";";
    private static final String COOKIE_NAME_PATTERN_FORMATTED = "%s=";
    private static final String COOKIE_VALUE_PATTERN = "=.+";
    
    private final String cookieName;

    public CookiesExtractor(String cookieName) {
        this.cookieName = cookieName;
    }

    public Cookie getCookie(){
        return DriverHolder.get().manage().getCookieNamed(cookieName);
    }

    public String getCookieValueInHeader (WebDriver driver, CountDownLatch countDownLatch, String pathName) {

        try (Network network = new Network(driver)) {
            CompletableFuture<String> future = new CompletableFuture<>();

            network.onBeforeRequestSent(details -> {
                String url = details.getRequest().getUrl();
                if (url.endsWith(pathName)) {
                    Optional<Header> cookieHeader = details.getRequest().
                            getHeaders().stream().
                            filter(h -> h.getName().equals(COOKIE_HEADER_NAME)).
                            findAny();
                    if(cookieHeader.isEmpty()){
                        future.cancel(true);
                    }

                    future.complete(cookieHeader.get().getValue().getValue());
                }
            });
            countDownLatch.countDown();
            String cookieHeaderValue = future.get(TimeConstants.DEFAULT_TIMEOUT.getSeconds(), TimeUnit.SECONDS);
            return Arrays.stream(cookieHeaderValue.split(COLON)).
                    filter(cookie -> cookie.startsWith(cookieName.formatted(COOKIE_NAME_PATTERN_FORMATTED))).
                    findFirst().
                    map(concreteCookiePair -> concreteCookiePair.replaceFirst(COOKIE_VALUE_PATTERN,"")).
                    orElseThrow(() -> new NoSuchElementException(cookieName));
        } catch (CancellationException | InterruptedException | ExecutionException | TimeoutException e) {
            return "";
       }
    }
}
