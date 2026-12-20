package com.ninja.engine;

import androidx.lifecycle.AbstractC0265OooO0oo;

/* JADX INFO: loaded from: classes.dex */
public abstract class O0O0 implements InterfaceC3366oO0o0O0 {

    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.kt", i = {}, l = {337}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return O0O0.this.new OooO00o(this.OooOoO0, interfaceC3787oOo00OOO);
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
                AbstractC0265OooO0oo lifecycle = O0O0.this.getLifecycle();
                InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4244oo0OO0oo = this.OooOoO0;
                this.OooOo0o = 1;
                if (androidx.lifecycle.OooOOOO.OooO00o(lifecycle, interfaceC4244oo0OO0oo, this) == objOooOO0o) {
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

    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.kt", i = {}, l = {375}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0O0 extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooO0O0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return O0O0.this.new OooO0O0(this.OooOoO0, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0O0) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                AbstractC0265OooO0oo lifecycle = O0O0.this.getLifecycle();
                InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4244oo0OO0oo = this.OooOoO0;
                this.OooOo0o = 1;
                if (androidx.lifecycle.OooOOOO.OooO0OO(lifecycle, interfaceC4244oo0OO0oo, this) == objOooOO0o) {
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

    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.kt", i = {}, l = {356}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO0OO extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo0o;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> OooOoO0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooO0OO> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            return O0O0.this.new OooO0OO(this.OooOoO0, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO0OO) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i == 0) {
                C1301an.OooOOO(obj);
                AbstractC0265OooO0oo lifecycle = O0O0.this.getLifecycle();
                InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> interfaceC4244oo0OO0oo = this.OooOoO0;
                this.OooOo0o = 1;
                if (androidx.lifecycle.OooOOOO.OooO0o0(lifecycle, interfaceC4244oo0OO0oo, this) == objOooOO0o) {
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

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "launchWhenStarted is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.STARTED.")
    public final InterfaceC4709oooO OooO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        return C2819o0OoO0oO.OooO0o(this, null, null, new OooO0OO(interfaceC4244oo0OO0oo, null), 3, null);
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "launchWhenCreated is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.CREATED.")
    public final InterfaceC4709oooO OooO0o(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        return C2819o0OoO0oO.OooO0o(this, null, null, new OooO00o(interfaceC4244oo0OO0oo, null), 3, null);
    }

    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o0 */
    public abstract AbstractC0265OooO0oo getLifecycle();

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "launchWhenResumed is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.RESUMED.")
    public final InterfaceC4709oooO OooO0oO(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super C1736hE>, ? extends Object> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        return C2819o0OoO0oO.OooO0o(this, null, null, new OooO0O0(interfaceC4244oo0OO0oo, null), 3, null);
    }
}
