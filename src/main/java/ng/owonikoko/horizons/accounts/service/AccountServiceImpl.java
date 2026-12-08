package ng.owonikoko.horizons.accounts.service;

import ng.owonikoko.horizons.accounts.dto.requset.CreateAccountRequest;
import ng.owonikoko.horizons.accounts.dto.response.CreateAccountResponse;
import ng.owonikoko.horizons.accounts.model.Account;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {

    @Override
    public CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest) {
        Account account;
        return null;
    }
}
