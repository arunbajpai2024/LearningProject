package lldd.designpatterns.template;

public class TestTemplate {
    public static void main(String[] args) {

    }
}

abstract class Authenticator {

    // final so that subclass cannot modify the order
    final UserInfo authenticate(IncomingRequest request) {

        validateRequest(request);
        AuthenticationResult result = doAuthenticate(request);
        UserInfo userInfo = fetchUser(result);
        createSession(result);
        return userInfo;
    }

    abstract AuthenticationResult doAuthenticate(IncomingRequest request);

    void validateRequest(IncomingRequest request) {

    }

    UserInfo fetchUser(AuthenticationResult result) {
        return null;
    }

    void createSession(AuthenticationResult result) {

    }

    void audit(AuthenticationResult result) {

    }
}

class UserInfo {

}

class AuthenticationResult {

}

class IncomingRequest {

}
