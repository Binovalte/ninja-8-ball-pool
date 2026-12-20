package com.ninja.engine;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class O0OO0o {

    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.LintKt$retry$1", f = "Lint.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<Throwable, InterfaceC3787oOo00OOO<? super Boolean>, Object> {
        public int OooOo0o;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO00o(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka Throwable th, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(th, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            C4721oooO00O0.OooOO0o();
            if (this.OooOo0o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
            return C2971o0oOo000.OooO00o(true);
        }
    }

    @InterfaceC1993ka
    public static final InterfaceC3333oO0OoO OooO(@InterfaceC1993ka InterfaceC4070oo000oo0<?> interfaceC4070oo000oo0) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "cancel() is resolved into the extension of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext().cancel() instead or specify the receiver of cancel() explicitly", replaceWith = @InterfaceC0661Il(expression = "currentCoroutineContext().cancel(cause)", imports = {}))
    public static final void OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<?> interfaceC4070oo000oo0, @InterfaceC0687Ja CancellationException cancellationException) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    public static /* synthetic */ void OooO0O0(InterfaceC4070oo000oo0 interfaceC4070oo000oo0, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        OooO00o(interfaceC4070oo000oo0, cancellationException);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Applying 'cancellable' to a SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion.", replaceWith = @InterfaceC0661Il(expression = "this", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC2012kr<? extends T> interfaceC2012kr) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "SharedFlow never completes, so this operator typically has not effect, it can only catch exceptions from 'onSubscribe' operator", replaceWith = @InterfaceC0661Il(expression = "this", imports = {}))
    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC4066oo000oO<T> OooO0Oo(InterfaceC2012kr<? extends T> interfaceC2012kr, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
        return C4081oo00O00o.OooOo0(interfaceC2012kr, interfaceC4245oo0OOO00);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "SharedFlow never completes, so this terminal operation never completes.")
    @InterfaceC4629ooOoO0
    public static final <T> Object OooO0o(InterfaceC2012kr<? extends T> interfaceC2012kr, InterfaceC3787oOo00OOO<? super Integer> interfaceC3787oOo00OOO) {
        C4631ooOoO000.OooO0o0(0);
        Object objOoooOo0 = C4081oo00O00o.OoooOo0(interfaceC2012kr, interfaceC3787oOo00OOO);
        C4631ooOoO000.OooO0o0(1);
        return objOoooOo0;
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Applying 'conflate' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion.", replaceWith = @InterfaceC0661Il(expression = "this", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC1644fv<? extends T> interfaceC1644fv) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Applying 'distinctUntilChanged' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion.", replaceWith = @InterfaceC0661Il(expression = "this", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka InterfaceC1644fv<? extends T> interfaceC1644fv) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Applying 'flowOn' to SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion.", replaceWith = @InterfaceC0661Il(expression = "this", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooO0oo(@InterfaceC1993ka InterfaceC2012kr<? extends T> interfaceC2012kr, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    public static final boolean OooOO0O(@InterfaceC1993ka InterfaceC4070oo000oo0<?> interfaceC4070oo000oo0) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooOOO(InterfaceC2012kr interfaceC2012kr, long j, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Long.MAX_VALUE;
        }
        if ((i & 2) != 0) {
            interfaceC4244oo0OO0oo = new OooO00o(null);
        }
        return C4081oo00O00o.o000O00O(interfaceC2012kr, j, interfaceC4244oo0OO0oo);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "SharedFlow never completes, so this operator has no effect.", replaceWith = @InterfaceC0661Il(expression = "this", imports = {}))
    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC4066oo000oO<T> OooOOO0(InterfaceC2012kr<? extends T> interfaceC2012kr, long j, InterfaceC4244oo0OO0oo<? super Throwable, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4244oo0OO0oo) {
        return C4081oo00O00o.o000O00O(interfaceC2012kr, j, interfaceC4244oo0OO0oo);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "SharedFlow never completes, so this operator has no effect.", replaceWith = @InterfaceC0661Il(expression = "this", imports = {}))
    @InterfaceC4629ooOoO0
    public static final <T> InterfaceC4066oo000oO<T> OooOOOO(InterfaceC2012kr<? extends T> interfaceC2012kr, InterfaceC4247oo0OOOo<? super InterfaceC4070oo000oo0<? super T>, ? super Throwable, ? super Long, ? super InterfaceC3787oOo00OOO<? super Boolean>, ? extends Object> interfaceC4247oo0OOOo) {
        return C4081oo00O00o.o000O0Oo(interfaceC2012kr, interfaceC4247oo0OOOo);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "SharedFlow never completes, so this terminal operation never completes.")
    @InterfaceC4629ooOoO0
    public static final <T> Object OooOOOo(InterfaceC2012kr<? extends T> interfaceC2012kr, InterfaceC3787oOo00OOO<? super List<? extends T>> interfaceC3787oOo00OOO) {
        C4631ooOoO000.OooO0o0(0);
        Object objOooO0OO = C4083oo00O0O0.OooO0OO(interfaceC2012kr, null, interfaceC3787oOo00OOO, 1, null);
        C4631ooOoO000.OooO0o0(1);
        return objOooO0OO;
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.WARNING, message = "SharedFlow never completes, so this terminal operation never completes.")
    @InterfaceC4629ooOoO0
    public static final <T> Object OooOOo0(InterfaceC2012kr<? extends T> interfaceC2012kr, InterfaceC3787oOo00OOO<? super Set<? extends T>> interfaceC3787oOo00OOO) {
        C4631ooOoO000.OooO0o0(0);
        Object objOooO0o0 = C4083oo00O0O0.OooO0o0(interfaceC2012kr, null, interfaceC3787oOo00OOO, 1, null);
        C4631ooOoO000.OooO0o0(1);
        return objOooO0o0;
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "coroutineContext is resolved into the property of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext() instead or specify the receiver of coroutineContext explicitly", replaceWith = @InterfaceC0661Il(expression = "currentCoroutineContext()", imports = {}))
    public static /* synthetic */ void OooOO0(InterfaceC4070oo000oo0 interfaceC4070oo000oo0) {
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "isActive is resolved into the extension of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext().isActive or cancellable() operator instead or specify the receiver of isActive explicitly. Additionally, flow {} builder emissions are cancellable by default.", replaceWith = @InterfaceC0661Il(expression = "currentCoroutineContext().isActive", imports = {}))
    public static /* synthetic */ void OooOO0o(InterfaceC4070oo000oo0 interfaceC4070oo000oo0) {
    }
}
