package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator: is an Item and has an Item. It keeps the wrapped item and forwards to it;
 * a concrete decorator only says what it adds.
 */
public abstract class ItemDecorator implements Item {
    private final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        this.item = item;
    }

    /** What this decoration adds to the price. */
    protected abstract double extraPrice();

    /** What this decoration adds to the description, e.g. "with a ribbon". */
    protected abstract String extraDescription();

    @Override
    public double getPrice() {
        return item.getPrice() + extraPrice();
    }

    @Override
    public String getDescription() {
        return item.getDescription() + ", " + extraDescription();
    }
}
