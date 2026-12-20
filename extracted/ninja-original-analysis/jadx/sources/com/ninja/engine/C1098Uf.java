package com.ninja.engine;

import android.os.Build;
import android.os.PersistableBundle;

/* JADX INFO: renamed from: com.ninja.engine.Uf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public final class C1098Uf {

    @InterfaceC1993ka
    public static final C1098Uf OooO00o = new C1098Uf();

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final PersistableBundle OooO00o(int i) {
        return new PersistableBundle(i);
    }

    @InterfaceC4832oooo000O
    public static final void OooO0O0(@InterfaceC1993ka PersistableBundle persistableBundle, @InterfaceC0687Ja String str, @InterfaceC0687Ja Object obj) {
        String str2;
        if (obj == null) {
            str2 = null;
        } else {
            if (obj instanceof Boolean) {
                if (Build.VERSION.SDK_INT >= 22) {
                    C1122Vf.OooO00o(persistableBundle, str, ((Boolean) obj).booleanValue());
                    return;
                }
                throw new IllegalArgumentException("Unsupported value type boolean for key \"" + str + "\" (requires API level 22+)");
            }
            if (obj instanceof Double) {
                persistableBundle.putDouble(str, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Integer) {
                persistableBundle.putInt(str, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Long) {
                persistableBundle.putLong(str, ((Number) obj).longValue());
                return;
            }
            if (!(obj instanceof String)) {
                if (obj instanceof PersistableBundle) {
                    persistableBundle.putPersistableBundle(str, (PersistableBundle) obj);
                    return;
                }
                if (obj instanceof boolean[]) {
                    if (Build.VERSION.SDK_INT >= 22) {
                        C1122Vf.OooO0O0(persistableBundle, str, (boolean[]) obj);
                        return;
                    }
                    throw new IllegalArgumentException("Unsupported value type boolean[] for key \"" + str + "\" (requires API level 22+)");
                }
                if (obj instanceof double[]) {
                    persistableBundle.putDoubleArray(str, (double[]) obj);
                    return;
                }
                if (obj instanceof int[]) {
                    persistableBundle.putIntArray(str, (int[]) obj);
                    return;
                }
                if (obj instanceof long[]) {
                    persistableBundle.putLongArray(str, (long[]) obj);
                    return;
                }
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Unsupported value type " + obj.getClass().getCanonicalName() + " for key \"" + str + KC.OooO0O0);
                }
                Class<?> componentType = obj.getClass().getComponentType();
                C4897ooooo0.OooOOO0(componentType);
                if (String.class.isAssignableFrom(componentType)) {
                    C4897ooooo0.OooOOO(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    persistableBundle.putStringArray(str, (String[]) obj);
                    return;
                }
                throw new IllegalArgumentException("Unsupported value array type " + componentType.getCanonicalName() + " for key \"" + str + KC.OooO0O0);
            }
            str2 = (String) obj;
        }
        persistableBundle.putString(str, str2);
    }
}
