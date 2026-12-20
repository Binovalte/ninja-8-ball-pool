package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oo00O000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4074oo00O000 {

    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO */
    public static final class OooO implements InterfaceC4066oo000oO<Long> {
        public final /* synthetic */ long[] OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8", f = "Builders.kt", i = {0, 0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d15", "$this$forEach$iv"}, s = {"L$0", "L$1"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public int OooOoOO;
            public int OooOoo0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO.this.OooO00o(null, this);
            }
        }

        public OooO(long[] jArr) {
            this.OooOOoo = jArr;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0061 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:19:0x0062). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @com.ninja.engine.InterfaceC0687Ja
        public java.lang.Object OooO00o(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4070oo000oo0<? super java.lang.Long> r8, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.ninja.engine.C4074oo00O000.OooO.OooO00o
                if (r0 == 0) goto L13
                r0 = r9
                com.ninja.engine.oo00O000$OooO$OooO00o r0 = (com.ninja.engine.C4074oo00O000.OooO.OooO00o) r0
                int r1 = r0.OooOo0o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.OooOo0o = r1
                goto L18
            L13:
                com.ninja.engine.oo00O000$OooO$OooO00o r0 = new com.ninja.engine.oo00O000$OooO$OooO00o
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.OooOo0O
                java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r2 = r0.OooOo0o
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r8 = r0.OooOoo0
                int r2 = r0.OooOoOO
                java.lang.Object r4 = r0.OooOoO
                long[] r4 = (long[]) r4
                java.lang.Object r5 = r0.OooOoO0
                com.ninja.engine.oo000oo0 r5 = (com.ninja.engine.InterfaceC4070oo000oo0) r5
                com.ninja.engine.C1301an.OooOOO(r9)
                r9 = r5
                goto L62
            L36:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3e:
                com.ninja.engine.C1301an.OooOOO(r9)
                long[] r9 = r7.OooOOoo
                int r2 = r9.length
                r4 = 0
                r4 = r9
                r9 = r8
                r8 = r2
                r2 = 0
            L49:
                if (r2 >= r8) goto L64
                r5 = r4[r2]
                java.lang.Long r5 = com.ninja.engine.C2971o0oOo000.OooO0oO(r5)
                r0.OooOoO0 = r9
                r0.OooOoO = r4
                r0.OooOoOO = r2
                r0.OooOoo0 = r8
                r0.OooOo0o = r3
                java.lang.Object r5 = r9.OooO0Oo(r5, r0)
                if (r5 != r1) goto L62
                return r1
            L62:
                int r2 = r2 + r3
                goto L49
            L64:
                com.ninja.engine.hE r8 = com.ninja.engine.C1736hE.OooO00o
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4074oo00O000.OooO.OooO00o(com.ninja.engine.oo000oo0, com.ninja.engine.oOo00OOO):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO00o */
    public static final class OooO00o implements InterfaceC4066oo000oO<Long> {
        public final /* synthetic */ OOOOO0O OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d19"}, s = {"L$0"})
        public static final class C0114OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public C0114OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO00o.this.OooO00o(null, this);
            }
        }

        public OooO00o(OOOOO0O ooooo0o) {
            this.OooOOoo = ooooo0o;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super Long> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C0114OooO00o c0114OooO00o;
            InterfaceC4070oo000oo0 interfaceC4070oo000oo1;
            Iterator<Long> it;
            if (interfaceC3787oOo00OOO instanceof C0114OooO00o) {
                c0114OooO00o = (C0114OooO00o) interfaceC3787oOo00OOO;
                int i = c0114OooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0114OooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    c0114OooO00o = new C0114OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                c0114OooO00o = new C0114OooO00o(interfaceC3787oOo00OOO);
            }
            Object obj = c0114OooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = c0114OooO00o.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo0;
                it = this.OooOOoo.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) c0114OooO00o.OooOoO;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = (InterfaceC4070oo000oo0) c0114OooO00o.OooOoO0;
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo2;
            }
            while (it.hasNext()) {
                Long lOooO0oO = C2971o0oOo000.OooO0oO(((oOOO0O00) it).OooO0O0());
                c0114OooO00o.OooOoO0 = interfaceC4070oo000oo1;
                c0114OooO00o.OooOoO = it;
                c0114OooO00o.OooOo0o = 1;
                if (interfaceC4070oo000oo1.OooO0Oo(lOooO0oO, c0114OooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0O0 */
    public static final class OooO0O0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4236oo0OO00o OooOOoo;

        public OooO0O0(InterfaceC4236oo0OO00o interfaceC4236oo0OO00o) {
            this.OooOOoo = interfaceC4236oo0OO00o;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO0Oo = interfaceC4070oo000oo0.OooO0Oo((Object) this.OooOOoo.OooOO0O(), interfaceC3787oOo00OOO);
            return objOooO0Oo == C4721oooO00O0.OooOO0o() ? objOooO0Oo : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0OO */
    public static final class OooO0OO<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0OO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2", f = "Builders.kt", i = {}, l = {113, 113}, m = "collect", n = {}, s = {})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO0OO.this.OooO00o(null, this);
            }
        }

        public OooO0OO(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooOOoo = interfaceC4234oo0OO00;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
            Object objOooOoO = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo0o;
            if (i2 != 0) {
                if (i2 == 1) {
                    interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) oooO00o.OooOoO0;
                    C1301an.OooOOO(objOooOoO);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(objOooOoO);
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(objOooOoO);
            InterfaceC4234oo0OO00 interfaceC4234oo0OO00 = this.OooOOoo;
            oooO00o.OooOoO0 = interfaceC4070oo000oo0;
            oooO00o.OooOo0o = 1;
            C4631ooOoO000.OooO0o0(6);
            objOooOoO = interfaceC4234oo0OO00.OooOoO(oooO00o);
            C4631ooOoO000.OooO0o0(7);
            if (objOooOoO == objOooOO0o) {
                return objOooOO0o;
            }
            oooO00o.OooOoO0 = null;
            oooO00o.OooOo0o = 2;
            if (interfaceC4070oo000oo0.OooO0Oo(objOooOoO, oooO00o) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4075OooO0Oo<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Iterable OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0Oo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d3"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return C4075OooO0Oo.this.OooO00o(null, this);
            }
        }

        public C4075OooO0Oo(Iterable iterable) {
            this.OooOOoo = iterable;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            InterfaceC4070oo000oo0 interfaceC4070oo000oo1;
            Iterator<T> it;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo0;
                it = this.OooOOoo.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) oooO00o.OooOoO;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = (InterfaceC4070oo000oo0) oooO00o.OooOoO0;
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo2;
            }
            while (it.hasNext()) {
                T next = it.next();
                oooO00o.OooOoO0 = interfaceC4070oo000oo1;
                oooO00o.OooOoO = it;
                oooO00o.OooOo0o = 1;
                if (interfaceC4070oo000oo1.OooO0Oo(next, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0o */
    public static final class OooO0o<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ InterfaceC1367bq OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0o$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d7"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooO0o.this.OooO00o(null, this);
            }
        }

        public OooO0o(InterfaceC1367bq interfaceC1367bq) {
            this.OooOOoo = interfaceC1367bq;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            InterfaceC4070oo000oo0 interfaceC4070oo000oo1;
            Iterator<T> it;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo0;
                it = this.OooOOoo.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) oooO00o.OooOoO;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = (InterfaceC4070oo000oo0) oooO00o.OooOoO0;
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo2;
            }
            while (it.hasNext()) {
                T next = it.next();
                oooO00o.OooOoO0 = interfaceC4070oo000oo1;
                oooO00o.OooOoO = it;
                oooO00o.OooOo0o = 1;
                if (interfaceC4070oo000oo1.OooO0Oo(next, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0o0, reason: case insensitive filesystem */
    public static final class C4076OooO0o0<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Iterator OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0o0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d5"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return C4076OooO0o0.this.OooO00o(null, this);
            }
        }

        public C4076OooO0o0(Iterator it) {
            this.OooOOoo = it;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            InterfaceC4070oo000oo0 interfaceC4070oo000oo1;
            Iterator it;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo0;
                it = this.OooOOoo;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) oooO00o.OooOoO;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = (InterfaceC4070oo000oo0) oooO00o.OooOoO0;
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo2;
            }
            while (it.hasNext()) {
                Object next = it.next();
                oooO00o.OooOoO0 = interfaceC4070oo000oo1;
                oooO00o.OooOoO = it;
                oooO00o.OooOo0o = 1;
                if (interfaceC4070oo000oo1.OooO0Oo(next, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0oO, reason: case insensitive filesystem */
    public static final class C4077OooO0oO<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Object[] OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0oO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6", f = "Builders.kt", i = {0, 0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d11", "$this$forEach$iv"}, s = {"L$0", "L$1"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public int OooOoOO;
            public int OooOoo0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return C4077OooO0oO.this.OooO00o(null, this);
            }
        }

        public C4077OooO0oO(Object[] objArr) {
            this.OooOOoo = objArr;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:18:0x005d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v4, types: [com.ninja.engine.oo000oo0, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARN: Type inference failed for: r8v8 */
        /* JADX WARN: Type inference failed for: r8v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005b -> B:19:0x005e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @com.ninja.engine.InterfaceC0687Ja
        public java.lang.Object OooO00o(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4070oo000oo0<? super T> r7, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ninja.engine.C4074oo00O000.C4077OooO0oO.OooO00o
                if (r0 == 0) goto L13
                r0 = r8
                com.ninja.engine.oo00O000$OooO0oO$OooO00o r0 = (com.ninja.engine.C4074oo00O000.C4077OooO0oO.OooO00o) r0
                int r1 = r0.OooOo0o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.OooOo0o = r1
                goto L18
            L13:
                com.ninja.engine.oo00O000$OooO0oO$OooO00o r0 = new com.ninja.engine.oo00O000$OooO0oO$OooO00o
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.OooOo0O
                java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r2 = r0.OooOo0o
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r7 = r0.OooOoo0
                int r2 = r0.OooOoOO
                java.lang.Object r4 = r0.OooOoO
                java.lang.Object[] r4 = (java.lang.Object[]) r4
                java.lang.Object r5 = r0.OooOoO0
                com.ninja.engine.oo000oo0 r5 = (com.ninja.engine.InterfaceC4070oo000oo0) r5
                com.ninja.engine.C1301an.OooOOO(r8)
                r8 = r5
                goto L5e
            L36:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3e:
                com.ninja.engine.C1301an.OooOOO(r8)
                java.lang.Object[] r8 = r6.OooOOoo
                int r2 = r8.length
                r4 = 0
                r4 = r8
                r8 = r7
                r7 = r2
                r2 = 0
            L49:
                if (r2 >= r7) goto L60
                r5 = r4[r2]
                r0.OooOoO0 = r8
                r0.OooOoO = r4
                r0.OooOoOO = r2
                r0.OooOoo0 = r7
                r0.OooOo0o = r3
                java.lang.Object r5 = r8.OooO0Oo(r5, r0)
                if (r5 != r1) goto L5e
                return r1
            L5e:
                int r2 = r2 + r3
                goto L49
            L60:
                com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4074oo00O000.C4077OooO0oO.OooO00o(com.ninja.engine.oo000oo0, com.ninja.engine.oOo00OOO):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0oo, reason: case insensitive filesystem */
    public static final class C4078OooO0oo implements InterfaceC4066oo000oO<Integer> {
        public final /* synthetic */ int[] OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooO0oo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7", f = "Builders.kt", i = {0, 0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d13", "$this$forEach$iv"}, s = {"L$0", "L$1"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public int OooOoOO;
            public int OooOoo0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return C4078OooO0oo.this.OooO00o(null, this);
            }
        }

        public C4078OooO0oo(int[] iArr) {
            this.OooOOoo = iArr;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0061 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:19:0x0062). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @com.ninja.engine.InterfaceC0687Ja
        public java.lang.Object OooO00o(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4070oo000oo0<? super java.lang.Integer> r7, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ninja.engine.C4074oo00O000.C4078OooO0oo.OooO00o
                if (r0 == 0) goto L13
                r0 = r8
                com.ninja.engine.oo00O000$OooO0oo$OooO00o r0 = (com.ninja.engine.C4074oo00O000.C4078OooO0oo.OooO00o) r0
                int r1 = r0.OooOo0o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.OooOo0o = r1
                goto L18
            L13:
                com.ninja.engine.oo00O000$OooO0oo$OooO00o r0 = new com.ninja.engine.oo00O000$OooO0oo$OooO00o
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.OooOo0O
                java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r2 = r0.OooOo0o
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r7 = r0.OooOoo0
                int r2 = r0.OooOoOO
                java.lang.Object r4 = r0.OooOoO
                int[] r4 = (int[]) r4
                java.lang.Object r5 = r0.OooOoO0
                com.ninja.engine.oo000oo0 r5 = (com.ninja.engine.InterfaceC4070oo000oo0) r5
                com.ninja.engine.C1301an.OooOOO(r8)
                r8 = r5
                goto L62
            L36:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3e:
                com.ninja.engine.C1301an.OooOOO(r8)
                int[] r8 = r6.OooOOoo
                int r2 = r8.length
                r4 = 0
                r4 = r8
                r8 = r7
                r7 = r2
                r2 = 0
            L49:
                if (r2 >= r7) goto L64
                r5 = r4[r2]
                java.lang.Integer r5 = com.ninja.engine.C2971o0oOo000.OooO0o(r5)
                r0.OooOoO0 = r8
                r0.OooOoO = r4
                r0.OooOoOO = r2
                r0.OooOoo0 = r7
                r0.OooOo0o = r3
                java.lang.Object r5 = r8.OooO0Oo(r5, r0)
                if (r5 != r1) goto L62
                return r1
            L62:
                int r2 = r2 + r3
                goto L49
            L64:
                com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4074oo00O000.C4078OooO0oo.OooO00o(com.ninja.engine.oo000oo0, com.ninja.engine.oOo00OOO):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0 */
    public static final class OooOO0 implements InterfaceC4066oo000oO<Integer> {
        public final /* synthetic */ C4661ooOoOoo OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9", f = "Builders.kt", i = {0}, l = {115}, m = "collect", n = {"$this$asFlow_u24lambda_u2d17"}, s = {"L$0"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooOO0.this.OooO00o(null, this);
            }
        }

        public OooOO0(C4661ooOoOoo c4661ooOoOoo) {
            this.OooOOoo = c4661ooOoOoo;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super Integer> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO00o oooO00o;
            InterfaceC4070oo000oo0 interfaceC4070oo000oo1;
            Iterator<Integer> it;
            if (interfaceC3787oOo00OOO instanceof OooO00o) {
                oooO00o = (OooO00o) interfaceC3787oOo00OOO;
                int i = oooO00o.OooOo0o;
                if ((i & Integer.MIN_VALUE) != 0) {
                    oooO00o.OooOo0o = i - Integer.MIN_VALUE;
                } else {
                    oooO00o = new OooO00o(interfaceC3787oOo00OOO);
                }
            } else {
                oooO00o = new OooO00o(interfaceC3787oOo00OOO);
            }
            Object obj = oooO00o.OooOo0O;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i2 = oooO00o.OooOo0o;
            if (i2 == 0) {
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo0;
                it = this.OooOOoo.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) oooO00o.OooOoO;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = (InterfaceC4070oo000oo0) oooO00o.OooOoO0;
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo1 = interfaceC4070oo000oo2;
            }
            while (it.hasNext()) {
                Integer numOooO0o = C2971o0oOo000.OooO0o(((AbstractC4652ooOoOOoO) it).OooO0O0());
                oooO00o.OooOoO0 = interfaceC4070oo000oo1;
                oooO00o.OooOoO = it;
                oooO00o.OooOo0o = 1;
                if (interfaceC4070oo000oo1.OooO0Oo(numOooO0o, oooO00o) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0O */
    public static final class OooOO0O<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Object[] OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0O$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1", f = "Builders.kt", i = {0, 0}, l = {114}, m = "collect", n = {"this", "$this$flowOf_u24lambda_u2d8"}, s = {"L$0", "L$1"})
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;
            public Object OooOoO;
            public Object OooOoO0;
            public int OooOoOO;
            public int OooOoo0;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooOO0O.this.OooO00o(null, this);
            }
        }

        public OooOO0O(Object[] objArr) {
            this.OooOOoo = objArr;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:18:0x005f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v4 */
        /* JADX WARN: Type inference failed for: r9v5, types: [com.ninja.engine.oo000oo0, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference failed for: r9v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005d -> B:19:0x0060). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @com.ninja.engine.InterfaceC0687Ja
        public java.lang.Object OooO00o(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4070oo000oo0<? super T> r8, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<? super com.ninja.engine.C1736hE> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.ninja.engine.C4074oo00O000.OooOO0O.OooO00o
                if (r0 == 0) goto L13
                r0 = r9
                com.ninja.engine.oo00O000$OooOO0O$OooO00o r0 = (com.ninja.engine.C4074oo00O000.OooOO0O.OooO00o) r0
                int r1 = r0.OooOo0o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.OooOo0o = r1
                goto L18
            L13:
                com.ninja.engine.oo00O000$OooOO0O$OooO00o r0 = new com.ninja.engine.oo00O000$OooOO0O$OooO00o
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.OooOo0O
                java.lang.Object r1 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r2 = r0.OooOo0o
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r8 = r0.OooOoo0
                int r2 = r0.OooOoOO
                java.lang.Object r4 = r0.OooOoO
                com.ninja.engine.oo000oo0 r4 = (com.ninja.engine.InterfaceC4070oo000oo0) r4
                java.lang.Object r5 = r0.OooOoO0
                com.ninja.engine.oo00O000$OooOO0O r5 = (com.ninja.engine.C4074oo00O000.OooOO0O) r5
                com.ninja.engine.C1301an.OooOOO(r9)
                r9 = r4
                goto L60
            L36:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3e:
                com.ninja.engine.C1301an.OooOOO(r9)
                java.lang.Object[] r9 = r7.OooOOoo
                int r9 = r9.length
                r2 = 0
                r5 = r7
                r6 = r9
                r9 = r8
                r8 = r6
            L49:
                if (r2 >= r8) goto L62
                java.lang.Object[] r4 = r5.OooOOoo
                r4 = r4[r2]
                r0.OooOoO0 = r5
                r0.OooOoO = r9
                r0.OooOoOO = r2
                r0.OooOoo0 = r8
                r0.OooOo0o = r3
                java.lang.Object r4 = r9.OooO0Oo(r4, r0)
                if (r4 != r1) goto L60
                return r1
            L60:
                int r2 = r2 + r3
                goto L49
            L62:
                com.ninja.engine.hE r8 = com.ninja.engine.C1736hE.OooO00o
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4074oo00O000.OooOO0O.OooO00o(com.ninja.engine.oo000oo0, com.ninja.engine.oOo00OOO):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00O000$OooOO0o, reason: case insensitive filesystem */
    public static final class C4079OooOO0o<T> implements InterfaceC4066oo000oO<T> {
        public final /* synthetic */ Object OooOOoo;

        public C4079OooOO0o(Object obj) {
            this.OooOOoo = obj;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO0Oo = interfaceC4070oo000oo0.OooO0Oo((Object) this.OooOOoo, interfaceC3787oOo00OOO);
            return objOooO0Oo == C4721oooO00O0.OooOO0o() ? objOooO0Oo : C1736hE.OooO00o;
        }
    }

    @InterfaceC1993ka
    public static final InterfaceC4066oo000oO<Long> OooO(@InterfaceC1993ka long[] jArr) {
        return new OooO(jArr);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        return new OooO0O0(interfaceC4236oo0OO00o);
    }

    @InterfaceC4140oo00OOOo
    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0O0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4234oo0OO00) {
        return new OooO0OO(interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final InterfaceC4066oo000oO<Integer> OooO0OO(@InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        return new OooOO0(c4661ooOoOoo);
    }

    @InterfaceC1993ka
    public static final InterfaceC4066oo000oO<Long> OooO0Oo(@InterfaceC1993ka OOOOO0O ooooo0o) {
        return new OooO00o(ooooo0o);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o(@InterfaceC1993ka Iterable<? extends T> iterable) {
        return new C4075OooO0Oo(iterable);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0o0(@InterfaceC1993ka InterfaceC1367bq<? extends T> interfaceC1367bq) {
        return new OooO0o(interfaceC1367bq);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooO0oO(@InterfaceC1993ka Iterator<? extends T> it) {
        return new C4076OooO0o0(it);
    }

    @InterfaceC1993ka
    public static final InterfaceC4066oo000oO<Integer> OooO0oo(@InterfaceC1993ka int[] iArr) {
        return new C4078OooO0oo(iArr);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOO0(@InterfaceC1993ka T[] tArr) {
        return new C4077OooO0oO(tArr);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOO0O(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new C2879o0o000Oo(interfaceC4244oo0OO0oo, null, 0, null, 14, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOO0o(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC0950Ph<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new C2962o0oOOoOO(interfaceC4244oo0OO0oo, null, 0, null, 14, null);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOO(@InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4244oo0OO0oo<? super InterfaceC4070oo000oo0<? super T>, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        return new C1302ao(interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOO0() {
        return C3752oOOooOoO.OooOOoo;
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOOO(T t) {
        return new C4079OooOO0o(t);
    }

    @InterfaceC1993ka
    public static final <T> InterfaceC4066oo000oO<T> OooOOOo(@InterfaceC1993ka T... tArr) {
        return new OooOO0O(tArr);
    }
}
