package com.ninja.engine;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.android.material.timepicker.ChipTextInputComboView;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ninja.engine.Cq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0507Cq extends Fragment {
    public long o000000 = 0;
    public Timer o000000O;
    public static final String[] o000000o = {"English", "Arabic", "Turkish", "Chinese", "Russian", "Hindi", "Kurdish"};
    public static final String[] o00000 = {"English", "العربية", "Türkçe", "中文", "Русский", "हिन्दी", "Kurdî"};

    /* JADX INFO: renamed from: com.ninja.engine.Cq$OooO00o */
    public class OooO00o extends TimerTask {
        public final /* synthetic */ TextView OooOOoo;
        public final /* synthetic */ TextView OooOo;
        public final /* synthetic */ TextView OooOo0;
        public final /* synthetic */ TextView OooOo00;
        public final /* synthetic */ TextView OooOo0O;
        public final /* synthetic */ ActivityManager OooOo0o;

        public OooO00o(TextView textView, TextView textView2, TextView textView3, TextView textView4, ActivityManager activityManager, TextView textView5) {
            this.OooOOoo = textView;
            this.OooOo00 = textView2;
            this.OooOo0 = textView3;
            this.OooOo0O = textView4;
            this.OooOo0o = activityManager;
            this.OooOo = textView5;
        }

        public final /* synthetic */ void OooO0O0(TextView textView, TextView textView2, TextView textView3, TextView textView4, ActivityManager activityManager, TextView textView5) {
            String strValueOf;
            String strValueOf2;
            String strValueOf3;
            String strValueOf4;
            if (C0507Cq.this.OooOO0O() == null) {
                return;
            }
            long j = C0507Cq.this.o000000 - Long.parseLong(String.valueOf(System.currentTimeMillis()).substring(0, String.valueOf(System.currentTimeMillis()).length() - 3));
            float f = j;
            long jAbs = (long) Math.abs(Math.floor(f / 86400.0f));
            long jAbs2 = (long) Math.abs(Math.floor((f / 3600.0f) % 24.0f));
            long jAbs3 = (long) Math.abs(Math.floor((f / 60.0f) % 60.0f));
            long jAbs4 = (long) Math.abs(Math.floor(j % 60));
            if (jAbs < 10) {
                strValueOf = C1956k9.o0000Ooo + jAbs;
            } else {
                strValueOf = String.valueOf(jAbs);
            }
            textView.setText(strValueOf);
            if (jAbs2 < 10) {
                strValueOf2 = C1956k9.o0000Ooo + jAbs2;
            } else {
                strValueOf2 = String.valueOf(jAbs2);
            }
            textView2.setText(strValueOf2);
            if (jAbs3 < 10) {
                strValueOf3 = C1956k9.o0000Ooo + jAbs3;
            } else {
                strValueOf3 = String.valueOf(jAbs3);
            }
            textView3.setText(strValueOf3);
            if (jAbs4 < 10) {
                strValueOf4 = C1956k9.o0000Ooo + jAbs4;
            } else {
                strValueOf4 = String.valueOf(jAbs4);
            }
            textView4.setText(strValueOf4);
            if (textView.getText().equals(ChipTextInputComboView.OooO0O0.OooOo00) && textView2.getText().equals(ChipTextInputComboView.OooO0O0.OooOo00) && textView3.getText().equals(ChipTextInputComboView.OooO0O0.OooOo00) && textView4.getText().equals(ChipTextInputComboView.OooO0O0.OooOo00)) {
                activityManager.killBackgroundProcesses(C4493ooO0oo0o.o000Ooo);
                SharedPreferences sharedPreferences = MainActivity.OooO0O0;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().remove("user-status").apply();
                }
                textView5.setText(C1201Yi.OooOO0.o0000o0O);
                textView5.setTextColor(-44462);
                C0507Cq.this.o000Oo0o().recreate();
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C0507Cq.this.OooOO0O() == null) {
                return;
            }
            ActivityC4194oo0O0000 activityC4194oo0O0000O000Oo0o = C0507Cq.this.o000Oo0o();
            final TextView textView = this.OooOOoo;
            final TextView textView2 = this.OooOo00;
            final TextView textView3 = this.OooOo0;
            final TextView textView4 = this.OooOo0O;
            final ActivityManager activityManager = this.OooOo0o;
            final TextView textView5 = this.OooOo;
            activityC4194oo0O0000O000Oo0o.runOnUiThread(new Runnable() { // from class: com.ninja.engine.Bq
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0O0(textView, textView2, textView3, textView4, activityManager, textView5);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o00O00oO(View view) {
        o00O0O00();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oo00o(View view) {
        try {
            SharedPreferences sharedPreferences = MainActivity.OooO0O0;
            if (sharedPreferences != null) {
                sharedPreferences.edit().clear().apply();
            }
            Timer timer = this.o000000O;
            if (timer != null) {
                timer.cancel();
            }
            Intent launchIntentForPackage = o000Oo0o().getPackageManager().getLaunchIntentForPackage(o000Oo0o().getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(335544320);
                o00O0000(launchIntentForPackage);
                o000Oo0o().finish();
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC0711Ka
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        int i = 0;
        View viewInflate = layoutInflater.inflate(C1201Yi.C1204OooO0oO.OooOOo, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o0000OoO);
        TextView textView2 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o0000Oo);
        Button button = (Button) viewInflate.findViewById(C1201Yi.OooO0o.OooOOO);
        View viewFindViewById = viewInflate.findViewById(C1201Yi.OooO0o.o0000OOo);
        TextView textView3 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o0000Oo0);
        TextView textView4 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000O0O);
        TextView textView5 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000Oo0);
        TextView textView6 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000O00);
        TextView textView7 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000O00O);
        String strOooO0O0 = oO000000.OooO0O0(o000Oo0o());
        int i2 = 0;
        while (true) {
            String[] strArr = o000000o;
            if (i2 >= strArr.length) {
                break;
            }
            if (strArr[i2].equals(strOooO0O0)) {
                i = i2;
                break;
            }
            i2++;
        }
        textView3.setText(o00000[i]);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.yq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.o00O00oO(view);
            }
        });
        try {
            SharedPreferences sharedPreferences = MainActivity.OooO0O0;
            if (sharedPreferences != null) {
                textView.setText(sharedPreferences.getString("username-activation", "—"));
            }
        } catch (Exception unused) {
        }
        if (OooOOo0() != null) {
            this.o000000 = OooOOo0().getLong("remaining-time", 0L);
        }
        ActivityManager activityManager = (ActivityManager) o000Oo0o().getSystemService(androidx.appcompat.widget.OooO0O0.OooOOo);
        Timer timer = new Timer();
        this.o000000O = timer;
        timer.scheduleAtFixedRate(new OooO00o(textView4, textView5, textView6, textView7, activityManager, textView2), 0L, 1000L);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.zq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.oo00o(view);
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void o00000oo() {
        super.o00000oo();
        Timer timer = this.o000000O;
        if (timer != null) {
            timer.cancel();
            this.o000000O = null;
        }
    }

    public final /* synthetic */ void o00O0(androidx.appcompat.app.OooO00o oooO00o, String str, String str2, View view) {
        oooO00o.dismiss();
        if (str.equals(str2)) {
            return;
        }
        o00O00o(str);
    }

    public final void o00O00o(String str) {
        oO000000.OooO0o0(o000Oo0o(), str);
        Timer timer = this.o000000O;
        if (timer != null) {
            timer.cancel();
        }
        o000Oo0o().finish();
        o00O0000(o000Oo0o().getPackageManager().getLaunchIntentForPackage(o000Oo0o().getPackageName()));
    }

    public final void o00O0O00() {
        View viewInflate = LayoutInflater.from(o000Oo0o()).inflate(C1201Yi.C1204OooO0oO.OooO0o, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C1201Yi.OooO0o.o000oOoO);
        final String strOooO0O0 = oO000000.OooO0O0(o000Oo0o());
        final androidx.appcompat.app.OooO00o OooO00o2 = new androidx.appcompat.app.OooO00o.C0001OooO00o(o000Oo0o()).Oooo0o(viewInflate).OooO0Oo(true).OooO00o();
        if (OooO00o2.getWindow() != null) {
            OooO00o2.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(o000Oo0o());
        int i = 0;
        while (true) {
            String[] strArr = o000000o;
            if (i >= strArr.length) {
                break;
            }
            View viewInflate2 = layoutInflaterFrom.inflate(C1201Yi.C1204OooO0oO.OooOo0, (ViewGroup) linearLayout, false);
            TextView textView = (TextView) viewInflate2.findViewById(C1201Yi.OooO0o.OoooOO0);
            TextView textView2 = (TextView) viewInflate2.findViewById(C1201Yi.OooO0o.OoooO);
            ImageView imageView = (ImageView) viewInflate2.findViewById(C1201Yi.OooO0o.OoooO0O);
            String[] strArr2 = o00000;
            textView.setText(strArr2[i]);
            boolean zEquals = strArr2[i].equals(strArr[i]);
            int i2 = 8;
            if (zEquals) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(strArr[i]);
            }
            if (strArr[i].equals(strOooO0O0)) {
                i2 = 0;
            }
            imageView.setVisibility(i2);
            final String str = strArr[i];
            viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.Aq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.o00O0(OooO00o2, str, strOooO0O0, view);
                }
            });
            linearLayout.addView(viewInflate2);
            i++;
        }
        OooO00o2.show();
        if (OooO00o2.getWindow() != null) {
            OooO00o2.getWindow().setLayout((int) (OoooO0O().getDisplayMetrics().widthPixels * 0.86f), -2);
        }
    }
}
