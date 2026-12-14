package pt.estsetubal.atad.lab9;

class DequeArrayTest extends DequeContractTest {

    @Override
    protected Deque<Integer> newDeque() {
        return new DequeArray<>();
    }
}
