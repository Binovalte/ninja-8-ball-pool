package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.ActivityResultRegistry;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.C0266OooOO0o;
import androidx.lifecycle.C0271OooOOoo;
import androidx.lifecycle.C0274OooOo0O;
import androidx.lifecycle.InterfaceC0264OooO0oO;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OooOo00;
import com.ninja.engine.AbstractC1928jr;
import com.ninja.engine.AbstractC2319o000OooO;
import com.ninja.engine.AbstractC2332o000o00O;
import com.ninja.engine.AbstractC3378oO0o0o0;
import com.ninja.engine.AbstractC4193oo0O000;
import com.ninja.engine.AbstractC4196oo0O000o;
import com.ninja.engine.ActivityC4194oo0O0000;
import com.ninja.engine.C1385c8;
import com.ninja.engine.C1834io;
import com.ninja.engine.C1976kH;
import com.ninja.engine.C2107mH;
import com.ninja.engine.C2310o000Oo0o;
import com.ninja.engine.C3146oH;
import com.ninja.engine.C4201oo0O00o;
import com.ninja.engine.C4213oo0O0Oo0;
import com.ninja.engine.C4316oo0o0OO0;
import com.ninja.engine.C4702ooo0OoO;
import com.ninja.engine.C5333v7;
import com.ninja.engine.FG;
import com.ninja.engine.GG;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC1909jo;
import com.ninja.engine.InterfaceC2316o000OoOo;
import com.ninja.engine.InterfaceC2318o000Ooo0;
import com.ninja.engine.InterfaceC2333o000o00o;
import com.ninja.engine.InterfaceC2365o00O0000;
import com.ninja.engine.InterfaceC2877o0o000O0;
import com.ninja.engine.InterfaceC3816oOo0oooO;
import com.ninja.engine.InterfaceC4251oo0OOo0;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.Iw;
import com.ninja.engine.O00O00O;
import com.ninja.engine.O00O00OO;
import com.ninja.engine.O0O000O;
import com.ninja.engine.O7;
import com.ninja.engine.XD;
import com.ninja.engine.o0OOOO0O;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, O0O000O, GG, InterfaceC0264OooO0oO, InterfaceC1909jo, InterfaceC2318o000Ooo0 {
    public static final int o000OOo = 7;
    public static final Object o00oO0O = new Object();
    public static final int o0O0O00 = 6;
    public static final int o0OO00O = 4;
    public static final int o0OOO0o = 2;
    public static final int o0Oo0oo = 3;
    public static final int o0ooOO0 = -1;
    public static final int o0ooOOo = 0;
    public static final int o0ooOoO = 1;
    public static final int oo0o0Oo = 5;
    public int OooOOoo;

    @InterfaceC1485da
    public String OooOo;
    public SparseArray<Parcelable> OooOo0;
    public Bundle OooOo00;
    public Bundle OooOo0O;

    @InterfaceC0711Ka
    public Boolean OooOo0o;
    public Fragment OooOoO;
    public Bundle OooOoO0;
    public String OooOoOO;
    public Boolean OooOoo;
    public int OooOoo0;
    public boolean OooOooO;
    public boolean OooOooo;
    public int Oooo;
    public boolean Oooo0;
    public boolean Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public boolean Oooo0O0;
    public int Oooo0OO;
    public AbstractC4196oo0O000o<?> Oooo0o;
    public FragmentManager Oooo0o0;

    @InterfaceC1485da
    public FragmentManager Oooo0oO;
    public Fragment Oooo0oo;
    public boolean OoooO;
    public String OoooO0;
    public int OoooO00;
    public boolean OoooO0O;
    public boolean OoooOO0;
    public boolean OoooOOO;
    public boolean OoooOOo;
    public boolean OoooOo0;
    public ViewGroup OoooOoO;
    public View OoooOoo;
    public boolean Ooooo00;
    public boolean Ooooo0o;
    public OooOO0 OooooO0;
    public Runnable OooooOO;
    public boolean OooooOo;
    public boolean Oooooo;
    public LayoutInflater Oooooo0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public String OoooooO;
    public AbstractC0265OooO0oo.OooO0O0 Ooooooo;
    public boolean o000oOoO;
    public C1385c8<O0O000O> o00O0O;
    public C0274OooOo0O.OooO0O0 o00Oo0;
    public C1834io o00Ooo;

    @O00O00OO
    public int o00o0O;
    public final OooOOO0 o00oO0o;
    public final AtomicInteger o00ooo;
    public C0266OooOO0o o0OoOo0;
    public final ArrayList<OooOOO0> oo000o;

    @InterfaceC0711Ka
    public C4702ooo0OoO ooOO;

    public class OooO extends OooOOO0 {
        public final /* synthetic */ InterfaceC4251oo0OOo0 OooO00o;
        public final /* synthetic */ AtomicReference OooO0O0;
        public final /* synthetic */ AbstractC2319o000OooO OooO0OO;
        public final /* synthetic */ InterfaceC2316o000OoOo OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO(InterfaceC4251oo0OOo0 interfaceC4251oo0OOo0, AtomicReference atomicReference, AbstractC2319o000OooO abstractC2319o000OooO, InterfaceC2316o000OoOo interfaceC2316o000OoOo) {
            super(null);
            this.OooO00o = interfaceC4251oo0OOo0;
            this.OooO0O0 = atomicReference;
            this.OooO0OO = abstractC2319o000OooO;
            this.OooO0Oo = interfaceC2316o000OoOo;
        }

        @Override // androidx.fragment.app.Fragment.OooOOO0
        public void OooO00o() {
            String strOooOO0 = Fragment.this.OooOO0();
            this.OooO0O0.set(((ActivityResultRegistry) this.OooO00o.apply(null)).OooOO0(strOooOO0, Fragment.this, this.OooO0OO, this.OooO0Oo));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    public class OooO00o<I> extends AbstractC2332o000o00O<I> {
        public final /* synthetic */ AtomicReference OooO00o;
        public final /* synthetic */ AbstractC2319o000OooO OooO0O0;

        public OooO00o(AtomicReference atomicReference, AbstractC2319o000OooO abstractC2319o000OooO) {
            this.OooO00o = atomicReference;
            this.OooO0O0 = abstractC2319o000OooO;
        }

        @Override // com.ninja.engine.AbstractC2332o000o00O
        @InterfaceC1485da
        public AbstractC2319o000OooO<I, ?> OooO00o() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.AbstractC2332o000o00O
        public void OooO0OO(I i, @InterfaceC0711Ka C2310o000Oo0o c2310o000Oo0o) {
            AbstractC2332o000o00O abstractC2332o000o00O = (AbstractC2332o000o00O) this.OooO00o.get();
            if (abstractC2332o000o00O == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            abstractC2332o000o00O.OooO0OO(i, c2310o000Oo0o);
        }

        @Override // com.ninja.engine.AbstractC2332o000o00O
        public void OooO0Oo() {
            AbstractC2332o000o00O abstractC2332o000o00O = (AbstractC2332o000o00O) this.OooO00o.getAndSet(null);
            if (abstractC2332o000o00O != null) {
                abstractC2332o000o00O.OooO0Oo();
            }
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.o00O00();
        }
    }

    public class OooO0OO extends OooOOO0 {
        public OooO0OO() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.OooOOO0
        public void OooO00o() {
            Fragment.this.o00Ooo.OooO0OO();
            C0271OooOOoo.OooO0OO(Fragment.this);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$OooO0Oo, reason: case insensitive filesystem */
    public class RunnableC0238OooO0Oo implements Runnable {
        public RunnableC0238OooO0Oo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.OooO0OO(false);
        }
    }

    public class OooO0o extends AbstractC4193oo0O000 {
        public OooO0o() {
        }

        @Override // com.ninja.engine.AbstractC4193oo0O000
        @InterfaceC0711Ka
        public View OooO(int i) {
            View view = Fragment.this.OoooOoo;
            if (view != null) {
                return view.findViewById(i);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // com.ninja.engine.AbstractC4193oo0O000
        public boolean OooOO0O() {
            return Fragment.this.OoooOoo != null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$OooO0o0, reason: case insensitive filesystem */
    public class RunnableC0239OooO0o0 implements Runnable {
        public final /* synthetic */ androidx.fragment.app.OooOO0O OooOOoo;

        public RunnableC0239OooO0o0(androidx.fragment.app.OooOO0O oooOO0O) {
            this.OooOOoo = oooOO0O;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOOoo.OooO0oO();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$OooO0oO, reason: case insensitive filesystem */
    public class C0240OooO0oO implements InterfaceC4251oo0OOo0<Void, ActivityResultRegistry> {
        public C0240OooO0oO() {
        }

        @Override // com.ninja.engine.InterfaceC4251oo0OOo0
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public ActivityResultRegistry apply(Void r3) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.Oooo0o;
            return obj instanceof InterfaceC2333o000o00o ? ((InterfaceC2333o000o00o) obj).OooOOo0() : fragment.o000Oo0o().OooOOo0();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$OooO0oo, reason: case insensitive filesystem */
    public class C0241OooO0oo implements InterfaceC4251oo0OOo0<Void, ActivityResultRegistry> {
        public final /* synthetic */ ActivityResultRegistry OooO00o;

        public C0241OooO0oo(ActivityResultRegistry activityResultRegistry) {
            this.OooO00o = activityResultRegistry;
        }

        @Override // com.ninja.engine.InterfaceC4251oo0OOo0
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public ActivityResultRegistry apply(Void r1) {
            return this.OooO00o;
        }
    }

    public static class OooOO0 {
        public ArrayList<String> OooO;
        public View OooO00o;
        public boolean OooO0O0;

        @InterfaceC2365o00O0000
        public int OooO0OO;

        @InterfaceC2365o00O0000
        public int OooO0Oo;

        @InterfaceC2365o00O0000
        public int OooO0o;

        @InterfaceC2365o00O0000
        public int OooO0o0;
        public int OooO0oO;
        public ArrayList<String> OooO0oo;
        public Object OooOO0 = null;
        public Object OooOO0O;
        public Object OooOO0o;
        public Object OooOOO;
        public Object OooOOO0;
        public Object OooOOOO;
        public Boolean OooOOOo;
        public AbstractC1928jr OooOOo;
        public Boolean OooOOo0;
        public AbstractC1928jr OooOOoo;
        public View OooOo0;
        public float OooOo00;
        public boolean OooOo0O;

        public OooOO0() {
            Object obj = Fragment.o00oO0O;
            this.OooOO0O = obj;
            this.OooOO0o = null;
            this.OooOOO0 = obj;
            this.OooOOO = null;
            this.OooOOOO = obj;
            this.OooOOo = null;
            this.OooOOoo = null;
            this.OooOo00 = 1.0f;
            this.OooOo0 = null;
        }
    }

    @InterfaceC1300am(19)
    public static class OooOO0O {
        public static void OooO00o(@InterfaceC1485da View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$OooOO0o, reason: case insensitive filesystem */
    public static class C0242OooOO0o extends RuntimeException {
        public C0242OooOO0o(@InterfaceC1485da String str, @InterfaceC0711Ka Exception exc) {
            super(str, exc);
        }
    }

    @SuppressLint({"BanParcelableUsage, ParcelClassLoader"})
    public static class OooOOO implements Parcelable {

        @InterfaceC1485da
        public static final Parcelable.Creator<OooOOO> CREATOR = new OooO00o();
        public final Bundle OooOOoo;

        public class OooO00o implements Parcelable.ClassLoaderCreator<OooOOO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooOOO createFromParcel(Parcel parcel) {
                return new OooOOO(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooOOO createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new OooOOO(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooOOO[] newArray(int i) {
                return new OooOOO[i];
            }
        }

        public OooOOO(Bundle bundle) {
            this.OooOOoo = bundle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            parcel.writeBundle(this.OooOOoo);
        }

        public OooOOO(@InterfaceC1485da Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.OooOOoo = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }
    }

    public static abstract class OooOOO0 {
        public OooOOO0() {
        }

        public abstract void OooO00o();

        public /* synthetic */ OooOOO0(OooO0O0 oooO0O0) {
            this();
        }
    }

    public Fragment() {
        this.OooOOoo = -1;
        this.OooOo = UUID.randomUUID().toString();
        this.OooOoOO = null;
        this.OooOoo = null;
        this.Oooo0oO = new C4201oo0O00o();
        this.OoooOOo = true;
        this.Ooooo0o = true;
        this.OooooOO = new OooO0O0();
        this.Ooooooo = AbstractC0265OooO0oo.OooO0O0.RESUMED;
        this.o00O0O = new C1385c8<>();
        this.o00ooo = new AtomicInteger();
        this.oo000o = new ArrayList<>();
        this.o00oO0o = new OooO0OO();
        ooOO();
    }

    @InterfaceC1485da
    @Deprecated
    public static Fragment o00Oo0(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
        return o00Ooo(context, str, null);
    }

    @InterfaceC1485da
    @Deprecated
    public static Fragment o00Ooo(@InterfaceC1485da Context context, @InterfaceC1485da String str, @InterfaceC0711Ka Bundle bundle) {
        try {
            Fragment fragmentNewInstance = C0257OooO0o0.OooO0Oo(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle != null) {
                bundle.setClassLoader(fragmentNewInstance.getClass().getClassLoader());
                fragmentNewInstance.o000o0O(bundle);
            }
            return fragmentNewInstance;
        } catch (IllegalAccessException e) {
            throw new C0242OooOO0o("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e);
        } catch (InstantiationException e2) {
            throw new C0242OooOO0o("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e2);
        } catch (NoSuchMethodException e3) {
            throw new C0242OooOO0o("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e3);
        } catch (InvocationTargetException e4) {
            throw new C0242OooOO0o("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e4);
        }
    }

    @InterfaceC0711Ka
    public Fragment OooO(@InterfaceC1485da String str) {
        return str.equals(this.OooOo) ? this : this.Oooo0oO.o00oO0O(str);
    }

    @Override // com.ninja.engine.O0O000O
    @InterfaceC1485da
    public AbstractC0265OooO0oo OooO00o() {
        return this.o0OoOo0;
    }

    public void OooO0OO(boolean z) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 != null) {
            oooOO0.OooOo0O = false;
        }
        if (this.OoooOoo == null || (viewGroup = this.OoooOoO) == null || (fragmentManager = this.Oooo0o0) == null) {
            return;
        }
        androidx.fragment.app.OooOO0O oooOO0OOooOOO = androidx.fragment.app.OooOO0O.OooOOO(viewGroup, fragmentManager);
        oooOO0OOooOOO.OooOOOo();
        if (z) {
            this.Oooo0o.OooOOO().post(new RunnableC0239OooO0o0(oooOO0OOooOOO));
        } else {
            oooOO0OOooOOO.OooO0oO();
        }
    }

    @InterfaceC1485da
    public AbstractC4193oo0O000 OooO0Oo() {
        return new OooO0o();
    }

    @Override // com.ninja.engine.InterfaceC2318o000Ooo0
    @InterfaceC1485da
    @InterfaceC5202t0
    public final <I, O> AbstractC2332o000o00O<I> OooO0o(@InterfaceC1485da AbstractC2319o000OooO<I, O> abstractC2319o000OooO, @InterfaceC1485da InterfaceC2316o000OoOo<O> interfaceC2316o000OoOo) {
        return o000OOo0(abstractC2319o000OooO, new C0240OooO0oO(), interfaceC2316o000OoOo);
    }

    public void OooO0oO(@InterfaceC1485da String str, @InterfaceC0711Ka FileDescriptor fileDescriptor, @InterfaceC1485da PrintWriter printWriter, @InterfaceC0711Ka String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.Oooo));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.OoooO00));
        printWriter.print(" mTag=");
        printWriter.println(this.OoooO0);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.OooOOoo);
        printWriter.print(" mWho=");
        printWriter.print(this.OooOo);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.Oooo0OO);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.OooOooO);
        printWriter.print(" mRemoving=");
        printWriter.print(this.OooOooo);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.Oooo00O);
        printWriter.print(" mInLayout=");
        printWriter.println(this.Oooo00o);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.OoooO0O);
        printWriter.print(" mDetached=");
        printWriter.print(this.OoooO);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.OoooOOo);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.OoooOOO);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.OoooOO0);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.Ooooo0o);
        if (this.Oooo0o0 != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.Oooo0o0);
        }
        if (this.Oooo0o != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.Oooo0o);
        }
        if (this.Oooo0oo != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.Oooo0oo);
        }
        if (this.OooOoO0 != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.OooOoO0);
        }
        if (this.OooOo00 != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.OooOo00);
        }
        if (this.OooOo0 != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.OooOo0);
        }
        if (this.OooOo0O != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.OooOo0O);
        }
        Fragment fragmentOooooO0 = OooooO0(false);
        if (fragmentOooooO0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentOooooO0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.OooOoo0);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(Oooo0oO());
        if (OooOo0() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(OooOo0());
        }
        if (OooOoO0() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(OooOoO0());
        }
        if (Oooo0oo() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(Oooo0oo());
        }
        if (Oooo() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(Oooo());
        }
        if (this.OoooOoO != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.OoooOoO);
        }
        if (this.OoooOoo != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.OoooOoo);
        }
        if (OooOOOo() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(OooOOOo());
        }
        if (OooOOoo() != null) {
            o0OOOO0O.OooO0Oo(this).OooO0O0(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.Oooo0oO + ":");
        this.Oooo0oO.OooooOO(str + C4316oo0o0OO0.OooO00o.OooOo0O, fileDescriptor, printWriter, strArr);
    }

    public final OooOO0 OooO0oo() {
        if (this.OooooO0 == null) {
            this.OooooO0 = new OooOO0();
        }
        return this.OooooO0;
    }

    @InterfaceC1485da
    public String OooOO0() {
        return FragmentManager.OoooOOO + this.OooOo + "_rq#" + this.o00ooo.getAndIncrement();
    }

    @InterfaceC0711Ka
    public final ActivityC4194oo0O0000 OooOO0O() {
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.Oooo0o;
        if (abstractC4196oo0O000o == null) {
            return null;
        }
        return (ActivityC4194oo0O0000) abstractC4196oo0O000o.OooOO0o();
    }

    public boolean OooOO0o() {
        Boolean bool;
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null || (bool = oooOO0.OooOOo0) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @Override // androidx.lifecycle.InterfaceC0264OooO0oO
    @InterfaceC1485da
    @InterfaceC2877o0o000O0
    public AbstractC3378oO0o0o0 OooOOO() {
        Application application;
        Context applicationContext = o000OoOO().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Could not find Application instance from Context ");
            sb.append(o000OoOO().getApplicationContext());
            sb.append(", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        O7 o7 = new O7();
        if (application != null) {
            o7.OooO0OO(C0274OooOo0O.OooO00o.OooO, application);
        }
        o7.OooO0OO(C0271OooOOoo.OooO0OO, this);
        o7.OooO0OO(C0271OooOOoo.OooO0Oo, this);
        if (OooOOo0() != null) {
            o7.OooO0OO(C0271OooOOoo.OooO0o0, OooOOo0());
        }
        return o7;
    }

    @Override // androidx.lifecycle.InterfaceC0264OooO0oO
    @InterfaceC1485da
    public C0274OooOo0O.OooO0O0 OooOOO0() {
        Application application;
        if (this.Oooo0o0 == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.o00Oo0 == null) {
            Context applicationContext = o000OoOO().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && FragmentManager.o0000O(3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Could not find Application instance from Context ");
                sb.append(o000OoOO().getApplicationContext());
                sb.append(", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.o00Oo0 = new OooOo00(application, this, OooOOo0());
        }
        return this.o00Oo0;
    }

    public boolean OooOOOO() {
        Boolean bool;
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null || (bool = oooOO0.OooOOOo) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View OooOOOo() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        return oooOO0.OooO00o;
    }

    @InterfaceC1485da
    public final FragmentManager OooOOo() {
        if (this.Oooo0o != null) {
            return this.Oooo0oO;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    @InterfaceC0711Ka
    public final Bundle OooOOo0() {
        return this.OooOoO0;
    }

    @InterfaceC0711Ka
    public Context OooOOoo() {
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.Oooo0o;
        if (abstractC4196oo0O000o == null) {
            return null;
        }
        return abstractC4196oo0O000o.OooOOO0();
    }

    @Override // com.ninja.engine.InterfaceC1909jo
    @InterfaceC1485da
    public final androidx.savedstate.OooO00o OooOo() {
        return this.o00Ooo.OooO0O0();
    }

    @InterfaceC2365o00O0000
    public int OooOo0() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return 0;
        }
        return oooOO0.OooO0OO;
    }

    @Override // com.ninja.engine.GG
    @InterfaceC1485da
    public FG OooOo00() {
        if (this.Oooo0o0 == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (Oooo0O0() != AbstractC0265OooO0oo.OooO0O0.INITIALIZED.ordinal()) {
            return this.Oooo0o0.o0000oo(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    @InterfaceC0711Ka
    public Object OooOo0O() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        return oooOO0.OooOO0;
    }

    public AbstractC1928jr OooOo0o() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        return oooOO0.OooOOo;
    }

    @InterfaceC0711Ka
    public Object OooOoO() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        return oooOO0.OooOO0o;
    }

    @InterfaceC2365o00O0000
    public int OooOoO0() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return 0;
        }
        return oooOO0.OooO0Oo;
    }

    public AbstractC1928jr OooOoOO() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        return oooOO0.OooOOoo;
    }

    public View OooOoo() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        return oooOO0.OooOo0;
    }

    @Override // com.ninja.engine.InterfaceC2318o000Ooo0
    @InterfaceC1485da
    @InterfaceC5202t0
    public final <I, O> AbstractC2332o000o00O<I> OooOoo0(@InterfaceC1485da AbstractC2319o000OooO<I, O> abstractC2319o000OooO, @InterfaceC1485da ActivityResultRegistry activityResultRegistry, @InterfaceC1485da InterfaceC2316o000OoOo<O> interfaceC2316o000OoOo) {
        return o000OOo0(abstractC2319o000OooO, new C0241OooO0oo(activityResultRegistry), interfaceC2316o000OoOo);
    }

    @InterfaceC0711Ka
    @Deprecated
    public final FragmentManager OooOooO() {
        return this.Oooo0o0;
    }

    @InterfaceC0711Ka
    public final Object OooOooo() {
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.Oooo0o;
        if (abstractC4196oo0O000o == null) {
            return null;
        }
        return abstractC4196oo0O000o.OooOOOo();
    }

    @InterfaceC2365o00O0000
    public int Oooo() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return 0;
        }
        return oooOO0.OooO0o;
    }

    @InterfaceC1485da
    @Deprecated
    public o0OOOO0O Oooo0() {
        return o0OOOO0O.OooO0Oo(this);
    }

    public final int Oooo000() {
        return this.Oooo;
    }

    @InterfaceC1485da
    public final LayoutInflater Oooo00O() {
        LayoutInflater layoutInflater = this.Oooooo0;
        return layoutInflater == null ? o000O0O(null) : layoutInflater;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1485da
    @Deprecated
    public LayoutInflater Oooo00o(@InterfaceC0711Ka Bundle bundle) {
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.Oooo0o;
        if (abstractC4196oo0O000o == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterOooOOo = abstractC4196oo0O000o.OooOOo();
        O00O00O.OooO0Oo(layoutInflaterOooOOo, this.Oooo0oO.o00000Oo());
        return layoutInflaterOooOOo;
    }

    public final int Oooo0O0() {
        AbstractC0265OooO0oo.OooO0O0 oooO0O0 = this.Ooooooo;
        return (oooO0O0 == AbstractC0265OooO0oo.OooO0O0.INITIALIZED || this.Oooo0oo == null) ? oooO0O0.ordinal() : Math.min(oooO0O0.ordinal(), this.Oooo0oo.Oooo0O0());
    }

    public int Oooo0OO() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return 0;
        }
        return oooOO0.OooO0oO;
    }

    @InterfaceC1485da
    public final FragmentManager Oooo0o() {
        FragmentManager fragmentManager = this.Oooo0o0;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @InterfaceC0711Ka
    public final Fragment Oooo0o0() {
        return this.Oooo0oo;
    }

    public boolean Oooo0oO() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return false;
        }
        return oooOO0.OooO0O0;
    }

    @InterfaceC2365o00O0000
    public int Oooo0oo() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return 0;
        }
        return oooOO0.OooO0o0;
    }

    @Deprecated
    public final boolean OoooO() {
        C4213oo0O0Oo0.OooOO0O(this);
        return this.OoooOO0;
    }

    @InterfaceC0711Ka
    public Object OoooO0() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        Object obj = oooOO0.OooOOO0;
        return obj == o00oO0O ? OooOoO() : obj;
    }

    public float OoooO00() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return 1.0f;
        }
        return oooOO0.OooOo00;
    }

    @InterfaceC1485da
    public final Resources OoooO0O() {
        return o000OoOO().getResources();
    }

    @InterfaceC0711Ka
    public Object OoooOO0() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        Object obj = oooOO0.OooOO0O;
        return obj == o00oO0O ? OooOo0O() : obj;
    }

    @InterfaceC0711Ka
    public Object OoooOOO() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        Object obj = oooOO0.OooOOOO;
        return obj == o00oO0O ? o000oOoO() : obj;
    }

    @InterfaceC1485da
    public ArrayList<String> OoooOOo() {
        ArrayList<String> arrayList;
        OooOO0 oooOO0 = this.OooooO0;
        return (oooOO0 == null || (arrayList = oooOO0.OooO0oo) == null) ? new ArrayList<>() : arrayList;
    }

    @InterfaceC1485da
    public ArrayList<String> OoooOo0() {
        ArrayList<String> arrayList;
        OooOO0 oooOO0 = this.OooooO0;
        return (oooOO0 == null || (arrayList = oooOO0.OooO) == null) ? new ArrayList<>() : arrayList;
    }

    @InterfaceC1485da
    public final String OoooOoO(@InterfaceC1513dw int i) {
        return OoooO0O().getString(i);
    }

    @InterfaceC1485da
    public final String OoooOoo(@InterfaceC1513dw int i, @InterfaceC0711Ka Object... objArr) {
        return OoooO0O().getString(i, objArr);
    }

    @InterfaceC0711Ka
    public final String Ooooo00() {
        return this.OoooO0;
    }

    @InterfaceC0711Ka
    @Deprecated
    public final Fragment Ooooo0o() {
        return OooooO0(true);
    }

    @InterfaceC0711Ka
    public final Fragment OooooO0(boolean z) {
        String str;
        if (z) {
            C4213oo0O0Oo0.OooOOO0(this);
        }
        Fragment fragment = this.OooOoO;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.Oooo0o0;
        if (fragmentManager == null || (str = this.OooOoOO) == null) {
            return null;
        }
        return fragmentManager.o00Ooo(str);
    }

    @Deprecated
    public final int OooooOO() {
        C4213oo0O0Oo0.OooOO0o(this);
        return this.OooOoo0;
    }

    @InterfaceC1485da
    public final CharSequence OooooOo(@InterfaceC1513dw int i) {
        return OoooO0O().getText(i);
    }

    @InterfaceC0711Ka
    public View Oooooo() {
        return this.OoooOoo;
    }

    @Deprecated
    public boolean Oooooo0() {
        return this.Ooooo0o;
    }

    @InterfaceC1485da
    @InterfaceC5202t0
    public O0O000O OoooooO() {
        C4702ooo0OoO c4702ooo0OoO = this.ooOO;
        if (c4702ooo0OoO != null) {
            return c4702ooo0OoO;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    @InterfaceC1485da
    public LiveData<O0O000O> Ooooooo() {
        return this.o00O0O;
    }

    public final boolean equals(@InterfaceC0711Ka Object obj) {
        return super.equals(obj);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public boolean o00(@InterfaceC1485da String str) {
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.Oooo0o;
        if (abstractC4196oo0O000o != null) {
            return abstractC4196oo0O000o.OooOoo0(str);
        }
        return false;
    }

    public boolean o000(@InterfaceC1485da Menu menu, @InterfaceC1485da MenuInflater menuInflater) {
        boolean z = false;
        if (this.OoooO0O) {
            return false;
        }
        if (this.OoooOOO && this.OoooOOo) {
            o00000Oo(menu, menuInflater);
            z = true;
        }
        return z | this.Oooo0oO.Oooo0OO(menu, menuInflater);
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o0000() {
        this.OoooOo0 = true;
    }

    @InterfaceC5202t0
    public boolean o00000(@InterfaceC1485da MenuItem menuItem) {
        return false;
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    @Deprecated
    public void o000000(@InterfaceC1485da Activity activity) {
        this.OoooOo0 = true;
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o000000O(@InterfaceC1485da Context context) {
        this.OoooOo0 = true;
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.Oooo0o;
        Activity activityOooOO0o = abstractC4196oo0O000o == null ? null : abstractC4196oo0O000o.OooOO0o();
        if (activityOooOO0o != null) {
            this.OoooOo0 = false;
            o000000(activityOooOO0o);
        }
    }

    @InterfaceC5202t0
    @Deprecated
    public void o000000o(@InterfaceC1485da Fragment fragment) {
    }

    @InterfaceC0711Ka
    @InterfaceC5202t0
    public Animation o00000O(int i, boolean z, int i2) {
        return null;
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o00000O0(@InterfaceC0711Ka Bundle bundle) {
        this.OoooOo0 = true;
        o000o000(bundle);
        if (this.Oooo0oO.o0000Oo(1)) {
            return;
        }
        this.Oooo0oO.Oooo0O0();
    }

    @InterfaceC0711Ka
    @InterfaceC5202t0
    public Animator o00000OO(int i, boolean z, int i2) {
        return null;
    }

    @InterfaceC5202t0
    @Deprecated
    public void o00000Oo(@InterfaceC1485da Menu menu, @InterfaceC1485da MenuInflater menuInflater) {
    }

    @InterfaceC0711Ka
    @InterfaceC5202t0
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        int i = this.o00o0O;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    @InterfaceC5202t0
    @Deprecated
    public void o00000oO() {
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o00000oo() {
        this.OoooOo0 = true;
    }

    @InterfaceC5202t0
    @Deprecated
    public void o0000O(@InterfaceC1485da Menu menu) {
    }

    @XD
    @InterfaceC2877o0o000O0
    public void o0000O0(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Bundle bundle) {
        this.OoooOo0 = true;
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.Oooo0o;
        Activity activityOooOO0o = abstractC4196oo0O000o == null ? null : abstractC4196oo0O000o.OooOO0o();
        if (activityOooOO0o != null) {
            this.OoooOo0 = false;
            o0000oO(activityOooOO0o, attributeSet, bundle);
        }
    }

    @InterfaceC1485da
    public LayoutInflater o0000O00(@InterfaceC0711Ka Bundle bundle) {
        return Oooo00o(bundle);
    }

    public void o0000O0O(boolean z) {
    }

    public void o0000OO(boolean z) {
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o0000OO0() {
        this.OoooOo0 = true;
    }

    @InterfaceC5202t0
    @Deprecated
    public void o0000OOO(@InterfaceC1485da Menu menu) {
    }

    @InterfaceC5202t0
    public void o0000OOo(boolean z) {
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o0000Oo() {
        this.OoooOo0 = true;
    }

    @Deprecated
    public void o0000Oo0(int i, @InterfaceC1485da String[] strArr, @InterfaceC1485da int[] iArr) {
    }

    @InterfaceC5202t0
    public void o0000OoO(@InterfaceC1485da Bundle bundle) {
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o0000Ooo() {
        this.OoooOo0 = true;
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o0000o(@InterfaceC0711Ka Bundle bundle) {
        this.OoooOo0 = true;
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o0000o0() {
        this.OoooOo0 = true;
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void o0000o0O() {
        this.OoooOo0 = true;
    }

    @InterfaceC5202t0
    public void o0000o0o(@InterfaceC1485da View view, @InterfaceC0711Ka Bundle bundle) {
    }

    @XD
    @InterfaceC2877o0o000O0
    @Deprecated
    public void o0000oO(@InterfaceC1485da Activity activity, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Bundle bundle) {
        this.OoooOo0 = true;
    }

    public void o0000oO0(Bundle bundle) {
        this.Oooo0oO.o000();
        this.OooOOoo = 3;
        this.OoooOo0 = false;
        o0O0O00(bundle);
        if (this.OoooOo0) {
            o000o00();
            this.Oooo0oO.Oooo000();
        } else {
            throw new Iw("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    public void o0000oOO() {
        Iterator<OooOOO0> it = this.oo000o.iterator();
        while (it.hasNext()) {
            it.next().OooO00o();
        }
        this.oo000o.clear();
        this.Oooo0oO.OooOOoo(this.Oooo0o, OooO0Oo(), this);
        this.OooOOoo = 0;
        this.OoooOo0 = false;
        o000000O(this.Oooo0o.OooOOO0());
        if (this.OoooOo0) {
            this.Oooo0o0.Oooo(this);
            this.Oooo0oO.Oooo00O();
        } else {
            throw new Iw("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    public void o0000oOo(@InterfaceC1485da Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    @InterfaceC5202t0
    public void o0000oo(boolean z) {
    }

    public boolean o0000oo0(@InterfaceC1485da MenuItem menuItem) {
        if (this.OoooO0O) {
            return false;
        }
        if (o00000(menuItem)) {
            return true;
        }
        return this.Oooo0oO.Oooo0(menuItem);
    }

    public void o0000ooO(Bundle bundle) {
        this.Oooo0oO.o000();
        this.OooOOoo = 1;
        this.OoooOo0 = false;
        this.o0OoOo0.OooO00o(new androidx.lifecycle.OooOO0O() { // from class: androidx.fragment.app.Fragment.6
            @Override // androidx.lifecycle.OooOO0O
            public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
                View view;
                if (oooO00o != AbstractC0265OooO0oo.OooO00o.ON_STOP || (view = Fragment.this.OoooOoo) == null) {
                    return;
                }
                OooOO0O.OooO00o(view);
            }
        });
        this.o00Ooo.OooO0Oo(bundle);
        o00000O0(bundle);
        this.Oooooo = true;
        if (this.OoooOo0) {
            this.o0OoOo0.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_CREATE);
            return;
        }
        throw new Iw("Fragment " + this + " did not call through to super.onCreate()");
    }

    public void o000O() {
        this.Oooo0oO.o000();
        this.Oooo0oO.Ooooooo(true);
        this.OooOOoo = 5;
        this.OoooOo0 = false;
        o0000o0();
        if (!this.OoooOo0) {
            throw new Iw("Fragment " + this + " did not call through to super.onStart()");
        }
        C0266OooOO0o c0266OooOO0o = this.o0OoOo0;
        AbstractC0265OooO0oo.OooO00o oooO00o = AbstractC0265OooO0oo.OooO00o.ON_START;
        c0266OooOO0o.OooOO0o(oooO00o);
        if (this.OoooOoo != null) {
            this.ooOO.OooO0O0(oooO00o);
        }
        this.Oooo0oO.OoooOoO();
    }

    public void o000O0(@InterfaceC1485da Menu menu) {
        if (this.OoooO0O) {
            return;
        }
        if (this.OoooOOO && this.OoooOOo) {
            o0000O(menu);
        }
        this.Oooo0oO.OoooO0O(menu);
    }

    public void o000O00(boolean z) {
        o0000O0O(z);
    }

    public void o000O000(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        this.Oooo0oO.o000();
        this.Oooo0O0 = true;
        this.ooOO = new C4702ooo0OoO(this, OooOo00());
        View viewO00000o0 = o00000o0(layoutInflater, viewGroup, bundle);
        this.OoooOoo = viewO00000o0;
        if (viewO00000o0 == null) {
            if (this.ooOO.OooO0Oo()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.ooOO = null;
        } else {
            this.ooOO.OooO0OO();
            C1976kH.OooO0O0(this.OoooOoo, this.ooOO);
            C3146oH.OooO0O0(this.OoooOoo, this.ooOO);
            C2107mH.OooO0O0(this.OoooOoo, this.ooOO);
            this.o00O0O.OooOOo(this.ooOO);
        }
    }

    public boolean o000O00O(@InterfaceC1485da MenuItem menuItem) {
        if (this.OoooO0O) {
            return false;
        }
        if (this.OoooOOO && this.OoooOOo && o000OO(menuItem)) {
            return true;
        }
        return this.Oooo0oO.OoooO0(menuItem);
    }

    @InterfaceC1485da
    public LayoutInflater o000O0O(@InterfaceC0711Ka Bundle bundle) {
        LayoutInflater layoutInflaterO0000O00 = o0000O00(bundle);
        this.Oooooo0 = layoutInflaterO0000O00;
        return layoutInflaterO0000O00;
    }

    public boolean o000O0O0(@InterfaceC1485da Menu menu) {
        boolean z = false;
        if (this.OoooO0O) {
            return false;
        }
        if (this.OoooOOO && this.OoooOOo) {
            o0000OOO(menu);
            z = true;
        }
        return z | this.Oooo0oO.OoooOOO(menu);
    }

    public void o000O0Oo() {
        this.Oooo0oO.OoooOO0();
        if (this.OoooOoo != null) {
            this.ooOO.OooO0O0(AbstractC0265OooO0oo.OooO00o.ON_PAUSE);
        }
        this.o0OoOo0.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_PAUSE);
        this.OooOOoo = 6;
        this.OoooOo0 = false;
        o0000OO0();
        if (this.OoooOo0) {
            return;
        }
        throw new Iw("Fragment " + this + " did not call through to super.onPause()");
    }

    public void o000O0o() {
        this.Oooo0oO.Oooo0o();
        if (this.OoooOoo != null && this.ooOO.OooO00o().OooO0O0().OooO0Oo(AbstractC0265OooO0oo.OooO0O0.CREATED)) {
            this.ooOO.OooO0O0(AbstractC0265OooO0oo.OooO00o.ON_DESTROY);
        }
        this.OooOOoo = 1;
        this.OoooOo0 = false;
        o00000oo();
        if (this.OoooOo0) {
            o0OOOO0O.OooO0Oo(this).OooO0oo();
            this.Oooo0O0 = false;
        } else {
            throw new Iw("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    public void o000O0o0() {
        boolean zO0000Oo0 = this.Oooo0o0.o0000Oo0(this);
        Boolean bool = this.OooOoo;
        if (bool == null || bool.booleanValue() != zO0000Oo0) {
            this.OooOoo = Boolean.valueOf(zO0000Oo0);
            o0000OOo(zO0000Oo0);
            this.Oooo0oO.OoooOOo();
        }
    }

    public void o000O0oO() {
        this.Oooo0oO.o000();
        this.Oooo0oO.Ooooooo(true);
        this.OooOOoo = 7;
        this.OoooOo0 = false;
        o0000Oo();
        if (!this.OoooOo0) {
            throw new Iw("Fragment " + this + " did not call through to super.onResume()");
        }
        C0266OooOO0o c0266OooOO0o = this.o0OoOo0;
        AbstractC0265OooO0oo.OooO00o oooO00o = AbstractC0265OooO0oo.OooO00o.ON_RESUME;
        c0266OooOO0o.OooOO0o(oooO00o);
        if (this.OoooOoo != null) {
            this.ooOO.OooO0O0(oooO00o);
        }
        this.Oooo0oO.OoooOo0();
    }

    public void o000O0oo(Bundle bundle) {
        o0000OoO(bundle);
        this.o00Ooo.OooO0o0(bundle);
        Bundle bundleO000Ooo0 = this.Oooo0oO.o0000o0();
        if (bundleO000Ooo0 != null) {
            bundle.putParcelable(FragmentManager.OoooO0O, bundleO000Ooo0);
        }
    }

    @InterfaceC5202t0
    @Deprecated
    public boolean o000OO(@InterfaceC1485da MenuItem menuItem) {
        return false;
    }

    public void o000OO00() {
        this.Oooo0oO.Ooooo00();
        if (this.OoooOoo != null) {
            this.ooOO.OooO0O0(AbstractC0265OooO0oo.OooO00o.ON_STOP);
        }
        this.o0OoOo0.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_STOP);
        this.OooOOoo = 4;
        this.OoooOo0 = false;
        o0000o0O();
        if (this.OoooOo0) {
            return;
        }
        throw new Iw("Fragment " + this + " did not call through to super.onStop()");
    }

    public void o000OO0O(boolean z) {
        o0000OO(z);
    }

    public void o000OO0o() {
        OooO0oo().OooOo0O = true;
    }

    public final void o000OOO(long j, @InterfaceC1485da TimeUnit timeUnit) {
        OooO0oo().OooOo0O = true;
        FragmentManager fragmentManager = this.Oooo0o0;
        Handler handlerOooOOO = fragmentManager != null ? fragmentManager.o00000OO().OooOOO() : new Handler(Looper.getMainLooper());
        handlerOooOOO.removeCallbacks(this.OooooOO);
        handlerOooOOO.postDelayed(this.OooooOO, timeUnit.toMillis(j));
    }

    @Deprecated
    public void o000OOo(int i, int i2, @InterfaceC0711Ka Intent intent) {
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Fragment ");
            sb.append(this);
            sb.append(" received the following in onActivityResult(): requestCode: ");
            sb.append(i);
            sb.append(" resultCode: ");
            sb.append(i2);
            sb.append(" data: ");
            sb.append(intent);
        }
    }

    @InterfaceC1485da
    public final <I, O> AbstractC2332o000o00O<I> o000OOo0(@InterfaceC1485da AbstractC2319o000OooO<I, O> abstractC2319o000OooO, @InterfaceC1485da InterfaceC4251oo0OOo0<Void, ActivityResultRegistry> interfaceC4251oo0OOo0, @InterfaceC1485da InterfaceC2316o000OoOo<O> interfaceC2316o000OoOo) {
        if (this.OooOOoo <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            o000Oo00(new OooO(interfaceC4251oo0OOo0, atomicReference, abstractC2319o000OooO, interfaceC2316o000OoOo));
            return new OooO00o(atomicReference, abstractC2319o000OooO);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    public void o000OOoO(@InterfaceC1485da View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @InterfaceC1485da
    public final Bundle o000Oo() {
        Bundle bundleOooOOo0 = OooOOo0();
        if (bundleOooOOo0 != null) {
            return bundleOooOOo0;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    public void o000Oo0() {
        onLowMemory();
    }

    public final void o000Oo00(@InterfaceC1485da OooOOO0 oooOOO0) {
        if (this.OooOOoo >= 0) {
            oooOOO0.OooO00o();
        } else {
            this.oo000o.add(oooOOO0);
        }
    }

    @Deprecated
    public final void o000Oo0O(@InterfaceC1485da String[] strArr, int i) {
        if (this.Oooo0o != null) {
            Oooo0o().o0000oOO(this, strArr, i);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @InterfaceC1485da
    public final ActivityC4194oo0O0000 o000Oo0o() {
        ActivityC4194oo0O0000 activityC4194oo0O0000OooOO0O = OooOO0O();
        if (activityC4194oo0O0000OooOO0O != null) {
            return activityC4194oo0O0000OooOO0O;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public void o000OoO() {
        this.Oooo0oO.Oooo0o0();
        this.o0OoOo0.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_DESTROY);
        this.OooOOoo = 0;
        this.OoooOo0 = false;
        this.Oooooo = false;
        o0000Ooo();
        if (this.OoooOo0) {
            return;
        }
        throw new Iw("Fragment " + this + " did not call through to super.onDestroy()");
    }

    @InterfaceC1485da
    public final Context o000OoOO() {
        Context contextOooOOoo = OooOOoo();
        if (contextOooOOoo != null) {
            return contextOooOOoo;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @InterfaceC1485da
    @Deprecated
    public final FragmentManager o000OoOo() {
        return Oooo0o();
    }

    public void o000Ooo() {
        this.OooOOoo = -1;
        this.OoooOo0 = false;
        o0000();
        this.Oooooo0 = null;
        if (this.OoooOo0) {
            if (this.Oooo0oO.o000OO()) {
                return;
            }
            this.Oooo0oO.Oooo0o0();
            this.Oooo0oO = new C4201oo0O00o();
            return;
        }
        throw new Iw("Fragment " + this + " did not call through to super.onDetach()");
    }

    @InterfaceC1485da
    public final Object o000Ooo0() {
        Object objOooOooo = OooOooo();
        if (objOooOooo != null) {
            return objOooOooo;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a host.");
    }

    @InterfaceC1485da
    public final Fragment o000OooO() {
        Fragment fragmentOooo0o0 = Oooo0o0();
        if (fragmentOooo0o0 != null) {
            return fragmentOooo0o0;
        }
        if (OooOOoo() == null) {
            throw new IllegalStateException("Fragment " + this + " is not attached to any Fragment or host");
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + OooOOoo());
    }

    @InterfaceC1485da
    public final View o000Oooo() {
        View viewOooooo = Oooooo();
        if (viewOooooo != null) {
            return viewOooooo;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void o000o00() {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("moveto RESTORE_VIEW_STATE: ");
            sb.append(this);
        }
        if (this.OoooOoo != null) {
            o000o00O(this.OooOo00);
        }
        this.OooOo00 = null;
    }

    public void o000o000(@InterfaceC0711Ka Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable(FragmentManager.OoooO0O)) == null) {
            return;
        }
        this.Oooo0oO.o000Oo0o(parcelable);
        this.Oooo0oO.Oooo0O0();
    }

    public final void o000o00O(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.OooOo0;
        if (sparseArray != null) {
            this.OoooOoo.restoreHierarchyState(sparseArray);
            this.OooOo0 = null;
        }
        if (this.OoooOoo != null) {
            this.ooOO.OooO0o(this.OooOo0O);
            this.OooOo0O = null;
        }
        this.OoooOo0 = false;
        o0000o(bundle);
        if (this.OoooOo0) {
            if (this.OoooOoo != null) {
                this.ooOO.OooO0O0(AbstractC0265OooO0oo.OooO00o.ON_CREATE);
            }
        } else {
            throw new Iw("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    public void o000o00o(boolean z) {
        OooO0oo().OooOOo0 = Boolean.valueOf(z);
    }

    public void o000o0O(@InterfaceC0711Ka Bundle bundle) {
        if (this.Oooo0o0 != null && o0Oo0oo()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.OooOoO0 = bundle;
    }

    public void o000o0O0(@InterfaceC2365o00O0000 int i, @InterfaceC2365o00O0000 int i2, @InterfaceC2365o00O0000 int i3, @InterfaceC2365o00O0000 int i4) {
        if (this.OooooO0 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        OooO0oo().OooO0OO = i;
        OooO0oo().OooO0Oo = i2;
        OooO0oo().OooO0o0 = i3;
        OooO0oo().OooO0o = i4;
    }

    public void o000o0OO(@InterfaceC0711Ka AbstractC1928jr abstractC1928jr) {
        OooO0oo().OooOOo = abstractC1928jr;
    }

    public void o000o0Oo(@InterfaceC0711Ka Object obj) {
        OooO0oo().OooOO0 = obj;
    }

    public void o000o0o(@InterfaceC0711Ka Object obj) {
        OooO0oo().OooOO0o = obj;
    }

    public void o000o0o0(@InterfaceC0711Ka AbstractC1928jr abstractC1928jr) {
        OooO0oo().OooOOoo = abstractC1928jr;
    }

    public void o000o0oO(View view) {
        OooO0oo().OooOo0 = view;
    }

    @Deprecated
    public void o000o0oo(boolean z) {
        if (this.OoooOOO != z) {
            this.OoooOOO = z;
            if (!o00o0O() || oo000o()) {
                return;
            }
            this.Oooo0o.Oooo0OO();
        }
    }

    @InterfaceC0711Ka
    public Object o000oOoO() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return null;
        }
        return oooOO0.OooOOO;
    }

    public void o000oOoo(@InterfaceC0711Ka OooOOO oooOOO) {
        Bundle bundle;
        if (this.Oooo0o0 != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (oooOOO == null || (bundle = oooOOO.OooOOoo) == null) {
            bundle = null;
        }
        this.OooOo00 = bundle;
    }

    public void o000oo(@InterfaceC0711Ka Object obj) {
        OooO0oo().OooOOO0 = obj;
    }

    public void o000oo0(int i) {
        if (this.OooooO0 == null && i == 0) {
            return;
        }
        OooO0oo();
        this.OooooO0.OooO0oO = i;
    }

    public void o000oo00(boolean z) {
        if (this.OoooOOo != z) {
            this.OoooOOo = z;
            if (this.OoooOOO && o00o0O() && !oo000o()) {
                this.Oooo0o.Oooo0OO();
            }
        }
    }

    public void o000oo0O(boolean z) {
        if (this.OooooO0 == null) {
            return;
        }
        OooO0oo().OooO0O0 = z;
    }

    public void o000oo0o(float f) {
        OooO0oo().OooOo00 = f;
    }

    public void o000ooO(@InterfaceC0711Ka Object obj) {
        OooO0oo().OooOO0O = obj;
    }

    @Deprecated
    public void o000ooO0(boolean z) {
        C4213oo0O0Oo0.OooOOOO(this);
        this.OoooOO0 = z;
        FragmentManager fragmentManager = this.Oooo0o0;
        if (fragmentManager == null) {
            this.o000oOoO = true;
        } else if (z) {
            fragmentManager.OooOOo0(this);
        } else {
            fragmentManager.o000OO0o(this);
        }
    }

    public void o000ooOO(@InterfaceC0711Ka Object obj) {
        OooO0oo().OooOOO = obj;
    }

    public void o000ooo(@InterfaceC0711Ka Object obj) {
        OooO0oo().OooOOOO = obj;
    }

    public void o000ooo0(@InterfaceC0711Ka ArrayList<String> arrayList, @InterfaceC0711Ka ArrayList<String> arrayList2) {
        OooO0oo();
        OooOO0 oooOO0 = this.OooooO0;
        oooOO0.OooO0oo = arrayList;
        oooOO0.OooO = arrayList2;
    }

    @Deprecated
    public void o000oooO(@InterfaceC0711Ka Fragment fragment, int i) {
        if (fragment != null) {
            C4213oo0O0Oo0.OooOOOo(this, fragment, i);
        }
        FragmentManager fragmentManager = this.Oooo0o0;
        FragmentManager fragmentManager2 = fragment != null ? fragment.Oooo0o0 : null;
        if (fragmentManager != null && fragmentManager2 != null && fragmentManager != fragmentManager2) {
            throw new IllegalArgumentException("Fragment " + fragment + " must share the same FragmentManager to be set as a target fragment");
        }
        for (Fragment fragmentOooooO0 = fragment; fragmentOooooO0 != null; fragmentOooooO0 = fragmentOooooO0.OooooO0(false)) {
            if (fragmentOooooO0.equals(this)) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment != null) {
            if (this.Oooo0o0 == null || fragment.Oooo0o0 == null) {
                this.OooOoOO = null;
                this.OooOoO = fragment;
            } else {
                this.OooOoOO = fragment.OooOo;
            }
            this.OooOoo0 = i;
        }
        this.OooOoOO = null;
        this.OooOoO = null;
        this.OooOoo0 = i;
    }

    @Deprecated
    public void o000oooo(boolean z) {
        C4213oo0O0Oo0.OooOOo0(this, z);
        if (!this.Ooooo0o && z && this.OooOOoo < 5 && this.Oooo0o0 != null && o00o0O() && this.Oooooo) {
            FragmentManager fragmentManager = this.Oooo0o0;
            fragmentManager.o000O0o(fragmentManager.OooOooO(this));
        }
        this.Ooooo0o = z;
        this.Ooooo00 = this.OooOOoo < 5 && !z;
        if (this.OooOo00 != null) {
            this.OooOo0o = Boolean.valueOf(z);
        }
    }

    public void o00O00() {
        if (this.OooooO0 == null || !OooO0oo().OooOo0O) {
            return;
        }
        if (this.Oooo0o == null) {
            OooO0oo().OooOo0O = false;
        } else if (Looper.myLooper() != this.Oooo0o.OooOOO().getLooper()) {
            this.Oooo0o.OooOOO().postAtFrontOfQueue(new RunnableC0238OooO0Oo());
        } else {
            OooO0OO(true);
        }
    }

    @Deprecated
    public void o00O000(@SuppressLint({"UnknownNullness"}) Intent intent, int i, @InterfaceC0711Ka Bundle bundle) {
        if (this.Oooo0o != null) {
            Oooo0o().o0000oOo(this, intent, i, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void o00O0000(@SuppressLint({"UnknownNullness"}) Intent intent) {
        o0O0ooO(intent, null);
    }

    @Deprecated
    public void o00O000o(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @InterfaceC0711Ka Intent intent, int i2, int i3, int i4, @InterfaceC0711Ka Bundle bundle) throws IntentSender.SendIntentException {
        if (this.Oooo0o == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Fragment ");
            sb.append(this);
            sb.append(" received the following in startIntentSenderForResult() requestCode: ");
            sb.append(i);
            sb.append(" IntentSender: ");
            sb.append(intentSender);
            sb.append(" fillInIntent: ");
            sb.append(intent);
            sb.append(" options: ");
            sb.append(bundle);
        }
        Oooo0o().o0000oo0(this, intentSender, i, intent, i2, i3, i4, bundle);
    }

    public void o00O00O(@InterfaceC1485da View view) {
        view.setOnCreateContextMenuListener(null);
    }

    public void o00O0O() {
        ooOO();
        this.OoooooO = this.OooOo;
        this.OooOo = UUID.randomUUID().toString();
        this.OooOooO = false;
        this.OooOooo = false;
        this.Oooo00O = false;
        this.Oooo00o = false;
        this.Oooo0 = false;
        this.Oooo0OO = 0;
        this.Oooo0o0 = null;
        this.Oooo0oO = new C4201oo0O00o();
        this.Oooo0o = null;
        this.Oooo = 0;
        this.OoooO00 = 0;
        this.OoooO0 = null;
        this.OoooO0O = false;
        this.OoooO = false;
    }

    public final boolean o00o0O() {
        return this.Oooo0o != null && this.OooOooO;
    }

    public final boolean o00oO0O() {
        return this.Oooo00o;
    }

    public final boolean o00oO0o() {
        return this.Oooo0OO > 0;
    }

    @Deprecated
    public void o00oOoo(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        o00O000(intent, i, null);
    }

    public final boolean o00ooo() {
        return this.OoooO;
    }

    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    @Deprecated
    public void o0O0O00(@InterfaceC0711Ka Bundle bundle) {
        this.OoooOo0 = true;
    }

    public void o0O0ooO(@SuppressLint({"UnknownNullness"}) Intent intent, @InterfaceC0711Ka Bundle bundle) {
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.Oooo0o;
        if (abstractC4196oo0O000o != null) {
            abstractC4196oo0O000o.Oooo0(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final boolean o0OO00O() {
        View view;
        return (!o00o0O() || oo000o() || (view = this.OoooOoo) == null || view.getWindowToken() == null || this.OoooOoo.getVisibility() != 0) ? false : true;
    }

    public final boolean o0OOO0o() {
        return this.OooOOoo >= 7;
    }

    public final boolean o0Oo0oo() {
        FragmentManager fragmentManager = this.Oooo0o0;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.o0000OoO();
    }

    public void o0OoO0o() {
        o0000o0o(this.OoooOoo, this.OooOo00);
        this.Oooo0oO.Ooooo0o();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"KotlinPropertyAccess"})
    public final boolean o0OoOo0() {
        return this.OoooOOO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public final boolean o0ooOO0() {
        FragmentManager fragmentManager;
        return this.OoooOOo && ((fragmentManager = this.Oooo0o0) == null || fragmentManager.o0000OOo(this.Oooo0oo));
    }

    public boolean o0ooOOo() {
        OooOO0 oooOO0 = this.OooooO0;
        if (oooOO0 == null) {
            return false;
        }
        return oooOO0.OooOo0O;
    }

    public final boolean o0ooOoO() {
        return this.OooOooo;
    }

    @Override // android.content.ComponentCallbacks
    @InterfaceC2877o0o000O0
    public void onConfigurationChanged(@InterfaceC1485da Configuration configuration) {
        this.OoooOo0 = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    @InterfaceC5202t0
    public void onCreateContextMenu(@InterfaceC1485da ContextMenu contextMenu, @InterfaceC1485da View view, @InterfaceC0711Ka ContextMenu.ContextMenuInfo contextMenuInfo) {
        o000Oo0o().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    public void onLowMemory() {
        this.OoooOo0 = true;
    }

    public final boolean oo000o() {
        FragmentManager fragmentManager;
        return this.OoooO0O || ((fragmentManager = this.Oooo0o0) != null && fragmentManager.o0000OOO(this.Oooo0oo));
    }

    public void oo0o0Oo() {
        this.Oooo0oO.o000();
    }

    public final void ooOO() {
        this.o0OoOo0 = new C0266OooOO0o(this);
        this.o00Ooo = C1834io.OooO00o(this);
        this.o00Oo0 = null;
        if (this.oo000o.contains(this.o00oO0o)) {
            return;
        }
        o000Oo00(this.o00oO0o);
    }

    public void oooo00o(boolean z) {
        OooO0oo().OooOOOo = Boolean.valueOf(z);
    }

    @InterfaceC1485da
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.OooOo);
        if (this.Oooo != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.Oooo));
        }
        if (this.OoooO0 != null) {
            sb.append(" tag=");
            sb.append(this.OoooO0);
        }
        sb.append(C5333v7.OooO0Oo);
        return sb.toString();
    }

    @InterfaceC3816oOo0oooO
    public Fragment(@O00O00OO int i) {
        this();
        this.o00o0O = i;
    }
}
