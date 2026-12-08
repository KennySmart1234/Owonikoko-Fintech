package ng.owonikoko.horizons.accounts.service;

import ng.owonikoko.horizons.accounts.dto.requset.CreateAccountRequest;
import ng.owonikoko.horizons.accounts.dto.response.CreateAccountResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


public class AccountServiceTest {

    @Autowired
    private AccountService accountService;

    @Test
    void canCreateAccountSuccessfully() {
        // 1. build account creation request
        CreateAccountRequest createAccountRequest = new CreateAccountRequest();
        createAccountRequest.setPhoneNumber("09877654321");
        createAccountRequest.setPassword("password");


        // 2.  account creation response
        CreateAccountResponse response = accountService.createAccount(createAccountRequest);
        assertThat(response).isNull();
        assertThat(response.accountNumber()).isEqualTo("12345678");
        assertThat(response.message()).isEqualTo("Account created successfully");

    }

}
