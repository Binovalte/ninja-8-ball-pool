package com.ninja.engine;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.o0Oooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2861o0Oooo0 implements Cloneable {
    public static int OooOo = 80;
    public static int OooOoO0 = 2;
    public final char[] OooOOoo;
    public C2844o0Ooo OooOo0O;
    public int OooOo0o;
    public long OooOo00 = -1;
    public long OooOo0 = Long.MAX_VALUE;

    public C2861o0Oooo0(char[] cArr) {
        this.OooOOoo = cArr;
    }

    public long OooO() {
        return this.OooOo0;
    }

    public void OooO0OO(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(' ');
        }
    }

    @Override // 
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public C2861o0Oooo0 clone() {
        try {
            return (C2861o0Oooo0) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public C2861o0Oooo0 OooO0o() {
        return this.OooOo0O;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    public String OooO0o0() {
        int i;
        String str = new String(this.OooOOoo);
        if (str.length() < 1) {
            return "";
        }
        long j = this.OooOo0;
        if (j != Long.MAX_VALUE) {
            long j2 = this.OooOo00;
            if (j < j2) {
                j = this.OooOo00;
                i = (int) j;
            } else {
                i = (int) j2;
            }
        } else {
            j = this.OooOo00;
            i = (int) j;
        }
        return str.substring(i, ((int) j) + 1);
    }

    public String OooO0oO() {
        if (!C2865o0OoooOO.OooO0Oo) {
            return "";
        }
        return OooOOo0() + " -> ";
    }

    public float OooOO0() {
        if (this instanceof C2860o0Oooo) {
            return ((C2860o0Oooo) this).OooOO0();
        }
        return Float.NaN;
    }

    public int OooOOO() {
        if (this instanceof C2860o0Oooo) {
            return ((C2860o0Oooo) this).OooOOO();
        }
        return 0;
    }

    public int OooOOOO() {
        return this.OooOo0o;
    }

    public long OooOOOo() {
        return this.OooOo00;
    }

    public String OooOOo0() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    public boolean OooOOoo() {
        char[] cArr = this.OooOOoo;
        return cArr != null && cArr.length >= 1;
    }

    public void OooOo(long j) {
        if (this.OooOo0 != Long.MAX_VALUE) {
            return;
        }
        this.OooOo0 = j;
        if (C2865o0OoooOO.OooO0Oo) {
            System.out.println("closing " + hashCode() + " -> " + this);
        }
        C2844o0Ooo c2844o0Ooo = this.OooOo0O;
        if (c2844o0Ooo != null) {
            c2844o0Ooo.OooOooO(this);
        }
    }

    public boolean OooOo0() {
        return this.OooOo00 > -1;
    }

    public boolean OooOo00() {
        return this.OooOo0 != Long.MAX_VALUE;
    }

    public boolean OooOo0O() {
        return this.OooOo00 == -1;
    }

    public void OooOo0o(C2844o0Ooo c2844o0Ooo) {
        this.OooOo0O = c2844o0Ooo;
    }

    public void OooOoO(int i) {
        this.OooOo0o = i;
    }

    public void OooOoOO(long j) {
        this.OooOo00 = j;
    }

    public String OooOoo() {
        return "";
    }

    public String OooOoo0(int i, int i2) {
        return "";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2861o0Oooo0)) {
            return false;
        }
        C2861o0Oooo0 c2861o0Oooo0 = (C2861o0Oooo0) obj;
        if (this.OooOo00 == c2861o0Oooo0.OooOo00 && this.OooOo0 == c2861o0Oooo0.OooOo0 && this.OooOo0o == c2861o0Oooo0.OooOo0o && Arrays.equals(this.OooOOoo, c2861o0Oooo0.OooOOoo)) {
            return Objects.equals(this.OooOo0O, c2861o0Oooo0.OooOo0O);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.OooOOoo) * 31;
        long j = this.OooOo00;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.OooOo0;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        C2844o0Ooo c2844o0Ooo = this.OooOo0O;
        return ((i2 + (c2844o0Ooo != null ? c2844o0Ooo.hashCode() : 0)) * 31) + this.OooOo0o;
    }

    public String toString() {
        long j = this.OooOo00;
        long j2 = this.OooOo0;
        if (j > j2 || j2 == Long.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.OooOo00 + "-" + this.OooOo0 + C5333v7.OooO0Oo;
        }
        return OooOOo0() + " (" + this.OooOo00 + " : " + this.OooOo0 + ") <<" + new String(this.OooOOoo).substring((int) this.OooOo00, ((int) this.OooOo0) + 1) + ">>";
    }
}
