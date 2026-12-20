package com.ninja.engine;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.OooOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0890OooOoo0<T> implements Iterator<T>, InterfaceC4855oooo0o0o {

    @InterfaceC1993ka
    public EnumC1586ev OooOOoo = EnumC1586ev.NotReady;

    @InterfaceC0687Ja
    public T OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.OooOoo0$OooO00o */
    public /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC1586ev.values().length];
            try {
                iArr[EnumC1586ev.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1586ev.Ready.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            OooO00o = iArr;
        }
    }

    public abstract void OooO00o();

    public final void OooO0O0() {
        this.OooOOoo = EnumC1586ev.Done;
    }

    public final void OooO0OO(T t) {
        this.OooOo00 = t;
        this.OooOOoo = EnumC1586ev.Ready;
    }

    public final boolean OooO0o0() {
        this.OooOOoo = EnumC1586ev.Failed;
        OooO00o();
        return this.OooOOoo == EnumC1586ev.Ready;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        EnumC1586ev enumC1586ev = this.OooOOoo;
        if (enumC1586ev == EnumC1586ev.Failed) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = OooO00o.OooO00o[enumC1586ev.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return OooO0o0();
        }
        return true;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.OooOOoo = EnumC1586ev.NotReady;
        return this.OooOo00;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
