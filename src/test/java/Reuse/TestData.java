package Reuse;

import org.testng.annotations.DataProvider;

public class TestData
{
    @DataProvider(name = "loginData")
    public Object[][] loginData()
    {
        return new Object[][] {
                {"visual_user","secret_sauce"},
                {"ztandard_user","secret_sauce"},
                {"visual_usezr","secret_sauce"},
                {"standard_user","secret_sauce"},
                {" ","secret_sauce"},{"standard_user","  "}
        };
    }


}
