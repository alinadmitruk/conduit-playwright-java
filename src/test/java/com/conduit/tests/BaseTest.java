package com.conduit.tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {
    Playwright playwright;
    Browser browser;
    Page page;


    @BeforeEach
    public void setUp(){
        playwright=Playwright.create();
            browser=playwright.chromium().launch();
            page=browser.newPage();
    }

    @AfterEach
    public void tearDown(){
        page.close();
        browser.close();
        playwright.close();
    }
}
