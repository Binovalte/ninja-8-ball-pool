package com.ninja.engine;

import android.annotation.SuppressLint;
import androidx.lifecycle.C0262OooO0Oo;
import androidx.lifecycle.LiveData;

/* JADX INFO: renamed from: com.ninja.engine.o0ooo0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3100o0ooo0Oo<T> implements InterfaceC3099o0ooo0O0<T> {

    @InterfaceC1993ka
    public C0262OooO0Oo<T> OooO00o;

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.o0ooo0Oo$OooO00o */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", i = {}, l = {androidx.constraintlayout.widget.OooO0o.o000o000}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ C3100o0ooo0Oo<T> OooOo;
        public int OooOo0o;
        public final /* synthetic */ T OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(C3100o0ooo0Oo<T> c3100o0ooo0Oo, T t, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = c3100o0ooo0Oo;
            this.OooOoO0 = t;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO00o(this.OooOo, this.OooOoO0, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                C0262OooO0Oo<T> c0262OooO0OoOooO0OO = this.OooOo.OooO0OO();
                this.OooOo0o = 1;
                if (c0262OooO0OoOooO0OO.OooOo0O(this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            this.OooOo.OooO0OO().OooOOo(this.OooOoO0);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0ooo0Oo$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.LiveDataScopeImpl$emitSource$2", f = "CoroutineLiveData.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super oOOO0OO0>, Object> {
        public final /* synthetic */ C3100o0ooo0Oo<T> OooOo;
        public int OooOo0o;
        public final /* synthetic */ LiveData<T> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(C3100o0ooo0Oo<T> c3100o0ooo0Oo, LiveData<T> liveData, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = c3100o0ooo0Oo;
            this.OooOoO0 = liveData;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO0O0(this.OooOo, this.OooOoO0, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super oOOO0OO0> interfaceC3787oOo00OOO) {
            return ((OooO0O0) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                C0262OooO0Oo<T> c0262OooO0OoOooO0OO = this.OooOo.OooO0OO();
                LiveData<T> liveData = this.OooOoO0;
                this.OooOo0o = 1;
                obj = c0262OooO0OoOooO0OO.OooOo0o(liveData, this);
                if (obj == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return obj;
        }
    }

    public C3100o0ooo0Oo(@InterfaceC1993ka C0262OooO0Oo<T> c0262OooO0Oo, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C4897ooooo0.OooOOOo(c0262OooO0Oo, "target");
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "context");
        this.OooO00o = c0262OooO0Oo;
        this.OooO0O0 = interfaceC3333oO0OoO.OoooOO0(C3564oOOO00Oo.OooO0o0().o0000o0O());
    }

    @Override // com.ninja.engine.InterfaceC3099o0ooo0O0
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka LiveData<T> liveData, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super oOOO0OO0> interfaceC3787oOo00OOO) {
        return C2816o0OoO0Oo.OooO0oo(this.OooO0O0, new OooO0O0(this, liveData, null), interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.InterfaceC3099o0ooo0O0
    @InterfaceC0687Ja
    public T OooO0O0() {
        return this.OooO00o.OooO0o();
    }

    @InterfaceC1993ka
    public final C0262OooO0Oo<T> OooO0OO() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC3099o0ooo0O0
    @SuppressLint({"NullSafeMutableLiveData"})
    @InterfaceC0687Ja
    public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) throws Throwable {
        Object objOooO0oo = C2816o0OoO0Oo.OooO0oo(this.OooO0O0, new OooO00o(this, t, null), interfaceC3787oOo00OOO);
        return objOooO0oo == C4721oooO00O0.OooOO0o() ? objOooO0oo : C1736hE.OooO00o;
    }

    public final void OooO0o0(@InterfaceC1993ka C0262OooO0Oo<T> c0262OooO0Oo) {
        C4897ooooo0.OooOOOo(c0262OooO0Oo, "<set-?>");
        this.OooO00o = c0262OooO0Oo;
    }
}
