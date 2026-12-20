package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oo00O0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4083oo00O0O0 {

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0O0$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", f = "Collection.kt", i = {0}, l = {26}, m = "toCollection", n = {"destination"}, s = {"L$0"})
    public static final class OooO00o<T, C extends Collection<? super T>> extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public Object OooOo0O;
        public /* synthetic */ Object OooOo0o;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0o = obj;
            this.OooOo |= Integer.MIN_VALUE;
            return C4081oo00O00o.o000o00O(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O0O0$OooO0O0 */
    public static final class OooO0O0<T> implements InterfaceC4070oo000oo0 {

        /* JADX INFO: Incorrect field signature: TC; */
        public final /* synthetic */ Collection OooOOoo;

        /* JADX WARN: Incorrect types in method signature: (TC;)V */
        public OooO0O0(Collection collection) {
            this.OooOOoo = collection;
        }

        @Override // com.ninja.engine.InterfaceC4070oo000oo0
        @InterfaceC0687Ja
        public final Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            this.OooOOoo.add(t);
            return C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @InterfaceC0687Ja
    public static final <T, C extends Collection<? super T>> Object OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C> interfaceC3787oOo00OOO) {
        OooO00o oooO00o;
        if (interfaceC3787oOo00OOO instanceof OooO00o) {
            oooO00o = (OooO00o) interfaceC3787oOo00OOO;
            int i = oooO00o.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO00o.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
        } else {
            oooO00o = new OooO00o(interfaceC3787oOo00OOO);
        }
        Object obj = oooO00o.OooOo0o;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO00o.OooOo;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Collection collection = (Collection) oooO00o.OooOo0O;
            C1301an.OooOOO(obj);
            return collection;
        }
        C1301an.OooOOO(obj);
        InterfaceC4070oo000oo0<? super Object> oooO0O0 = new OooO0O0<>(c);
        oooO00o.OooOo0O = c;
        oooO00o.OooOo = 1;
        return interfaceC4066oo000oO.OooO00o(oooO0O0, oooO00o) == objOooOO0o ? objOooOO0o : c;
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka List<T> list, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super List<? extends T>> interfaceC3787oOo00OOO) {
        return C4081oo00O00o.o000o00O(interfaceC4066oo000oO, list, interfaceC3787oOo00OOO);
    }

    public static /* synthetic */ Object OooO0OO(InterfaceC4066oo000oO interfaceC4066oo000oO, List list, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, int i, Object obj) {
        if ((i & 1) != 0) {
            list = new ArrayList();
        }
        return C4081oo00O00o.o000o00o(interfaceC4066oo000oO, list, interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    public static final <T> Object OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka Set<T> set, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super Set<? extends T>> interfaceC3787oOo00OOO) {
        return C4081oo00O00o.o000o00O(interfaceC4066oo000oO, set, interfaceC3787oOo00OOO);
    }

    public static /* synthetic */ Object OooO0o0(InterfaceC4066oo000oO interfaceC4066oo000oO, Set set, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, int i, Object obj) {
        if ((i & 1) != 0) {
            set = new LinkedHashSet();
        }
        return C4081oo00O00o.o000o0O0(interfaceC4066oo000oO, set, interfaceC3787oOo00OOO);
    }
}
