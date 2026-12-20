package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class A7<Model, Data> implements G6<Model, Data> {
    public final List<G6<Model, Data>> OooO00o;
    public final C0447Ag.OooO00o<List<Throwable>> OooO0O0;

    public static class OooO00o<Data> implements InterfaceC3414oO0oOo0<Data>, InterfaceC3414oO0oOo0.OooO00o<Data> {
        public final List<InterfaceC3414oO0oOo0<Data>> OooOOoo;

        @InterfaceC0711Ka
        public List<Throwable> OooOo;
        public int OooOo0;
        public final C0447Ag.OooO00o<List<Throwable>> OooOo00;
        public EnumC0594Gh OooOo0O;
        public InterfaceC3414oO0oOo0.OooO00o<? super Data> OooOo0o;
        public boolean OooOoO0;

        public OooO00o(@InterfaceC1485da List<InterfaceC3414oO0oOo0<Data>> list, @InterfaceC1485da C0447Ag.OooO00o<List<Throwable>> oooO00o) {
            this.OooOo00 = oooO00o;
            C1760hh.OooO0Oo(list);
            this.OooOOoo = list;
            this.OooOo0 = 0;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public Class<Data> OooO00o() {
            return this.OooOOoo.get(0).OooO00o();
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0O0() {
            List<Throwable> list = this.OooOo;
            if (list != null) {
                this.OooOo00.OooO00o(list);
            }
            this.OooOo = null;
            Iterator<InterfaceC3414oO0oOo0<Data>> it = this.OooOOoo.iterator();
            while (it.hasNext()) {
                it.next().OooO0O0();
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0.OooO00o
        public void OooO0OO(@InterfaceC1485da Exception exc) {
            ((List) C1760hh.OooO0o0(this.OooOo)).add(exc);
            OooO0oO();
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public EnumC3413oO0oOo OooO0Oo() {
            return this.OooOOoo.get(0).OooO0Oo();
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super Data> oooO00o) {
            this.OooOo0O = enumC0594Gh;
            this.OooOo0o = oooO00o;
            this.OooOo = this.OooOo00.OooO0O0();
            this.OooOOoo.get(this.OooOo0).OooO0o(enumC0594Gh, this);
            if (this.OooOoO0) {
                cancel();
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0.OooO00o
        public void OooO0o0(@InterfaceC0711Ka Data data) {
            if (data != null) {
                this.OooOo0o.OooO0o0(data);
            } else {
                OooO0oO();
            }
        }

        public final void OooO0oO() {
            if (this.OooOoO0) {
                return;
            }
            if (this.OooOo0 < this.OooOOoo.size() - 1) {
                this.OooOo0++;
                OooO0o(this.OooOo0O, this.OooOo0o);
            } else {
                C1760hh.OooO0o0(this.OooOo);
                this.OooOo0o.OooO0OO(new C4316oo0o0OO0("Fetch failed", new ArrayList(this.OooOo)));
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void cancel() {
            this.OooOoO0 = true;
            Iterator<InterfaceC3414oO0oOo0<Data>> it = this.OooOOoo.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }
    }

    public A7(@InterfaceC1485da List<G6<Model, Data>> list, @InterfaceC1485da C0447Ag.OooO00o<List<Throwable>> oooO00o) {
        this.OooO00o = list;
        this.OooO0O0 = oooO00o;
    }

    @Override // com.ninja.engine.G6
    public boolean OooO00o(@InterfaceC1485da Model model) {
        Iterator<G6<Model, Data>> it = this.OooO00o.iterator();
        while (it.hasNext()) {
            if (it.next().OooO00o(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ninja.engine.G6
    public G6.OooO00o<Data> OooO0O0(@InterfaceC1485da Model model, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        G6.OooO00o<Data> oooO00oOooO0O0;
        int size = this.OooO00o.size();
        ArrayList arrayList = new ArrayList(size);
        InterfaceC4889ooooOoO interfaceC4889ooooOoO = null;
        for (int i3 = 0; i3 < size; i3++) {
            G6<Model, Data> g6 = this.OooO00o.get(i3);
            if (g6.OooO00o(model) && (oooO00oOooO0O0 = g6.OooO0O0(model, i, i2, c0466Bc)) != null) {
                interfaceC4889ooooOoO = oooO00oOooO0O0.OooO00o;
                arrayList.add(oooO00oOooO0O0.OooO0OO);
            }
        }
        if (arrayList.isEmpty() || interfaceC4889ooooOoO == null) {
            return null;
        }
        return new G6.OooO00o<>(interfaceC4889ooooOoO, new OooO00o(arrayList, this.OooO0O0));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.OooO00o.toArray()) + '}';
    }
}
