package lldd.designpatterns.state;

import java.util.HashMap;
import java.util.Map;

public class TestVendingMachine {

    public static void main(String[] args) {

    }
}

class VendingMachine {
    int currentBalance;
    Product selectedProduct;
    MachineState currentState = IdleState.INSTANCE;

    void insertCoin() {
        this.currentState.insertCoin(this, COIN.TEN);
    }

    void selectProduct() {
        this.currentState.selectProduct(this, "soap");
    }

    void cancel() {
        this.currentState.cancel(this);
    }
}

class Inventory {
    Map<String , Integer> stockMap = new HashMap<>();
    Map<String, Product> productMap = new HashMap<>();

}

interface MachineState {
    void insertCoin(VendingMachine machine, COIN coin);

    void dispense(VendingMachine machine);

    void selectProduct(VendingMachine machine, String productId);

    void cancel(VendingMachine machine);
}

class DispenseState implements MachineState {
    static final DispenseState INSTANCE = new DispenseState();

    @Override
    public void insertCoin(VendingMachine machine, COIN coin) {

    }

    @Override
    public void dispense(VendingMachine machine) {

    }

    @Override
    public void selectProduct(VendingMachine machine, String productId) {

    }

    @Override
    public void cancel(VendingMachine machine) {

    }
}

class HasMoneyState implements MachineState {
    static final HasMoneyState INSTANCE = new HasMoneyState();

    @Override
    public void insertCoin(VendingMachine machine, COIN coin) {

    }

    @Override
    public void dispense(VendingMachine machine) {

    }

    @Override
    public void selectProduct(VendingMachine machine, String productId) {

    }

    @Override
    public void cancel(VendingMachine machine) {

    }
}

class IdleState implements MachineState {
    static final IdleState INSTANCE = new IdleState();

    @Override
    public void insertCoin(VendingMachine machine, COIN coin) {

    }

    @Override
    public void dispense(VendingMachine machine) {

    }

    @Override
    public void selectProduct(VendingMachine machine, String productId) {

    }

    @Override
    public void cancel(VendingMachine machine) {

    }
}

enum COIN {
    ONE(1), FIVE(5), TEN(10);
    private int value;

    COIN(int value) {
        this.value = value;
    }

    int getValue() {
        return value;
    }
}
