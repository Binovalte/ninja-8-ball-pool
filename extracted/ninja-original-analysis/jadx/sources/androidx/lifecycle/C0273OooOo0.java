package androidx.lifecycle;

import com.ninja.engine.AbstractC3378oO0o0o0;
import com.ninja.engine.AbstractC5596zG;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4812oooOoOo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.FG;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4236oo0OO00o;
import com.ninja.engine.InterfaceC4823oooOooOo;
import com.ninja.engine.InterfaceC4849oooo0Oo0;
import com.ninja.engine.O000OO0O;
import com.ninja.engine.O00O0O0;

/* JADX INFO: renamed from: androidx.lifecycle.OooOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0273OooOo0<VM extends AbstractC5596zG> implements O00O0O0<VM> {

    @InterfaceC1993ka
    public final InterfaceC4849oooo0Oo0<VM> OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC4236oo0OO00o<C0274OooOo0O.OooO0O0> OooOo0;

    @InterfaceC1993ka
    public final InterfaceC4236oo0OO00o<FG> OooOo00;

    @InterfaceC1993ka
    public final InterfaceC4236oo0OO00o<AbstractC3378oO0o0o0> OooOo0O;

    @InterfaceC0687Ja
    public VM OooOo0o;

    /* JADX INFO: renamed from: androidx.lifecycle.OooOo0$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4236oo0OO00o<AbstractC3378oO0o0o0.OooO00o> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(0);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final AbstractC3378oO0o0o0.OooO00o OooOO0O() {
            return AbstractC3378oO0o0o0.OooO00o.OooO0O0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC4823oooOooOo
    public C0273OooOo0(@InterfaceC1993ka InterfaceC4849oooo0Oo0<VM> interfaceC4849oooo0Oo0, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends FG> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends C0274OooOo0O.OooO0O0> interfaceC4236oo0OO00o2) {
        this(interfaceC4849oooo0Oo0, interfaceC4236oo0OO00o, interfaceC4236oo0OO00o2, null, 8, null);
        C4897ooooo0.OooOOOo(interfaceC4849oooo0Oo0, "viewModelClass");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "storeProducer");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o2, "factoryProducer");
    }

    @Override // com.ninja.engine.O00O0O0
    public boolean OooO00o() {
        return this.OooOo0o != null;
    }

    @Override // com.ninja.engine.O00O0O0
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public VM getValue() {
        VM vm = this.OooOo0o;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) new C0274OooOo0O(this.OooOo00.OooOO0O(), this.OooOo0.OooOO0O(), this.OooOo0O.OooOO0O()).OooO00o(C4812oooOoOo.OooO0Oo(this.OooOOoo));
        this.OooOo0o = vm2;
        return vm2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4823oooOooOo
    public C0273OooOo0(@InterfaceC1993ka InterfaceC4849oooo0Oo0<VM> interfaceC4849oooo0Oo0, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends FG> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends C0274OooOo0O.OooO0O0> interfaceC4236oo0OO00o2, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends AbstractC3378oO0o0o0> interfaceC4236oo0OO00o3) {
        C4897ooooo0.OooOOOo(interfaceC4849oooo0Oo0, "viewModelClass");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "storeProducer");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o2, "factoryProducer");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o3, "extrasProducer");
        this.OooOOoo = interfaceC4849oooo0Oo0;
        this.OooOo00 = interfaceC4236oo0OO00o;
        this.OooOo0 = interfaceC4236oo0OO00o2;
        this.OooOo0O = interfaceC4236oo0OO00o3;
    }

    public /* synthetic */ C0273OooOo0(InterfaceC4849oooo0Oo0 interfaceC4849oooo0Oo0, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o2, InterfaceC4236oo0OO00o interfaceC4236oo0OO00o3, int i, C3469oOO000oo c3469oOO000oo) {
        this(interfaceC4849oooo0Oo0, interfaceC4236oo0OO00o, interfaceC4236oo0OO00o2, (i & 8) != 0 ? OooO00o.OooOo00 : interfaceC4236oo0OO00o3);
    }
}
