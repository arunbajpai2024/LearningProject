package lldd.designpatterns.chain;

import com.sun.nio.sctp.HandlerResult;

public class TestChain {

    public static void main(String[] args) {
        RequestHandler handler = new RateLimiterHandler();
        handler.setNext(new AuthroizationHandler()).setNext(new AuthenticationHandler());
    }
}


abstract class RequestHandler {
    RequestHandler next;

    RequestHandler setNext(RequestHandler next) {
        this.next = next;
        return next;
    }

    abstract void handle(IncomingRequest request);
}

class RateLimiterHandler extends RequestHandler {

    @Override
    void handle(IncomingRequest request) {

    }
}

class AuthroizationHandler extends RequestHandler {

    @Override
    void handle(IncomingRequest request) {

    }
}

class AuthenticationHandler extends RequestHandler {

    @Override
    void handle(IncomingRequest request) {

    }
}

class IncomingRequest {

}