package Credential;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CredentialTest {

    @Test
    public void testValidLogin() {
        Assert.assertEquals(
            Credential.validate("admin", "admin123"),
            "Login Successful"
        );
    }

    @Test
    public void testWrongPassword() {
        Assert.assertEquals(
            Credential.validate("admin", "wrongpass"),
            "Login Failed"
        );
    }

    @Test
    public void testWrongUsername() {
        Assert.assertEquals(
            Credential.validate("user", "admin123"),
            "Login Failed"
        );
    }

    @Test
    public void testNullUsername() {
        Assert.assertEquals(
            Credential.validate(null, "admin123"),
            "Invalid Input"
        );
    }

    @Test
    public void testNullPassword() {
        Assert.assertEquals(
            Credential.validate("admin", null),
            "Invalid Input"
        );
    }
}
