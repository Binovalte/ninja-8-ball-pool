package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0oOOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2967o0oOOooo<E> {

    /* JADX INFO: renamed from: com.ninja.engine.o0oOOooo$OooO00o */
    public static final class OooO00o {

        /* JADX INFO: renamed from: com.ninja.engine.o0oOOooo$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.ChannelIterator$DefaultImpls", f = "Channel.kt", i = {0}, l = {584}, m = "next", n = {"this"}, s = {"L$0"})
        public static final class C0094OooO00o<E> extends AbstractC3293oO0O0ooO {
            public int OooOo;
            public Object OooOo0O;
            public /* synthetic */ Object OooOo0o;

            public C0094OooO00o(InterfaceC3787oOo00OOO<? super C0094OooO00o> interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0o = obj;
                this.OooOo |= Integer.MIN_VALUE;
                return OooO00o.OooO00o(null, this);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @InterfaceC4821oooOooO0(name = "next")
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        public static /* synthetic */ Object OooO00o(InterfaceC2967o0oOOooo interfaceC2967o0oOOooo, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C0094OooO00o c0094OooO00o;
            if (interfaceC3787oOo00OOO instanceof C0094OooO00o) {
                c0094OooO00o = (C0094OooO00o) interfaceC3787oOo00OOO;
                int i = c0094OooO00o.OooOo;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0094OooO00o.OooOo = i - Integer.MIN_VALUE;
                } else {
                    c0094OooO00o = new C0094OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                c0094OooO00o = new C0094OooO00o(interfaceC3787oOo00OOO);
            }
            Object objOooO00o = c0094OooO00o.OooOo0o;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = c0094OooO00o.OooOo;
            if (i2 == 0) {
                C1301an.OooOOO(objOooO00o);
                c0094OooO00o.OooOo0O = interfaceC2967o0oOOooo;
                c0094OooO00o.OooOo = 1;
                objOooO00o = interfaceC2967o0oOOooo.OooO00o(c0094OooO00o);
                if (objOooO00o == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC2967o0oOOooo = (InterfaceC2967o0oOOooo) c0094OooO00o.OooOo0O;
                C1301an.OooOOO(objOooO00o);
            }
            if (((Boolean) objOooO00o).booleanValue()) {
                return interfaceC2967o0oOOooo.next();
            }
            throw new C3097o0ooo00o(C2973o0oOo0O.OooO00o);
        }
    }

    @InterfaceC0687Ja
    Object OooO00o(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO);

    @InterfaceC4821oooOooO0(name = "next")
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
    /* synthetic */ Object OooO0O0(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO);

    E next();
}
