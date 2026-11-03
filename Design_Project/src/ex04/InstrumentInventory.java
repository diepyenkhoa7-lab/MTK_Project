package ex04;

import java.util.ArrayList;
import java.util.List;

public class InstrumentInventory {
    private final List<Instrument> inventory;

    public InstrumentInventory() {
        inventory = new ArrayList<>();
    }

    public void addInstrument(Instrument instrument) {
        inventory.add(instrument);
    }

    public List<Instrument> search(InstrumentSpec spec) {
        List<Instrument> matches = new ArrayList<>();
        for (Instrument instrument : inventory) {
            if (instrument.getSpec().matches(spec)) {
                matches.add(instrument);
            }
        }
        return matches;
    }
}
