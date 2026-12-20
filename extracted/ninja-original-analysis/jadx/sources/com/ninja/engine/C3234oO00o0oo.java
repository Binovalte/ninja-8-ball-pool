package com.ninja.engine;

import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.oO00o0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "ConsoleKt")
public final class C3234oO00o0oo {
    @InterfaceC4629ooOoO0
    public static final void OooO(boolean z) {
        System.out.print(z);
    }

    @InterfaceC4629ooOoO0
    public static final void OooO00o(byte b) {
        System.out.print(Byte.valueOf(b));
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0O0(char c) {
        System.out.print(c);
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0OO(double d) {
        System.out.print(d);
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0Oo(float f) {
        System.out.print(f);
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0o(long j) {
        System.out.print(j);
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0o0(int i) {
        System.out.print(i);
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0oO(Object obj) {
        System.out.print(obj);
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0oo(short s) {
        System.out.print(Short.valueOf(s));
    }

    @InterfaceC4629ooOoO0
    public static final void OooOO0(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "message");
        System.out.print(cArr);
    }

    @InterfaceC4629ooOoO0
    public static final void OooOO0O() {
        System.out.println();
    }

    @InterfaceC4629ooOoO0
    public static final void OooOO0o(byte b) {
        System.out.println(Byte.valueOf(b));
    }

    @InterfaceC4629ooOoO0
    public static final void OooOOO(double d) {
        System.out.println(d);
    }

    @InterfaceC4629ooOoO0
    public static final void OooOOO0(char c) {
        System.out.println(c);
    }

    @InterfaceC4629ooOoO0
    public static final void OooOOOO(float f) {
        System.out.println(f);
    }

    @InterfaceC4629ooOoO0
    public static final void OooOOOo(int i) {
        System.out.println(i);
    }

    @InterfaceC4629ooOoO0
    public static final void OooOOo(Object obj) {
        System.out.println(obj);
    }

    @InterfaceC4629ooOoO0
    public static final void OooOOo0(long j) {
        System.out.println(j);
    }

    @InterfaceC4629ooOoO0
    public static final void OooOOoo(short s) {
        System.out.println(Short.valueOf(s));
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC0687Ja
    public static final String OooOo() {
        return OooOo0O();
    }

    @InterfaceC4629ooOoO0
    public static final void OooOo0(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "message");
        System.out.println(cArr);
    }

    @InterfaceC4629ooOoO0
    public static final void OooOo00(boolean z) {
        System.out.println(z);
    }

    @InterfaceC0687Ja
    public static final String OooOo0O() {
        O0O00oo o0O00oo = O0O00oo.OooO00o;
        InputStream inputStream = System.in;
        C4897ooooo0.OooOOOO(inputStream, "in");
        Charset charsetDefaultCharset = Charset.defaultCharset();
        C4897ooooo0.OooOOOO(charsetDefaultCharset, "defaultCharset(...)");
        return o0O00oo.OooO0Oo(inputStream, charsetDefaultCharset);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1993ka
    public static final String OooOo0o() {
        String strOooOo = OooOo();
        if (strOooOo != null) {
            return strOooOo;
        }
        throw new C0750Lk("EOF has already been reached");
    }
}
