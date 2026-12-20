package com.ninja.engine;

import java.io.ObjectStreamException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public final class O00O0O extends Number {
    public final String OooOOoo;

    public O00O0O(String str) {
        this.OooOOoo = str;
    }

    public final Object OooO00o() throws ObjectStreamException {
        return new BigDecimal(this.OooOOoo);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.OooOOoo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O00O0O)) {
            return false;
        }
        String str = this.OooOOoo;
        String str2 = ((O00O0O) obj).OooOOoo;
        return str == str2 || str.equals(str2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.OooOOoo);
    }

    public int hashCode() {
        return this.OooOOoo.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.OooOOoo);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.OooOOoo);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.OooOOoo).intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.OooOOoo);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.OooOOoo).longValue();
        }
    }

    public String toString() {
        return this.OooOOoo;
    }
}
