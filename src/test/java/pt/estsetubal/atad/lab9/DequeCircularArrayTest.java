package pt.estsetubal.atad.lab9;

class DequeCircularArrayTest extends DequeContractTest {

    @Override
    protected Deque<Integer> newDeque() {
        return new DequeCircularArray<>();
    }
}
