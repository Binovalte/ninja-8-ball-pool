package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo00OO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4127oo00OO00 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO00$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$delayEach$1", f = "Migration.kt", i = {}, l = {427}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o<T> extends Zw implements InterfaceC4244oo0OO0oo<T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ long OooOo;
        public int OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(long j, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = j;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO00o(this.OooOo, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(T t, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(t, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                long j = this.OooOo;
                this.OooOo0o = 1;
                if (C3492oOO0O00o.OooO0O0(j, this) == objOooOO0o) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO00$OooO0O0 */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$delayFlow$1", f = "Migration.kt", i = {}, l = {415}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0<T> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC4070oo000oo0<? super T>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public final /* synthetic */ long OooOo;
        public int OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(long j, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo = j;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return new OooO0O0(this.OooOo, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0O0) OooOooo(interfaceC4070oo000oo0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                long j = this.OooOo;
                this.OooOo0o = 1;
                if (C3492oOO0O00o.OooO0O0(j, this) == objOooOO0o) {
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

    /* JADX INFO: renamed from: com.ninja.engine.oo00OO00$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, Boolean> {
        public static final OooO0OO OooOo00 = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Boolean OooOoO(@InterfaceC1993ka Throwable th) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO00$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$onErrorReturn$2", f = "Migration.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4128OooO0Oo<T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super T>, Throwable, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4234oo0OO00<Throwable, Boolean> OooOoO;
        public /* synthetic */ Object OooOoO0;
        public final /* synthetic */ T OooOoOO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4128OooO0Oo(InterfaceC4234oo0OO00<? super Throwable, Boolean> interfaceC4234oo0OO00, T t, InterfaceC3787oOo00OOO<? super C4128OooO0Oo> interfaceC3787oOo00OOO) {
            super(3, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC4234oo0OO00;
            this.OooOoOO = t;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka Throwable th, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4128OooO0Oo c4128OooO0Oo = new C4128OooO0Oo(this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            c4128OooO0Oo.OooOo = interfaceC4070oo000oo0;
            c4128OooO0Oo.OooOoO0 = th;
            return c4128OooO0Oo.Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) throws Throwable {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                InterfaceC4070oo000oo0 interfaceC4070oo000oo0 = (InterfaceC4070oo000oo0) this.OooOo;
                Throwable th = (Throwable) this.OooOoO0;
                if (!this.OooOoO.OooOoO(th).booleanValue()) {
                    throw th;
                }
                T t = this.OooOoOO;
                this.OooOo = null;
                this.OooOo0o = 1;
                if (interfaceC4070oo000oo0.OooO0Oo(t, this) == objOooOO0o) {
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

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: com.ninja.engine.oo00OO00$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$switchMap$$inlined$flatMapLatest$1", f = "Migration.kt", i = {}, l = {190, 190}, m = "invokeSuspend", n = {}, s = {})
    public static final class C4129OooO0o0<R, T> extends Zw implements InterfaceC4245oo0OOO00<InterfaceC4070oo000oo0<? super R>, T, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo OooOoO;
        public /* synthetic */ Object OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4129OooO0o0(InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            super(3, interfaceC3787oOo00OOO);
            this.OooOoO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4245oo0OOO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object OooOo0o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super R> interfaceC4070oo000oo0, T t, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            C4129OooO0o0 c4129OooO0o0 = new C4129OooO0o0(this.OooOoO, interfaceC3787oOo00OOO);
            c4129OooO0o0.OooOo = interfaceC4070oo000oo0;
            c4129OooO0o0.OooOoO0 = t;
            return c4129OooO0o0.Oooo00O(C1736hE.OooO00o);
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
            Object obj2 = this.OooOoO0;
            InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = this.OooOoO;
            this.OooOo = interfaceC4070oo000oo0;
            this.OooOo0o = 1;
            obj = interfaceC4244oo0OO0oo.Ooooo00(obj2, this);
            if (obj == objOooOO0o) {
                return objOooOO0o;
            }
            this.OooOo = null;
            this.OooOo0o = 2;
            if (C4081oo00O00o.ooOO(interfaceC4070oo000oo0, (InterfaceC4066oo000oO) obj, this) == objOooOO0o) {
                return objOooOO0o;
            }
            return C1736hE.OooO00o;
        }
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith = @InterfaceC0661Il(expression = "onCompletion { emit(value) }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, T t) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'cache()' is 'shareIn' with unlimited replay and 'started = SharingStared.Lazily' argument'", replaceWith = @InterfaceC0661Il(expression = "this.shareIn(scope, Int.MAX_VALUE, started = SharingStared.Lazily)", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooO00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @InterfaceC0661Il(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    public static final <T1, T2, T3, T4, T5, R> InterfaceC4066oo000oO<R> OooO0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> interfaceC4066oo000oO3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> interfaceC4066oo000oO4, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T5> interfaceC4066oo000oO5, @InterfaceC1993ka InterfaceC4698ooo0000O<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4698ooo0000O) {
        return C4081oo00O00o.OooOoo(interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4066oo000oO3, interfaceC4066oo000oO4, interfaceC4066oo000oO5, interfaceC4698ooo0000O);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @InterfaceC0661Il(expression = "combine(this, other, other2, other3, transform)", imports = {}))
    public static final <T1, T2, T3, T4, R> InterfaceC4066oo000oO<R> OooO0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> interfaceC4066oo000oO3, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T4> interfaceC4066oo000oO4, @InterfaceC1993ka InterfaceC4248oo0OOOoO<? super T1, ? super T2, ? super T3, ? super T4, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4248oo0OOOoO) {
        return C4081oo00O00o.OooOooO(interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4066oo000oO3, interfaceC4066oo000oO4, interfaceC4248oo0OOOoO);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @InterfaceC0661Il(expression = "combine(this, other, other2, transform)", imports = {}))
    public static final <T1, T2, T3, R> InterfaceC4066oo000oO<R> OooO0Oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T3> interfaceC4066oo000oO3, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super T1, ? super T2, ? super T3, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4247oo0OOOo) {
        return C4081oo00O00o.OooOooo(interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4066oo000oO3, interfaceC4247oo0OOOo);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'compose' is 'let'", replaceWith = @InterfaceC0661Il(expression = "let(transformer)", imports = {}))
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC4066oo000oO<? extends T>, ? extends InterfaceC4066oo000oO<? extends R>> interfaceC4234oo0OO00) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @InterfaceC0661Il(expression = "this.combine(other, transform)", imports = {}))
    public static final <T1, T2, R> InterfaceC4066oo000oO<R> OooO0o0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T1> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T2> interfaceC4066oo000oO2, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T1, ? super T2, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
        return C4081oo00O00o.Oooo000(interfaceC4066oo000oO, interfaceC4066oo000oO2, interfaceC4245oo0OOO00);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith = @InterfaceC0661Il(expression = "flatMapConcat(mapper)", imports = {}))
    public static final <T, R> InterfaceC4066oo000oO<R> OooO0oO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends InterfaceC4066oo000oO<? extends R>> interfaceC4234oo0OO00) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { if (it == null) emitAll(other) }'", replaceWith = @InterfaceC0661Il(expression = "onCompletion { if (it == null) emitAll(other) }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooO0oo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO2) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use 'onEach { delay(timeMillis) }'", replaceWith = @InterfaceC0661Il(expression = "onEach { delay(timeMillis) }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, long j) {
        return C4081oo00O00o.o0000o0(interfaceC4066oo000oO, new OooO00o(j, null));
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use 'onStart { delay(timeMillis) }'", replaceWith = @InterfaceC0661Il(expression = "onStart { delay(timeMillis) }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOO0O(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, long j) {
        return C4081oo00O00o.o0000oo0(interfaceC4066oo000oO, new OooO0O0(j, null));
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue is 'flatMapConcat'", replaceWith = @InterfaceC0661Il(expression = "flatMapConcat(mapper)", imports = {}))
    public static final <T, R> InterfaceC4066oo000oO<R> OooOO0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'forEach' is 'collect'", replaceWith = @InterfaceC0661Il(expression = "collect(action)", imports = {}))
    public static final <T> void OooOOO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'flatten' is 'flattenConcat'", replaceWith = @InterfaceC0661Il(expression = "flattenConcat()", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOOO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends InterfaceC4066oo000oO<? extends T>> interfaceC4066oo000oO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'merge' is 'flattenConcat'", replaceWith = @InterfaceC0661Il(expression = "flattenConcat()", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOOOO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends InterfaceC4066oo000oO<? extends T>> interfaceC4066oo000oO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    public static final Void OooOOOo() {
        throw new UnsupportedOperationException("Not implemented, should not be called");
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @InterfaceC0661Il(expression = "catch { emitAll(fallback) }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOOo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO2) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Collect flow in the desired context instead")
    public static final <T> InterfaceC4066oo000oO<T> OooOOo0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @InterfaceC0661Il(expression = "catch { emitAll(fallback) }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOOoo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO2) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'publish(bufferSize)' is 'buffer' followed by 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @InterfaceC0661Il(expression = "this.buffer(bufferSize).shareIn(scope, 0)", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, int i) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith = @InterfaceC0661Il(expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOo0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, T t, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, Boolean> interfaceC4234oo0OO00) {
        return C4081oo00O00o.OooOo0(interfaceC4066oo000oO, new C4128OooO0Oo(interfaceC4234oo0OO00, t, null));
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith = @InterfaceC0661Il(expression = "catch { emit(fallback) }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOo00(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, T t) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    public static /* synthetic */ InterfaceC4066oo000oO OooOo0O(InterfaceC4066oo000oO interfaceC4066oo000oO, Object obj, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj2) {
        if ((i & 2) != 0) {
            interfaceC4234oo0OO00 = OooO0OO.OooOo00;
        }
        return C4081oo00O00o.o0000oOO(interfaceC4066oo000oO, obj, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'publish()' is 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @InterfaceC0661Il(expression = "this.shareIn(scope, 0)", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOo0o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'replay()' is 'shareIn' with unlimited replay. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @InterfaceC0661Il(expression = "this.shareIn(scope, Int.MAX_VALUE)", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOoO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Collect flow in the desired context instead")
    public static final <T> InterfaceC4066oo000oO<T> OooOoO0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'replay(bufferSize)' is 'shareIn' with the specified replay parameter. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.", replaceWith = @InterfaceC0661Il(expression = "this.shareIn(scope, bufferSize)", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOoOO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, int i) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "'scanReduce' was renamed to 'runningReduce' to be consistent with Kotlin standard library", replaceWith = @InterfaceC0661Il(expression = "runningReduce(operation)", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOoo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super T, ? super T, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4245oo0OOO00) {
        return C4081oo00O00o.o000O0O0(interfaceC4066oo000oO, interfaceC4245oo0OOO00);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow has less verbose 'scan' shortcut", replaceWith = @InterfaceC0661Il(expression = "scan(initial, operation)", imports = {}))
    public static final <T, R> InterfaceC4066oo000oO<R> OooOoo0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, R r, @InterfaceC1993ka @InterfaceC3084o0ooOOO0 InterfaceC4245oo0OOO00<? super R, ? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4245oo0OOO00) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'skip' is 'drop'", replaceWith = @InterfaceC0661Il(expression = "drop(count)", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOooO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, int i) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith = @InterfaceC0661Il(expression = "onStart { emitAll(other) }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> OooOooo(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO2) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void Oooo0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Throwable, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo2) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith = @InterfaceC0661Il(expression = "onStart { emit(value) }", imports = {}))
    public static final <T> InterfaceC4066oo000oO<T> Oooo000(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, T t) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void Oooo00O(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead")
    public static final <T> void Oooo00o(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Use 'flowOn' instead")
    public static final <T> InterfaceC4066oo000oO<T> Oooo0O0(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C4081oo00O00o.o0000Oo0();
        throw new O000000O();
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith = @InterfaceC0661Il(expression = "this.flatMapLatest(transform)", imports = {}))
    public static final <T, R> InterfaceC4066oo000oO<R> Oooo0OO(@InterfaceC1993ka InterfaceC4066oo000oO<? extends T> interfaceC4066oo000oO, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super InterfaceC4066oo000oO<? extends R>>, ? extends Object> interfaceC4244oo0OO0oo) {
        return C4081oo00O00o.o000o0Oo(interfaceC4066oo000oO, new C4129OooO0o0(interfaceC4244oo0OO0oo, null));
    }
}
