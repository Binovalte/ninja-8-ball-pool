package com.ninja.engine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.ninja.engine.ooOOO0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC4538ooOOO0OO {
    public static final EnumC4538ooOOO0OO OooOOoo;
    public static final /* synthetic */ EnumC4538ooOOO0OO[] OooOo0;
    public static final EnumC4538ooOOO0OO OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.ooOOO0OO$OooO00o */
    public static enum OooO00o extends EnumC4538ooOOO0OO {
        public OooO00o(String str, int i) {
            super(str, i, null);
        }

        @Override // com.ninja.engine.EnumC4538ooOOO0OO
        public AbstractC4789oooOOOoo OooO0OO(Long l) {
            return new C4796oooOOoOo((Number) l);
        }
    }

    static {
        OooO00o oooO00o = new OooO00o("DEFAULT", 0);
        OooOOoo = oooO00o;
        EnumC4538ooOOO0OO enumC4538ooOOO0OO = new EnumC4538ooOOO0OO("STRING", 1) { // from class: com.ninja.engine.ooOOO0OO.OooO0O0
            {
                OooO00o oooO00o2 = null;
            }

            @Override // com.ninja.engine.EnumC4538ooOOO0OO
            public AbstractC4789oooOOOoo OooO0OO(Long l) {
                return new C4796oooOOoOo(String.valueOf(l));
            }
        };
        OooOo00 = enumC4538ooOOO0OO;
        OooOo0 = new EnumC4538ooOOO0OO[]{oooO00o, enumC4538ooOOO0OO};
    }

    public EnumC4538ooOOO0OO(String str, int i) {
        super(str, i);
    }

    public static EnumC4538ooOOO0OO valueOf(String str) {
        return (EnumC4538ooOOO0OO) Enum.valueOf(EnumC4538ooOOO0OO.class, str);
    }

    public static EnumC4538ooOOO0OO[] values() {
        return (EnumC4538ooOOO0OO[]) OooOo0.clone();
    }

    public abstract AbstractC4789oooOOOoo OooO0OO(Long l);

    public /* synthetic */ EnumC4538ooOOO0OO(String str, int i, OooO00o oooO00o) {
        this(str, i);
    }
}
