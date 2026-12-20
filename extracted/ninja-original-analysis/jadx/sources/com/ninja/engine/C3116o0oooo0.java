package com.ninja.engine;

import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0oooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3116o0oooo0 extends C3117o0oooo00 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.o0oooo0$OooO00o */
    public static final class OooO00o<T> implements Iterator<T>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ Enumeration<T> OooOOoo;

        public OooO00o(Enumeration<T> enumeration) {
            this.OooOOoo = enumeration;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo.hasMoreElements();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.OooOOoo.nextElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @InterfaceC1993ka
    public static <T> Iterator<T> OooooOo(@InterfaceC1993ka Enumeration<T> enumeration) {
        C4897ooooo0.OooOOOo(enumeration, "<this>");
        return new OooO00o(enumeration);
    }
}
