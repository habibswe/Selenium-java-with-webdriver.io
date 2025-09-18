package Reports;

import Locator.*;
import org.openqa.selenium.WebDriver;

public class PageObjectManage {
    public static WebDriver driver;

    public Myassistant myassistant;  // ✅ keep class name consistent (capital M)

    // public Smartphones smartphones;
    // public Computers computers;
    // public Solutions solutions;
    // public Pricing pricings;

    public PageObjectManage(WebDriver driver) {
        this.driver = driver;
    }


//     public Smartphones getSmartphones() {
//     smartphones = new Smartphones(driver);
//     return smartphones;
// }

// public Computers getComputers() {
//     computers = new Computers(driver);
//     return computers;
// }

// public Solutions getSolutions() {
//     solutions = new Solutions(driver);
//     return solutions;
// }

public Myassistant getMyassistant() {
    myassistant = new Myassistant(driver);
    return myassistant;
}

}
