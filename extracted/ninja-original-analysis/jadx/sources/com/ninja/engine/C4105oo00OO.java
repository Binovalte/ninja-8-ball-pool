package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4105oo00OO {

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$5$2", f = "Zip.kt", i = {}, l = {238, 238}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO<R, T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO(InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooO> interfaceC3787oOo00OOO) {
            super(3, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka T[] tArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooO oooO = new OooO(this.OooOoO, interfaceC3787oOo00OOO);
            oooO.OooOo = interfaceC4070oo000oo0;
            oooO.OooOoO0 = tArr;
            return oooO.Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i != 0) {
                if (i == 1) {
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) this.OooOo;
                    C1301an.OooOOO(obj);
                    interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(obj);
            InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = (InterfaceC4070oo000oo0) this.OooOo;
            Object[] objArr = (Object[]) this.OooOoO0;
            InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> interfaceC4244oo0OO0oo = this.OooOoO;
            this.OooOo = interfaceC4070oo000oo2;
            this.OooOo0o = 1;
            obj = interfaceC4244oo0OO0oo.Ooooo00(objArr, this);
            interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
            if (obj == objOooOO0o) {
                return objOooOO0o;
            }
            this.OooOo = null;
            this.OooOo0o = 2;
            if (interfaceC4070oo000oo0.OooO0Oo(obj, this) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
            Object objOoooo00 = this.OooOoO.Ooooo00((Object[]) this.OooOoO0, this);
            C4631ooOoO000.OooO0o0(0);
            interfaceC4070oo000oo0.OooO0Oo(objOoooo00, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO00o */
    public static final class OooO00o<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4247oo0OOOo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO00o$OooO00o, reason: collision with other inner class name */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", f = "Zip.kt", i = {}, l = {333, 333}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0125OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0125OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4247oo0OOOo;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka Object[] objArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                C0125OooO00o c0125OooO00o = new C0125OooO00o(interfaceC3787oOo00OOO, this.OooOoO);
                c0125OooO00o.OooOo = interfaceC4070oo000oo0;
                c0125OooO00o.OooOoO0 = objArr;
                return c0125OooO00o.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i != 0) {
                    if (i == 1) {
                        interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                        C1301an.OooOOO(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] objArr = (Object[]) this.OooOoO0;
                InterfaceC4247oo0OOOo interfaceC4247oo0OOOo = this.OooOoO;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                this.OooOo = interfaceC4070oo000oo0;
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                obj = interfaceC4247oo0OOOo.Oooo0o0(obj2, obj3, obj4, this);
                C4631ooOoO000.OooO0o0(7);
                if (obj == objOooOO0o) {
                    return objOooOO0o;
                }
                this.OooOo = null;
                this.OooOo0o = 2;
                if (interfaceC4070oo000oo0.OooO0Oo(obj, this) == objOooOO0o) {
                    return objOooOO0o;
                }
                return C1736hE.OooO00o;
            }
        }

        public OooO00o(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo) {
            this.OooOOoo = interfaceC4066oo000oOArr;
            this.OooOo00 = interfaceC4247oo0OOOo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, this.OooOOoo, C4105oo00OO.OooOOo(), new C0125OooO00o(null, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0O0 */
    public static final class OooO0O0<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4248oo0OOOoO OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0O0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", f = "Zip.kt", i = {}, l = {333, 333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4248oo0OOOoO OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4248oo0OOOoO interfaceC4248oo0OOOoO) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4248oo0OOOoO;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka Object[] objArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o = new OooO00o(interfaceC3787oOo00OOO, this.OooOoO);
                oooO00o.OooOo = interfaceC4070oo000oo0;
                oooO00o.OooOoO0 = objArr;
                return oooO00o.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i != 0) {
                    if (i == 1) {
                        interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                        C1301an.OooOOO(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] objArr = (Object[]) this.OooOoO0;
                InterfaceC4248oo0OOOoO interfaceC4248oo0OOOoO = this.OooOoO;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                this.OooOo = interfaceC4070oo000oo0;
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                obj = interfaceC4248oo0OOOoO.OooooOO(obj2, obj3, obj4, obj5, this);
                C4631ooOoO000.OooO0o0(7);
                if (obj == objOooOO0o) {
                    return objOooOO0o;
                }
                this.OooOo = null;
                this.OooOo0o = 2;
                if (interfaceC4070oo000oo0.OooO0Oo(obj, this) == objOooOO0o) {
                    return objOooOO0o;
                }
                return C1736hE.OooO00o;
            }
        }

        public OooO0O0(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC4248oo0OOOoO interfaceC4248oo0OOOoO) {
            this.OooOOoo = interfaceC4066oo000oOArr;
            this.OooOo00 = interfaceC4248oo0OOOoO;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, this.OooOOoo, C4105oo00OO.OooOOo(), new OooO00o(null, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0OO */
    public static final class OooO0OO<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4698ooo0000O OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0OO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", f = "Zip.kt", i = {}, l = {333, 333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4698ooo0000O OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4698ooo0000O interfaceC4698ooo0000O) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4698ooo0000O;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka Object[] objArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o = new OooO00o(interfaceC3787oOo00OOO, this.OooOoO);
                oooO00o.OooOo = interfaceC4070oo000oo0;
                oooO00o.OooOoO0 = objArr;
                return oooO00o.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i != 0) {
                    if (i == 1) {
                        interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                        C1301an.OooOOO(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C1301an.OooOOO(obj);
                    }
                    return C1736hE.OooO00o;
                }
                C1301an.OooOOO(obj);
                interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                Object[] objArr = (Object[]) this.OooOoO0;
                InterfaceC4698ooo0000O interfaceC4698ooo0000O = this.OooOoO;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                this.OooOo = interfaceC4070oo000oo0;
                this.OooOo0o = 1;
                C4631ooOoO000.OooO0o0(6);
                obj = interfaceC4698ooo0000O.OoooOOO(obj2, obj3, obj4, obj5, obj6, this);
                C4631ooOoO000.OooO0o0(7);
                if (obj == objOooOO0o) {
                    return objOooOO0o;
                }
                this.OooOo = null;
                this.OooOo0o = 2;
                if (interfaceC4070oo000oo0.OooO0Oo(obj, this) == objOooOO0o) {
                    return objOooOO0o;
                }
                return C1736hE.OooO00o;
            }
        }

        public OooO0OO(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC4698ooo0000O interfaceC4698ooo0000O) {
            this.OooOOoo = interfaceC4066oo000oOArr;
            this.OooOo00 = interfaceC4698ooo0000O;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            Object objOooO00o = C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, this.OooOOoo, C4105oo00OO.OooOOo(), new OooO00o(null, this.OooOo00), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4106OooO0Oo<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO OooOOoo;
        public final /* synthetic */ InterfaceC4245oo0OOO00 OooOo0;
        public final /* synthetic */ InterfaceC4066oo000oO OooOo00;

        public C4106OooO0Oo(InterfaceC4066oo000oO interfaceC4066oo000oO, InterfaceC4066oo000oO interfaceC4066oo000oO2, InterfaceC4245oo0OOO00 interfaceC4245oo0OOO00) {
            this.OooOOoo = interfaceC4066oo000oO;
            this.OooOo00 = interfaceC4066oo000oO2;
            this.OooOo0 = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            Object objOooO00o = C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, new InterfaceC4066oo000oO[]{this.OooOOoo, this.OooOo00}, C4105oo00OO.OooOOo(), new C4108OooO0oO(this.OooOo0, null), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0o */
    public static final class OooO0o<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0o$OooO00o */
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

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

        public OooO0o(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oOArr;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            OooOO0 oooOO0 = new OooOO0(this.OooOOoo);
            C4897ooooo0.OooOo0o();
            Object objOooO00o = C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, oooOO0, new OooOO0O(this.OooOo00, null), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            OooOO0 oooOO0 = new OooOO0(this.OooOOoo);
            C4897ooooo0.OooOo0o();
            OooOO0O oooOO0O = new OooOO0O(this.OooOo00, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, oooOO0, oooOO0O, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0o0, reason: case insensitive filesystem */
    public static final class C4107OooO0o0<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0o0$OooO00o */
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return C4107OooO0o0.this.OooO00o(null, this);
            }
        }

        public C4107OooO0o0(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oOArr;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            C4109OooO0oo c4109OooO0oo = new C4109OooO0oo(this.OooOOoo);
            C4897ooooo0.OooOo0o();
            Object objOooO00o = C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, c4109OooO0oo, new OooO(this.OooOo00, null), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOOoo;
            C4897ooooo0.OooOo0o();
            C4109OooO0oo c4109OooO0oo = new C4109OooO0oo(this.OooOOoo);
            C4897ooooo0.OooOo0o();
            OooO oooO = new OooO(this.OooOo00, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, c4109OooO0oo, oooO, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", i = {}, l = {33, 33}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4108OooO0oO<R> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<T1, T2, InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4108OooO0oO(InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C4108OooO0oO> interfaceC3787oOo00OOO) {
            super(3, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka Object[] objArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4108OooO0oO c4108OooO0oO = new C4108OooO0oO(this.OooOoO, interfaceC3787oOo00OOO);
            c4108OooO0oO.OooOo = interfaceC4070oo000oo0;
            c4108OooO0oO.OooOoO0 = objArr;
            return c4108OooO0oO.Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.ninja.engine.oo00OO$OooO0oO<R> for r6v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r6.OooOo0o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                com.ninja.engine.C1301an.OooOOO(r7)
                goto L4c
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.OooOo
                com.ninja.engine.oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r1
                com.ninja.engine.C1301an.OooOOO(r7)
                goto L40
            L22:
                com.ninja.engine.C1301an.OooOOO(r7)
                java.lang.Object r7 = r6.OooOo
                r1 = r7
                com.ninja.engine.oo000oo0 r1 = (com.ninja.engine.InterfaceC4070oo000oo0) r1
                java.lang.Object r7 = r6.OooOoO0
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                com.ninja.engine.oo0OOO00<T1, T2, com.ninja.engine.oOo00OOO<? super R>, java.lang.Object> r4 = r6.OooOoO
                r5 = 0
                r5 = r7[r5]
                r7 = r7[r3]
                r6.OooOo = r1
                r6.OooOo0o = r3
                java.lang.Object r7 = r4.OooOo0o(r5, r7, r6)
                if (r7 != r0) goto L40
                return r0
            L40:
                r3 = 0
                r6.OooOo = r3
                r6.OooOo0o = r2
                java.lang.Object r7 = r1.OooO0Oo(r7, r6)
                if (r7 != r0) goto L4c
                return r0
            L4c:
                com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4105oo00OO.C4108OooO0oO.Oooo00O(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooO0oo, reason: case insensitive filesystem */
    public static final class C4109OooO0oo<T> extends O000OO0O implements InterfaceC4236oo0OO00o<T[]> {
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4109OooO0oo(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr) {
            super(0);
            this.OooOo00 = interfaceC4066oo000oOArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final T[] OooOO0O() {
            int length = this.OooOo00.length;
            C4897ooooo0.OooOoO0(0, "T?");
            return (T[]) new Object[length];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOO0 */
    public static final class OooOO0<T> extends O000OO0O implements InterfaceC4236oo0OO00o<T[]> {
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0(InterfaceC4066oo000oO<T>[] interfaceC4066oo000oOArr) {
            super(0);
            this.OooOo00 = interfaceC4066oo000oOArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final T[] OooOO0O() {
            int length = this.OooOo00.length;
            C4897ooooo0.OooOoO0(0, "T?");
            return (T[]) new Object[length];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOO0O */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$6$2", f = "Zip.kt", i = {}, l = {292, 292}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOO0O<R, T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooOO0O(InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooOO0O> interfaceC3787oOo00OOO) {
            super(3, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka T[] tArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            OooOO0O oooOO0O = new OooOO0O(this.OooOoO, interfaceC3787oOo00OOO);
            oooOO0O.OooOo = interfaceC4070oo000oo0;
            oooOO0O.OooOoO0 = tArr;
            return oooOO0O.Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i != 0) {
                if (i == 1) {
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) this.OooOo;
                    C1301an.OooOOO(obj);
                    interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(obj);
            InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = (InterfaceC4070oo000oo0) this.OooOo;
            Object[] objArr = (Object[]) this.OooOoO0;
            InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> interfaceC4244oo0OO0oo = this.OooOoO;
            this.OooOo = interfaceC4070oo000oo2;
            this.OooOo0o = 1;
            obj = interfaceC4244oo0OO0oo.Ooooo00(objArr, this);
            interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
            if (obj == objOooOO0o) {
                return objOooOO0o;
            }
            this.OooOo = null;
            this.OooOo0o = 2;
            if (interfaceC4070oo000oo0.OooO0Oo(obj, this) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
            Object objOoooo00 = this.OooOoO.Ooooo00((Object[]) this.OooOoO0, this);
            C4631ooOoO000.OooO0o0(0);
            interfaceC4070oo000oo0.OooO0Oo(objOoooo00, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4110OooOO0o<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOO0o$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$1$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4247oo0OOOo;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka Object[] objArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o = new OooO00o(interfaceC3787oOo00OOO, this.OooOoO);
                oooO00o.OooOo = interfaceC4070oo000oo0;
                oooO00o.OooOoO0 = objArr;
                return oooO00o.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                    Object[] objArr = (Object[]) this.OooOoO0;
                    InterfaceC4247oo0OOOo interfaceC4247oo0OOOo = this.OooOoO;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    this.OooOo0o = 1;
                    C4631ooOoO000.OooO0o0(6);
                    Object objOooo0o0 = interfaceC4247oo0OOOo.Oooo0o0(interfaceC4070oo000oo0, obj2, obj3, this);
                    C4631ooOoO000.OooO0o0(7);
                    if (objOooo0o0 == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4110OooOO0o(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oOArr;
            this.OooOoO = interfaceC4247oo0OOOo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C4110OooOO0o c4110OooOO0o = new C4110OooOO0o(this.OooOoO0, interfaceC3787oOo00OOO, this.OooOoO);
            c4110OooOO0o.OooOo = obj;
            return c4110OooOO0o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C4110OooOO0o) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOoO0;
                InterfaceC4236oo0OO00o interfaceC4236oo0OO00oOooOOo = C4105oo00OO.OooOOo();
                OooO00o oooO00o = new OooO00o(null, this.OooOoO);
                this.OooOo0o = 1;
                if (C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, interfaceC4236oo0OO00oOooOOo, oooO00o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOOO<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4248oo0OOOoO OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$3$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4248oo0OOOoO OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4248oo0OOOoO interfaceC4248oo0OOOoO) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4248oo0OOOoO;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka Object[] objArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o = new OooO00o(interfaceC3787oOo00OOO, this.OooOoO);
                oooO00o.OooOo = interfaceC4070oo000oo0;
                oooO00o.OooOoO0 = objArr;
                return oooO00o.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                    Object[] objArr = (Object[]) this.OooOoO0;
                    InterfaceC4248oo0OOOoO interfaceC4248oo0OOOoO = this.OooOoO;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    this.OooOo0o = 1;
                    C4631ooOoO000.OooO0o0(6);
                    Object objOooooOO = interfaceC4248oo0OOOoO.OooooOO(interfaceC4070oo000oo0, obj2, obj3, obj4, this);
                    C4631ooOoO000.OooO0o0(7);
                    if (objOooooOO == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4248oo0OOOoO interfaceC4248oo0OOOoO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oOArr;
            this.OooOoO = interfaceC4248oo0OOOoO;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooOOO oooOOO = new OooOOO(this.OooOoO0, interfaceC3787oOo00OOO, this.OooOoO);
            oooOOO.OooOo = obj;
            return oooOOO;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooOOO) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOoO0;
                InterfaceC4236oo0OO00o interfaceC4236oo0OO00oOooOOo = C4105oo00OO.OooOOo();
                OooO00o oooO00o = new OooO00o(null, this.OooOoO);
                this.OooOo0o = 1;
                if (C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, interfaceC4236oo0OO00oOooOOo, oooO00o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOO0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOOO0<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOO0$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$2$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4247oo0OOOo OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4247oo0OOOo;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka Object[] objArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o = new OooO00o(interfaceC3787oOo00OOO, this.OooOoO);
                oooO00o.OooOo = interfaceC4070oo000oo0;
                oooO00o.OooOoO0 = objArr;
                return oooO00o.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                    Object[] objArr = (Object[]) this.OooOoO0;
                    InterfaceC4247oo0OOOo interfaceC4247oo0OOOo = this.OooOoO;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    this.OooOo0o = 1;
                    C4631ooOoO000.OooO0o0(6);
                    Object objOooo0o0 = interfaceC4247oo0OOOo.Oooo0o0(interfaceC4070oo000oo0, obj2, obj3, this);
                    C4631ooOoO000.OooO0o0(7);
                    if (objOooo0o0 == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOO0(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oOArr;
            this.OooOoO = interfaceC4247oo0OOOo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooOOO0 oooOOO0 = new OooOOO0(this.OooOoO0, interfaceC3787oOo00OOO, this.OooOoO);
            oooOOO0.OooOo = obj;
            return oooOOO0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooOOO0) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOoO0;
                InterfaceC4236oo0OO00o interfaceC4236oo0OO00oOooOOo = C4105oo00OO.OooOOo();
                OooO00o oooO00o = new OooO00o(null, this.OooOoO);
                this.OooOo0o = 1;
                if (C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, interfaceC4236oo0OO00oOooOOo, oooO00o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOOO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooOOOO<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4698ooo0000O OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOOO$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$4$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4698ooo0000O OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4698ooo0000O interfaceC4698ooo0000O) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4698ooo0000O;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka Object[] objArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o = new OooO00o(interfaceC3787oOo00OOO, this.OooOoO);
                oooO00o.OooOo = interfaceC4070oo000oo0;
                oooO00o.OooOoO0 = objArr;
                return oooO00o.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                    Object[] objArr = (Object[]) this.OooOoO0;
                    InterfaceC4698ooo0000O interfaceC4698ooo0000O = this.OooOoO;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    Object obj5 = objArr[3];
                    this.OooOo0o = 1;
                    C4631ooOoO000.OooO0o0(6);
                    Object objOoooOOO = interfaceC4698ooo0000O.OoooOOO(interfaceC4070oo000oo0, obj2, obj3, obj4, obj5, this);
                    C4631ooOoO000.OooO0o0(7);
                    if (objOoooOOO == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOOOO(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4698ooo0000O interfaceC4698ooo0000O) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oOArr;
            this.OooOoO = interfaceC4698ooo0000O;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooOOOO oooOOOO = new OooOOOO(this.OooOoO0, interfaceC3787oOo00OOO, this.OooOoO);
            oooOOOO.OooOo = obj;
            return oooOOOO;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooOOOO) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOoO0;
                InterfaceC4236oo0OO00o interfaceC4236oo0OO00oOooOOo = C4105oo00OO.OooOOo();
                OooO00o oooO00o = new OooO00o(null, this.OooOoO);
                this.OooOo0o = 1;
                if (C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, interfaceC4236oo0OO00oOooOOo, oooO00o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOOo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4111OooOOOo<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4697ooo00000 OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOOo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1", f = "Zip.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, Object[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4697ooo00000 OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4697ooo00000 interfaceC4697ooo00000) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4697ooo00000;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka Object[] objArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o = new OooO00o(interfaceC3787oOo00OOO, this.OooOoO);
                oooO00o.OooOo = interfaceC4070oo000oo0;
                oooO00o.OooOoO0 = objArr;
                return oooO00o.Oooo00O(C1736hE.OooO00o);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                    Object[] objArr = (Object[]) this.OooOoO0;
                    InterfaceC4697ooo00000 interfaceC4697ooo00000 = this.OooOoO;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    Object obj5 = objArr[3];
                    Object obj6 = objArr[4];
                    this.OooOo0o = 1;
                    C4631ooOoO000.OooO0o0(6);
                    Object objOoooooo = interfaceC4697ooo00000.Ooooooo(interfaceC4070oo000oo0, obj2, obj3, obj4, obj5, obj6, this);
                    C4631ooOoO000.OooO0o0(7);
                    if (objOoooooo == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4111OooOOOo(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO, InterfaceC4697ooo00000 interfaceC4697ooo00000) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oOArr;
            this.OooOoO = interfaceC4697ooo00000;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C4111OooOOOo c4111OooOOOo = new C4111OooOOOo(this.OooOoO0, interfaceC3787oOo00OOO, this.OooOoO);
            c4111OooOOOo.OooOo = obj;
            return c4111OooOOOo;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C4111OooOOOo) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOoO0;
                InterfaceC4236oo0OO00o interfaceC4236oo0OO00oOooOOo = C4105oo00OO.OooOOo();
                OooO00o oooO00o = new OooO00o(null, this.OooOoO);
                this.OooOo0o = 1;
                if (C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, interfaceC4236oo0OO00oOooOOo, oooO00o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7", f = "Zip.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4112OooOOo<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOoO0;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo$OooO00o */
        public static final class OooO00o<T> extends O000OO0O implements InterfaceC4236oo0OO00o<T[]> {
            public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOo00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(InterfaceC4066oo000oO<T>[] interfaceC4066oo000oOArr) {
                super(0);
                this.OooOo00 = interfaceC4066oo000oOArr;
            }

            @Override // com.ninja.engine.InterfaceC4236oo0OO00o
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final T[] OooOO0O() {
                int length = this.OooOo00.length;
                C4897ooooo0.OooOoO0(0, "T?");
                return (T[]) new Object[length];
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2", f = "Zip.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO0O0<T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4245oo0OOO00;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka T[] tArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO, interfaceC3787oOo00OOO);
                oooO0O0.OooOo = interfaceC4070oo000oo0;
                oooO0O0.OooOoO0 = tArr;
                return oooO0O0.Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                    Object[] objArr = (Object[]) this.OooOoO0;
                    InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4245oo0OOO00 = this.OooOoO;
                    this.OooOo = null;
                    this.OooOo0o = 1;
                    if (interfaceC4245oo0OOO00.OooOo0o(interfaceC4070oo000oo0, objArr, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @InterfaceC0687Ja
            public final Object OoooOoO(@InterfaceC1993ka Object obj) {
                this.OooOoO.OooOo0o((InterfaceC4070oo000oo0) this.OooOo, (Object[]) this.OooOoO0, this);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4112OooOOo(InterfaceC4066oo000oO<T>[] interfaceC4066oo000oOArr, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C4112OooOOo> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oOArr;
            this.OooOoO = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C4112OooOOo c4112OooOOo = new C4112OooOOo(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            c4112OooOOo.OooOo = obj;
            return c4112OooOOo;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C4112OooOOo) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                InterfaceC4066oo000oO<T>[] interfaceC4066oo000oOArr = this.OooOoO0;
                C4897ooooo0.OooOo0o();
                OooO00o oooO00o = new OooO00o(this.OooOoO0);
                C4897ooooo0.OooOo0o();
                OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO, null);
                this.OooOo0o = 1;
                if (C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, oooO00o, oooO0O0, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO<T>[] interfaceC4066oo000oOArr = this.OooOoO0;
            C4897ooooo0.OooOo0o();
            OooO00o oooO00o = new OooO00o(this.OooOoO0);
            C4897ooooo0.OooOo0o();
            OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, oooO00o, oooO0O0, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6", f = "Zip.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4113OooOOo0<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOoO0;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo0$OooO00o */
        public static final class OooO00o<T> extends O000OO0O implements InterfaceC4236oo0OO00o<T[]> {
            public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOo00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr) {
                super(0);
                this.OooOo00 = interfaceC4066oo000oOArr;
            }

            @Override // com.ninja.engine.InterfaceC4236oo0OO00o
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final T[] OooOO0O() {
                int length = this.OooOo00.length;
                C4897ooooo0.OooOoO0(0, "T?");
                return (T[]) new Object[length];
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOo0$OooO0O0 */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6$2", f = "Zip.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO0O0<T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO0O0(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4245oo0OOO00;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka T[] tArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO, interfaceC3787oOo00OOO);
                oooO0O0.OooOo = interfaceC4070oo000oo0;
                oooO0O0.OooOoO0 = tArr;
                return oooO0O0.Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                    Object[] objArr = (Object[]) this.OooOoO0;
                    InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4245oo0OOO00 = this.OooOoO;
                    this.OooOo = null;
                    this.OooOo0o = 1;
                    if (interfaceC4245oo0OOO00.OooOo0o(interfaceC4070oo000oo0, objArr, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @InterfaceC0687Ja
            public final Object OoooOoO(@InterfaceC1993ka Object obj) {
                this.OooOoO.OooOo0o((InterfaceC4070oo000oo0) this.OooOo, (Object[]) this.OooOoO0, this);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4113OooOOo0(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C4113OooOOo0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oOArr;
            this.OooOoO = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C4113OooOOo0 c4113OooOOo0 = new C4113OooOOo0(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            c4113OooOOo0.OooOo = obj;
            return c4113OooOOo0;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C4113OooOOo0) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                InterfaceC4066oo000oO<T>[] interfaceC4066oo000oOArr = this.OooOoO0;
                C4897ooooo0.OooOo0o();
                OooO00o oooO00o = new OooO00o(this.OooOoO0);
                C4897ooooo0.OooOo0o();
                OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO, null);
                this.OooOo0o = 1;
                if (C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, oooO00o, oooO0O0, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO<T>[] interfaceC4066oo000oOArr = this.OooOoO0;
            C4897ooooo0.OooOo0o();
            OooO00o oooO00o = new OooO00o(this.OooOoO0);
            C4897ooooo0.OooOo0o();
            OooO0O0 oooO0O0 = new OooO0O0(this.OooOoO, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, oooO00o, oooO0O0, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOoo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4114OooOOoo<R> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super R>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
        public final /* synthetic */ InterfaceC4066oo000oO<T>[] OooOoO0;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOOoo$OooO00o */
        @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1$1", f = "Zip.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
        public static final class OooO00o<T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
            public /* synthetic */ Object OooOo;
            public int OooOo0o;
            public final /* synthetic */ InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO;
            public /* synthetic */ Object OooOoO0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
                super(3, interfaceC3787oOo00OOO);
                this.OooOoO = interfaceC4245oo0OOO00;
            }

            @Override // com.ninja.engine.InterfaceC4245oo0OOO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
            public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka T[] tArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
                OooO00o oooO00o = new OooO00o(this.OooOoO, interfaceC3787oOo00OOO);
                oooO00o.OooOo = interfaceC4070oo000oo0;
                oooO00o.OooOoO0 = tArr;
                return oooO00o.Oooo00O(C1736hE.OooO00o);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                Object objOooOO0o = C4721oooO00O0.OooOO0o();
                int i = this.OooOo0o;
                if (i == 0) {
                    C1301an.OooOOO(obj);
                    InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                    Object[] objArr = (Object[]) this.OooOoO0;
                    InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4245oo0OOO00 = this.OooOoO;
                    this.OooOo = null;
                    this.OooOo0o = 1;
                    if (interfaceC4245oo0OOO00.OooOo0o(interfaceC4070oo000oo0, objArr, this) == objOooOO0o) {
                        return objOooOO0o;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @InterfaceC0687Ja
            public final Object OoooOoO(@InterfaceC1993ka Object obj) {
                this.OooOoO.OooOo0o((InterfaceC4070oo000oo0) this.OooOo, (Object[]) this.OooOoO0, this);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4114OooOOoo(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr, InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00, InterfaceC3787oOo00OOO<? super C4114OooOOoo> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4066oo000oOArr;
            this.OooOoO = interfaceC4245oo0OOO00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C4114OooOOoo c4114OooOOoo = new C4114OooOOoo(this.OooOoO0, this.OooOoO, interfaceC3787oOo00OOO);
            c4114OooOOoo.OooOo = obj;
            return c4114OooOOoo;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C4114OooOOoo) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                InterfaceC4066oo000oO<T>[] interfaceC4066oo000oOArr = this.OooOoO0;
                InterfaceC4236oo0OO00o interfaceC4236oo0OO00oOooOOo = C4105oo00OO.OooOOo();
                C4897ooooo0.OooOo0o();
                OooO00o oooO00o = new OooO00o(this.OooOoO, null);
                this.OooOo0o = 1;
                if (C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, interfaceC4236oo0OO00oOooOOo, oooO00o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1301an.OooOOO(obj);
            }
            return C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
            InterfaceC4066oo000oO<T>[] interfaceC4066oo000oOArr = this.OooOoO0;
            InterfaceC4236oo0OO00o interfaceC4236oo0OO00oOooOOo = C4105oo00OO.OooOOo();
            C4897ooooo0.OooOo0o();
            OooO00o oooO00o = new OooO00o(this.OooOoO, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, interfaceC4236oo0OO00oOooOOo, oooO00o, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOo0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineUnsafe$1$1", f = "Zip.kt", i = {}, l = {262, 262}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4115OooOo0<R, T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T[], InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4115OooOo0(InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super C4115OooOo0> interfaceC3787oOo00OOO) {
            super(3, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka T[] tArr, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4115OooOo0 c4115OooOo0 = new C4115OooOo0(this.OooOoO, interfaceC3787oOo00OOO);
            c4115OooOo0.OooOo = interfaceC4070oo000oo0;
            c4115OooOo0.OooOoO0 = tArr;
            return c4115OooOo0.Oooo00O(C1736hE.OooO00o);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i != 0) {
                if (i == 1) {
                    InterfaceC4070oo000oo0 interfaceC4070oo000oo1 = (InterfaceC4070oo000oo0) this.OooOo;
                    C1301an.OooOOO(obj);
                    interfaceC4070oo000oo0 = interfaceC4070oo000oo1;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(obj);
            InterfaceC4070oo000oo0 interfaceC4070oo000oo2 = (InterfaceC4070oo000oo0) this.OooOo;
            Object[] objArr = (Object[]) this.OooOoO0;
            InterfaceC4244oo0OO0oo<T[], InterfaceC3787oOo00OOO<? super R>, Object> interfaceC4244oo0OO0oo = this.OooOoO;
            this.OooOo = interfaceC4070oo000oo2;
            this.OooOo0o = 1;
            obj = interfaceC4244oo0OO0oo.Ooooo00(objArr, this);
            interfaceC4070oo000oo0 = interfaceC4070oo000oo2;
            if (obj == objOooOO0o) {
                return objOooOO0o;
            }
            this.OooOo = null;
            this.OooOo0o = 2;
            if (interfaceC4070oo000oo0.OooO0Oo(obj, this) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @InterfaceC0687Ja
        public final Object OoooOoO(@InterfaceC1993ka Object obj) {
            InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
            Object objOoooo00 = this.OooOoO.Ooooo00((Object[]) this.OooOoO0, this);
            C4631ooOoO000.OooO0o0(0);
            interfaceC4070oo000oo0.OooO0Oo(objOoooo00, this);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOo00 */
    public static final class OooOo00<R> implements InterfaceC4066oo000oO<R> {
        public final /* synthetic */ InterfaceC4066oo000oO[] OooOOoo;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOo00$OooO00o */
        public static final class OooO00o extends AbstractC3293oO0O0ooO {
            public /* synthetic */ Object OooOo0O;
            public int OooOo0o;

            public OooO00o(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
                super(interfaceC3787oOo00OOO);
            }

            @Override // com.ninja.engine.AbstractC2685o0O0oooo
            @InterfaceC0687Ja
            public final Object Oooo00O(@InterfaceC1993ka Object obj) {
                this.OooOo0O = obj;
                this.OooOo0o |= Integer.MIN_VALUE;
                return OooOo00.this.OooO00o(null, this);
            }
        }

        public OooOo00(InterfaceC4066oo000oO[] interfaceC4066oo000oOArr, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo) {
            this.OooOOoo = interfaceC4066oo000oOArr;
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4066oo000oO
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOOoo;
            InterfaceC4236oo0OO00o interfaceC4236oo0OO00oOooOOo = C4105oo00OO.OooOOo();
            C4897ooooo0.OooOo0o();
            Object objOooO00o = C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, interfaceC4236oo0OO00oOooOOo, new C4115OooOo0(this.OooOo00, null), interfaceC3787oOo00OOO);
            return objOooO00o == C4721oooO00O0.OooOO0o() ? objOooO00o : C1736hE.OooO00o;
        }

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka InterfaceC4070oo000oo0 interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            C4631ooOoO000.OooO0o0(4);
            new OooO00o(interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(5);
            InterfaceC4066oo000oO[] interfaceC4066oo000oOArr = this.OooOOoo;
            InterfaceC4236oo0OO00o interfaceC4236oo0OO00oOooOOo = C4105oo00OO.OooOOo();
            C4897ooooo0.OooOo0o();
            C4115OooOo0 c4115OooOo0 = new C4115OooOo0(this.OooOo00, null);
            C4631ooOoO000.OooO0o0(0);
            C3181oO000oO0.OooO00o(interfaceC4070oo000oo0, interfaceC4066oo000oOArr, interfaceC4236oo0OO00oOooOOo, c4115OooOo0, interfaceC3787oOo00OOO);
            C4631ooOoO000.OooO0o0(1);
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO$OooOo0O, reason: case insensitive filesystem */
    public static final class C4116OooOo0O extends O000OO0O implements InterfaceC4236oo0OO00o {
        public static final C4116OooOo0O OooOo00 = new C4116OooOo0O();

        public C4116OooOo0O() {
            super(0);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Void OooOO0O() {
            return null;
        }
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, T4, R> InterfaceC4066oo000oO<R> OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> interfaceC4066oo000oO3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> interfaceC4066oo000oO4, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4698ooo0000O<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4698ooo0000O) {
        return C4081oo00O00o.o00000O(new OooOOOO(new InterfaceC4066oo000oO[]{interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4066oo000oO3, interfaceC4066oo000oO4}, null, interfaceC4698ooo0000O));
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, T4, T5, R> InterfaceC4066oo000oO<R> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> interfaceC4066oo000oO3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> interfaceC4066oo000oO4, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T5> interfaceC4066oo000oO5, @InterfaceC1993ka InterfaceC4698ooo0000O<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4698ooo0000O) {
        return new OooO0OO(new InterfaceC4066oo000oO[]{interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4066oo000oO3, interfaceC4066oo000oO4, interfaceC4066oo000oO5}, interfaceC4698ooo0000O);
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, T4, R> InterfaceC4066oo000oO<R> OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> interfaceC4066oo000oO3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> interfaceC4066oo000oO4, @InterfaceC1993ka InterfaceC4248oo0OOOoO<? super T1, ? super T2, ? super T3, ? super T4, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4248oo0OOOoO) {
        return new OooO0O0(new InterfaceC4066oo000oO[]{interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4066oo000oO3, interfaceC4066oo000oO4}, interfaceC4248oo0OOOoO);
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, R> InterfaceC4066oo000oO<R> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> interfaceC4066oo000oO3, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4247oo0OOOo<? super T1, ? super T2, ? super T3, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4247oo0OOOo) {
        return new OooO00o(new InterfaceC4066oo000oO[]{interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4066oo000oO3}, interfaceC4247oo0OOOo);
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooO0o(Iterable<? extends InterfaceC4066oo000oO<? extends T>> iterable, InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        Object[] array = C3124o0ooooo0.o00ooOO(iterable).toArray(new InterfaceC4066oo000oO[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        C4897ooooo0.OooOo0o();
        return new OooO0o((InterfaceC4066oo000oO[]) array, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
        return C4081oo00O00o.o00000OO(interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4245oo0OOO00);
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooO0oO(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr, InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOo0o();
        return new C4107OooO0o0(interfaceC4066oo000oOArr, interfaceC4244oo0OO0oo);
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, T4, T5, R> InterfaceC4066oo000oO<R> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> interfaceC4066oo000oO3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> interfaceC4066oo000oO4, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T5> interfaceC4066oo000oO5, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4697ooo00000<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4697ooo00000) {
        return C4081oo00O00o.o00000O(new C4111OooOOOo(new InterfaceC4066oo000oO[]{interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4066oo000oO3, interfaceC4066oo000oO4, interfaceC4066oo000oO5}, null, interfaceC4697ooo00000));
    }

    @InterfaceC1993ka
    public static final <T1, T2, T3, R> InterfaceC4066oo000oO<R> OooOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> interfaceC4066oo000oO3, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4248oo0OOOoO<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super T3, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4248oo0OOOoO) {
        return C4081oo00O00o.o00000O(new OooOOO(new InterfaceC4066oo000oO[]{interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4066oo000oO3}, null, interfaceC4248oo0OOOoO));
    }

    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooOO0O(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4247oo0OOOo<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4247oo0OOOo) {
        return C4081oo00O00o.o00000O(new OooOOO0(new InterfaceC4066oo000oO[]{interfaceC4066oo000oO, interfaceC4066oo000oO2}, null, interfaceC4247oo0OOOo));
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooOO0o(Iterable<? extends InterfaceC4066oo000oO<? extends T>> iterable, @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
        Object[] array = C3124o0ooooo0.o00ooOO(iterable).toArray(new InterfaceC4066oo000oO[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        C4897ooooo0.OooOo0o();
        return C4081oo00O00o.o00000O(new C4112OooOOo((InterfaceC4066oo000oO[]) array, interfaceC4245oo0OOO00, null));
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooOOO(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr, @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOo0o();
        return C4081oo00O00o.o00000O(new C4114OooOOoo(interfaceC4066oo000oOArr, interfaceC4245oo0OOO00, null));
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooOOO0(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr, @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super InterfaceC4070oo000oo0<? super R>, ? super T[], ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOo0o();
        return C4081oo00O00o.o00000O(new C4113OooOOo0(interfaceC4066oo000oOArr, interfaceC4245oo0OOO00, null));
    }

    public static final /* synthetic */ <T, R> InterfaceC4066oo000oO<R> OooOOOO(InterfaceC4066oo000oO<? extends T>[] interfaceC4066oo000oOArr, InterfaceC4244oo0OO0oo<? super T[], ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOo0o();
        return new OooOo00(interfaceC4066oo000oOArr, interfaceC4244oo0OO0oo);
    }

    @InterfaceC4821oooOooO0(name = "flowCombine")
    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooOOOo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
        return new C4106OooO0Oo(interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4245oo0OOO00);
    }

    public static final <T> InterfaceC4236oo0OO00o<T[]> OooOOo() {
        return C4116OooOo0O.OooOo00;
    }

    @InterfaceC4821oooOooO0(name = "flowCombineTransform")
    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooOOo0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4247oo0OOOo<? super InterfaceC4070oo000oo0<? super R>, ? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4247oo0OOOo) {
        return C4081oo00O00o.o00000O(new C4110OooOO0o(new InterfaceC4066oo000oO[]{interfaceC4066oo000oO, interfaceC4066oo000oO2}, null, interfaceC4247oo0OOOo));
    }

    @InterfaceC1993ka
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooOOoo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
        return C3181oO000oO0.OooO0O0(interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4245oo0OOO00);
    }
}
