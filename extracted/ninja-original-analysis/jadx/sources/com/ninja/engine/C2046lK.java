package com.ninja.engine;

import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.lK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2046lK {
    public final C3423oO0oOooO OooO;
    public String OooO00o;
    public boolean OooO0O0;
    public boolean OooO0OO;
    public final String OooO0Oo;
    public final String OooO0o;
    public final String OooO0o0;
    public final Writer OooO0oO;
    public final C4611ooOo00oO OooO0oo;

    public C2046lK(C4611ooOo00oO c4611ooOo00oO, C3423oO0oOooO c3423oO0oOooO, Writer writer) {
        this("", "", writer, c4611ooOo00oO, c3423oO0oOooO);
    }

    public C2046lK OooO(boolean z) {
        this.OooO0O0 = z;
        return this;
    }

    public final String OooO00o(int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, ' ');
        return new String(cArr);
    }

    public String OooO0O0() {
        if (this.OooO0Oo.isEmpty()) {
            return this.OooO00o;
        }
        return this.OooO0Oo + "." + this.OooO00o;
    }

    public C3423oO0oOooO OooO0OO() {
        return this.OooO;
    }

    public final String OooO0Oo(C4611ooOo00oO c4611ooOo00oO) {
        return this.OooO0o0 + OooO00o(c4611ooOo00oO.OooO0OO());
    }

    public C2046lK OooO0o(String str) {
        String strOooO0Oo = !this.OooO0Oo.isEmpty() ? OooO0Oo(this.OooO0oo) : "";
        if (!this.OooO0Oo.isEmpty()) {
            str = this.OooO0Oo + "." + str;
        }
        C2046lK c2046lK = new C2046lK(str, strOooO0Oo, this.OooO0oO, this.OooO0oo, this.OooO);
        if (!this.OooO0OO) {
            c2046lK.OooO0OO = false;
        }
        return c2046lK;
    }

    public void OooO0o0() {
        if (this.OooO0Oo.isEmpty()) {
            return;
        }
        OooOO0O(this.OooO0o);
    }

    public C2046lK OooO0oO() {
        C2046lK c2046lK = new C2046lK(this.OooO0Oo, this.OooO0o0, this.OooO0oO, this.OooO0oo, this.OooO);
        if (!this.OooO0OO) {
            c2046lK.OooO0OO = false;
        }
        c2046lK.OooO(true);
        return c2046lK;
    }

    public C2046lK OooO0oo(String str) {
        this.OooO00o = str;
        return this;
    }

    public C2046lK OooOO0(char c) {
        try {
            this.OooO0oO.write(c);
            this.OooO0OO = false;
            return this;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public C2046lK OooOO0O(String str) {
        try {
            this.OooO0oO.write(str);
            if (this.OooO0OO && !str.isEmpty()) {
                this.OooO0OO = false;
            }
            return this;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void OooOO0o(char[] cArr) {
        for (char c : cArr) {
            OooOO0(c);
        }
    }

    public void OooOOO() {
        C2046lK c2046lKOooOO0O;
        String str;
        if (this.OooO0Oo.isEmpty()) {
            return;
        }
        if (!this.OooO0OO) {
            OooOO0('\n');
        }
        OooOO0O(this.OooO0o0);
        if (this.OooO0O0) {
            c2046lKOooOO0O = OooOO0O("[[").OooOO0O(this.OooO0Oo);
            str = "]]\n";
        } else {
            c2046lKOooOO0O = OooOO0('[').OooOO0O(this.OooO0Oo);
            str = "]\n";
        }
        c2046lKOooOO0O.OooOO0O(str);
    }

    public void OooOOO0() {
        for (int i = 0; i < this.OooO0oo.OooO00o(); i++) {
            OooOO0(' ');
        }
    }

    public C2046lK(String str, String str2, Writer writer, C4611ooOo00oO c4611ooOo00oO, C3423oO0oOooO c3423oO0oOooO) {
        this.OooO00o = null;
        this.OooO0O0 = false;
        this.OooO0OO = true;
        this.OooO0Oo = str;
        this.OooO0oO = writer;
        this.OooO0oo = c4611ooOo00oO;
        this.OooO0o0 = str2;
        this.OooO = c3423oO0oOooO;
        this.OooO0o = str2 + OooO00o(c4611ooOo00oO.OooO0O0());
    }
}
