package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.OooOO0O;
import com.ninja.engine.AbstractC0588Gb;
import com.ninja.engine.C1736hE;
import com.ninja.engine.C2559o00ooOO0;
import com.ninja.engine.C2667o0O0oOO0;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4260oo0OOooo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC2895o0o00Ooo;
import com.ninja.engine.InterfaceC3578oOOO0o0;
import com.ninja.engine.InterfaceC3798oOo00oO0;
import com.ninja.engine.InterfaceC4234oo0OO00;
import com.ninja.engine.InterfaceC4236oo0OO00o;
import com.ninja.engine.InterfaceC4823oooOooOo;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.O000OO0O;
import com.ninja.engine.O0O000O;
import com.ninja.engine.PH;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nOnBackPressedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,430:1\n1747#2,3:431\n533#2,6:434\n533#2,6:440\n533#2,6:446\n533#2,6:452\n*S KotlinDebug\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n*L\n114#1:431,3\n233#1:434,6\n251#1:440,6\n271#1:446,6\n290#1:452,6\n*E\n"})
public final class OnBackPressedDispatcher {

    @InterfaceC0687Ja
    public final Runnable OooO00o;

    @InterfaceC0687Ja
    public final InterfaceC3798oOo00oO0<Boolean> OooO0O0;

    @InterfaceC1993ka
    public final C2559o00ooOO0<AbstractC0588Gb> OooO0OO;

    @InterfaceC0687Ja
    public AbstractC0588Gb OooO0Oo;

    @InterfaceC0687Ja
    public OnBackInvokedDispatcher OooO0o;

