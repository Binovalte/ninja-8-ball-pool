package com.ninja.engine;

import java.util.List;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: com.ninja.engine.av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1309av implements InterfaceC5188sr {
    public final long OooO0O0;
    public final long OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.av$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", i = {1, 2, 3}, l = {178, 180, 182, 183, 185}, m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, s = {"L$0", "L$0", "L$0"})
    public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super EnumC5046qr>, Integer, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public /* synthetic */ int OooOoO0;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(3, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        public /* bridge */ /* synthetic */ Object OooOo0o(InterfaceC4070oo000oo0<? super EnumC5046qr> interfaceC4070oo000oo0, Integer num, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return Oooo(interfaceC4070oo000oo0, num.intValue(), interfaceC3787oOo00OOO);
        }

        @InterfaceC0687Ja
        public final Object Oooo(@InterfaceC1993ka InterfaceC4070oo000oo0<? super EnumC5046qr> interfaceC4070oo000oo0, int i, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = C1309av.this.new OooO00o(interfaceC3787oOo00OOO);
            oooO00o.OooOo = interfaceC4070oo000oo0;
            oooO00o.OooOoO0 = i;
            return oooO00o.Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:28:0x007c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x008d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x009b A[RETURN] */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
            EnumC5046qr enumC5046qr;
            long j;
            EnumC5046qr enumC5046qr2;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                        C1301an.OooOOO(obj);
                        if (C1309av.this.OooO0OO > 0) {
                            enumC5046qr = EnumC5046qr.STOP;
                            this.OooOo = interfaceC4070oo000oo0;
                            this.OooOo0o = 3;
                            if (interfaceC4070oo000oo0.OooO0Oo(enumC5046qr, this) == objOooOO0o) {
                                return objOooOO0o;
                            }
                            j = C1309av.this.OooO0OO;
                            this.OooOo = interfaceC4070oo000oo0;
                            this.OooOo0o = 4;
                            if (C3492oOO0O00o.OooO0O0(j, this) == objOooOO0o) {
                                return objOooOO0o;
                            }
                        }
                    } else if (i == 3) {
                        interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                        C1301an.OooOOO(obj);
                        j = C1309av.this.OooO0OO;
                        this.OooOo = interfaceC4070oo000oo0;
                        this.OooOo0o = 4;
                        if (C3492oOO0O00o.OooO0O0(j, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                    } else if (i == 4) {
                        interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                        C1301an.OooOOO(obj);
                    } else if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    enumC5046qr2 = EnumC5046qr.STOP_AND_RESET_REPLAY_CACHE;
                    this.OooOo = null;
                    this.OooOo0o = 5;
                    if (interfaceC4070oo000oo0.OooO0Oo(enumC5046qr2, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                }
                C1301an.OooOOO(obj);
            } else {
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                if (this.OooOoO0 > 0) {
                    EnumC5046qr enumC5046qr3 = EnumC5046qr.START;
                    this.OooOo0o = 1;
                    if (interfaceC4070oo000oo0.OooO0Oo(enumC5046qr3, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    long j2 = C1309av.this.OooO0O0;
                    this.OooOo = interfaceC4070oo000oo0;
                    this.OooOo0o = 2;
                    if (C3492oOO0O00o.OooO0O0(j2, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                    if (C1309av.this.OooO0OO > 0) {
                        enumC5046qr = EnumC5046qr.STOP;
                        this.OooOo = interfaceC4070oo000oo0;
                        this.OooOo0o = 3;
                        if (interfaceC4070oo000oo0.OooO0Oo(enumC5046qr, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                        j = C1309av.this.OooO0OO;
                        this.OooOo = interfaceC4070oo000oo0;
                        this.OooOo0o = 4;
                        if (C3492oOO0O00o.OooO0O0(j, this) == objOooOO0o) {
                            return objOooOO0o;
                        }
                    }
                    enumC5046qr2 = EnumC5046qr.STOP_AND_RESET_REPLAY_CACHE;
                    this.OooOo = null;
                    this.OooOo0o = 5;
                    if (interfaceC4070oo000oo0.OooO0Oo(enumC5046qr2, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                }
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.av$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<EnumC5046qr, InterfaceC3787oOo00OOO<? super Boolean>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;

        public OooO0O0(InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO0O0 oooO0O0 = new OooO0O0(interfaceC3787oOo00OOO);
            oooO0O0.OooOo = obj;
            return oooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka EnumC5046qr enumC5046qr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
            return ((OooO0O0) OooOooo(enumC5046qr, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            C4721oooO00O0.OooOO0o();
            if (this.OooOo0o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
            return C2971o0oOo000.OooO00o(((EnumC5046qr) this.OooOo) != EnumC5046qr.START);
        }
    }

    public C1309av(long j, long j2) {
        this.OooO0O0 = j;
        this.OooO0OO = j2;
        if (j < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j + " ms) cannot be negative").toString());
        }
        if (j2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j2 + " ms) cannot be negative").toString());
    }

    @Override // com.ninja.engine.InterfaceC5188sr
    @InterfaceC1993ka
    public InterfaceC4066oo000oO<EnumC5046qr> OooO00o(@InterfaceC1993ka InterfaceC1644fv<Integer> interfaceC1644fv) {
        return C4081oo00O00o.Oooooo0(C4081oo00O00o.o0OoOo0(C4081oo00O00o.o000o0Oo(interfaceC1644fv, new OooO00o(null)), new OooO0O0(null)));
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C1309av) {
            C1309av c1309av = (C1309av) obj;
            if (this.OooO0O0 == c1309av.OooO0O0 && this.OooO0OO == c1309av.OooO0OO) {
                return true;
            }
        }
        return false;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return (C4038oo00000.OooO00o(this.OooO0O0) * 31) + C4038oo00000.OooO00o(this.OooO0OO);
    }

    @InterfaceC1993ka
    public String toString() {
        List listOooOO0 = C3112o0oooOo.OooOO0(2);
        if (this.OooO0O0 > 0) {
            listOooOO0.add("stopTimeout=" + this.OooO0O0 + "ms");
        }
        if (this.OooO0OO < Long.MAX_VALUE) {
            listOooOO0.add("replayExpiration=" + this.OooO0OO + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + C3124o0ooooo0.o00OO00o(C3112o0oooOo.OooO00o(listOooOO0), null, null, null, 0, null, null, 63, null) + ')';
    }
}
