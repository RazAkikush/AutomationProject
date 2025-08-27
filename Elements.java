package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class Elements {

        public Elements(WebDriver driver) {
            PageFactory.initElements(driver, this);
        }
        @FindBy(id = "addNewRecordButton")
        public static WebElement addButton;

        @FindBy(id = "firstName")
        public static WebElement firstName;

        @FindBy(id = "lastName")
        public static WebElement lastName;


        @FindBy(id = "userEmail")
        public static WebElement email;

        @FindBy(id = "age")
        public static WebElement age;

        @FindBy(id = "salary")
        public static WebElement salary;

        @FindBy(id = "department")
        public static WebElement department;

        @FindBy(id = "submit")
        public static WebElement submitButton;

        @FindBy(id = "close-fixedban")
        public static WebElement closeFixedban;

        //-------------------------------------------
        @FindBy (id="userName")
        public static WebElement fullName;

        @FindBy(id= "currentAddress")
        public static WebElement currentAddress;

        @FindBy (id ="permanentAddress")
        public static WebElement permanentAddress;

        @FindBy (id = "output")
        public static WebElement outputBox;

        @FindBy (id ="edit-record-1")
        public static WebElement editRecordOne;

        @FindBy (id ="edit-record-2")
        public static WebElement edittRecordTwo;

        @FindBy (id ="delete-record-1")
        public static WebElement deleteRecordOne;

        @FindBy (id ="delete-record-2")
        public static WebElement deleteRecordTwo;


}



