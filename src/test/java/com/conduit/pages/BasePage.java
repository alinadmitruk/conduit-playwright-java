package com.conduit.pages;

import com.microsoft.playwright.Page;

public class BasePage {
    Page page;
    BasePage(Page page){
        this.page=page;
    }
    public void navigate(String url){
        page.navigate(url);
    }
}
