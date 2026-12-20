package com.ninja.engine;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.OoooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0918OoooOOo {
    public static final View.AccessibilityDelegate OooO0OO = new View.AccessibilityDelegate();
    public final View.AccessibilityDelegate OooO00o;
    public final View.AccessibilityDelegate OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.OoooOOo$OooO00o */
    public static final class OooO00o extends View.AccessibilityDelegate {
        public final C0918OoooOOo OooO00o;

        public OooO00o(C0918OoooOOo c0918OoooOOo) {
            this.OooO00o = c0918OoooOOo;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.OooO00o.OooO00o(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C2262o0000o0 c2262o0000o0OooO0O0 = this.OooO00o.OooO0O0(view);
            if (c2262o0000o0OooO0O0 != null) {
                return (AccessibilityNodeProvider) c2262o0000o0OooO0O0.OooO0o0();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.OooO00o.OooO0o(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C2247o0000OOO c2247o0000OOOO000oooO = C2247o0000OOO.o000oooO(accessibilityNodeInfo);
            c2247o0000OOOO000oooO.o000o00o(C1864jG.o0000OoO(view));
            c2247o0000OOOO000oooO.o000O0O0(C1864jG.o0000O00(view));
            c2247o0000OOOO000oooO.o000OoOO(C1864jG.Oooo0O0(view));
            c2247o0000OOOO000oooO.o000o0o0(C1864jG.o0Oo0oo(view));
            this.OooO00o.OooO0oO(view, c2247o0000OOOO000oooO);
            c2247o0000OOOO000oooO.OooO0o(accessibilityNodeInfo.getText(), view);
            List<C2247o0000OOO.OooO00o> listOooO0OO = C0918OoooOOo.OooO0OO(view);
            for (int i = 0; i < listOooO0OO.size(); i++) {
                c2247o0000OOOO000oooO.OooO0O0(listOooO0OO.get(i));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.OooO00o.OooO0oo(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.OooO00o.OooO(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return this.OooO00o.OooOO0(view, i, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            this.OooO00o.OooOO0o(view, i);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.OooO00o.OooOOO0(view, accessibilityEvent);
        }
    }

    public C0918OoooOOo() {
        this(OooO0OO);
    }

    public static List<C2247o0000OOO.OooO00o> OooO0OO(View view) {
        List<C2247o0000OOO.OooO00o> list = (List) view.getTag(C4024ok.C4026OooO0o0.OooooOo);
        return list == null ? Collections.emptyList() : list;
    }

    public boolean OooO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        return this.OooO00o.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean OooO00o(@InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        return this.OooO00o.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @InterfaceC0711Ka
    public C2262o0000o0 OooO0O0(@InterfaceC1485da View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.OooO00o.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C2262o0000o0(accessibilityNodeProvider);
        }
        return null;
    }

    public View.AccessibilityDelegate OooO0Oo() {
        return this.OooO0O0;
    }

    public void OooO0o(@InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        this.OooO00o.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean OooO0o0(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrOooOoO = C2247o0000OOO.OooOoO(view.createAccessibilityNodeInfo().getText());
            for (int i = 0; clickableSpanArrOooOoO != null && i < clickableSpanArrOooOoO.length; i++) {
                if (clickableSpan.equals(clickableSpanArrOooOoO[i])) {
                    return true;
                }
            }
        }
        return false;
    }

    public void OooO0oO(@InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
        this.OooO00o.onInitializeAccessibilityNodeInfo(view, c2247o0000OOO.o000ooo());
    }

    public void OooO0oo(@InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        this.OooO00o.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean OooOO0(@InterfaceC1485da View view, int i, @InterfaceC0711Ka Bundle bundle) {
        List<C2247o0000OOO.OooO00o> listOooO0OO = OooO0OO(view);
        boolean zPerformAccessibilityAction = false;
        for (int i2 = 0; i2 < listOooO0OO.size(); i2++) {
            C2247o0000OOO.OooO00o oooO00o = listOooO0OO.get(i2);
            if (oooO00o.OooO0O0() == i) {
                zPerformAccessibilityAction = oooO00o.OooO0Oo(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.OooO00o.performAccessibilityAction(view, i, bundle);
        }
        return (zPerformAccessibilityAction || i != C4024ok.C4026OooO0o0.OooO00o || bundle == null) ? zPerformAccessibilityAction : OooOO0O(bundle.getInt(C0917OoooOOO.OooO0Oo, -1), view);
    }

    public final boolean OooOO0O(int i, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(C4024ok.C4026OooO0o0.Oooooo0);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!OooO0o0(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public void OooOO0o(@InterfaceC1485da View view, int i) {
        this.OooO00o.sendAccessibilityEvent(view, i);
    }

    public void OooOOO0(@InterfaceC1485da View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        this.OooO00o.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public C0918OoooOOo(@InterfaceC1485da View.AccessibilityDelegate accessibilityDelegate) {
        this.OooO00o = accessibilityDelegate;
        this.OooO0O0 = new OooO00o(this);
    }
}
