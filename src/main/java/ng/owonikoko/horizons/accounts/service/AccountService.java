package ng.owonikoko.horizons.accounts.service;

import ng.owonikoko.horizons.accounts.dto.requset.CreateAccountRequest;
import ng.owonikoko.horizons.accounts.dto.response.CreateAccountResponse;

public interface AccountService {
    CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest);

}
