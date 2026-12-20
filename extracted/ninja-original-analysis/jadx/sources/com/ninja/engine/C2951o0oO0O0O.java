package com.ninja.engine;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: com.ninja.engine.o0oO0O0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2951o0oO0O0O extends Fragment {
    public static final int o0000 = 16711682;
    public static final int o00000oo = 16711681;
    public static final int o0000O00 = 16711683;
    public ListAdapter o00000;
    public final Handler o000000 = new Handler();
    public final Runnable o000000O = new OooO00o();
    public final AdapterView.OnItemClickListener o000000o = new OooO0O0();
    public View o00000O;
    public ListView o00000O0;
    public TextView o00000OO;
    public View o00000Oo;
    public View o00000o0;
    public boolean o00000oO;
    public CharSequence o0000Ooo;

    /* JADX INFO: renamed from: com.ninja.engine.o0oO0O0O$OooO00o */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListView listView = C2951o0oO0O0O.this.o00000O0;
            listView.focusableViewAvailable(listView);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oO0O0O$OooO0O0 */
    public class OooO0O0 implements AdapterView.OnItemClickListener {
        public OooO0O0() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C2951o0oO0O0O.this.o00O00oO((ListView) adapterView, view, i, j);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC0711Ka
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        Context contextO000OoOO = o000OoOO();
        FrameLayout frameLayout = new FrameLayout(contextO000OoOO);
        LinearLayout linearLayout = new LinearLayout(contextO000OoOO);
        linearLayout.setId(o0000);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextO000OoOO, null, android.R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextO000OoOO);
        frameLayout2.setId(o0000O00);
        TextView textView = new TextView(contextO000OoOO);
        textView.setId(o00000oo);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextO000OoOO);
        listView.setId(android.R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void o00000oo() {
        this.o000000.removeCallbacks(this.o000000O);
        this.o00000O0 = null;
        this.o00000oO = false;
        this.o00000o0 = null;
        this.o00000Oo = null;
        this.o00000O = null;
        this.o00000OO = null;
        super.o00000oo();
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000o0o(@InterfaceC1485da View view, @InterfaceC0711Ka Bundle bundle) {
        super.o0000o0o(view, bundle);
        oOO00O();
    }

    public void o00O0(@InterfaceC0711Ka CharSequence charSequence) {
        oOO00O();
        TextView textView = this.o00000OO;
        if (textView == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        textView.setText(charSequence);
        if (this.o0000Ooo == null) {
            this.o00000O0.setEmptyView(this.o00000OO);
        }
        this.o0000Ooo = charSequence;
    }

    @InterfaceC0711Ka
    public ListAdapter o00O00OO() {
        return this.o00000;
    }

    @InterfaceC1485da
    public ListView o00O00Oo() {
        oOO00O();
        return this.o00000O0;
    }

    public int o00O00o() {
        oOO00O();
        return this.o00000O0.getSelectedItemPosition();
    }

    public long o00O00o0() {
        oOO00O();
        return this.o00000O0.getSelectedItemId();
    }

    public void o00O0O0(boolean z) {
        o00O0O0O(z, true);
    }

    public void o00O0O00(@InterfaceC0711Ka ListAdapter listAdapter) {
        boolean z = this.o00000 != null;
        this.o00000 = listAdapter;
        ListView listView = this.o00000O0;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.o00000oO || z) {
                return;
            }
            o00O0O0O(true, o000Oooo().getWindowToken() != null);
        }
    }

    public final void o00O0O0O(boolean z, boolean z2) {
        oOO00O();
        View view = this.o00000Oo;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.o00000oO == z) {
            return;
        }
        this.o00000oO = z;
        if (z) {
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(OooOOoo(), android.R.anim.fade_out));
                this.o00000o0.startAnimation(AnimationUtils.loadAnimation(OooOOoo(), android.R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.o00000o0.clearAnimation();
            }
            this.o00000Oo.setVisibility(8);
            this.o00000o0.setVisibility(0);
            return;
        }
        if (z2) {
            view.startAnimation(AnimationUtils.loadAnimation(OooOOoo(), android.R.anim.fade_in));
            this.o00000o0.startAnimation(AnimationUtils.loadAnimation(OooOOoo(), android.R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.o00000o0.clearAnimation();
        }
        this.o00000Oo.setVisibility(0);
        this.o00000o0.setVisibility(8);
    }

    public void o00O0O0o(boolean z) {
        o00O0O0O(z, false);
    }

    public void o00O0OO0(int i) {
        oOO00O();
        this.o00000O0.setSelection(i);
    }

    public final void oOO00O() {
        if (this.o00000O0 != null) {
            return;
        }
        View viewOooooo = Oooooo();
        if (viewOooooo == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (viewOooooo instanceof ListView) {
            this.o00000O0 = (ListView) viewOooooo;
        } else {
            TextView textView = (TextView) viewOooooo.findViewById(o00000oo);
            this.o00000OO = textView;
            if (textView == null) {
                this.o00000O = viewOooooo.findViewById(android.R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.o00000Oo = viewOooooo.findViewById(o0000);
            this.o00000o0 = viewOooooo.findViewById(o0000O00);
            View viewFindViewById = viewOooooo.findViewById(android.R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ListView listView = (ListView) viewFindViewById;
            this.o00000O0 = listView;
            View view = this.o00000O;
            if (view == null) {
                CharSequence charSequence = this.o0000Ooo;
                if (charSequence != null) {
                    this.o00000OO.setText(charSequence);
                    listView = this.o00000O0;
                    view = this.o00000OO;
                    listView.setEmptyView(view);
                }
            } else {
                listView.setEmptyView(view);
            }
        }
        this.o00000oO = true;
        this.o00000O0.setOnItemClickListener(this.o000000o);
        ListAdapter listAdapter = this.o00000;
        if (listAdapter != null) {
            this.o00000 = null;
            o00O0O00(listAdapter);
        } else if (this.o00000Oo != null) {
            o00O0O0O(false, false);
        }
        this.o000000.post(this.o000000O);
    }

    @InterfaceC1485da
    public final ListAdapter oo00o() {
        ListAdapter listAdapterO00O00OO = o00O00OO();
        if (listAdapterO00O00OO != null) {
            return listAdapterO00O00OO;
        }
        throw new IllegalStateException("ListFragment " + this + " does not have a ListAdapter.");
    }

    public void o00O00oO(@InterfaceC1485da ListView listView, @InterfaceC1485da View view, int i, long j) {
    }
}
