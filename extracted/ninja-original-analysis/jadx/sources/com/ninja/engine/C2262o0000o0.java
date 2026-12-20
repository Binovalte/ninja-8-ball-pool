package com.ninja.engine;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0000o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2262o0000o0 {
    public static final int OooO0O0 = -1;

    @InterfaceC0711Ka
    public final Object OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o0000o0$OooO00o */
    public static class OooO00o extends AccessibilityNodeProvider {
        public final C2262o0000o0 OooO00o;

        public OooO00o(C2262o0000o0 c2262o0000o0) {
            this.OooO00o = c2262o0000o0;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            C2247o0000OOO c2247o0000OOOOooO0O0 = this.OooO00o.OooO0O0(i);
            if (c2247o0000OOOOooO0O0 == null) {
                return null;
            }
            return c2247o0000OOOOooO0O0.o000ooo();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<C2247o0000OOO> listOooO0OO = this.OooO00o.OooO0OO(str, i);
            if (listOooO0OO == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listOooO0OO.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(listOooO0OO.get(i2).o000ooo());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            C2247o0000OOO c2247o0000OOOOooO0Oo = this.OooO00o.OooO0Oo(i);
            if (c2247o0000OOOOooO0Oo == null) {
                return null;
            }
            return c2247o0000OOOOooO0Oo.o000ooo();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.OooO00o.OooO0o(i, i2, bundle);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0000o0$OooO0O0 */
    @InterfaceC1300am(26)
    public static class OooO0O0 extends OooO00o {
        public OooO0O0(C2262o0000o0 c2262o0000o0) {
            super(c2262o0000o0);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.OooO00o.OooO00o(i, C2247o0000OOO.o000oooO(accessibilityNodeInfo), str, bundle);
        }
    }

    public C2262o0000o0() {
        this.OooO00o = Build.VERSION.SDK_INT >= 26 ? new OooO0O0(this) : new OooO00o(this);
    }

    @InterfaceC0711Ka
    public C2247o0000OOO OooO0O0(int i) {
        return null;
    }

    @InterfaceC0711Ka
    public List<C2247o0000OOO> OooO0OO(@InterfaceC1485da String str, int i) {
        return null;
    }

    @InterfaceC0711Ka
    public C2247o0000OOO OooO0Oo(int i) {
        return null;
    }

    public boolean OooO0o(int i, int i2, @InterfaceC0711Ka Bundle bundle) {
        return false;
    }

    @InterfaceC0711Ka
    public Object OooO0o0() {
        return this.OooO00o;
    }

    public C2262o0000o0(@InterfaceC0711Ka Object obj) {
        this.OooO00o = obj;
    }

    public void OooO00o(int i, @InterfaceC1485da C2247o0000OOO c2247o0000OOO, @InterfaceC1485da String str, @InterfaceC0711Ka Bundle bundle) {
    }
}
