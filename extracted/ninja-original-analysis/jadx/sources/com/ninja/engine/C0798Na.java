package com.ninja.engine;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/* JADX INFO: renamed from: com.ninja.engine.Na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0798Na {
    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooO(double d, MathContext mathContext) {
        C4897ooooo0.OooOOOo(mathContext, "mathContext");
        return new BigDecimal(String.valueOf(d), mathContext);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooO00o(BigDecimal bigDecimal) {
        C4897ooooo0.OooOOOo(bigDecimal, "<this>");
        BigDecimal bigDecimalSubtract = bigDecimal.subtract(BigDecimal.ONE);
        C4897ooooo0.OooOOOO(bigDecimalSubtract, "subtract(...)");
        return bigDecimalSubtract;
    }

    @InterfaceC4629ooOoO0
    public static final BigDecimal OooO0O0(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        C4897ooooo0.OooOOOo(bigDecimal, "<this>");
        C4897ooooo0.OooOOOo(bigDecimal2, "other");
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, RoundingMode.HALF_EVEN);
        C4897ooooo0.OooOOOO(bigDecimalDivide, "divide(...)");
        return bigDecimalDivide;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooO0OO(BigDecimal bigDecimal) {
        C4897ooooo0.OooOOOo(bigDecimal, "<this>");
        BigDecimal bigDecimalAdd = bigDecimal.add(BigDecimal.ONE);
        C4897ooooo0.OooOOOO(bigDecimalAdd, "add(...)");
        return bigDecimalAdd;
    }

    @InterfaceC4629ooOoO0
    public static final BigDecimal OooO0Oo(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        C4897ooooo0.OooOOOo(bigDecimal, "<this>");
        C4897ooooo0.OooOOOo(bigDecimal2, "other");
        BigDecimal bigDecimalSubtract = bigDecimal.subtract(bigDecimal2);
        C4897ooooo0.OooOOOO(bigDecimalSubtract, "subtract(...)");
        return bigDecimalSubtract;
    }

    @InterfaceC4629ooOoO0
    public static final BigDecimal OooO0o(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        C4897ooooo0.OooOOOo(bigDecimal, "<this>");
        C4897ooooo0.OooOOOo(bigDecimal2, "other");
        BigDecimal bigDecimalRemainder = bigDecimal.remainder(bigDecimal2);
        C4897ooooo0.OooOOOO(bigDecimalRemainder, "remainder(...)");
        return bigDecimalRemainder;
    }

    @InterfaceC4629ooOoO0
    public static final BigDecimal OooO0o0(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        C4897ooooo0.OooOOOo(bigDecimal, "<this>");
        C4897ooooo0.OooOOOo(bigDecimal2, "other");
        BigDecimal bigDecimalAdd = bigDecimal.add(bigDecimal2);
        C4897ooooo0.OooOOOO(bigDecimalAdd, "add(...)");
        return bigDecimalAdd;
    }

    @InterfaceC4629ooOoO0
    public static final BigDecimal OooO0oO(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        C4897ooooo0.OooOOOo(bigDecimal, "<this>");
        C4897ooooo0.OooOOOo(bigDecimal2, "other");
        BigDecimal bigDecimalMultiply = bigDecimal.multiply(bigDecimal2);
        C4897ooooo0.OooOOOO(bigDecimalMultiply, "multiply(...)");
        return bigDecimalMultiply;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooO0oo(double d) {
        return new BigDecimal(String.valueOf(d));
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooOO0(float f) {
        return new BigDecimal(String.valueOf(f));
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooOO0O(float f, MathContext mathContext) {
        C4897ooooo0.OooOOOo(mathContext, "mathContext");
        return new BigDecimal(String.valueOf(f), mathContext);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooOO0o(int i) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(i);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        return bigDecimalValueOf;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooOOO(long j) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j);
        C4897ooooo0.OooOOOO(bigDecimalValueOf, "valueOf(...)");
        return bigDecimalValueOf;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooOOO0(int i, MathContext mathContext) {
        C4897ooooo0.OooOOOo(mathContext, "mathContext");
        return new BigDecimal(i, mathContext);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC4629ooOoO0
    public static final BigDecimal OooOOOO(long j, MathContext mathContext) {
        C4897ooooo0.OooOOOo(mathContext, "mathContext");
        return new BigDecimal(j, mathContext);
    }

    @InterfaceC4629ooOoO0
    public static final BigDecimal OooOOOo(BigDecimal bigDecimal) {
        C4897ooooo0.OooOOOo(bigDecimal, "<this>");
        BigDecimal bigDecimalNegate = bigDecimal.negate();
        C4897ooooo0.OooOOOO(bigDecimalNegate, "negate(...)");
        return bigDecimalNegate;
    }
}
