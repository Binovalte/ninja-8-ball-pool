package com.ninja.engine;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.ninja.engine.oO0ooooo, still in use, count: 1, list:
  (r0v0 com.ninja.engine.oO0ooooo) from 0x001a: SPUT (r0v0 com.ninja.engine.oO0ooooo) (LINE:27) com.ninja.engine.oO0ooooo.OooOo0 com.ninja.engine.oO0ooooo
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.ninja.engine.oO0ooooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3454oO0ooooo {
    PREFER_ARGB_8888,
    PREFER_RGB_565;

    public static final EnumC3454oO0ooooo OooOo0 = new EnumC3454oO0ooooo();

    static {
    }

    public EnumC3454oO0ooooo() {
        super(str, i);
    }

    public static EnumC3454oO0ooooo valueOf(String str) {
        return (EnumC3454oO0ooooo) Enum.valueOf(EnumC3454oO0ooooo.class, str);
    }

    public static EnumC3454oO0ooooo[] values() {
        return (EnumC3454oO0ooooo[]) OooOo0O.clone();
    }
}
