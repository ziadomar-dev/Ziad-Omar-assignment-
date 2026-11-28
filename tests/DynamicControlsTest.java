package tests;

import baseTest.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicControlsTest extends BaseTests {
    @Test
    public void removeCheckbox(){
        dynamicControlsPage = heroKuAppMain.goToDynamicControlsPage();
        Assert.assertEquals(dynamicControlsPage.getActualTitleOfPage(), dynamicControlsPage.getExpectedTitleOfPage());
        dynamicControlsPage.clickOnRemoveButton();
        Assert.assertTrue(dynamicControlsPage.isCheckboxRemoved());
        Assert.assertEquals(dynamicControlsPage.getActualMessage(), dynamicControlsPage.getExpectedRemovedMessage());
    }

    @Test
    public void removeAndAddCheckbox(){
        dynamicControlsPage = heroKuAppMain.goToDynamicControlsPage();
        Assert.assertEquals(dynamicControlsPage.getActualTitleOfPage(), dynamicControlsPage.getExpectedTitleOfPage());
        dynamicControlsPage.clickOnCheckbox();
        Assert.assertTrue(dynamicControlsPage.isCheckboxSelected());
        dynamicControlsPage.clickOnRemoveButton();
        Assert.assertTrue(dynamicControlsPage.isCheckboxRemoved());
        Assert.assertEquals(dynamicControlsPage.getActualMessage(), dynamicControlsPage.getExpectedRemovedMessage());
        dynamicControlsPage.clickOnAddButton();
        Assert.assertTrue(dynamicControlsPage.isCheckboxAdded());
        Assert.assertEquals(dynamicControlsPage.getActualMessage(), dynamicControlsPage.getExpectedAddedMessage());
    }

    @Test
    public void enableInput(){
        dynamicControlsPage = heroKuAppMain.goToDynamicControlsPage();
        Assert.assertEquals(dynamicControlsPage.getActualTitleOfPage(), dynamicControlsPage.getExpectedTitleOfPage());
        dynamicControlsPage.clickOnEnableButton();
        Assert.assertTrue(dynamicControlsPage.isInputEnabled());
        Assert.assertEquals(dynamicControlsPage.getActualMessage(), dynamicControlsPage.getExpectedEnabledMessage());
    }

    @Test
    public void writeTextAndDisableInput(){
        dynamicControlsPage = heroKuAppMain.goToDynamicControlsPage();
        Assert.assertEquals(dynamicControlsPage.getActualTitleOfPage(), dynamicControlsPage.getExpectedTitleOfPage());
        dynamicControlsPage.clickOnEnableButton();
        Assert.assertTrue(dynamicControlsPage.isInputEnabled());
        dynamicControlsPage.enterText("Ziad Omar");
        Assert.assertEquals(dynamicControlsPage.getInputValue(), "Ziad Omar");
        dynamicControlsPage.clickOnDisableButton();
        Assert.assertTrue(dynamicControlsPage.isInputDisabled());
        Assert.assertEquals(dynamicControlsPage.getActualMessage(), dynamicControlsPage.getExpectedDisabledMessage());
    }
}
