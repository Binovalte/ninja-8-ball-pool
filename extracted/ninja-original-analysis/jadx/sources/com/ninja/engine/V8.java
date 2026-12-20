package com.ninja.engine;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public class V8 implements AdapterView.OnItemSelectedListener {
    public final AbstractC2290o000OO0O.InterfaceC2292OooO0o0 OooOOoo;

    public V8(AbstractC2290o000OO0O.InterfaceC2292OooO0o0 interfaceC2292OooO0o0) {
        this.OooOOoo = interfaceC2292OooO0o0;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        AbstractC2290o000OO0O.InterfaceC2292OooO0o0 interfaceC2292OooO0o0 = this.OooOOoo;
        if (interfaceC2292OooO0o0 != null) {
            interfaceC2292OooO0o0.OooO00o(i, j);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
