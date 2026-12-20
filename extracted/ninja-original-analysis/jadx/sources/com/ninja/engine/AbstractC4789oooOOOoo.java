package com.ninja.engine;

import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: com.ninja.engine.oooOOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4789oooOOOoo {
    public float OooO() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public abstract AbstractC4789oooOOOoo OooO00o();

    public BigDecimal OooO0O0() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public BigInteger OooO0OO() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean OooO0Oo() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public byte OooO0o() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Boolean OooO0o0() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public char OooO0oO() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double OooO0oo() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int OooOO0() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public C4785oooOOOOo OooOO0O() {
        if (OooOOoo()) {
            return (C4785oooOOOOo) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public C4793oooOOo0o OooOO0o() {
        if (OooOo00()) {
            return (C4793oooOOo0o) this;
        }
        throw new IllegalStateException("Not a JSON Null: " + this);
    }

    public C4796oooOOoOo OooOOO() {
        if (OooOo0O()) {
            return (C4796oooOOoOo) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public C4790oooOOo OooOOO0() {
        if (OooOo0()) {
            return (C4790oooOOo) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public long OooOOOO() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number OooOOOo() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String OooOOo() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public short OooOOo0() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public boolean OooOOoo() {
        return this instanceof C4785oooOOOOo;
    }

    public boolean OooOo0() {
        return this instanceof C4790oooOOo;
    }

    public boolean OooOo00() {
        return this instanceof C4793oooOOo0o;
    }

    public boolean OooOo0O() {
        return this instanceof C4796oooOOoOo;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C4811oooOoOOo c4811oooOoOOo = new C4811oooOoOOo(stringWriter);
            c4811oooOoOOo.OoooOOO(true);
            Jv.OooO0O0(this, c4811oooOoOOo);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
