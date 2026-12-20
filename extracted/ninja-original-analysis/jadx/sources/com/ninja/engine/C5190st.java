package com.ninja.engine;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: renamed from: com.ninja.engine.st, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(19)
public class C5190st extends AbstractC3582oOOO0oO0 {
    public Context OooO0OO;
    public Uri OooO0Oo;

    public C5190st(@InterfaceC0711Ka AbstractC3582oOOO0oO0 abstractC3582oOOO0oO0, Context context, Uri uri) {
        super(abstractC3582oOOO0oO0);
        this.OooO0OO = context;
        this.OooO0Oo = uri;
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO00o() {
        return C3581oOOO0oO.OooO00o(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO0O0() {
        return C3581oOOO0oO.OooO0O0(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public AbstractC3582oOOO0oO0 OooO0OO(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public AbstractC3582oOOO0oO0 OooO0Oo(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO0o() {
        return C3581oOOO0oO.OooO0Oo(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooO0o0() {
        try {
            return DocumentsContract.deleteDocument(this.OooO0OO.getContentResolver(), this.OooO0Oo);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    @InterfaceC0711Ka
    public String OooOO0O() {
        return C3581oOOO0oO.OooO0o(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public Uri OooOOO() {
        return this.OooO0Oo;
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    @InterfaceC0711Ka
    public String OooOOO0() {
        return C3581oOOO0oO.OooO0oo(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOOOO() {
        return C3581oOOO0oO.OooO(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOOo() {
        return C3581oOOO0oO.OooOO0O(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOOo0() {
        return C3581oOOO0oO.OooOO0(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public long OooOOoo() {
        return C3581oOOO0oO.OooOO0o(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public AbstractC3582oOOO0oO0[] OooOo0() {
        throw new UnsupportedOperationException();
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public long OooOo00() {
        return C3581oOOO0oO.OooOOO0(this.OooO0OO, this.OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC3582oOOO0oO0
    public boolean OooOo0O(String str) {
        throw new UnsupportedOperationException();
    }
}