    @InterfaceC0687Ja
    public OnBackInvokedCallback OooO0o0;
    public boolean OooO0oO;
    public boolean OooO0oo;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;", "Landroidx/lifecycle/OooOO0O;", "Lcom/ninja/engine/o0o00Ooo;", "Landroidx/lifecycle/OooO0oo;", "lifecycle", "Lcom/ninja/engine/Gb;", "onBackPressedCallback", "<init>", "(Landroidx/activity/OnBackPressedDispatcher;Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/Gb;)V", "Lcom/ninja/engine/O0O000O;", ExecutorServiceC4317oo0o0OOO.OooOo00, "Landroidx/lifecycle/OooO0oo$OooO00o;", C5090ra.o00000O, "Lcom/ninja/engine/hE;", "OooO0Oo", "(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V", "cancel", "()V", "OooOOoo", "Landroidx/lifecycle/OooO0oo;", "OooOo00", "Lcom/ninja/engine/Gb;", "OooOo0", "Lcom/ninja/engine/o0o00Ooo;", "currentCancellable", "activity_release"}, k = 1, mv = {1, 8, 0})
    public final class LifecycleOnBackPressedCancellable implements OooOO0O, InterfaceC2895o0o00Ooo {

        /* JADX INFO: renamed from: OooOOoo, reason: from kotlin metadata */
        @InterfaceC1993ka
        public final AbstractC0265OooO0oo lifecycle;

        /* JADX INFO: renamed from: OooOo0, reason: from kotlin metadata */
        @InterfaceC0687Ja
        public InterfaceC2895o0o00Ooo currentCancellable;

        /* JADX INFO: renamed from: OooOo00, reason: from kotlin metadata */
        @InterfaceC1993ka
        public final AbstractC0588Gb onBackPressedCallback;
        public final /* synthetic */ OnBackPressedDispatcher OooOo0O;

        public LifecycleOnBackPressedCancellable(@InterfaceC1993ka OnBackPressedDispatcher onBackPressedDispatcher, @InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, AbstractC0588Gb abstractC0588Gb) {
            C4897ooooo0.OooOOOo(abstractC0265OooO0oo, "lifecycle");
            C4897ooooo0.OooOOOo(abstractC0588Gb, "onBackPressedCallback");
            this.OooOo0O = onBackPressedDispatcher;
            this.lifecycle = abstractC0265OooO0oo;
            this.onBackPressedCallback = abstractC0588Gb;
            abstractC0265OooO0oo.OooO00o(this);
        }

        @Override // androidx.lifecycle.OooOO0O
        public void OooO0Oo(@InterfaceC1993ka O0O000O source, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o event) {
            C4897ooooo0.OooOOOo(source, ExecutorServiceC4317oo0o0OOO.OooOo00);
            C4897ooooo0.OooOOOo(event, C5090ra.o00000O);
            if (event == AbstractC0265OooO0oo.OooO00o.ON_START) {
                this.currentCancellable = this.OooOo0O.OooOO0(this.onBackPressedCallback);
                return;
            }
            if (event != AbstractC0265OooO0oo.OooO00o.ON_STOP) {
                if (event == AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC2895o0o00Ooo interfaceC2895o0o00Ooo = this.currentCancellable;
                if (interfaceC2895o0o00Ooo != null) {
                    interfaceC2895o0o00Ooo.cancel();
                }
            }
        }

        @Override // com.ninja.engine.InterfaceC2895o0o00Ooo
        public void cancel() {
            this.lifecycle.OooO0Oo(this);
            this.onBackPressedCallback.OooO(this);
            InterfaceC2895o0o00Ooo interfaceC2895o0o00Ooo = this.currentCancellable;
            if (interfaceC2895o0o00Ooo != null) {
                interfaceC2895o0o00Ooo.cancel();
            }
            this.currentCancellable = null;
        }
    }

    public /* synthetic */ class OooO extends C4260oo0OOooo implements InterfaceC4236oo0OO00o<C1736hE> {
        public OooO(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            o000OOo();
            return C1736hE.OooO00o;
        }

        public final void o000OOo() {
            ((OnBackPressedDispatcher) this.OooOo00).OooOo0();
        }
    }

    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<C2667o0O0oOO0, C1736hE> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0OO(@InterfaceC1993ka C2667o0O0oOO0 c2667o0O0oOO0) {
            C4897ooooo0.OooOOOo(c2667o0O0oOO0, "backEvent");
            OnBackPressedDispatcher.this.OooOOo(c2667o0O0oOO0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(C2667o0O0oOO0 c2667o0O0oOO0) {
            OooO0OO(c2667o0O0oOO0);
            return C1736hE.OooO00o;
        }
    }

    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<C2667o0O0oOO0, C1736hE> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0OO(@InterfaceC1993ka C2667o0O0oOO0 c2667o0O0oOO0) {
            C4897ooooo0.OooOOOo(c2667o0O0oOO0, "backEvent");
            OnBackPressedDispatcher.this.OooOOo0(c2667o0O0oOO0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(C2667o0O0oOO0 c2667o0O0oOO0) {
            OooO0OO(c2667o0O0oOO0);
            return C1736hE.OooO00o;
        }
    }

    public static final class OooO0OO extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public OooO0OO() {
            super(0);
        }

        public final void OooO0OO() {
            OnBackPressedDispatcher.this.OooOOOo();
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0164OooO0Oo extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public C0164OooO0Oo() {
            super(0);
        }

        public final void OooO0OO() {
            OnBackPressedDispatcher.this.OooOOOO();
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    @InterfaceC1300am(33)
    public static final class OooO0o {

        @InterfaceC1993ka
        public static final OooO0o OooO00o = new OooO0o();

        public static final void OooO0OO(InterfaceC4236oo0OO00o interfaceC4236oo0OO00o) {
            C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "$onBackInvoked");
            interfaceC4236oo0OO00o.OooOO0O();
        }

        @InterfaceC1993ka
        @InterfaceC3578oOOO0o0
        public final OnBackInvokedCallback OooO0O0(@InterfaceC1993ka final InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
            C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: com.ninja.engine.Hb
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.OooO0o.OooO0OO(interfaceC4236oo0OO00o);
                }
            };
        }

        @InterfaceC3578oOOO0o0
        public final void OooO0Oo(@InterfaceC1993ka Object obj, int i, @InterfaceC1993ka Object obj2) {
            C4897ooooo0.OooOOOo(obj, "dispatcher");
            C4897ooooo0.OooOOOo(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        @InterfaceC3578oOOO0o0
        public final void OooO0o0(@InterfaceC1993ka Object obj, @InterfaceC1993ka Object obj2) {
            C4897ooooo0.OooOOOo(obj, "dispatcher");
            C4897ooooo0.OooOOOo(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$OooO0o0, reason: case insensitive filesystem */
    public static final class C0165OooO0o0 extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public C0165OooO0o0() {
            super(0);
        }

        public final void OooO0OO() {
            OnBackPressedDispatcher.this.OooOOOo();
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(34)
    public static final class C0166OooO0oO {

        @InterfaceC1993ka
        public static final C0166OooO0oO OooO00o = new C0166OooO0oO();

        /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$OooO0oO$OooO00o */
        public static final class OooO00o implements OnBackAnimationCallback {
            public final /* synthetic */ InterfaceC4234oo0OO00<C2667o0O0oOO0, C1736hE> OooO00o;
            public final /* synthetic */ InterfaceC4234oo0OO00<C2667o0O0oOO0, C1736hE> OooO0O0;
            public final /* synthetic */ InterfaceC4236oo0OO00o<C1736hE> OooO0OO;
            public final /* synthetic */ InterfaceC4236oo0OO00o<C1736hE> OooO0Oo;

            /* JADX WARN: Multi-variable type inference failed */
            public OooO00o(InterfaceC4234oo0OO00<? super C2667o0O0oOO0, C1736hE> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super C2667o0O0oOO0, C1736hE> interfaceC4234oo0OO01, InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o, InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o2) {
                this.OooO00o = interfaceC4234oo0OO00;
                this.OooO0O0 = interfaceC4234oo0OO01;
                this.OooO0OO = interfaceC4236oo0OO00o;
                this.OooO0Oo = interfaceC4236oo0OO00o2;
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackCancelled() {
                this.OooO0Oo.OooOO0O();
            }

            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                this.OooO0OO.OooOO0O();
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackProgressed(@InterfaceC1993ka BackEvent backEvent) {
                C4897ooooo0.OooOOOo(backEvent, "backEvent");
                this.OooO0O0.OooOoO(new C2667o0O0oOO0(backEvent));
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackStarted(@InterfaceC1993ka BackEvent backEvent) {
                C4897ooooo0.OooOOOo(backEvent, "backEvent");
                this.OooO00o.OooOoO(new C2667o0O0oOO0(backEvent));
            }
        }

        @InterfaceC1993ka
        @InterfaceC3578oOOO0o0
        public final OnBackInvokedCallback OooO00o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super C2667o0O0oOO0, C1736hE> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super C2667o0O0oOO0, C1736hE> interfaceC4234oo0OO01, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o2) {
            C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "onBackStarted");
            C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "onBackProgressed");
            C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "onBackInvoked");
            C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o2, "onBackCancelled");
            return new OooO00o(interfaceC4234oo0OO00, interfaceC4234oo0OO01, interfaceC4236oo0OO00o, interfaceC4236oo0OO00o2);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$OooO0oo, reason: case insensitive filesystem */
    public final class C0167OooO0oo implements InterfaceC2895o0o00Ooo {

        @InterfaceC1993ka
        public final AbstractC0588Gb OooOOoo;
        public final /* synthetic */ OnBackPressedDispatcher OooOo00;

        public C0167OooO0oo(@InterfaceC1993ka OnBackPressedDispatcher onBackPressedDispatcher, AbstractC0588Gb abstractC0588Gb) {
            C4897ooooo0.OooOOOo(abstractC0588Gb, "onBackPressedCallback");
            this.OooOo00 = onBackPressedDispatcher;
            this.OooOOoo = abstractC0588Gb;
        }

        @Override // com.ninja.engine.InterfaceC2895o0o00Ooo
        public void cancel() {
            this.OooOo00.OooO0OO.remove(this.OooOOoo);
            if (C4897ooooo0.OooO0oO(this.OooOo00.OooO0Oo, this.OooOOoo)) {
                this.OooOOoo.OooO0OO();
                this.OooOo00.OooO0Oo = null;
            }
            this.OooOOoo.OooO(this);
            InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00oOooO0O0 = this.OooOOoo.OooO0O0();
            if (interfaceC4236oo0OO00oOooO0O0 != null) {
                interfaceC4236oo0OO00oOooO0O0.OooOO0O();
            }
            this.OooOOoo.OooOO0O(null);
        }
    }

    public /* synthetic */ class OooOO0 extends C4260oo0OOooo implements InterfaceC4236oo0OO00o<C1736hE> {
        public OooOO0(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            o000OOo();
            return C1736hE.OooO00o;
        }

        public final void o000OOo() {
            ((OnBackPressedDispatcher) this.OooOo00).OooOo0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4823oooOooOo
    public OnBackPressedDispatcher() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @InterfaceC5202t0
    public final void OooO(@InterfaceC1993ka AbstractC0588Gb abstractC0588Gb) {
        C4897ooooo0.OooOOOo(abstractC0588Gb, "onBackPressedCallback");
        OooOO0(abstractC0588Gb);
    }

    @InterfaceC5202t0
    public final void OooO0oo(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka AbstractC0588Gb abstractC0588Gb) {
        C4897ooooo0.OooOOOo(o0o000o, "owner");
        C4897ooooo0.OooOOOo(abstractC0588Gb, "onBackPressedCallback");
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = o0o000o.OooO00o();
        if (abstractC0265OooO0ooOooO00o.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            return;
        }
        abstractC0588Gb.OooO00o(new LifecycleOnBackPressedCancellable(this, abstractC0265OooO0ooOooO00o, abstractC0588Gb));
        OooOo0();
        abstractC0588Gb.OooOO0O(new OooO(this));
    }

    @InterfaceC1993ka
    @InterfaceC5202t0
    public final InterfaceC2895o0o00Ooo OooOO0(@InterfaceC1993ka AbstractC0588Gb abstractC0588Gb) {
        C4897ooooo0.OooOOOo(abstractC0588Gb, "onBackPressedCallback");
        this.OooO0OO.add(abstractC0588Gb);
        C0167OooO0oo c0167OooO0oo = new C0167OooO0oo(this, abstractC0588Gb);
        abstractC0588Gb.OooO00o(c0167OooO0oo);
        OooOo0();
        abstractC0588Gb.OooOO0O(new OooOO0(this));
        return c0167OooO0oo;
    }

    @PH
    @InterfaceC5202t0
    public final void OooOO0O() {
        OooOOOO();
    }

    @PH
    @InterfaceC5202t0
    public final void OooOO0o(@InterfaceC1993ka C2667o0O0oOO0 c2667o0O0oOO0) {
        C4897ooooo0.OooOOOo(c2667o0O0oOO0, "backEvent");
        OooOOo0(c2667o0O0oOO0);
    }

    @InterfaceC5202t0
    public final boolean OooOOO() {
        return this.OooO0oo;
    }

    @PH
    @InterfaceC5202t0
    public final void OooOOO0(@InterfaceC1993ka C2667o0O0oOO0 c2667o0O0oOO0) {
        C4897ooooo0.OooOOOo(c2667o0O0oOO0, "backEvent");
        OooOOo(c2667o0O0oOO0);
    }

    @InterfaceC5202t0
    public final void OooOOOO() {
        AbstractC0588Gb abstractC0588GbPrevious;
        C2559o00ooOO0<AbstractC0588Gb> c2559o00ooOO0 = this.OooO0OO;
        ListIterator<AbstractC0588Gb> listIterator = c2559o00ooOO0.listIterator(c2559o00ooOO0.size());
        do {
            if (!listIterator.hasPrevious()) {
                abstractC0588GbPrevious = null;
                break;
            }
            abstractC0588GbPrevious = listIterator.previous();
        } while (!abstractC0588GbPrevious.OooO0oO());
        AbstractC0588Gb abstractC0588Gb = abstractC0588GbPrevious;
        this.OooO0Oo = null;
        if (abstractC0588Gb != null) {
            abstractC0588Gb.OooO0OO();
        }
    }

    @InterfaceC5202t0
    public final void OooOOOo() {
        AbstractC0588Gb abstractC0588GbPrevious;
        C2559o00ooOO0<AbstractC0588Gb> c2559o00ooOO0 = this.OooO0OO;
        ListIterator<AbstractC0588Gb> listIterator = c2559o00ooOO0.listIterator(c2559o00ooOO0.size());
        do {
            if (!listIterator.hasPrevious()) {
                abstractC0588GbPrevious = null;
                break;
            }
            abstractC0588GbPrevious = listIterator.previous();
        } while (!abstractC0588GbPrevious.OooO0oO());
        AbstractC0588Gb abstractC0588Gb = abstractC0588GbPrevious;
        this.OooO0Oo = null;
        if (abstractC0588Gb != null) {
            abstractC0588Gb.OooO0Oo();
            return;
        }
        Runnable runnable = this.OooO00o;
        if (runnable != null) {
            runnable.run();
        }
    }

    @InterfaceC5202t0
    public final void OooOOo(C2667o0O0oOO0 c2667o0O0oOO0) {
        AbstractC0588Gb abstractC0588GbPrevious;
        C2559o00ooOO0<AbstractC0588Gb> c2559o00ooOO0 = this.OooO0OO;
        ListIterator<AbstractC0588Gb> listIterator = c2559o00ooOO0.listIterator(c2559o00ooOO0.size());
        do {
            if (!listIterator.hasPrevious()) {
                abstractC0588GbPrevious = null;
                break;
            }
            abstractC0588GbPrevious = listIterator.previous();
        } while (!abstractC0588GbPrevious.OooO0oO());
        AbstractC0588Gb abstractC0588Gb = abstractC0588GbPrevious;
        this.OooO0Oo = abstractC0588Gb;
        if (abstractC0588Gb != null) {
            abstractC0588Gb.OooO0o(c2667o0O0oOO0);
        }
    }

    @InterfaceC5202t0
    public final void OooOOo0(C2667o0O0oOO0 c2667o0O0oOO0) {
        AbstractC0588Gb abstractC0588GbPrevious;
        C2559o00ooOO0<AbstractC0588Gb> c2559o00ooOO0 = this.OooO0OO;
        ListIterator<AbstractC0588Gb> listIterator = c2559o00ooOO0.listIterator(c2559o00ooOO0.size());
        do {
            if (!listIterator.hasPrevious()) {
                abstractC0588GbPrevious = null;
                break;
            }
            abstractC0588GbPrevious = listIterator.previous();
        } while (!abstractC0588GbPrevious.OooO0oO());
        AbstractC0588Gb abstractC0588Gb = abstractC0588GbPrevious;
        if (abstractC0588Gb != null) {
            abstractC0588Gb.OooO0o0(c2667o0O0oOO0);
        }
    }

    @InterfaceC1300am(33)
    public final void OooOOoo(@InterfaceC1993ka OnBackInvokedDispatcher onBackInvokedDispatcher) {
        C4897ooooo0.OooOOOo(onBackInvokedDispatcher, "invoker");
        this.OooO0o = onBackInvokedDispatcher;
        OooOo00(this.OooO0oo);
    }

    public final void OooOo0() {
        boolean z = this.OooO0oo;
        C2559o00ooOO0<AbstractC0588Gb> c2559o00ooOO0 = this.OooO0OO;
        boolean z2 = false;
        if (!(c2559o00ooOO0 instanceof Collection) || !c2559o00ooOO0.isEmpty()) {
            Iterator<AbstractC0588Gb> it = c2559o00ooOO0.iterator();
            while (it.hasNext()) {
                if (it.next().OooO0oO()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.OooO0oo = z2;
        if (z2 != z) {
            InterfaceC3798oOo00oO0<Boolean> interfaceC3798oOo00oO0 = this.OooO0O0;
            if (interfaceC3798oOo00oO0 != null) {
                interfaceC3798oOo00oO0.accept(Boolean.valueOf(z2));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                OooOo00(z2);
            }
        }
    }

    @InterfaceC1300am(33)
    public final void OooOo00(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.OooO0o;
        OnBackInvokedCallback onBackInvokedCallback = this.OooO0o0;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z && !this.OooO0oO) {
            OooO0o.OooO00o.OooO0Oo(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.OooO0oO = true;
        } else {
            if (z || !this.OooO0oO) {
                return;
            }
            OooO0o.OooO00o.OooO0o0(onBackInvokedDispatcher, onBackInvokedCallback);
            this.OooO0oO = false;
        }
    }

    @InterfaceC4823oooOooOo
    public OnBackPressedDispatcher(@InterfaceC0687Ja Runnable runnable) {
        this(runnable, null);
    }

    public /* synthetic */ OnBackPressedDispatcher(Runnable runnable, int i, C3469oOO000oo c3469oOO000oo) {
        this((i & 1) != 0 ? null : runnable);
    }

    public OnBackPressedDispatcher(@InterfaceC0687Ja Runnable runnable, @InterfaceC0687Ja InterfaceC3798oOo00oO0<Boolean> interfaceC3798oOo00oO0) {
        this.OooO00o = runnable;
        this.OooO0O0 = interfaceC3798oOo00oO0;
        this.OooO0OO = new C2559o00ooOO0<>();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.OooO0o0 = i >= 34 ? C0166OooO0oO.OooO00o.OooO00o(new OooO00o(), new OooO0O0(), new OooO0OO(), new C0164OooO0Oo()) : OooO0o.OooO00o.OooO0O0(new C0165OooO0o0());
        }
    }
}
