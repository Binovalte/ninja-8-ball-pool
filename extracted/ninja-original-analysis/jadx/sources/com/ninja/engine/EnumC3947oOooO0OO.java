package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOooO0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3947oOooO0OO {
    JSON(".json"),
    ZIP(".zip");

    public final String OooOOoo;

    EnumC3947oOooO0OO(String str) {
        this.OooOOoo = str;
    }

    public static EnumC3947oOooO0OO OooO0OO(String str) {
        for (EnumC3947oOooO0OO enumC3947oOooO0OO : values()) {
            if (str.endsWith(enumC3947oOooO0OO.OooOOoo)) {
                return enumC3947oOooO0OO;
            }
        }
        C3487oOO00oo0.OooO0o0("Unable to find correct extension for " + str);
        return JSON;
    }

    public String OooO0Oo() {
        return ".temp" + this.OooOOoo;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.OooOOoo;
    }
}
