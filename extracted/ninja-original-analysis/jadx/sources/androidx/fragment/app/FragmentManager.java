package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.lifecycle.AbstractC0265OooO0oo;
import com.ninja.engine.AbstractC0588Gb;
import com.ninja.engine.AbstractC2319o000OooO;
import com.ninja.engine.AbstractC2332o000o00O;
import com.ninja.engine.AbstractC4193oo0O000;
import com.ninja.engine.AbstractC4196oo0O000o;
import com.ninja.engine.ActivityC4194oo0O0000;
import com.ninja.engine.C1354bg;
import com.ninja.engine.C2066lj;
import com.ninja.engine.C2315o000OoOO;
import com.ninja.engine.C2320o000Oooo;
import com.ninja.engine.C2666o0O0oOO;
import com.ninja.engine.C3781oOo00O00;
import com.ninja.engine.C4203oo0O00oO;
import com.ninja.engine.C4204oo0O00oo;
import com.ninja.engine.C4209oo0O0OO;
import com.ninja.engine.C4210oo0O0OO0;
import com.ninja.engine.C4213oo0O0Oo0;
import com.ninja.engine.C4316oo0o0OO0;
import com.ninja.engine.C4696ooOoooOO;
import com.ninja.engine.FG;
import com.ninja.engine.GG;
import com.ninja.engine.I7;
import com.ninja.engine.InterfaceC0688Jb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC0769Mb;
import com.ninja.engine.InterfaceC1041Sb;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1118Vb;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1487dc;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC1853j6;
import com.ninja.engine.InterfaceC1909jo;
import com.ninja.engine.InterfaceC2316o000OoOo;
import com.ninja.engine.InterfaceC2333o000o00o;
import com.ninja.engine.InterfaceC3798oOo00oO0;
import com.ninja.engine.InterfaceC4191oo0O0;
import com.ninja.engine.InterfaceC4207oo0O0O0O;
import com.ninja.engine.InterfaceC4208oo0O0O0o;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.InterfaceC5132ru;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.LayoutInflaterFactory2C4192oo0O00;
import com.ninja.engine.O0O000O;
import com.ninja.engine.Y5;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentManager implements InterfaceC4208oo0O0O0o {
    public static final String OoooO = "state";
    public static final String OoooO0O = "android:support:fragments";
    public static final String OoooOO0 = "result_";
    public static final String OoooOOO = "fragment_";
    public static boolean OoooOOo = false;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static final String OoooOo0 = "FragmentManager";
    public static final int OoooOoO = 1;
    public static final String OoooOoo = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";
    public static final String o000oOoO = "state";
    public boolean OooO0O0;
    public ArrayList<androidx.fragment.app.OooO00o> OooO0Oo;
    public ArrayList<Fragment> OooO0o0;
    public OnBackPressedDispatcher OooO0oO;
    public ArrayList<InterfaceC0248OooOOOo> OooOOO0;
    public Fragment OooOo;
    public AbstractC4196oo0O000o<?> OooOo0O;
    public AbstractC4193oo0O000 OooOo0o;

    @InterfaceC0711Ka
    public Fragment OooOoO0;
    public AbstractC2332o000o00O<Intent> OooOooO;
    public AbstractC2332o000o00O<C4696ooOoooOO> OooOooo;
    public C4204oo0O00oo Oooo;
    public boolean Oooo0;
    public AbstractC2332o000o00O<String[]> Oooo000;
    public boolean Oooo00o;
    public boolean Oooo0O0;
    public boolean Oooo0OO;
    public ArrayList<androidx.fragment.app.OooO00o> Oooo0o;
    public boolean Oooo0o0;
    public ArrayList<Boolean> Oooo0oO;
    public ArrayList<Fragment> Oooo0oo;
    public C4213oo0O0Oo0.OooO0OO OoooO00;
    public final ArrayList<InterfaceC0250OooOOo0> OooO00o = new ArrayList<>();
    public final C4209oo0O0OO OooO0OO = new C4209oo0O0OO();
    public final LayoutInflaterFactory2C4192oo0O00 OooO0o = new LayoutInflaterFactory2C4192oo0O00(this);
    public final AbstractC0588Gb OooO0oo = new OooO0O0(false);
    public final AtomicInteger OooO = new AtomicInteger();
    public final Map<String, C2666o0O0oOO> OooOO0 = Collections.synchronizedMap(new HashMap());
    public final Map<String, Bundle> OooOO0O = Collections.synchronizedMap(new HashMap());
    public final Map<String, OooOOOO> OooOO0o = Collections.synchronizedMap(new HashMap());
    public final androidx.fragment.app.OooO0o OooOOO = new androidx.fragment.app.OooO0o(this);
    public final CopyOnWriteArrayList<InterfaceC4191oo0O0> OooOOOO = new CopyOnWriteArrayList<>();
    public final InterfaceC3798oOo00oO0<Configuration> OooOOOo = new InterfaceC3798oOo00oO0() { // from class: com.ninja.engine.oo0O00O0
        @Override // com.ninja.engine.InterfaceC3798oOo00oO0
        public final void accept(Object obj) {
            this.OooOOoo.o0000o0O((Configuration) obj);
        }
    };
    public final InterfaceC3798oOo00oO0<Integer> OooOOo0 = new InterfaceC3798oOo00oO0() { // from class: com.ninja.engine.oo0O00O
        @Override // com.ninja.engine.InterfaceC3798oOo00oO0
        public final void accept(Object obj) {
            this.OooOOoo.o0000o0o((Integer) obj);
        }
    };
    public final InterfaceC3798oOo00oO0<I7> OooOOo = new InterfaceC3798oOo00oO0() { // from class: com.ninja.engine.oo0O00OO
        @Override // com.ninja.engine.InterfaceC3798oOo00oO0
        public final void accept(Object obj) {
            this.OooOOoo.o0000o((I7) obj);
        }
    };
    public final InterfaceC3798oOo00oO0<C1354bg> OooOOoo = new InterfaceC3798oOo00oO0() { // from class: com.ninja.engine.oo0O00Oo
        @Override // com.ninja.engine.InterfaceC3798oOo00oO0
        public final void accept(Object obj) {
            this.OooOOoo.o0000oO0((C1354bg) obj);
        }
    };
    public final InterfaceC1853j6 OooOo00 = new OooO0OO();
    public int OooOo0 = -1;
    public C0257OooO0o0 OooOoO = null;
    public C0257OooO0o0 OooOoOO = new C0243OooO0Oo();
    public InterfaceC5132ru OooOoo0 = null;
    public InterfaceC5132ru OooOoo = new C0244OooO0o0();
    public ArrayDeque<OooOOO> Oooo00O = new ArrayDeque<>();
    public Runnable OoooO0 = new OooO0o();

    public class OooO implements InterfaceC2316o000OoOo<C2315o000OoOO> {
        public OooO() {
        }

        @Override // com.ninja.engine.InterfaceC2316o000OoOo
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void OooO00o(C2315o000OoOO c2315o000OoOO) {
            OooOOO oooOOOPollFirst = FragmentManager.this.Oooo00O.pollFirst();
            if (oooOOOPollFirst == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("No IntentSenders were started for ");
                sb.append(this);
                return;
            }
            String str = oooOOOPollFirst.OooOOoo;
            int i = oooOOOPollFirst.OooOo00;
            Fragment fragmentOooO = FragmentManager.this.OooO0OO.OooO(str);
            if (fragmentOooO != null) {
                fragmentOooO.o000OOo(i, c2315o000OoOO.OooO0O0(), c2315o000OoOO.OooO00o());
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Intent Sender result delivered for unknown Fragment ");
            sb2.append(str);
        }
    }

    public class OooO00o implements InterfaceC2316o000OoOo<Map<String, Boolean>> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC2316o000OoOo
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void OooO00o(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
            }
            OooOOO oooOOOPollFirst = FragmentManager.this.Oooo00O.pollFirst();
            if (oooOOOPollFirst == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("No permissions were requested for ");
                sb.append(this);
                return;
            }
            String str = oooOOOPollFirst.OooOOoo;
            int i2 = oooOOOPollFirst.OooOo00;
            Fragment fragmentOooO = FragmentManager.this.OooO0OO.OooO(str);
            if (fragmentOooO != null) {
                fragmentOooO.o0000Oo0(i2, strArr, iArr);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Permission request result delivered for unknown Fragment ");
            sb2.append(str);
        }
    }

    public class OooO0O0 extends AbstractC0588Gb {
        public OooO0O0(boolean z) {
            super(z);
        }

        @Override // com.ninja.engine.AbstractC0588Gb
        public void OooO0Oo() {
            FragmentManager.this.o0000oO();
        }
    }

    public class OooO0OO implements InterfaceC1853j6 {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.InterfaceC1853j6
        public boolean OooO00o(@InterfaceC1485da MenuItem menuItem) {
            return FragmentManager.this.OoooO0(menuItem);
        }

        @Override // com.ninja.engine.InterfaceC1853j6
        public void OooO0O0(@InterfaceC1485da Menu menu) {
            FragmentManager.this.OoooO0O(menu);
        }

        @Override // com.ninja.engine.InterfaceC1853j6
        public void OooO0OO(@InterfaceC1485da Menu menu, @InterfaceC1485da MenuInflater menuInflater) {
            FragmentManager.this.Oooo0OO(menu, menuInflater);
        }

        @Override // com.ninja.engine.InterfaceC1853j6
        public void OooO0Oo(@InterfaceC1485da Menu menu) {
            FragmentManager.this.OoooOOO(menu);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OooO0Oo, reason: case insensitive filesystem */
    public class C0243OooO0Oo extends C0257OooO0o0 {
        public C0243OooO0Oo() {
        }

        @Override // androidx.fragment.app.C0257OooO0o0
        @InterfaceC1485da
        public Fragment OooO00o(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) {
            return FragmentManager.this.o00000OO().OooO0o(FragmentManager.this.o00000OO().OooOOO0(), str, null);
        }
    }

    public class OooO0o implements Runnable {
        public OooO0o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.Ooooooo(true);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OooO0o0, reason: case insensitive filesystem */
    public class C0244OooO0o0 implements InterfaceC5132ru {
        public C0244OooO0o0() {
        }

        @Override // com.ninja.engine.InterfaceC5132ru
        @InterfaceC1485da
        public androidx.fragment.app.OooOO0O OooO00o(@InterfaceC1485da ViewGroup viewGroup) {
            return new androidx.fragment.app.OooO0OO(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OooO0oO, reason: case insensitive filesystem */
    public class C0245OooO0oO implements InterfaceC4191oo0O0 {
        public final /* synthetic */ Fragment OooOOoo;

        public C0245OooO0oO(Fragment fragment) {
            this.OooOOoo = fragment;
        }

        @Override // com.ninja.engine.InterfaceC4191oo0O0
        public void OooO0Oo(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment) {
            this.OooOOoo.o000000o(fragment);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OooO0oo, reason: case insensitive filesystem */
    public class C0246OooO0oo implements InterfaceC2316o000OoOo<C2315o000OoOO> {
        public C0246OooO0oo() {
        }

        @Override // com.ninja.engine.InterfaceC2316o000OoOo
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void OooO00o(C2315o000OoOO c2315o000OoOO) {
            OooOOO oooOOOPollFirst = FragmentManager.this.Oooo00O.pollFirst();
            if (oooOOOPollFirst == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("No Activities were started for result for ");
                sb.append(this);
                return;
            }
            String str = oooOOOPollFirst.OooOOoo;
            int i = oooOOOPollFirst.OooOo00;
            Fragment fragmentOooO = FragmentManager.this.OooO0OO.OooO(str);
            if (fragmentOooO != null) {
                fragmentOooO.o000OOo(i, c2315o000OoOO.OooO0O0(), c2315o000OoOO.OooO00o());
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Activity result delivered for unknown Fragment ");
            sb2.append(str);
        }
    }

    public interface OooOO0 {
        @InterfaceC0711Ka
        @Deprecated
        CharSequence OooO00o();

        @InterfaceC1513dw
        @Deprecated
        int OooO0OO();

        @InterfaceC1513dw
        @Deprecated
        int OooO0Oo();

        @InterfaceC0711Ka
        @Deprecated
        CharSequence OooO0o0();

        int getId();

        @InterfaceC0711Ka
        String getName();
    }

    public class OooOO0O implements InterfaceC0250OooOOo0 {
        public final String OooO00o;

        public OooOO0O(String str) {
            this.OooO00o = str;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC0250OooOOo0
        public boolean OooO0O0(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.OooOoO(arrayList, arrayList2, this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OooOO0o, reason: case insensitive filesystem */
    public static class C0247OooOO0o extends AbstractC2319o000OooO<C4696ooOoooOO, C2315o000OoOO> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1485da Context context, C4696ooOoooOO c4696ooOoooOO) {
            Bundle bundleExtra;
            Intent intent = new Intent(C2320o000Oooo.OooOOO.OooO0O0);
            Intent intentOooO00o = c4696ooOoooOO.OooO00o();
            if (intentOooO00o != null && (bundleExtra = intentOooO00o.getBundleExtra(C2320o000Oooo.OooOOO0.OooO0O0)) != null) {
                intent.putExtra(C2320o000Oooo.OooOOO0.OooO0O0, bundleExtra);
                intentOooO00o.removeExtra(C2320o000Oooo.OooOOO0.OooO0O0);
                if (intentOooO00o.getBooleanExtra(FragmentManager.OoooOoo, false)) {
                    c4696ooOoooOO = new C4696ooOoooOO.OooO00o(c4696ooOoooOO.OooO0oo()).OooO0O0(null).OooO0OO(c4696ooOoooOO.OooO0oO(), c4696ooOoooOO.OooO0O0()).OooO00o();
                }
            }
            intent.putExtra(C2320o000Oooo.OooOOO.OooO0OO, c4696ooOoooOO);
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("CreateIntent created the following intent: ");
                sb.append(intent);
            }
            return intent;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public C2315o000OoOO OooO0OO(int i, @InterfaceC0711Ka Intent intent) {
            return new C2315o000OoOO(i, intent);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class OooOOO implements Parcelable {
        public static final Parcelable.Creator<OooOOO> CREATOR = new OooO00o();
        public String OooOOoo;
        public int OooOo00;

        public class OooO00o implements Parcelable.Creator<OooOOO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooOOO createFromParcel(Parcel parcel) {
                return new OooOOO(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooOOO[] newArray(int i) {
                return new OooOOO[i];
            }
        }

        public OooOOO(@InterfaceC1485da Parcel parcel) {
            this.OooOOoo = parcel.readString();
            this.OooOo00 = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.OooOOoo);
            parcel.writeInt(this.OooOo00);
        }

        public OooOOO(@InterfaceC1485da String str, int i) {
            this.OooOOoo = str;
            this.OooOo00 = i;
        }
    }

    public static abstract class OooOOO0 {
        public void OooO(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment) {
        }

        @Deprecated
        public void OooO00o(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment, @InterfaceC0711Ka Bundle bundle) {
        }

        public void OooO0O0(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment, @InterfaceC1485da Context context) {
        }

        public void OooO0OO(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment, @InterfaceC0711Ka Bundle bundle) {
        }

        public void OooO0Oo(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment) {
        }

        public void OooO0o(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment) {
        }

        public void OooO0o0(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment) {
        }

        public void OooO0oO(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment, @InterfaceC1485da Context context) {
        }

        public void OooO0oo(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment, @InterfaceC0711Ka Bundle bundle) {
        }

        public void OooOO0(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment, @InterfaceC1485da Bundle bundle) {
        }

        public void OooOO0O(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment) {
        }

        public void OooOO0o(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment) {
        }

        public void OooOOO(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment) {
        }

        public void OooOOO0(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment, @InterfaceC1485da View view, @InterfaceC0711Ka Bundle bundle) {
        }
    }

    public static class OooOOOO implements InterfaceC4207oo0O0O0O {
        public final AbstractC0265OooO0oo OooO00o;
        public final InterfaceC4207oo0O0O0O OooO0O0;
        public final androidx.lifecycle.OooOO0O OooO0OO;

        public OooOOOO(@InterfaceC1485da AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1485da InterfaceC4207oo0O0O0O interfaceC4207oo0O0O0O, @InterfaceC1485da androidx.lifecycle.OooOO0O oooOO0O) {
            this.OooO00o = abstractC0265OooO0oo;
            this.OooO0O0 = interfaceC4207oo0O0O0O;
            this.OooO0OO = oooOO0O;
        }

        @Override // com.ninja.engine.InterfaceC4207oo0O0O0O
        public void OooO00o(@InterfaceC1485da String str, @InterfaceC1485da Bundle bundle) {
            this.OooO0O0.OooO00o(str, bundle);
        }

        public boolean OooO0O0(AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
            return this.OooO00o.OooO0O0().OooO0Oo(oooO0O0);
        }

        public void OooO0OO() {
            this.OooO00o.OooO0Oo(this.OooO0OO);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OooOOOo, reason: case insensitive filesystem */
    public interface InterfaceC0248OooOOOo {
        @InterfaceC5202t0
        void OooO00o();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OooOOo, reason: case insensitive filesystem */
    public class C0249OooOOo implements InterfaceC0250OooOOo0 {
        public final String OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;

        public C0249OooOOo(String str, int i, int i2) {
            this.OooO00o = str;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC0250OooOOo0
        public boolean OooO0O0(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.OooOoO0;
            if (fragment == null || this.OooO0O0 >= 0 || this.OooO00o != null || !fragment.OooOOo().o000O00O()) {
                return FragmentManager.this.o000O0O0(arrayList, arrayList2, this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OooOOo0, reason: case insensitive filesystem */
    public interface InterfaceC0250OooOOo0 {
        boolean OooO0O0(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$OooOOoo, reason: case insensitive filesystem */
    public class C0251OooOOoo implements InterfaceC0250OooOOo0 {
        public final String OooO00o;

        public C0251OooOOoo(String str) {
            this.OooO00o = str;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC0250OooOOo0
        public boolean OooO0O0(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.o000Oo00(arrayList, arrayList2, this.OooO00o);
        }
    }

    public class OooOo00 implements InterfaceC0250OooOOo0 {
        public final String OooO00o;

        public OooOo00(String str) {
            this.OooO00o = str;
        }

        @Override // androidx.fragment.app.FragmentManager.InterfaceC0250OooOOo0
        public boolean OooO0O0(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.o000Oooo(arrayList, arrayList2, this.OooO00o);
        }
    }

    @Deprecated
    public static void OooooOo(boolean z) {
        OoooOOo = z;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static boolean o0000O(int i) {
        return OoooOOo || Log.isLoggable("FragmentManager", i);
    }

    @InterfaceC0711Ka
    public static Fragment o0000O00(@InterfaceC1485da View view) {
        Object tag = view.getTag(C2066lj.OooO0OO.OooO00o);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static int o000OoOO(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i == 8194) {
            return androidx.fragment.app.OooOO0.Oooo0;
        }
        if (i == 8197) {
            return androidx.fragment.app.OooOO0.Oooo0o0;
        }
        if (i == 4099) {
            return androidx.fragment.app.OooOO0.Oooo0OO;
        }
        if (i != 4100) {
            return 0;
        }
        return androidx.fragment.app.OooOO0.Oooo0o;
    }

    @InterfaceC1485da
    public static <F extends Fragment> F o00ooo(@InterfaceC1485da View view) {
        F f = (F) o0ooOOo(view);
        if (f != null) {
            return f;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    @InterfaceC1485da
    public static FragmentManager o0ooOO0(@InterfaceC1485da View view) {
        ActivityC4194oo0O0000 activityC4194oo0O0000;
        Fragment fragmentO0ooOOo = o0ooOOo(view);
        if (fragmentO0ooOOo != null) {
            if (fragmentO0ooOOo.o00o0O()) {
                return fragmentO0ooOOo.OooOOo();
            }
            throw new IllegalStateException("The Fragment " + fragmentO0ooOOo + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activityC4194oo0O0000 = null;
                break;
            }
            if (context instanceof ActivityC4194oo0O0000) {
                activityC4194oo0O0000 = (ActivityC4194oo0O0000) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (activityC4194oo0O0000 != null) {
            return activityC4194oo0O0000.Oooooo();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    @InterfaceC0711Ka
    public static Fragment o0ooOOo(@InterfaceC1485da View view) {
        while (view != null) {
            Fragment fragmentO0000O00 = o0000O00(view);
            if (fragmentO0000O00 != null) {
                return fragmentO0000O00;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static void ooOO(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            androidx.fragment.app.OooO00o oooO00o = arrayList.get(i);
            if (arrayList2.get(i).booleanValue()) {
                oooO00o.OoooOO0(-1);
                oooO00o.OoooOoo();
            } else {
                oooO00o.OoooOO0(1);
                oooO00o.OoooOoO();
            }
            i++;
        }
    }

    @Override // com.ninja.engine.InterfaceC4208oo0O0O0o
    @SuppressLint({"SyntheticAccessor"})
    public final void OooO00o(@InterfaceC1485da final String str, @InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da final InterfaceC4207oo0O0O0O interfaceC4207oo0O0O0O) {
        final AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = o0o000o.OooO00o();
        if (abstractC0265OooO0ooOooO00o.OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            return;
        }
        androidx.lifecycle.OooOO0O oooOO0O = new androidx.lifecycle.OooOO0O() { // from class: androidx.fragment.app.FragmentManager.6
            @Override // androidx.lifecycle.OooOO0O
            public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o2, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
                Bundle bundle;
                if (oooO00o == AbstractC0265OooO0oo.OooO00o.ON_START && (bundle = (Bundle) FragmentManager.this.OooOO0O.get(str)) != null) {
                    interfaceC4207oo0O0O0O.OooO00o(str, bundle);
                    FragmentManager.this.OooO0Oo(str);
                }
                if (oooO00o == AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
                    abstractC0265OooO0ooOooO00o.OooO0Oo(this);
                    FragmentManager.this.OooOO0o.remove(str);
                }
            }
        };
        abstractC0265OooO0ooOooO00o.OooO00o(oooOO0O);
        OooOOOO oooOOOOPut = this.OooOO0o.put(str, new OooOOOO(abstractC0265OooO0ooOooO00o, interfaceC4207oo0O0O0O, oooOO0O));
        if (oooOOOOPut != null) {
            oooOOOOPut.OooO0OO();
        }
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Setting FragmentResultListener with key ");
            sb.append(str);
            sb.append(" lifecycleOwner ");
            sb.append(abstractC0265OooO0ooOooO00o);
            sb.append(" and listener ");
            sb.append(interfaceC4207oo0O0O0O);
        }
    }

    @Override // com.ninja.engine.InterfaceC4208oo0O0O0o
    public final void OooO0O0(@InterfaceC1485da String str, @InterfaceC1485da Bundle bundle) {
        OooOOOO oooOOOO = this.OooOO0o.get(str);
        if (oooOOOO == null || !oooOOOO.OooO0O0(AbstractC0265OooO0oo.OooO0O0.STARTED)) {
            this.OooOO0O.put(str, bundle);
        } else {
            oooOOOO.OooO00o(str, bundle);
        }
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Setting fragment result with key ");
            sb.append(str);
            sb.append(" and result ");
            sb.append(bundle);
        }
    }

    @Override // com.ninja.engine.InterfaceC4208oo0O0O0o
    public final void OooO0OO(@InterfaceC1485da String str) {
        OooOOOO oooOOOORemove = this.OooOO0o.remove(str);
        if (oooOOOORemove != null) {
            oooOOOORemove.OooO0OO();
        }
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Clearing FragmentResultListener for key ");
            sb.append(str);
        }
    }

    @Override // com.ninja.engine.InterfaceC4208oo0O0O0o
    public final void OooO0Oo(@InterfaceC1485da String str) {
        this.OooOO0O.remove(str);
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Clearing fragment result with key ");
            sb.append(str);
        }
    }

    public C0259OooO0oo OooOOO(@InterfaceC1485da Fragment fragment) {
        String str = fragment.OoooooO;
        if (str != null) {
            C4213oo0O0Oo0.OooO(fragment, str);
        }
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("add: ");
            sb.append(fragment);
        }
        C0259OooO0oo c0259OooO0ooOooOooO = OooOooO(fragment);
        fragment.Oooo0o0 = this;
        this.OooO0OO.OooOOoo(c0259OooO0ooOooOooO);
        if (!fragment.OoooO) {
            this.OooO0OO.OooO00o(fragment);
            fragment.OooOooo = false;
            if (fragment.OoooOoo == null) {
                fragment.OooooOo = false;
            }
            if (o0000OO0(fragment)) {
                this.Oooo00o = true;
            }
        }
        return c0259OooO0ooOooOooO;
    }

    public void OooOOO0(androidx.fragment.app.OooO00o oooO00o) {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new ArrayList<>();
        }
        this.OooO0Oo.add(oooO00o);
    }

    public void OooOOOO(@InterfaceC1485da InterfaceC4191oo0O0 interfaceC4191oo0O0) {
        this.OooOOOO.add(interfaceC4191oo0O0);
    }

    public void OooOOOo(@InterfaceC1485da InterfaceC0248OooOOOo interfaceC0248OooOOOo) {
        if (this.OooOOO0 == null) {
            this.OooOOO0 = new ArrayList<>();
        }
        this.OooOOO0.add(interfaceC0248OooOOOo);
    }

    public int OooOOo() {
        return this.OooO.getAndIncrement();
    }

    public void OooOOo0(@InterfaceC1485da Fragment fragment) {
        this.Oooo.OooO0oO(fragment);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x0129  */
    /* JADX WARN: Code duplicated, block: B:45:0x0136  */
    /* JADX WARN: Code duplicated, block: B:48:0x0143  */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0099, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    public void OooOOoo(@InterfaceC1485da AbstractC4196oo0O000o<?> abstractC4196oo0O000o, @InterfaceC1485da AbstractC4193oo0O000 abstractC4193oo0O000, @InterfaceC0711Ka Fragment fragment) {
        InterfaceC4191oo0O0 c0245OooO0oO;
        C4204oo0O00oo c4204oo0O00oo;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        String str;
        Bundle bundleOooO0O0;
        O0O000O o0o000o;
        if (this.OooOo0O != null) {
            throw new IllegalStateException("Already attached");
        }
        this.OooOo0O = abstractC4196oo0O000o;
        this.OooOo0o = abstractC4193oo0O000;
        this.OooOo = fragment;
        if (fragment == null) {
            if (abstractC4196oo0O000o instanceof InterfaceC4191oo0O0) {
                c0245OooO0oO = (InterfaceC4191oo0O0) abstractC4196oo0O000o;
            }
            if (this.OooOo != null) {
                o000oOoo();
            }
            if (abstractC4196oo0O000o instanceof InterfaceC0688Jb) {
                InterfaceC0688Jb interfaceC0688Jb = (InterfaceC0688Jb) abstractC4196oo0O000o;
                OnBackPressedDispatcher onBackPressedDispatcherOooO0o0 = interfaceC0688Jb.OooO0o0();
                this.OooO0oO = onBackPressedDispatcherOooO0o0;
                o0o000o = interfaceC0688Jb;
                if (fragment != null) {
                    o0o000o = fragment;
                }
                onBackPressedDispatcherOooO0o0.OooO0oo(o0o000o, this.OooO0oo);
            }
            if (fragment != null) {
                c4204oo0O00oo = fragment.Oooo0o0.o000OOo(fragment);
            } else if (abstractC4196oo0O000o instanceof GG) {
                c4204oo0O00oo = C4204oo0O00oo.OooOOO0(((GG) abstractC4196oo0O000o).OooOo00());
            } else {
                c4204oo0O00oo = new C4204oo0O00oo(false);
            }
            this.Oooo = c4204oo0O00oo;
            this.Oooo.OooOo00(o0000OoO());
            this.OooO0OO.OooOoo0(this.Oooo);
            obj = this.OooOo0O;
            if ((obj instanceof InterfaceC1909jo) && fragment == null) {
                androidx.savedstate.OooO00o oooO00oOooOo = ((InterfaceC1909jo) obj).OooOo();
                oooO00oOooOo.OooOO0(OoooO0O, new androidx.savedstate.OooO00o.OooO0OO() { // from class: com.ninja.engine.oo0O00o0
                    @Override // androidx.savedstate.OooO00o.OooO0OO
                    public final Bundle OooO00o() {
                        return this.OooO00o.o0000o0();
                    }
                });
                bundleOooO0O0 = oooO00oOooOo.OooO0O0(OoooO0O);
                if (bundleOooO0O0 != null) {
                    o000Oo0o(bundleOooO0O0);
                }
            }
            obj2 = this.OooOo0O;
            if (obj2 instanceof InterfaceC2333o000o00o) {
                ActivityResultRegistry activityResultRegistryOooOOo0 = ((InterfaceC2333o000o00o) obj2).OooOOo0();
                if (fragment != null) {
                    str = fragment.OooOo + ":";
                } else {
                    str = "";
                }
                String str2 = "FragmentManager:" + str;
                this.OooOooO = activityResultRegistryOooOOo0.OooO(str2 + "StartActivityForResult", new C2320o000Oooo.OooOOO0(), new C0246OooO0oo());
                this.OooOooo = activityResultRegistryOooOOo0.OooO(str2 + "StartIntentSenderForResult", new C0247OooOO0o(), new OooO());
                this.Oooo000 = activityResultRegistryOooOOo0.OooO(str2 + "RequestPermissions", new C2320o000Oooo.OooOO0O(), new OooO00o());
            }
            obj3 = this.OooOo0O;
            if (obj3 instanceof InterfaceC0769Mb) {
                ((InterfaceC0769Mb) obj3).OooOooO(this.OooOOOo);
            }
            obj4 = this.OooOo0O;
            if (obj4 instanceof InterfaceC1487dc) {
                ((InterfaceC1487dc) obj4).OooO0O0(this.OooOOo0);
            }
            obj5 = this.OooOo0O;
            if (obj5 instanceof InterfaceC1041Sb) {
                ((InterfaceC1041Sb) obj5).OooO0oo(this.OooOOo);
            }
            obj6 = this.OooOo0O;
            if (obj6 instanceof InterfaceC1118Vb) {
                ((InterfaceC1118Vb) obj6).Oooo00o(this.OooOOoo);
            }
            obj7 = this.OooOo0O;
            if ((obj7 instanceof Y5) || fragment != null) {
            }
            ((Y5) obj7).Oooo000(this.OooOo00);
            return;
        }
        c0245OooO0oO = new C0245OooO0oO(fragment);
        OooOOOO(c0245OooO0oO);
        if (this.OooOo != null) {
            o000oOoo();
        }
        if (abstractC4196oo0O000o instanceof InterfaceC0688Jb) {
            InterfaceC0688Jb interfaceC0688Jb2 = (InterfaceC0688Jb) abstractC4196oo0O000o;
            OnBackPressedDispatcher onBackPressedDispatcherOooO0o1 = interfaceC0688Jb2.OooO0o0();
            this.OooO0oO = onBackPressedDispatcherOooO0o1;
            o0o000o = interfaceC0688Jb2;
            if (fragment != null) {
                o0o000o = fragment;
            }
            onBackPressedDispatcherOooO0o1.OooO0oo(o0o000o, this.OooO0oo);
        }
        if (fragment != null) {
            c4204oo0O00oo = fragment.Oooo0o0.o000OOo(fragment);
        } else if (abstractC4196oo0O000o instanceof GG) {
            c4204oo0O00oo = C4204oo0O00oo.OooOOO0(((GG) abstractC4196oo0O000o).OooOo00());
        } else {
            c4204oo0O00oo = new C4204oo0O00oo(false);
        }
        this.Oooo = c4204oo0O00oo;
        this.Oooo.OooOo00(o0000OoO());
        this.OooO0OO.OooOoo0(this.Oooo);
        obj = this.OooOo0O;
        if (obj instanceof InterfaceC1909jo) {
            androidx.savedstate.OooO00o oooO00oOooOo2 = ((InterfaceC1909jo) obj).OooOo();
            oooO00oOooOo2.OooOO0(OoooO0O, new androidx.savedstate.OooO00o.OooO0OO() { // from class: com.ninja.engine.oo0O00o0
                @Override // androidx.savedstate.OooO00o.OooO0OO
                public final Bundle OooO00o() {
                    return this.OooO00o.o0000o0();
                }
            });
            bundleOooO0O0 = oooO00oOooOo2.OooO0O0(OoooO0O);
            if (bundleOooO0O0 != null) {
                o000Oo0o(bundleOooO0O0);
            }
        }
        obj2 = this.OooOo0O;
        if (obj2 instanceof InterfaceC2333o000o00o) {
            ActivityResultRegistry activityResultRegistryOooOOo1 = ((InterfaceC2333o000o00o) obj2).OooOOo0();
            if (fragment != null) {
                str = fragment.OooOo + ":";
            } else {
                str = "";
            }
            String str3 = "FragmentManager:" + str;
            this.OooOooO = activityResultRegistryOooOOo1.OooO(str3 + "StartActivityForResult", new C2320o000Oooo.OooOOO0(), new C0246OooO0oo());
            this.OooOooo = activityResultRegistryOooOOo1.OooO(str3 + "StartIntentSenderForResult", new C0247OooOO0o(), new OooO());
            this.Oooo000 = activityResultRegistryOooOOo1.OooO(str3 + "RequestPermissions", new C2320o000Oooo.OooOO0O(), new OooO00o());
        }
        obj3 = this.OooOo0O;
        if (obj3 instanceof InterfaceC0769Mb) {
            ((InterfaceC0769Mb) obj3).OooOooO(this.OooOOOo);
        }
        obj4 = this.OooOo0O;
        if (obj4 instanceof InterfaceC1487dc) {
            ((InterfaceC1487dc) obj4).OooO0O0(this.OooOOo0);
        }
        obj5 = this.OooOo0O;
        if (obj5 instanceof InterfaceC1041Sb) {
            ((InterfaceC1041Sb) obj5).OooO0oo(this.OooOOo);
        }
        obj6 = this.OooOo0O;
        if (obj6 instanceof InterfaceC1118Vb) {
            ((InterfaceC1118Vb) obj6).Oooo00o(this.OooOOoo);
        }
        obj7 = this.OooOo0O;
        if (obj7 instanceof Y5) {
        }
    }

    public final void OooOo() {
        this.OooO0O0 = false;
        this.Oooo0oO.clear();
        this.Oooo0o.clear();
    }

    @InterfaceC1485da
    public androidx.fragment.app.OooOO0 OooOo0() {
        return new androidx.fragment.app.OooO00o(this);
    }

    public void OooOo00(@InterfaceC1485da Fragment fragment) {
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("attach: ");
            sb.append(fragment);
        }
        if (fragment.OoooO) {
            fragment.OoooO = false;
            if (fragment.OooOooO) {
                return;
            }
            this.OooO0OO.OooO00o(fragment);
            if (o0000O(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("add from attach: ");
                sb2.append(fragment);
            }
            if (o0000OO0(fragment)) {
                this.Oooo00o = true;
            }
        }
    }

    public boolean OooOo0O() {
        boolean zO0000OO0 = false;
        for (Fragment fragment : this.OooO0OO.OooOOO0()) {
            if (fragment != null) {
                zO0000OO0 = o0000OO0(fragment);
            }
            if (zO0000OO0) {
                return true;
            }
        }
        return false;
    }

    public final void OooOo0o() {
        if (o0000OoO()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    public boolean OooOoO(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2, @InterfaceC1485da String str) {
        if (o000Oo00(arrayList, arrayList2, str)) {
            return o000O0O0(arrayList, arrayList2, str, -1, 1);
        }
        return false;
    }

    public void OooOoO0(@InterfaceC1485da String str) {
        Oooooo(new OooOO0O(str), false);
    }

    public final void OooOoOO() {
        boolean zOooOOo0;
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.OooOo0O;
        if (abstractC4196oo0O000o instanceof GG) {
            zOooOOo0 = this.OooO0OO.OooOOo0().OooOOo0();
        } else {
            zOooOOo0 = abstractC4196oo0O000o.OooOOO0() instanceof Activity ? !((Activity) this.OooOo0O.OooOOO0()).isChangingConfigurations() : true;
        }
        if (zOooOOo0) {
            Iterator<C2666o0O0oOO> it = this.OooOO0.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().OooOOoo.iterator();
                while (it2.hasNext()) {
                    this.OooO0OO.OooOOo0().OooO(it2.next());
                }
            }
        }
    }

    public final Set<androidx.fragment.app.OooOO0O> OooOoo(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator<androidx.fragment.app.OooOO0.OooO00o> it = arrayList.get(i).OooO0OO.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().OooO0O0;
                if (fragment != null && (viewGroup = fragment.OoooOoO) != null) {
                    hashSet.add(androidx.fragment.app.OooOO0O.OooOOO(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    public final Set<androidx.fragment.app.OooOO0O> OooOoo0() {
        HashSet hashSet = new HashSet();
        Iterator<C0259OooO0oo> it = this.OooO0OO.OooOO0o().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().OooOO0O().OoooOoO;
            if (viewGroup != null) {
                hashSet.add(androidx.fragment.app.OooOO0O.OooOOOO(viewGroup, o00000oo()));
            }
        }
        return hashSet;
    }

    @InterfaceC1485da
    public C0259OooO0oo OooOooO(@InterfaceC1485da Fragment fragment) {
        C0259OooO0oo c0259OooO0ooOooOOOO = this.OooO0OO.OooOOOO(fragment.OooOo);
        if (c0259OooO0ooOooOOOO != null) {
            return c0259OooO0ooOooOOOO;
        }
        C0259OooO0oo c0259OooO0oo = new C0259OooO0oo(this.OooOOO, this.OooO0OO, fragment);
        c0259OooO0oo.OooOOOO(this.OooOo0O.OooOOO0().getClassLoader());
        c0259OooO0oo.OooOo0(this.OooOo0);
        return c0259OooO0oo;
    }

    public void OooOooo(@InterfaceC1485da Fragment fragment) {
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("detach: ");
            sb.append(fragment);
        }
        if (fragment.OoooO) {
            return;
        }
        fragment.OoooO = true;
        if (fragment.OooOooO) {
            if (o0000O(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("remove from detach: ");
                sb2.append(fragment);
            }
            this.OooO0OO.OooOo0O(fragment);
            if (o0000OO0(fragment)) {
                this.Oooo00o = true;
            }
            o000o0Oo(fragment);
        }
    }

    public void Oooo(@InterfaceC1485da Fragment fragment) {
        Iterator<InterfaceC4191oo0O0> it = this.OooOOOO.iterator();
        while (it.hasNext()) {
            it.next().OooO0Oo(this, fragment);
        }
    }

    public boolean Oooo0(@InterfaceC1485da MenuItem menuItem) {
        if (this.OooOo0 < 1) {
            return false;
        }
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null && fragment.o0000oo0(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void Oooo000() {
        this.Oooo0 = false;
        this.Oooo0O0 = false;
        this.Oooo.OooOo00(false);
        OoooOoo(4);
    }

    public void Oooo00O() {
        this.Oooo0 = false;
        this.Oooo0O0 = false;
        this.Oooo.OooOo00(false);
        OoooOoo(0);
    }

    public void Oooo00o(@InterfaceC1485da Configuration configuration, boolean z) {
        if (z && (this.OooOo0O instanceof InterfaceC0769Mb)) {
            o000o0oO(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null) {
                fragment.o0000oOo(configuration);
                if (z) {
                    fragment.Oooo0oO.Oooo00o(configuration, true);
                }
            }
        }
    }

    public void Oooo0O0() {
        this.Oooo0 = false;
        this.Oooo0O0 = false;
        this.Oooo.OooOo00(false);
        OoooOoo(1);
    }

    public boolean Oooo0OO(@InterfaceC1485da Menu menu, @InterfaceC1485da MenuInflater menuInflater) {
        if (this.OooOo0 < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null && o0000OOo(fragment) && fragment.o000(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.OooO0o0 != null) {
            for (int i = 0; i < this.OooO0o0.size(); i++) {
                Fragment fragment2 = this.OooO0o0.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.o00000oO();
                }
            }
        }
        this.OooO0o0 = arrayList;
        return z;
    }

    public void Oooo0o() {
        OoooOoo(1);
    }

    public void Oooo0o0() {
        this.Oooo0OO = true;
        Ooooooo(true);
        Oooooo0();
        OooOoOO();
        OoooOoo(-1);
        Object obj = this.OooOo0O;
        if (obj instanceof InterfaceC1487dc) {
            ((InterfaceC1487dc) obj).OooOoO0(this.OooOOo0);
        }
        Object obj2 = this.OooOo0O;
        if (obj2 instanceof InterfaceC0769Mb) {
            ((InterfaceC0769Mb) obj2).OooOO0(this.OooOOOo);
        }
        Object obj3 = this.OooOo0O;
        if (obj3 instanceof InterfaceC1041Sb) {
            ((InterfaceC1041Sb) obj3).OooO0oO(this.OooOOo);
        }
        Object obj4 = this.OooOo0O;
        if (obj4 instanceof InterfaceC1118Vb) {
            ((InterfaceC1118Vb) obj4).OooOo0O(this.OooOOoo);
        }
        Object obj5 = this.OooOo0O;
        if (obj5 instanceof Y5) {
            ((Y5) obj5).OooOo0(this.OooOo00);
        }
        this.OooOo0O = null;
        this.OooOo0o = null;
        this.OooOo = null;
        if (this.OooO0oO != null) {
            this.OooO0oo.OooO0oo();
            this.OooO0oO = null;
        }
        AbstractC2332o000o00O<Intent> abstractC2332o000o00O = this.OooOooO;
        if (abstractC2332o000o00O != null) {
            abstractC2332o000o00O.OooO0Oo();
            this.OooOooo.OooO0Oo();
            this.Oooo000.OooO0Oo();
        }
    }

    public void Oooo0oO(boolean z) {
        if (z && (this.OooOo0O instanceof InterfaceC1487dc)) {
            o000o0oO(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null) {
                fragment.o000Oo0();
                if (z) {
                    fragment.Oooo0oO.Oooo0oO(true);
                }
            }
        }
    }

    public void Oooo0oo(boolean z, boolean z2) {
        if (z2 && (this.OooOo0O instanceof InterfaceC1041Sb)) {
            o000o0oO(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null) {
                fragment.o000O00(z);
                if (z2) {
                    fragment.Oooo0oO.Oooo0oo(z, true);
                }
            }
        }
    }

    public final void OoooO(@InterfaceC0711Ka Fragment fragment) {
        if (fragment == null || !fragment.equals(o00Ooo(fragment.OooOo))) {
            return;
        }
        fragment.o000O0o0();
    }

    public boolean OoooO0(@InterfaceC1485da MenuItem menuItem) {
        if (this.OooOo0 < 1) {
            return false;
        }
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null && fragment.o000O00O(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void OoooO00() {
        for (Fragment fragment : this.OooO0OO.OooOOO0()) {
            if (fragment != null) {
                fragment.o0000oo(fragment.oo000o());
                fragment.Oooo0oO.OoooO00();
            }
        }
    }

    public void OoooO0O(@InterfaceC1485da Menu menu) {
        if (this.OooOo0 < 1) {
            return;
        }
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null) {
                fragment.o000O0(menu);
            }
        }
    }

    public void OoooOO0() {
        OoooOoo(5);
    }

    public boolean OoooOOO(@InterfaceC1485da Menu menu) {
        boolean z = false;
        if (this.OooOo0 < 1) {
            return false;
        }
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null && o0000OOo(fragment) && fragment.o000O0O0(menu)) {
                z = true;
            }
        }
        return z;
    }

    public void OoooOOo() {
        o000oOoo();
        OoooO(this.OooOoO0);
    }

    public void OoooOo0() {
        this.Oooo0 = false;
        this.Oooo0O0 = false;
        this.Oooo.OooOo00(false);
        OoooOoo(7);
    }

    public void OoooOoO() {
        this.Oooo0 = false;
        this.Oooo0O0 = false;
        this.Oooo.OooOo00(false);
        OoooOoo(5);
    }

    public final void OoooOoo(int i) {
        try {
            this.OooO0O0 = true;
            this.OooO0OO.OooO0Oo(i);
            o0000ooO(i, false);
            Iterator<androidx.fragment.app.OooOO0O> it = OooOoo0().iterator();
            while (it.hasNext()) {
                it.next().OooOO0();
            }
            this.OooO0O0 = false;
            Ooooooo(true);
        } catch (Throwable th) {
            this.OooO0O0 = false;
            throw th;
        }
    }

    public void Ooooo00() {
        this.Oooo0O0 = true;
        this.Oooo.OooOo00(true);
        OoooOoo(4);
    }

    public void Ooooo0o() {
        OoooOoo(2);
    }

    public final void OooooO0() {
        if (this.Oooo0o0) {
            this.Oooo0o0 = false;
            o000o0o();
        }
    }

    public void OooooOO(@InterfaceC1485da String str, @InterfaceC0711Ka FileDescriptor fileDescriptor, @InterfaceC1485da PrintWriter printWriter, @InterfaceC0711Ka String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.OooO0OO.OooO0o0(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.OooO0o0;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i = 0; i < size2; i++) {
                Fragment fragment = this.OooO0o0.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList<androidx.fragment.app.OooO00o> arrayList2 = this.OooO0Oo;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                androidx.fragment.app.OooO00o oooO00o = this.OooO0Oo.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(oooO00o.toString());
                oooO00o.OoooOOo(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.OooO.get());
        synchronized (this.OooO00o) {
            try {
                int size3 = this.OooO00o.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i3 = 0; i3 < size3; i3++) {
                        InterfaceC0250OooOOo0 interfaceC0250OooOOo0 = this.OooO00o.get(i3);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i3);
                        printWriter.print(": ");
                        printWriter.println(interfaceC0250OooOOo0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.OooOo0O);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.OooOo0o);
        if (this.OooOo != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.OooOo);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.OooOo0);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.Oooo0);
        printWriter.print(" mStopped=");
        printWriter.print(this.Oooo0O0);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.Oooo0OO);
        if (this.Oooo00o) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.Oooo00o);
        }
    }

    public void Oooooo(@InterfaceC1485da InterfaceC0250OooOOo0 interfaceC0250OooOOo0, boolean z) {
        if (!z) {
            if (this.OooOo0O == null) {
                if (!this.Oooo0OO) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            OooOo0o();
        }
        synchronized (this.OooO00o) {
            try {
                if (this.OooOo0O == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.OooO00o.add(interfaceC0250OooOOo0);
                    o000o00();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Oooooo0() {
        Iterator<androidx.fragment.app.OooOO0O> it = OooOoo0().iterator();
        while (it.hasNext()) {
            it.next().OooOO0();
        }
    }

    public final void OoooooO(boolean z) {
        if (this.OooO0O0) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.OooOo0O == null) {
            if (!this.Oooo0OO) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.OooOo0O.OooOOO().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z) {
            OooOo0o();
        }
        if (this.Oooo0o == null) {
            this.Oooo0o = new ArrayList<>();
            this.Oooo0oO = new ArrayList<>();
        }
    }

    public boolean Ooooooo(boolean z) {
        OoooooO(z);
        boolean z2 = false;
        while (o0OOO0o(this.Oooo0o, this.Oooo0oO)) {
            z2 = true;
            this.OooO0O0 = true;
            try {
                o0OoO0o(this.Oooo0o, this.Oooo0oO);
                OooOo();
            } catch (Throwable th) {
                OooOo();
                throw th;
            }
        }
        o000oOoo();
        OooooO0();
        this.OooO0OO.OooO0O0();
        return z2;
    }

    public void o000() {
        if (this.OooOo0O == null) {
            return;
        }
        this.Oooo0 = false;
        this.Oooo0O0 = false;
        this.Oooo.OooOo00(false);
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null) {
                fragment.oo0o0Oo();
            }
        }
    }

    @InterfaceC0711Ka
    public C4213oo0O0Oo0.OooO0OO o0000() {
        return this.OoooO00;
    }

    @InterfaceC1485da
    public C0257OooO0o0 o00000() {
        C0257OooO0o0 c0257OooO0o0 = this.OooOoO;
        if (c0257OooO0o0 != null) {
            return c0257OooO0o0;
        }
        Fragment fragment = this.OooOo;
        return fragment != null ? fragment.Oooo0o0.o00000() : this.OooOoOO;
    }

    @InterfaceC1485da
    public AbstractC4193oo0O000 o000000() {
        return this.OooOo0o;
    }

    @InterfaceC0711Ka
    public Fragment o000000O(@InterfaceC1485da Bundle bundle, @InterfaceC1485da String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentO00Ooo = o00Ooo(string);
        if (fragmentO00Ooo == null) {
            o000o0oO(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentO00Ooo;
    }

    public final ViewGroup o000000o(@InterfaceC1485da Fragment fragment) {
        ViewGroup viewGroup = fragment.OoooOoO;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.OoooO00 > 0 && this.OooOo0o.OooOO0O()) {
            View viewOooO = this.OooOo0o.OooO(fragment.OoooO00);
            if (viewOooO instanceof ViewGroup) {
                return (ViewGroup) viewOooO;
            }
        }
        return null;
    }

    @InterfaceC1485da
    public List<Fragment> o00000O() {
        return this.OooO0OO.OooOOOo();
    }

    @InterfaceC1485da
    public C4209oo0O0OO o00000O0() {
        return this.OooO0OO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public AbstractC4196oo0O000o<?> o00000OO() {
        return this.OooOo0O;
    }

    @InterfaceC1485da
    public LayoutInflater.Factory2 o00000Oo() {
        return this.OooO0o;
    }

    @InterfaceC1485da
    public androidx.fragment.app.OooO0o o00000o0() {
        return this.OooOOO;
    }

    @InterfaceC0711Ka
    public Fragment o00000oO() {
        return this.OooOoO0;
    }

    @InterfaceC1485da
    public InterfaceC5132ru o00000oo() {
        InterfaceC5132ru interfaceC5132ru = this.OooOoo0;
        if (interfaceC5132ru != null) {
            return interfaceC5132ru;
        }
        Fragment fragment = this.OooOo;
        return fragment != null ? fragment.Oooo0o0.o00000oo() : this.OooOoo;
    }

    public void o0000O0(@InterfaceC1485da Fragment fragment) {
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("hide: ");
            sb.append(fragment);
        }
        if (fragment.OoooO0O) {
            return;
        }
        fragment.OoooO0O = true;
        fragment.OooooOo = true ^ fragment.OooooOo;
        o000o0Oo(fragment);
    }

    public void o0000O0O(@InterfaceC1485da Fragment fragment) {
        if (fragment.OooOooO && o0000OO0(fragment)) {
            this.Oooo00o = true;
        }
    }

    public final boolean o0000OO() {
        Fragment fragment = this.OooOo;
        if (fragment == null) {
            return true;
        }
        return fragment.o00o0O() && this.OooOo.Oooo0o().o0000OO();
    }

    public final boolean o0000OO0(@InterfaceC1485da Fragment fragment) {
        return (fragment.OoooOOO && fragment.OoooOOo) || fragment.Oooo0oO.OooOo0O();
    }

    public boolean o0000OOO(@InterfaceC0711Ka Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.oo000o();
    }

    public boolean o0000OOo(@InterfaceC0711Ka Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.o0ooOO0();
    }

    public boolean o0000Oo(int i) {
        return this.OooOo0 >= i;
    }

    public boolean o0000Oo0(@InterfaceC0711Ka Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.Oooo0o0;
        return fragment.equals(fragmentManager.o00000oO()) && o0000Oo0(fragmentManager.OooOo);
    }

    public boolean o0000OoO() {
        return this.Oooo0 || this.Oooo0O0;
    }

    @InterfaceC0711Ka
    public Fragment o0000Ooo() {
        return this.OooOo;
    }

    public final /* synthetic */ void o0000o(I7 i7) {
        if (o0000OO()) {
            Oooo0oo(i7.OooO0O0(), false);
        }
    }

    public final /* synthetic */ void o0000o0O(Configuration configuration) {
        if (o0000OO()) {
            Oooo00o(configuration, false);
        }
    }

    public final /* synthetic */ void o0000o0o(Integer num) {
        if (o0000OO() && num.intValue() == 80) {
            Oooo0oO(false);
        }
    }

    public void o0000oO() {
        Ooooooo(true);
        if (this.OooO0oo.OooO0oO()) {
            o000O00O();
        } else {
            this.OooO0oO.OooOOOo();
        }
    }

    public final /* synthetic */ void o0000oO0(C1354bg c1354bg) {
        if (o0000OO()) {
            o000oOoO(c1354bg.OooO0O0(), false);
        }
    }

    public void o0000oOO(@InterfaceC1485da Fragment fragment, @InterfaceC1485da String[] strArr, int i) {
        if (this.Oooo000 == null) {
            this.OooOo0O.OooOoO(fragment, strArr, i);
            return;
        }
        this.Oooo00O.addLast(new OooOOO(fragment.OooOo, i));
        this.Oooo000.OooO0O0(strArr);
    }

    public void o0000oOo(@InterfaceC1485da Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, @InterfaceC0711Ka Bundle bundle) {
        if (this.OooOooO == null) {
            this.OooOo0O.Oooo0(fragment, intent, i, bundle);
            return;
        }
        this.Oooo00O.addLast(new OooOOO(fragment.OooOo, i));
        if (intent != null && bundle != null) {
            intent.putExtra(C2320o000Oooo.OooOOO0.OooO0O0, bundle);
        }
        this.OooOooO.OooO0O0(intent);
    }

    @InterfaceC1485da
    public FG o0000oo(@InterfaceC1485da Fragment fragment) {
        return this.Oooo.OooOOOo(fragment);
    }

    public void o0000oo0(@InterfaceC1485da Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @InterfaceC0711Ka Intent intent, int i2, int i3, int i4, @InterfaceC0711Ka Bundle bundle) throws IntentSender.SendIntentException {
        Intent intent2;
        if (this.OooOooo == null) {
            this.OooOo0O.Oooo0O0(fragment, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra(OoooOoo, true);
            } else {
                intent2 = intent;
            }
            if (o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("ActivityOptions ");
                sb.append(bundle);
                sb.append(" were added to fillInIntent ");
                sb.append(intent2);
                sb.append(" for fragment ");
                sb.append(fragment);
            }
            intent2.putExtra(C2320o000Oooo.OooOOO0.OooO0O0, bundle);
        } else {
            intent2 = intent;
        }
        C4696ooOoooOO c4696ooOoooOOOooO00o = new C4696ooOoooOO.OooO00o(intentSender).OooO0O0(intent2).OooO0OO(i3, i2).OooO00o();
        this.Oooo00O.addLast(new OooOOO(fragment.OooOo, i));
        if (o0000O(2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Fragment ");
            sb2.append(fragment);
            sb2.append("is launching an IntentSender for result ");
        }
        this.OooOooo.OooO0O0(c4696ooOoooOOOooO00o);
    }

    public void o0000ooO(int i, boolean z) {
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o;
        if (this.OooOo0O == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.OooOo0) {
            this.OooOo0 = i;
            this.OooO0OO.OooOo0();
            o000o0o();
            if (this.Oooo00o && (abstractC4196oo0O000o = this.OooOo0O) != null && this.OooOo0 == 7) {
                abstractC4196oo0O000o.Oooo0OO();
                this.Oooo00o = false;
            }
        }
    }

    public void o000O(@InterfaceC1485da InterfaceC4191oo0O0 interfaceC4191oo0O0) {
        this.OooOOOO.remove(interfaceC4191oo0O0);
    }

    public boolean o000O0(int i, int i2) {
        if (i >= 0) {
            return o000OO0O(null, i, i2);
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    public void o000O00(@InterfaceC0711Ka String str, int i) {
        Oooooo(new C0249OooOOo(str, -1, i), false);
    }

    public void o000O000(@InterfaceC1485da FragmentContainerView fragmentContainerView) {
        View view;
        for (C0259OooO0oo c0259OooO0oo : this.OooO0OO.OooOO0o()) {
            Fragment fragmentOooOO0O = c0259OooO0oo.OooOO0O();
            if (fragmentOooOO0O.OoooO00 == fragmentContainerView.getId() && (view = fragmentOooOO0O.OoooOoo) != null && view.getParent() == null) {
                fragmentOooOO0O.OoooOoO = fragmentContainerView;
                c0259OooO0oo.OooO0O0();
            }
        }
    }

    public boolean o000O00O() {
        return o000OO0O(null, -1, 0);
    }

    public void o000O0O(int i, int i2) {
        o000Oo0(i, i2, false);
    }

    public boolean o000O0O0(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2, @InterfaceC0711Ka String str, int i, int i2) {
        int iO00o0O = o00o0O(str, i, (i2 & 1) != 0);
        if (iO00o0O < 0) {
            return false;
        }
        for (int size = this.OooO0Oo.size() - 1; size >= iO00o0O; size--) {
            arrayList.add(this.OooO0Oo.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public boolean o000O0Oo(@InterfaceC0711Ka String str, int i) {
        return o000OO0O(str, -1, i);
    }

    public void o000O0o(@InterfaceC1485da C0259OooO0oo c0259OooO0oo) {
        Fragment fragmentOooOO0O = c0259OooO0oo.OooOO0O();
        if (fragmentOooOO0O.Ooooo00) {
            if (this.OooO0O0) {
                this.Oooo0o0 = true;
            } else {
                fragmentOooOO0O.Ooooo00 = false;
                c0259OooO0oo.OooOOO0();
            }
        }
    }

    public void o000O0o0(@InterfaceC1485da Bundle bundle, @InterfaceC1485da String str, @InterfaceC1485da Fragment fragment) {
        if (fragment.Oooo0o0 != this) {
            o000o0oO(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.OooOo);
    }

    public void o000O0oO(@InterfaceC1485da OooOOO0 oooOOO0, boolean z) {
        this.OooOOO.OooOOOO(oooOOO0, z);
    }

    public void o000O0oo(@InterfaceC1485da Fragment fragment) {
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("remove: ");
            sb.append(fragment);
            sb.append(" nesting=");
            sb.append(fragment.Oooo0OO);
        }
        boolean z = !fragment.o00oO0o();
        if (!fragment.OoooO || z) {
            this.OooO0OO.OooOo0O(fragment);
            if (o0000OO0(fragment)) {
                this.Oooo00o = true;
            }
            fragment.OooOooo = true;
            o000o0Oo(fragment);
        }
    }

    public boolean o000OO() {
        return this.Oooo0OO;
    }

    public void o000OO00(@InterfaceC1485da InterfaceC0248OooOOOo interfaceC0248OooOOOo) {
        ArrayList<InterfaceC0248OooOOOo> arrayList = this.OooOOO0;
        if (arrayList != null) {
            arrayList.remove(interfaceC0248OooOOOo);
        }
    }

    public final boolean o000OO0O(@InterfaceC0711Ka String str, int i, int i2) {
        Ooooooo(false);
        OoooooO(true);
        Fragment fragment = this.OooOoO0;
        if (fragment != null && i < 0 && str == null && fragment.OooOOo().o000O00O()) {
            return true;
        }
        boolean zO000O0O0 = o000O0O0(this.Oooo0o, this.Oooo0oO, str, i, i2);
        if (zO000O0O0) {
            this.OooO0O0 = true;
            try {
                o0OoO0o(this.Oooo0o, this.Oooo0oO);
                OooOo();
            } catch (Throwable th) {
                OooOo();
                throw th;
            }
        }
        o000oOoo();
        OooooO0();
        this.OooO0OO.OooO0O0();
        return zO000O0O0;
    }

    public void o000OO0o(@InterfaceC1485da Fragment fragment) {
        this.Oooo.OooOOo(fragment);
    }

    public final void o000OOO() {
        if (this.OooOOO0 != null) {
            for (int i = 0; i < this.OooOOO0.size(); i++) {
                this.OooOOO0.get(i).OooO00o();
            }
        }
    }

    @InterfaceC1485da
    public final C4204oo0O00oo o000OOo(@InterfaceC1485da Fragment fragment) {
        return this.Oooo.OooOO0o(fragment);
    }

    public void o000OOo0(@InterfaceC0711Ka Parcelable parcelable, @InterfaceC0711Ka C4203oo0O00oO c4203oo0O00oO) {
        if (this.OooOo0O instanceof GG) {
            o000o0oO(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        }
        this.Oooo.OooOOoo(c4203oo0O00oO);
        o000Oo0o(parcelable);
    }

    public void o000OOoO(@InterfaceC1485da String str) {
        Oooooo(new C0251OooOOoo(str), false);
    }

    @Deprecated
    public C4203oo0O00oO o000Oo() {
        if (this.OooOo0O instanceof GG) {
            o000o0oO(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        }
        return this.Oooo.OooOOOO();
    }

    public void o000Oo0(int i, int i2, boolean z) {
        if (i >= 0) {
            Oooooo(new C0249OooOOo(null, i, i2), z);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    public boolean o000Oo00(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2, @InterfaceC1485da String str) {
        C2666o0O0oOO c2666o0O0oOORemove = this.OooOO0.remove(str);
        if (c2666o0O0oOORemove == null) {
            return false;
        }
        HashMap map = new HashMap();
        for (androidx.fragment.app.OooO00o oooO00o : arrayList) {
            if (oooO00o.OoooO00) {
                Iterator<androidx.fragment.app.OooOO0.OooO00o> it = oooO00o.OooO0OO.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().OooO0O0;
                    if (fragment != null) {
                        map.put(fragment.OooOo, fragment);
                    }
                }
            }
        }
        Iterator<androidx.fragment.app.OooO00o> it2 = c2666o0O0oOORemove.OooO00o(this, map).iterator();
        while (true) {
            boolean z = false;
            while (it2.hasNext()) {
                if (it2.next().OooO0O0(arrayList, arrayList2) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    public void o000Oo0O(@InterfaceC0711Ka Parcelable parcelable) {
        if (this.OooOo0O instanceof InterfaceC1909jo) {
            o000o0oO(new IllegalStateException("You cannot use restoreSaveState when your FragmentHostCallback implements SavedStateRegistryOwner."));
        }
        o000Oo0o(parcelable);
    }

    public void o000Oo0o(@InterfaceC0711Ka Parcelable parcelable) {
        C0259OooO0oo c0259OooO0oo;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith(OoooOO0) && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.OooOo0O.OooOOO0().getClassLoader());
                this.OooOO0O.put(str.substring(7), bundle2);
            }
        }
        ArrayList<C4210oo0O0OO0> arrayList = new ArrayList<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith(OoooOOO) && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.OooOo0O.OooOOO0().getClassLoader());
                arrayList.add((C4210oo0O0OO0) bundle.getParcelable("state"));
            }
        }
        this.OooO0OO.OooOoO0(arrayList);
        C0258OooO0oO c0258OooO0oO = (C0258OooO0oO) bundle3.getParcelable("state");
        if (c0258OooO0oO == null) {
            return;
        }
        this.OooO0OO.OooOo0o();
        Iterator<String> it = c0258OooO0oO.OooOOoo.iterator();
        while (it.hasNext()) {
            C4210oo0O0OO0 c4210oo0O0OO0OooOoo = this.OooO0OO.OooOoo(it.next(), null);
            if (c4210oo0O0OO0OooOoo != null) {
                Fragment fragmentOooOO0O = this.Oooo.OooOO0O(c4210oo0O0OO0OooOoo.OooOo00);
                if (fragmentOooOO0O != null) {
                    if (o0000O(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("restoreSaveState: re-attaching retained ");
                        sb.append(fragmentOooOO0O);
                    }
                    c0259OooO0oo = new C0259OooO0oo(this.OooOOO, this.OooO0OO, fragmentOooOO0O, c4210oo0O0OO0OooOoo);
                } else {
                    c0259OooO0oo = new C0259OooO0oo(this.OooOOO, this.OooO0OO, this.OooOo0O.OooOOO0().getClassLoader(), o00000(), c4210oo0O0OO0OooOoo);
                }
                Fragment fragmentOooOO0O2 = c0259OooO0oo.OooOO0O();
                fragmentOooOO0O2.Oooo0o0 = this;
                if (o0000O(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("restoreSaveState: active (");
                    sb2.append(fragmentOooOO0O2.OooOo);
                    sb2.append("): ");
                    sb2.append(fragmentOooOO0O2);
                }
                c0259OooO0oo.OooOOOO(this.OooOo0O.OooOOO0().getClassLoader());
                this.OooO0OO.OooOOoo(c0259OooO0oo);
                c0259OooO0oo.OooOo0(this.OooOo0);
            }
        }
        for (Fragment fragment : this.Oooo.OooOOO()) {
            if (!this.OooO0OO.OooO0OO(fragment.OooOo)) {
                if (o0000O(2)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Discarding retained Fragment ");
                    sb3.append(fragment);
                    sb3.append(" that was not found in the set of active Fragments ");
                    sb3.append(c0258OooO0oO.OooOOoo);
                }
                this.Oooo.OooOOo(fragment);
                fragment.Oooo0o0 = this;
                C0259OooO0oo c0259OooO0oo2 = new C0259OooO0oo(this.OooOOO, this.OooO0OO, fragment);
                c0259OooO0oo2.OooOo0(1);
                c0259OooO0oo2.OooOOO0();
                fragment.OooOooo = true;
                c0259OooO0oo2.OooOOO0();
            }
        }
        this.OooO0OO.OooOo(c0258OooO0oO.OooOo00);
        if (c0258OooO0oO.OooOo0 != null) {
            this.OooO0Oo = new ArrayList<>(c0258OooO0oO.OooOo0.length);
            int i = 0;
            while (true) {
                androidx.fragment.app.OooO0O0[] oooO0O0Arr = c0258OooO0oO.OooOo0;
                if (i >= oooO0O0Arr.length) {
                    break;
                }
                androidx.fragment.app.OooO00o oooO00oOooO0O0 = oooO0O0Arr[i].OooO0O0(this);
                if (o0000O(2)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("restoreAllState: back stack #");
                    sb4.append(i);
                    sb4.append(" (index ");
                    sb4.append(oooO00oOooO0O0.Oooo);
                    sb4.append("): ");
                    sb4.append(oooO00oOooO0O0);
                    PrintWriter printWriter = new PrintWriter(new C3781oOo00O00("FragmentManager"));
                    oooO00oOooO0O0.OoooOo0(C4316oo0o0OO0.OooO00o.OooOo0O, printWriter, false);
                    printWriter.close();
                }
                this.OooO0Oo.add(oooO00oOooO0O0);
                i++;
            }
        } else {
            this.OooO0Oo = null;
        }
        this.OooO.set(c0258OooO0oO.OooOo0O);
        String str3 = c0258OooO0oO.OooOo0o;
        if (str3 != null) {
            Fragment fragmentO00Ooo = o00Ooo(str3);
            this.OooOoO0 = fragmentO00Ooo;
            OoooO(fragmentO00Ooo);
        }
        ArrayList<String> arrayList2 = c0258OooO0oO.OooOo;
        if (arrayList2 != null) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                this.OooOO0.put(arrayList2.get(i2), c0258OooO0oO.OooOoO0.get(i2));
            }
        }
        this.Oooo00O = new ArrayDeque<>(c0258OooO0oO.OooOoO);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1485da
    @Deprecated
    public androidx.fragment.app.OooOO0 o000OoO() {
        return OooOo0();
    }

    public Parcelable o000OoOo() {
        if (this.OooOo0O instanceof InterfaceC1909jo) {
            o000o0oO(new IllegalStateException("You cannot use saveAllState when your FragmentHostCallback implements SavedStateRegistryOwner."));
        }
        Bundle bundleO0000o0 = o0000o0();
        if (bundleO0000o0.isEmpty()) {
            return null;
        }
        return bundleO0000o0;
    }

    public void o000Ooo() {
        Oooooo(new C0249OooOOo(null, -1, 0), false);
    }

    @InterfaceC1485da
    /* JADX INFO: renamed from: o000Ooo0, reason: merged with bridge method [inline-methods] */
    public Bundle o0000o0() {
        androidx.fragment.app.OooO0O0[] oooO0O0Arr;
        int size;
        Bundle bundle = new Bundle();
        o0ooOoO();
        Oooooo0();
        Ooooooo(true);
        this.Oooo0 = true;
        this.Oooo.OooOo00(true);
        ArrayList<String> arrayListOooOoO = this.OooO0OO.OooOoO();
        ArrayList<C4210oo0O0OO0> arrayListOooOOO = this.OooO0OO.OooOOO();
        if (arrayListOooOOO.isEmpty()) {
            o0000O(2);
        } else {
            ArrayList<String> arrayListOooOoOO = this.OooO0OO.OooOoOO();
            ArrayList<androidx.fragment.app.OooO00o> arrayList = this.OooO0Oo;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                oooO0O0Arr = null;
            } else {
                oooO0O0Arr = new androidx.fragment.app.OooO0O0[size];
                for (int i = 0; i < size; i++) {
                    oooO0O0Arr[i] = new androidx.fragment.app.OooO0O0(this.OooO0Oo.get(i));
                    if (o0000O(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("saveAllState: adding back stack #");
                        sb.append(i);
                        sb.append(": ");
                        sb.append(this.OooO0Oo.get(i));
                    }
                }
            }
            C0258OooO0oO c0258OooO0oO = new C0258OooO0oO();
            c0258OooO0oO.OooOOoo = arrayListOooOoO;
            c0258OooO0oO.OooOo00 = arrayListOooOoOO;
            c0258OooO0oO.OooOo0 = oooO0O0Arr;
            c0258OooO0oO.OooOo0O = this.OooO.get();
            Fragment fragment = this.OooOoO0;
            if (fragment != null) {
                c0258OooO0oO.OooOo0o = fragment.OooOo;
            }
            c0258OooO0oO.OooOo.addAll(this.OooOO0.keySet());
            c0258OooO0oO.OooOoO0.addAll(this.OooOO0.values());
            c0258OooO0oO.OooOoO = new ArrayList<>(this.Oooo00O);
            bundle.putParcelable("state", c0258OooO0oO);
            for (String str : this.OooOO0O.keySet()) {
                bundle.putBundle(OoooOO0 + str, this.OooOO0O.get(str));
            }
            for (C4210oo0O0OO0 c4210oo0O0OO0 : arrayListOooOOO) {
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", c4210oo0O0OO0);
                bundle.putBundle(OoooOOO + c4210oo0O0OO0.OooOo00, bundle2);
            }
        }
        return bundle;
    }

    public void o000OooO(@InterfaceC1485da String str) {
        Oooooo(new OooOo00(str), false);
    }

    public boolean o000Oooo(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2, @InterfaceC1485da String str) {
        StringBuilder sb;
        Object next;
        int i;
        int iO00o0O = o00o0O(str, -1, true);
        if (iO00o0O < 0) {
            return false;
        }
        for (int i2 = iO00o0O; i2 < this.OooO0Oo.size(); i2++) {
            androidx.fragment.app.OooO00o oooO00o = this.OooO0Oo.get(i2);
            if (!oooO00o.OooOOo) {
                o000o0oO(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + oooO00o + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i3 = iO00o0O; i3 < this.OooO0Oo.size(); i3++) {
            androidx.fragment.app.OooO00o oooO00o2 = this.OooO0Oo.get(i3);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (androidx.fragment.app.OooOO0.OooO00o oooO00o3 : oooO00o2.OooO0OO) {
                Fragment fragment = oooO00o3.OooO0O0;
                if (fragment != null) {
                    if (!oooO00o3.OooO0OO || (i = oooO00o3.OooO00o) == 1 || i == 2 || i == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i4 = oooO00o3.OooO00o;
                    if (i4 == 1 || i4 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                if (hashSet2.size() == 1) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(" ");
                    next = hashSet2.iterator().next();
                    sb = sb3;
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("s ");
                    next = hashSet2;
                    sb = sb4;
                }
                sb.append(next);
                sb2.append(sb.toString());
                sb2.append(" in ");
                sb2.append(oooO00o2);
                sb2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                o000o0oO(new IllegalArgumentException(sb2.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.OoooOO0) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append("saveBackStack(\"");
                sb5.append(str);
                sb5.append("\") must not contain retained fragments. Found ");
                sb5.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb5.append("fragment ");
                sb5.append(fragment2);
                o000o0oO(new IllegalArgumentException(sb5.toString()));
            }
            for (Fragment fragment3 : fragment2.Oooo0oO.o0OO00O()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Fragment) it.next()).OooOo);
        }
        ArrayList arrayList4 = new ArrayList(this.OooO0Oo.size() - iO00o0O);
        for (int i5 = iO00o0O; i5 < this.OooO0Oo.size(); i5++) {
            arrayList4.add(null);
        }
        C2666o0O0oOO c2666o0O0oOO = new C2666o0O0oOO(arrayList3, arrayList4);
        for (int size = this.OooO0Oo.size() - 1; size >= iO00o0O; size--) {
            androidx.fragment.app.OooO00o oooO00oRemove = this.OooO0Oo.remove(size);
            androidx.fragment.app.OooO00o oooO00o4 = new androidx.fragment.app.OooO00o(oooO00oRemove);
            oooO00o4.o000oOoO();
            arrayList4.set(size - iO00o0O, new androidx.fragment.app.OooO0O0(oooO00o4));
            oooO00oRemove.OoooO00 = true;
            arrayList.add(oooO00oRemove);
            arrayList2.add(Boolean.TRUE);
        }
        this.OooOO0.put(str, c2666o0O0oOO);
        return true;
    }

    public void o000o00() {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO00o.size() == 1) {
                    this.OooOo0O.OooOOO().removeCallbacks(this.OoooO0);
                    this.OooOo0O.OooOOO().post(this.OoooO0);
                    o000oOoo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC0711Ka
    public Fragment.OooOOO o000o000(@InterfaceC1485da Fragment fragment) {
        C0259OooO0oo c0259OooO0ooOooOOOO = this.OooO0OO.OooOOOO(fragment.OooOo);
        if (c0259OooO0ooOooOOOO == null || !c0259OooO0ooOooOOOO.OooOO0O().equals(fragment)) {
            o000o0oO(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return c0259OooO0ooOooOOOO.OooOOo();
    }

    public void o000o00O(@InterfaceC1485da Fragment fragment, boolean z) {
        ViewGroup viewGroupO000000o = o000000o(fragment);
        if (viewGroupO000000o == null || !(viewGroupO000000o instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupO000000o).setDrawDisappearingViewsLast(!z);
    }

    public void o000o00o(@InterfaceC1485da C0257OooO0o0 c0257OooO0o0) {
        this.OooOoO = c0257OooO0o0;
    }

    public void o000o0O(@InterfaceC1485da InterfaceC5132ru interfaceC5132ru) {
        this.OooOoo0 = interfaceC5132ru;
    }

    public void o000o0O0(@InterfaceC0711Ka Fragment fragment) {
        if (fragment == null || (fragment.equals(o00Ooo(fragment.OooOo)) && (fragment.Oooo0o == null || fragment.Oooo0o0 == this))) {
            Fragment fragment2 = this.OooOoO0;
            this.OooOoO0 = fragment;
            OoooO(fragment2);
            OoooO(this.OooOoO0);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public void o000o0OO(@InterfaceC0711Ka C4213oo0O0Oo0.OooO0OO oooO0OO) {
        this.OoooO00 = oooO0OO;
    }

    public final void o000o0Oo(@InterfaceC1485da Fragment fragment) {
        ViewGroup viewGroupO000000o = o000000o(fragment);
        if (viewGroupO000000o == null || fragment.OooOo0() + fragment.OooOoO0() + fragment.Oooo0oo() + fragment.Oooo() <= 0) {
            return;
        }
        if (viewGroupO000000o.getTag(C2066lj.OooO0OO.OooO0OO) == null) {
            viewGroupO000000o.setTag(C2066lj.OooO0OO.OooO0OO, fragment);
        }
        ((Fragment) viewGroupO000000o.getTag(C2066lj.OooO0OO.OooO0OO)).o000oo0O(fragment.Oooo0oO());
    }

    public final void o000o0o() {
        Iterator<C0259OooO0oo> it = this.OooO0OO.OooOO0o().iterator();
        while (it.hasNext()) {
            o000O0o(it.next());
        }
    }

    public void o000o0o0(@InterfaceC1485da Fragment fragment) {
        if (o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("show: ");
            sb.append(fragment);
        }
        if (fragment.OoooO0O) {
            fragment.OoooO0O = false;
            fragment.OooooOo = !fragment.OooooOo;
        }
    }

    public final void o000o0oO(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new C3781oOo00O00("FragmentManager"));
        AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.OooOo0O;
        try {
            if (abstractC4196oo0O000o != null) {
                abstractC4196oo0O000o.OooOOOO(C4316oo0o0OO0.OooO00o.OooOo0O, null, printWriter, new String[0]);
            } else {
                OooooOO(C4316oo0o0OO0.OooO00o.OooOo0O, null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    public void o000o0oo(@InterfaceC1485da OooOOO0 oooOOO0) {
        this.OooOOO.OooOOOo(oooOOO0);
    }

    public void o000oOoO(boolean z, boolean z2) {
        if (z2 && (this.OooOo0O instanceof InterfaceC1118Vb)) {
            o000o0oO(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.OooO0OO.OooOOOo()) {
            if (fragment != null) {
                fragment.o000OO0O(z);
                if (z2) {
                    fragment.Oooo0oO.o000oOoO(z, true);
                }
            }
        }
    }

    public final void o000oOoo() {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO00o.isEmpty()) {
                    this.OooO0oo.OooOO0(o0O0O00() > 0 && o0000Oo0(this.OooOo));
                } else {
                    this.OooO0oo.OooOO0(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o00O0O(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2, int i, int i2) {
        boolean z = arrayList.get(i).OooOOo;
        ArrayList<Fragment> arrayList3 = this.Oooo0oo;
        if (arrayList3 == null) {
            this.Oooo0oo = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.Oooo0oo.addAll(this.OooO0OO.OooOOOo());
        Fragment fragmentO00000oO = o00000oO();
        boolean z2 = false;
        for (int i3 = i; i3 < i2; i3++) {
            androidx.fragment.app.OooO00o oooO00o = arrayList.get(i3);
            fragmentO00000oO = !arrayList2.get(i3).booleanValue() ? oooO00o.Ooooo00(this.Oooo0oo, fragmentO00000oO) : oooO00o.OooooO0(this.Oooo0oo, fragmentO00000oO);
            z2 = z2 || oooO00o.OooO;
        }
        this.Oooo0oo.clear();
        if (!z && this.OooOo0 >= 1) {
            for (int i4 = i; i4 < i2; i4++) {
                Iterator<androidx.fragment.app.OooOO0.OooO00o> it = arrayList.get(i4).OooO0OO.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().OooO0O0;
                    if (fragment != null && fragment.Oooo0o0 != null) {
                        this.OooO0OO.OooOOoo(OooOooO(fragment));
                    }
                }
            }
        }
        ooOO(arrayList, arrayList2, i, i2);
        boolean zBooleanValue = arrayList2.get(i2 - 1).booleanValue();
        for (int i5 = i; i5 < i2; i5++) {
            androidx.fragment.app.OooO00o oooO00o2 = arrayList.get(i5);
            if (zBooleanValue) {
                for (int size = oooO00o2.OooO0OO.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = oooO00o2.OooO0OO.get(size).OooO0O0;
                    if (fragment2 != null) {
                        OooOooO(fragment2).OooOOO0();
                    }
                }
            } else {
                Iterator<androidx.fragment.app.OooOO0.OooO00o> it2 = oooO00o2.OooO0OO.iterator();
                while (it2.hasNext()) {
                    Fragment fragment3 = it2.next().OooO0O0;
                    if (fragment3 != null) {
                        OooOooO(fragment3).OooOOO0();
                    }
                }
            }
        }
        o0000ooO(this.OooOo0, true);
        for (androidx.fragment.app.OooOO0O oooOO0O : OooOoo(arrayList, i, i2)) {
            oooOO0O.OooOOo(zBooleanValue);
            oooOO0O.OooOOOo();
            oooOO0O.OooO0oO();
        }
        while (i < i2) {
            androidx.fragment.app.OooO00o oooO00o3 = arrayList.get(i);
            if (arrayList2.get(i).booleanValue() && oooO00o3.Oooo >= 0) {
                oooO00o3.Oooo = -1;
            }
            oooO00o3.Ooooo0o();
            i++;
        }
        if (z2) {
            o000OOO();
        }
    }

    public boolean o00Oo0() {
        boolean zOoooooo = Ooooooo(true);
        o0ooOoO();
        return zOoooooo;
    }

    @InterfaceC0711Ka
    public Fragment o00Ooo(@InterfaceC1485da String str) {
        return this.OooO0OO.OooO0o(str);
    }

    public final int o00o0O(@InterfaceC0711Ka String str, int i, boolean z) {
        ArrayList<androidx.fragment.app.OooO00o> arrayList = this.OooO0Oo;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i < 0) {
            if (z) {
                return 0;
            }
            return this.OooO0Oo.size() - 1;
        }
        int size = this.OooO0Oo.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.OooO00o oooO00o = this.OooO0Oo.get(size);
            if ((str != null && str.equals(oooO00o.getName())) || (i >= 0 && i == oooO00o.Oooo)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.OooO0Oo.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.OooO00o oooO00o2 = this.OooO0Oo.get(size - 1);
            if ((str == null || !str.equals(oooO00o2.getName())) && (i < 0 || i != oooO00o2.Oooo)) {
                return size;
            }
            size--;
        }
        return size;
    }

    public Fragment o00oO0O(@InterfaceC1485da String str) {
        return this.OooO0OO.OooO(str);
    }

    @InterfaceC0711Ka
    public Fragment o00oO0o(@InterfaceC0711Ka String str) {
        return this.OooO0OO.OooO0oo(str);
    }

    public int o0O0O00() {
        ArrayList<androidx.fragment.app.OooO00o> arrayList = this.OooO0Oo;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @InterfaceC1485da
    public List<Fragment> o0OO00O() {
        return this.OooO0OO.OooOOO0();
    }

    public final boolean o0OOO0o(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2) {
        synchronized (this.OooO00o) {
            if (this.OooO00o.isEmpty()) {
                return false;
            }
            try {
                int size = this.OooO00o.size();
                boolean zOooO0O0 = false;
                for (int i = 0; i < size; i++) {
                    zOooO0O0 |= this.OooO00o.get(i).OooO0O0(arrayList, arrayList2);
                }
                this.OooO00o.clear();
                this.OooOo0O.OooOOO().removeCallbacks(this.OoooO0);
                return zOooO0O0;
            } catch (Throwable th) {
                this.OooO00o.clear();
                this.OooOo0O.OooOOO().removeCallbacks(this.OoooO0);
                throw th;
            }
        }
    }

    public int o0Oo0oo() {
        return this.OooO0OO.OooOO0O();
    }

    public final void o0OoO0o(@InterfaceC1485da ArrayList<androidx.fragment.app.OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).OooOOo) {
                if (i2 != i) {
                    o00O0O(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).OooOOo) {
                        i2++;
                    }
                }
                o00O0O(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            o00O0O(arrayList, arrayList2, i2, size);
        }
    }

    public void o0OoOo0(@InterfaceC1485da InterfaceC0250OooOOo0 interfaceC0250OooOOo0, boolean z) {
        if (z && (this.OooOo0O == null || this.Oooo0OO)) {
            return;
        }
        OoooooO(z);
        if (interfaceC0250OooOOo0.OooO0O0(this.Oooo0o, this.Oooo0oO)) {
            this.OooO0O0 = true;
            try {
                o0OoO0o(this.Oooo0o, this.Oooo0oO);
                OooOo();
            } catch (Throwable th) {
                OooOo();
                throw th;
            }
        }
        o000oOoo();
        OooooO0();
        this.OooO0OO.OooO0O0();
    }

    public final void o0ooOoO() {
        Iterator<androidx.fragment.app.OooOO0O> it = OooOoo0().iterator();
        while (it.hasNext()) {
            it.next().OooOO0O();
        }
    }

    @InterfaceC0711Ka
    public Fragment oo000o(@InterfaceC4558ooOOOoO int i) {
        return this.OooO0OO.OooO0oO(i);
    }

    @InterfaceC1485da
    public OooOO0 oo0o0Oo(int i) {
        return this.OooO0Oo.get(i);
    }

    public void oooo00o(@InterfaceC1485da Fragment fragment, @InterfaceC1485da AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        if (fragment.equals(o00Ooo(fragment.OooOo)) && (fragment.Oooo0o == null || fragment.Oooo0o0 == this)) {
            fragment.Ooooooo = oooO0O0;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    @InterfaceC1485da
    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.OooOo;
        if (fragment == null) {
            AbstractC4196oo0O000o<?> abstractC4196oo0O000o = this.OooOo0O;
            if (abstractC4196oo0O000o != null) {
                sb.append(abstractC4196oo0O000o.getClass().getSimpleName());
                sb.append("{");
                obj = this.OooOo0O;
            } else {
                sb.append("null");
            }
            sb.append("}}");
            return sb.toString();
        }
        sb.append(fragment.getClass().getSimpleName());
        sb.append("{");
        obj = this.OooOo;
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }
}
