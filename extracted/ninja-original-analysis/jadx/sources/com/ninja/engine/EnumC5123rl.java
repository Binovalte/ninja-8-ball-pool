package com.ninja.engine;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'OooOo0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.ninja.engine.rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC5123rl implements InterfaceC3992oOoooO0 {
    public static final EnumC5123rl OooOo;
    public static final EnumC5123rl OooOo0;
    public static final EnumC5123rl OooOo0O;
    public static final EnumC5123rl OooOo0o;
    public static final EnumC5123rl OooOoO;
    public static final EnumC5123rl OooOoO0;
    public static final EnumC5123rl OooOoOO;
    public static final /* synthetic */ InterfaceC3804oOo0O000 OooOoo;
    public static final /* synthetic */ EnumC5123rl[] OooOoo0;
    public final int OooOOoo;
    public final int OooOo00;

    static {
        int i = 2;
        OooOo0 = new EnumC5123rl("IGNORE_CASE", 0, i, 0, 2, null);
        int i2 = 2;
        C3469oOO000oo c3469oOO000oo = null;
        int i3 = 0;
        OooOo0O = new EnumC5123rl("MULTILINE", 1, 8, i3, i2, c3469oOO000oo);
        int i4 = 2;
        C3469oOO000oo c3469oOO000oo2 = null;
        int i5 = 0;
        OooOo0o = new EnumC5123rl("LITERAL", i, 16, i5, i4, c3469oOO000oo2);
        OooOo = new EnumC5123rl("UNIX_LINES", 3, 1, i3, i2, c3469oOO000oo);
        OooOoO0 = new EnumC5123rl("COMMENTS", 4, 4, i5, i4, c3469oOO000oo2);
        OooOoO = new EnumC5123rl("DOT_MATCHES_ALL", 5, 32, i3, i2, c3469oOO000oo);
        OooOoOO = new EnumC5123rl("CANON_EQ", 6, 128, i5, i4, c3469oOO000oo2);
        EnumC5123rl[] enumC5123rlArrOooO0Oo = OooO0Oo();
        OooOoo0 = enumC5123rlArrOooO0Oo;
        OooOoo = C3805oOo0O00O.OooO0OO(enumC5123rlArrOooO0Oo);
    }

    public EnumC5123rl(String str, int i, int i2, int i3) {
        super(str, i);
        this.OooOOoo = i2;
        this.OooOo00 = i3;
    }

    public static final /* synthetic */ EnumC5123rl[] OooO0Oo() {
        return new EnumC5123rl[]{OooOo0, OooOo0O, OooOo0o, OooOo, OooOoO0, OooOoO, OooOoOO};
    }

    @InterfaceC1993ka
    public static InterfaceC3804oOo0O000<EnumC5123rl> OooO0o0() {
        return OooOoo;
    }

    public static EnumC5123rl valueOf(String str) {
        return (EnumC5123rl) Enum.valueOf(EnumC5123rl.class, str);
    }

    public static EnumC5123rl[] values() {
        return (EnumC5123rl[]) OooOoo0.clone();
    }

    @Override // com.ninja.engine.InterfaceC3992oOoooO0
    public int OooO0OO() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC3992oOoooO0
    public int getValue() {
        return this.OooOOoo;
    }

    public /* synthetic */ EnumC5123rl(String str, int i, int i2, int i3, int i4, C3469oOO000oo c3469oOO000oo) {
        this(str, i, i2, (i4 & 2) != 0 ? i2 : i3);
    }
}
