package com.ninja.engine;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOOooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(19)
public final class C3743oOOooO0 implements KeyListener {
    public final KeyListener OooO00o;
    public final OooO00o OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oOOooO0$OooO00o */
    public static class OooO00o {
        public boolean OooO00o(@InterfaceC1485da Editable editable, int i, @InterfaceC1485da KeyEvent keyEvent) {
            return androidx.emoji2.text.OooO0OO.OooOO0O(editable, i, keyEvent);
        }
    }

    public C3743oOOooO0(KeyListener keyListener) {
        this(keyListener, new OooO00o());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i) {
        this.OooO00o.clearMetaKeyState(view, editable, i);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.OooO00o.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.OooO0O0.OooO00o(editable, i, keyEvent) || this.OooO00o.onKeyDown(view, editable, i, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.OooO00o.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.OooO00o.onKeyUp(view, editable, i, keyEvent);
    }

    public C3743oOOooO0(KeyListener keyListener, OooO00o oooO00o) {
        this.OooO00o = keyListener;
        this.OooO0O0 = oooO00o;
    }
}
