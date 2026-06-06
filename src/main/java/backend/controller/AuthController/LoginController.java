package backend.controller.AuthController;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController implements ILoginController {

    public String Health(){
        return "Login Controller is Working";
    }
}
