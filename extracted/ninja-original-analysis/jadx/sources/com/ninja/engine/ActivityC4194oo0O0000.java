package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.C0266OooOO0o;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC4194oo0O0000 extends ComponentActivity implements C2298o000OOo0.OooO, C2298o000OOo0.OooOO0O {
    public static final String OoooO = "android:support:lifecycle";
    public final C0266OooOO0o Oooo;
    public final C4195oo0O000O Oooo0oo;
    public boolean OoooO0;
    public boolean OoooO00;
    public boolean OoooO0O;

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0000$OooO00o */
    public class OooO00o extends AbstractC4196oo0O000o<ActivityC4194oo0O0000> implements InterfaceC0769Mb, InterfaceC1487dc, InterfaceC1041Sb, InterfaceC1118Vb, GG, InterfaceC0688Jb, InterfaceC2333o000o00o, InterfaceC1909jo, InterfaceC4191oo0O0, Y5 {
        public OooO00o() {
            super(ActivityC4194oo0O0000.this);
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o, com.ninja.engine.AbstractC4193oo0O000
        @InterfaceC0711Ka
        public View OooO(int i) {
            return ActivityC4194oo0O0000.this.findViewById(i);
        }

        @Override // com.ninja.engine.O0O000O
        @InterfaceC1485da
        public AbstractC0265OooO0oo OooO00o() {
            return ActivityC4194oo0O0000.this.Oooo;
        }

        @Override // com.ninja.engine.InterfaceC1487dc
        public void OooO0O0(@InterfaceC1485da InterfaceC3798oOo00oO0<Integer> interfaceC3798oOo00oO0) {
            ActivityC4194oo0O0000.this.OooO0O0(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.Y5
        public void OooO0OO(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6, @InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
            ActivityC4194oo0O0000.this.OooO0OO(interfaceC1853j6, o0o000o, oooO0O0);
        }

        @Override // com.ninja.engine.InterfaceC4191oo0O0
        public void OooO0Oo(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment) {
            ActivityC4194oo0O0000.this.o00ooo(fragment);
        }

        @Override // com.ninja.engine.InterfaceC0688Jb
        @InterfaceC1485da
        public OnBackPressedDispatcher OooO0o0() {
            return ActivityC4194oo0O0000.this.OooO0o0();
        }

        @Override // com.ninja.engine.InterfaceC1041Sb
        public void OooO0oO(@InterfaceC1485da InterfaceC3798oOo00oO0<I7> interfaceC3798oOo00oO0) {
            ActivityC4194oo0O0000.this.OooO0oO(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.InterfaceC1041Sb
        public void OooO0oo(@InterfaceC1485da InterfaceC3798oOo00oO0<I7> interfaceC3798oOo00oO0) {
            ActivityC4194oo0O0000.this.OooO0oo(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.InterfaceC0769Mb
        public void OooOO0(@InterfaceC1485da InterfaceC3798oOo00oO0<Configuration> interfaceC3798oOo00oO0) {
            ActivityC4194oo0O0000.this.OooOO0(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o, com.ninja.engine.AbstractC4193oo0O000
        public boolean OooOO0O() {
            Window window = ActivityC4194oo0O0000.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o
        public void OooOOOO(@InterfaceC1485da String str, @InterfaceC0711Ka FileDescriptor fileDescriptor, @InterfaceC1485da PrintWriter printWriter, @InterfaceC0711Ka String[] strArr) {
            ActivityC4194oo0O0000.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o
        @InterfaceC1485da
        public LayoutInflater OooOOo() {
            return ActivityC4194oo0O0000.this.getLayoutInflater().cloneInContext(ActivityC4194oo0O0000.this);
        }

        @Override // com.ninja.engine.InterfaceC2333o000o00o
        @InterfaceC1485da
        public ActivityResultRegistry OooOOo0() {
            return ActivityC4194oo0O0000.this.OooOOo0();
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o
        public int OooOOoo() {
            Window window = ActivityC4194oo0O0000.this.getWindow();
            if (window == null) {
                return 0;
            }
            return window.getAttributes().windowAnimations;
        }

        @Override // com.ninja.engine.InterfaceC1909jo
        @InterfaceC1485da
        public androidx.savedstate.OooO00o OooOo() {
            return ActivityC4194oo0O0000.this.OooOo();
        }

        @Override // com.ninja.engine.Y5
        public void OooOo0(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6) {
            ActivityC4194oo0O0000.this.OooOo0(interfaceC1853j6);
        }

        @Override // com.ninja.engine.GG
        @InterfaceC1485da
        public FG OooOo00() {
            return ActivityC4194oo0O0000.this.OooOo00();
        }

        @Override // com.ninja.engine.InterfaceC1118Vb
        public void OooOo0O(@InterfaceC1485da InterfaceC3798oOo00oO0<C1354bg> interfaceC3798oOo00oO0) {
            ActivityC4194oo0O0000.this.OooOo0O(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o
        public boolean OooOo0o() {
            return ActivityC4194oo0O0000.this.getWindow() != null;
        }

        @Override // com.ninja.engine.InterfaceC1487dc
        public void OooOoO0(@InterfaceC1485da InterfaceC3798oOo00oO0<Integer> interfaceC3798oOo00oO0) {
            ActivityC4194oo0O0000.this.OooOoO0(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o
        public boolean OooOoOO(@InterfaceC1485da Fragment fragment) {
            return !ActivityC4194oo0O0000.this.isFinishing();
        }

        @Override // com.ninja.engine.Y5
        public void OooOoo() {
            ActivityC4194oo0O0000.this.invalidateOptionsMenu();
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o
        public boolean OooOoo0(@InterfaceC1485da String str) {
            return C2298o000OOo0.OoooO(ActivityC4194oo0O0000.this, str);
        }

        @Override // com.ninja.engine.InterfaceC0769Mb
        public void OooOooO(@InterfaceC1485da InterfaceC3798oOo00oO0<Configuration> interfaceC3798oOo00oO0) {
            ActivityC4194oo0O0000.this.OooOooO(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.Y5
        public void OooOooo(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6, @InterfaceC1485da O0O000O o0o000o) {
            ActivityC4194oo0O0000.this.OooOooo(interfaceC1853j6, o0o000o);
        }

        @Override // com.ninja.engine.Y5
        public void Oooo000(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6) {
            ActivityC4194oo0O0000.this.Oooo000(interfaceC1853j6);
        }

        @Override // com.ninja.engine.InterfaceC1118Vb
        public void Oooo00o(@InterfaceC1485da InterfaceC3798oOo00oO0<C1354bg> interfaceC3798oOo00oO0) {
            ActivityC4194oo0O0000.this.Oooo00o(interfaceC3798oOo00oO0);
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o
        public void Oooo0OO() {
            OooOoo();
        }

        @Override // com.ninja.engine.AbstractC4196oo0O000o
        /* JADX INFO: renamed from: Oooo0o0, reason: merged with bridge method [inline-methods] */
        public ActivityC4194oo0O0000 OooOOOo() {
            return ActivityC4194oo0O0000.this;
        }
    }

    public ActivityC4194oo0O0000() {
        this.Oooo0oo = C4195oo0O000O.OooO0O0(new OooO00o());
        this.Oooo = new C0266OooOO0o(this);
        this.OoooO0O = true;
        Ooooooo();
    }

    private void Ooooooo() {
        OooOo().OooOO0(OoooO, new androidx.savedstate.OooO00o.OooO0OO() { // from class: com.ninja.engine.oo00ooo
            @Override // androidx.savedstate.OooO00o.OooO0OO
            public final Bundle OooO00o() {
                return this.OooO00o.o0OoOo0();
            }
        });
        OooOooO(new InterfaceC3798oOo00oO0() { // from class: com.ninja.engine.oo00oooO
            @Override // com.ninja.engine.InterfaceC3798oOo00oO0
            public final void accept(Object obj) {
                this.OooOOoo.ooOO((Configuration) obj);
            }
        });
        OooOo0o(new InterfaceC3798oOo00oO0() { // from class: com.ninja.engine.oo00oooo
            @Override // com.ninja.engine.InterfaceC3798oOo00oO0
            public final void accept(Object obj) {
                this.OooOOoo.o00O0O((Intent) obj);
            }
        });
        OooOOo(new InterfaceC0799Nb() { // from class: com.ninja.engine.oo0
            @Override // com.ninja.engine.InterfaceC0799Nb
            public final void OooO00o(Context context) {
                this.OooO00o.o00Oo0(context);
            }
        });
    }

    public static boolean o00o0O(FragmentManager fragmentManager, AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        boolean zO00o0O = false;
        for (Fragment fragment : fragmentManager.o00000O()) {
            if (fragment != null) {
                if (fragment.OooOooo() != null) {
                    zO00o0O |= o00o0O(fragment.OooOOo(), oooO0O0);
                }
                C4702ooo0OoO c4702ooo0OoO = fragment.ooOO;
                if (c4702ooo0OoO != null && c4702ooo0OoO.OooO00o().OooO0O0().OooO0Oo(AbstractC0265OooO0oo.OooO0O0.STARTED)) {
                    fragment.ooOO.OooO0oo(oooO0O0);
                    zO00o0O = true;
                }
                if (fragment.o0OoOo0.OooO0O0().OooO0Oo(AbstractC0265OooO0oo.OooO0O0.STARTED)) {
                    fragment.o0OoOo0.OooOOoo(oooO0O0);
                    zO00o0O = true;
                }
            }
        }
        return zO00o0O;
    }

    @InterfaceC1485da
    public FragmentManager Oooooo() {
        return this.Oooo0oo.OooOooO();
    }

    @InterfaceC0711Ka
    public final View Oooooo0(@InterfaceC0711Ka View view, @InterfaceC1485da String str, @InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        return this.Oooo0oo.Oooo00O(view, str, context, attributeSet);
    }

    @InterfaceC1485da
    @Deprecated
    public o0OOOO0O OoooooO() {
        return o0OOOO0O.OooO0Oo(this);
    }

    @Override // android.app.Activity
    public void dump(@InterfaceC1485da String str, @InterfaceC0711Ka FileDescriptor fileDescriptor, @InterfaceC1485da PrintWriter printWriter, @InterfaceC0711Ka String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (Oooo0oO(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + C4316oo0o0OO0.OooO00o.OooOo0O;
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.OoooO00);
            printWriter.print(" mResumed=");
            printWriter.print(this.OoooO0);
            printWriter.print(" mStopped=");
            printWriter.print(this.OoooO0O);
            if (getApplication() != null) {
                o0OOOO0O.OooO0Oo(this).OooO0O0(str2, fileDescriptor, printWriter, strArr);
            }
            this.Oooo0oo.OooOooO().OooooOO(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final /* synthetic */ void o00O0O(Intent intent) {
        this.Oooo0oo.Oooo000();
    }

    public final /* synthetic */ void o00Oo0(Context context) {
        this.Oooo0oo.OooO00o(null);
    }

    public void o00Ooo() {
        while (o00o0O(Oooooo(), AbstractC0265OooO0oo.OooO0O0.CREATED)) {
        }
    }

    public void o00oO0O(@InterfaceC0711Ka AbstractC1928jr abstractC1928jr) {
        C2298o000OOo0.OoooO00(this, abstractC1928jr);
    }

    public void o00oO0o(@InterfaceC0711Ka AbstractC1928jr abstractC1928jr) {
        C2298o000OOo0.Oooo(this, abstractC1928jr);
    }

    public void o0OO00O() {
        C2298o000OOo0.Oooo0OO(this);
    }

    public void o0OOO0o() {
        C2298o000OOo0.OooOooo(this);
    }

    @Deprecated
    public void o0Oo0oo() {
        invalidateOptionsMenu();
    }

    public final /* synthetic */ Bundle o0OoOo0() {
        o00Ooo();
        this.Oooo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_STOP);
        return new Bundle();
    }

    public void o0ooOO0(@InterfaceC1485da Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        o0ooOOo(fragment, intent, i, null);
    }

    public void o0ooOOo(@InterfaceC1485da Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, @InterfaceC0711Ka Bundle bundle) {
        if (i == -1) {
            C2298o000OOo0.OoooOO0(this, intent, -1, bundle);
        } else {
            fragment.o00O000(intent, i, bundle);
        }
    }

    @Deprecated
    public void o0ooOoO(@InterfaceC1485da Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @InterfaceC0711Ka Intent intent, int i2, int i3, int i4, @InterfaceC0711Ka Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            C2298o000OOo0.o000oOoO(this, intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            fragment.o00O000o(intentSender, i, intent, i2, i3, i4, bundle);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @InterfaceC2877o0o000O0
    public void onActivityResult(int i, int i2, @InterfaceC0711Ka Intent intent) {
        this.Oooo0oo.Oooo000();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, com.ninja.engine.ActivityC3211oO00OoO0, android.app.Activity
    public void onCreate(@InterfaceC0711Ka Bundle bundle) {
        super.onCreate(bundle);
        this.Oooo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_CREATE);
        this.Oooo0oo.OooO0o();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    @InterfaceC0711Ka
    public View onCreateView(@InterfaceC0711Ka View view, @InterfaceC1485da String str, @InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        View viewOooooo0 = Oooooo0(view, str, context, attributeSet);
        return viewOooooo0 == null ? super.onCreateView(view, str, context, attributeSet) : viewOooooo0;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.Oooo0oo.OooO0oo();
        this.Oooo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, @InterfaceC1485da MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.Oooo0oo.OooO0o0(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.OoooO0 = false;
        this.Oooo0oo.OooOOO();
        this.Oooo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        oo000o();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @InterfaceC2877o0o000O0
    public void onRequestPermissionsResult(int i, @InterfaceC1485da String[] strArr, @InterfaceC1485da int[] iArr) {
        this.Oooo0oo.Oooo000();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.Oooo0oo.Oooo000();
        super.onResume();
        this.OoooO0 = true;
        this.Oooo0oo.OooOoO();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.Oooo0oo.Oooo000();
        super.onStart();
        this.OoooO0O = false;
        if (!this.OoooO00) {
            this.OoooO00 = true;
            this.Oooo0oo.OooO0OO();
        }
        this.Oooo0oo.OooOoO();
        this.Oooo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_START);
        this.Oooo0oo.OooOOoo();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.Oooo0oo.Oooo000();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.OoooO0O = true;
        o00Ooo();
        this.Oooo0oo.OooOo00();
        this.Oooo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_STOP);
    }

    public void oo000o() {
        this.Oooo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_RESUME);
        this.Oooo0oo.OooOOo();
    }

    public void oo0o0Oo() {
        C2298o000OOo0.OoooOOO(this);
    }

    public final /* synthetic */ void ooOO(Configuration configuration) {
        this.Oooo0oo.Oooo000();
    }

    @InterfaceC3816oOo0oooO
    public ActivityC4194oo0O0000(@O00O00OO int i) {
        super(i);
        this.Oooo0oo = C4195oo0O000O.OooO0O0(new OooO00o());
        this.Oooo = new C0266OooOO0o(this);
        this.OoooO0O = true;
        Ooooooo();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    @InterfaceC0711Ka
    public View onCreateView(@InterfaceC1485da String str, @InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        View viewOooooo0 = Oooooo0(null, str, context, attributeSet);
        return viewOooooo0 == null ? super.onCreateView(str, context, attributeSet) : viewOooooo0;
    }

    @Override // com.ninja.engine.C2298o000OOo0.OooOO0O
    @Deprecated
    public final void OooO0Oo(int i) {
    }

    @InterfaceC5202t0
    @Deprecated
    public void o00ooo(@InterfaceC1485da Fragment fragment) {
    }
}
