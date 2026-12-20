package com.ninja.engine;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class C7<T> implements EA<T> {
    public final Collection<? extends EA<T>> OooO0OO;

    public C7(@InterfaceC1485da Collection<? extends EA<T>> collection) {
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.OooO0OO = collection;
    }

    @Override // com.ninja.engine.EA
    @InterfaceC1485da
    public InterfaceC5371vm<T> OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da InterfaceC5371vm<T> interfaceC5371vm, int i, int i2) {
        Iterator<? extends EA<T>> it = this.OooO0OO.iterator();
        InterfaceC5371vm<T> interfaceC5371vm2 = interfaceC5371vm;
        while (it.hasNext()) {
            InterfaceC5371vm<T> interfaceC5371vmOooO00o = it.next().OooO00o(context, interfaceC5371vm2, i, i2);
            if (interfaceC5371vm2 != null && !interfaceC5371vm2.equals(interfaceC5371vm) && !interfaceC5371vm2.equals(interfaceC5371vmOooO00o)) {
                interfaceC5371vm2.OooO00o();
            }
            interfaceC5371vm2 = interfaceC5371vmOooO00o;
        }
        return interfaceC5371vm2;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        Iterator<? extends EA<T>> it = this.OooO0OO.iterator();
        while (it.hasNext()) {
            it.next().OooO0O0(messageDigest);
        }
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (obj instanceof C7) {
            return this.OooO0OO.equals(((C7) obj).OooO0OO);
        }
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return this.OooO0OO.hashCode();
    }

    @SafeVarargs
    public C7(@InterfaceC1485da EA<T>... eaArr) {
        if (eaArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.OooO0OO = Arrays.asList(eaArr);
    }
}
