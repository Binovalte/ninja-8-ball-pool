package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0985Qo {

    @InterfaceC1993ka
    public static final C0985Qo OooO00o = new C0985Qo();

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final C4029ol OooO0O0;

    static {
        String str = "[eE][+-]?(\\p{Digit}+)";
        OooO0O0 = new C4029ol("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + ("((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)(" + str + ")?)|(\\.((\\p{Digit}+))(" + str + ")?)|((" + ("(0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+))") + ")[pP][+-]?(\\p{Digit}+))") + ")[fFdD]?))[\\x00-\\x20]*");
    }
}
