package com.juaracoding.hendra.labs.pages;

import org.openqa.selenium.WebDriver;

import com.juaracoding.hendra.labs.pages.components.HeaderComponent;

public class InventoryPage extends  BasePage {
    private HeaderComponent headerComponent;
    
    public InventoryPage(WebDriver driver){
        super(driver);
        headerComponent = new HeaderComponent(driver);
    }

    public HeaderComponent getHeaderComponent(){
        return headerComponent;
    }
    public String getPathURL() {
        String[] path = driver.getCurrentUrl().split("/");
        return "/" + path[path.length - 1];
    }
}

