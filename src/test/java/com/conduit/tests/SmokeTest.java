package com.conduit.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SmokeTest extends BaseTest{

    @Test
    public void homePageTitleIsCorrect(){
        page.navigate("https://conduit.bondaracademy.com");
        Assertions.assertEquals("Conduit | Practice Test Automation", page.title());
    }
}
