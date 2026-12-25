package edu.itc.library.domain;

public class FlatFeePolicy extends FeePolicy {
    private static final Money FEE = Money.of("5.00");

    @Override
    protected Money fee(long daysLate) { return FEE; }

    /** A flat fee has no real cap: returning the fee itself means it is never reduced. */
    @Override
    protected Money cap() { return FEE; }
}
