package com.ninja.engine;

import androidx.lifecycle.LiveData;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class S5<T> extends C1385c8<T> {
    public C1363bo<LiveData<?>, OooO00o<?>> OooOOO0;

    public static class OooO00o<V> implements InterfaceC5480xb<V> {
        public final LiveData<V> OooO00o;
        public final InterfaceC5480xb<? super V> OooO0O0;
        public int OooO0OO = -1;

        public OooO00o(LiveData<V> liveData, InterfaceC5480xb<? super V> interfaceC5480xb) {
            this.OooO00o = liveData;
            this.OooO0O0 = interfaceC5480xb;
        }

        public void OooO00o() {
            this.OooO00o.OooOO0o(this);
        }

        @Override // com.ninja.engine.InterfaceC5480xb
        public void OooO0O0(@InterfaceC0711Ka V v) {
            if (this.OooO0OO != this.OooO00o.OooO0oO()) {
                this.OooO0OO = this.OooO00o.OooO0oO();
                this.OooO0O0.OooO0O0(v);
            }
        }

        public void OooO0OO() {
            this.OooO00o.OooOOOo(this);
        }
    }

    public S5() {
        this.OooOOO0 = new C1363bo<>();
    }

    @Override // androidx.lifecycle.LiveData
    @InterfaceC2877o0o000O0
    public void OooOOO() {
        Iterator<Map.Entry<LiveData<?>, OooO00o<?>>> it = this.OooOOO0.iterator();
        while (it.hasNext()) {
            it.next().getValue().OooO0OO();
        }
    }

    @Override // androidx.lifecycle.LiveData
    @InterfaceC2877o0o000O0
    public void OooOOO0() {
        Iterator<Map.Entry<LiveData<?>, OooO00o<?>>> it = this.OooOOO0.iterator();
        while (it.hasNext()) {
            it.next().getValue().OooO00o();
        }
    }

    @InterfaceC5202t0
    public <S> void OooOOoo(@InterfaceC1485da LiveData<S> liveData, @InterfaceC1485da InterfaceC5480xb<? super S> interfaceC5480xb) {
        if (liveData == null) {
            throw new NullPointerException("source cannot be null");
        }
        OooO00o<?> oooO00o = new OooO00o<>(liveData, interfaceC5480xb);
        OooO00o<?> oooO00oOooO0oO = this.OooOOO0.OooO0oO(liveData, oooO00o);
        if (oooO00oOooO0oO != null && oooO00oOooO0oO.OooO0O0 != interfaceC5480xb) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (oooO00oOooO0oO == null && OooO0oo()) {
            oooO00o.OooO00o();
        }
    }

    @InterfaceC5202t0
    public <S> void OooOo00(@InterfaceC1485da LiveData<S> liveData) {
        OooO00o<?> oooO00oOooO0oo = this.OooOOO0.OooO0oo(liveData);
        if (oooO00oOooO0oo != null) {
            oooO00oOooO0oo.OooO0OO();
        }
    }

    public S5(T t) {
        super(t);
        this.OooOOO0 = new C1363bo<>();
    }
}
