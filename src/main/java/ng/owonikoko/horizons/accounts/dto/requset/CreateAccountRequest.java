package ng.owonikoko.horizons.accounts.dto.requset;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class CreateAccountRequest {

    private String phoneNumber;
    private String password;
}
