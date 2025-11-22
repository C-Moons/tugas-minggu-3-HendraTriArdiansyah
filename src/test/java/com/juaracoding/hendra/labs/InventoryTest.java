package com.juaracoding.hendra.labs;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.juaracoding.hendra.labs.pages.InventoryPage;
import com.juaracoding.hendra.labs.pages.LoginPage;

public class InventoryTest extends BaseTest {
    private InventoryPage inventoryPage;
    private LoginPage loginPage;

    @Test(priority = 1)
    @Parameters({ "username", "password" })
    public void addSingleProductTest(String username, String password) {
        preTestLogin(username, password);

        inventoryPage = new InventoryPage(driver);
        inventoryPage.getHeaderComponent()
                .setButtonAddToChart("//button[@data-test='add-to-cart-sauce-labs-backpack']");
        inventoryPage.getHeaderComponent().setButtonRemoveChart("//button[@data-test='remove-sauce-labs-backpack']");
        inventoryPage.getHeaderComponent().clickButtonAddToChart();

        Assert.assertFalse(inventoryPage.getHeaderComponent().isVisibleButtonAddToChart());
        Assert.assertTrue(inventoryPage.getHeaderComponent().isVisibleButtonRemoveToChart());

        Assert.assertEquals(inventoryPage.getHeaderComponent().getTotalChart(), 1);
    }
}
