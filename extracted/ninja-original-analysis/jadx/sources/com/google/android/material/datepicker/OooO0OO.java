package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.app.framework.utils.ShellUtils;
import com.google.android.material.textfield.TextInputLayout;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C3430oO0oo0O;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.KC;
import com.ninja.engine.Qy;
import com.ninja.engine.WE;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class OooO0OO extends Qy {

    @InterfaceC1485da
    public final TextInputLayout OooOOoo;
    public final Runnable OooOo;
    public final DateFormat OooOo0;
    public final String OooOo00;
    public final OooO00o OooOo0O;
    public final String OooOo0o;
    public int OooOoO = 0;
    public Runnable OooOoO0;

    public OooO0OO(final String str, DateFormat dateFormat, @InterfaceC1485da TextInputLayout textInputLayout, OooO00o oooO00o) {
        this.OooOo00 = str;
        this.OooOo0 = dateFormat;
        this.OooOOoo = textInputLayout;
        this.OooOo0O = oooO00o;
        this.OooOo0o = textInputLayout.getContext().getString(C1293ak.OooOOO0.o000O00);
        this.OooOo = new Runnable() { // from class: com.ninja.engine.oO0oOoo0
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooO0o0(str);
            }
        };
    }

    public final String OooO(String str) {
        return str.replace(' ', KC.OooO0oO);
    }

    public final Runnable OooO0OO(final long j) {
        return new Runnable() { // from class: com.ninja.engine.oO0oOoo
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooO0Oo(j);
            }
        };
    }

    public final /* synthetic */ void OooO0Oo(long j) {
        this.OooOOoo.setError(String.format(this.OooOo0o, OooO(C3430oO0oo0O.OooO0OO(j))));
        OooO0o();
    }

    public void OooO0o() {
    }

    public final /* synthetic */ void OooO0o0(String str) {
        TextInputLayout textInputLayout = this.OooOOoo;
        DateFormat dateFormat = this.OooOo0;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(C1293ak.OooOOO0.o000O000) + ShellUtils.COMMAND_LINE_END + String.format(context.getString(C1293ak.OooOOO0.o000O0o), OooO(str)) + ShellUtils.COMMAND_LINE_END + String.format(context.getString(C1293ak.OooOOO0.o000OoO), OooO(dateFormat.format(new Date(WE.OooOo0O().getTimeInMillis())))));
        OooO0o();
    }

    public abstract void OooO0oO(@InterfaceC0711Ka Long l);

    public void OooO0oo(View view, Runnable runnable) {
        view.post(runnable);
    }

    @Override // com.ninja.engine.Qy, android.text.TextWatcher
    public void afterTextChanged(@InterfaceC1485da Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.OooOo00.length() && editable.length() >= this.OooOoO) {
            char cCharAt = this.OooOo00.charAt(editable.length());
            if (Character.isLetterOrDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.ninja.engine.Qy, android.text.TextWatcher
    public void beforeTextChanged(@InterfaceC1485da CharSequence charSequence, int i, int i2, int i3) {
        this.OooOoO = charSequence.length();
    }

    @Override // com.ninja.engine.Qy, android.text.TextWatcher
    public void onTextChanged(@InterfaceC1485da CharSequence charSequence, int i, int i2, int i3) {
        this.OooOOoo.removeCallbacks(this.OooOo);
        this.OooOOoo.removeCallbacks(this.OooOoO0);
        this.OooOOoo.setError(null);
        OooO0oO(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.OooOo00.length()) {
            return;
        }
        try {
            Date date = this.OooOo0.parse(charSequence.toString());
            this.OooOOoo.setError(null);
            long time = date.getTime();
            if (this.OooOo0O.OooOO0o().OooOOo0(time) && this.OooOo0O.OooOooo(time)) {
                OooO0oO(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableOooO0OO = OooO0OO(time);
            this.OooOoO0 = runnableOooO0OO;
            OooO0oo(this.OooOOoo, runnableOooO0OO);
        } catch (ParseException unused) {
            OooO0oo(this.OooOOoo, this.OooOo);
        }
    }
}
