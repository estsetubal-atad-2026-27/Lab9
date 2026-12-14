package pt.estsetubal.atad.lab9;

class ListArrayTest extends ListContractTest {

    @Override
    protected List<Integer> newList() {
        return new ListArray<>();
    }
}
