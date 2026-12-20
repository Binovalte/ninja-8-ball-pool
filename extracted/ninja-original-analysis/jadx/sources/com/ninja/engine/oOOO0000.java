package com.ninja.engine;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.textfield.TextInputEditText;
import com.ninja.engine.encryption.EncryptorInstance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class oOOO0000 extends Fragment {
    public static long o00000 = 0;
    public static long o000000o = 0;
    public static final long o00000O0 = 5500;
    public boolean o000000 = false;
    public String o000000O = null;

    public class OooO00o implements InterfaceC1008Rl<Drawable> {
        public final /* synthetic */ ImageView OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oOOO0000$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0108OooO00o extends InterfaceC2679o0O0ooO.OooO00o {
            public final /* synthetic */ C4953pI OooO0O0;

            public C0108OooO00o(C4953pI c4953pI) {
                this.OooO0O0 = c4953pI;
            }

            @Override // com.ninja.engine.InterfaceC2679o0O0ooO.OooO00o
            public void OooO0O0(Drawable drawable) {
                ImageView imageView = OooO00o.this.OooOOoo;
                final C4953pI c4953pI = this.OooO0O0;
                imageView.postDelayed(new Runnable() { // from class: com.ninja.engine.OOOO000
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.OooOOoo.OooO0o0(c4953pI);
                    }
                }, oOOO0000.o00000O0);
            }

            public final /* synthetic */ void OooO0o0(C4953pI c4953pI) {
                if (oOOO0000.this.o00o0O() && c4953pI.isVisible() && !c4953pI.isRunning()) {
                    c4953pI.OooOo0o();
                }
            }
        }

        public OooO00o(ImageView imageView) {
            this.OooOOoo = imageView;
        }

        @Override // com.ninja.engine.InterfaceC1008Rl
        public boolean OooO00o(C4316oo0o0OO0 c4316oo0o0OO0, Object obj, Nx<Drawable> nx, boolean z) {
            return false;
        }

        @Override // com.ninja.engine.InterfaceC1008Rl
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public boolean OooO0Oo(Drawable drawable, Object obj, Nx<Drawable> nx, EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
            if (!(drawable instanceof C4953pI)) {
                return false;
            }
            C4953pI c4953pI = (C4953pI) drawable;
            c4953pI.OooOo0O(1);
            c4953pI.OooO0OO();
            c4953pI.OooO0Oo(new C0108OooO00o(c4953pI));
            return false;
        }
    }

    public class OooO0o extends StringRequest {
        public final /* synthetic */ String OooOOoo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(int i, String str, Response.Listener listener, Response.ErrorListener errorListener, String str2) {
            super(i, str, listener, errorListener);
            this.OooOOoo = str2;
        }

        @Override // com.android.volley.Request
        public Map<String, String> getParams() {
            HashMap map = new HashMap();
            map.put("user-status", "user");
            map.put("token-key", this.OooOOoo);
            return map;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0000$OooO0o0, reason: case insensitive filesystem */
    public class C3560OooO0o0 extends StringRequest {
        public final /* synthetic */ String OooOOoo;
        public final /* synthetic */ String OooOo0;
        public final /* synthetic */ String OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3560OooO0o0(int i, String str, Response.Listener listener, Response.ErrorListener errorListener, String str2, String str3, String str4) {
            super(i, str, listener, errorListener);
            this.OooOOoo = str2;
            this.OooOo00 = str3;
            this.OooOo0 = str4;
        }

        @Override // com.android.volley.Request
        public Map<String, String> getParams() {
            HashMap map = new HashMap();
            map.put("user-status", "user");
            map.put("token-key", this.OooOOoo);
            map.put("username-activation", this.OooOo00);
            map.put("password-activation", this.OooOo0);
            map.put("user-device-id", IT.OooOo0O());
            return map;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0000$OooO0oO, reason: case insensitive filesystem */
    public class C3561OooO0oO extends StringRequest {
        public final /* synthetic */ String OooOOoo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3561OooO0oO(int i, String str, Response.Listener listener, Response.ErrorListener errorListener, String str2) {
            super(i, str, listener, errorListener);
            this.OooOOoo = str2;
        }

        @Override // com.android.volley.Request
        public Map<String, String> getParams() {
            HashMap map = new HashMap();
            map.put("user-status", "guest");
            map.put("token-key", this.OooOOoo);
            return map;
        }
    }

    public static /* synthetic */ void o00O0OoO(boolean[] zArr, TextInputEditText textInputEditText, ImageView imageView, TextInputEditText textInputEditText2, View view) {
        int i;
        zArr[0] = !zArr[0];
        int selectionEnd = textInputEditText.getSelectionEnd();
        if (zArr[0]) {
            textInputEditText.setInputType(145);
            i = C1201Yi.C1203OooO0o0.o000000o;
        } else {
            textInputEditText.setInputType(129);
            i = C1201Yi.C1203OooO0o0.o00000;
        }
        imageView.setImageResource(i);
        textInputEditText.setTypeface(textInputEditText2.getTypeface());
        if (selectionEnd >= 0) {
            textInputEditText.setSelection(selectionEnd);
        }
    }

    public static /* synthetic */ void o00O0Ooo(AccelerateDecelerateInterpolator accelerateDecelerateInterpolator, View view, float f, float f2, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() / 0.5f;
        if (fFloatValue > 1.0f) {
            fFloatValue = 1.0f;
        }
        view.setTranslationX(f + ((f2 - f) * accelerateDecelerateInterpolator.getInterpolation(fFloatValue)));
    }

    public static /* synthetic */ void o00OO0(TextView textView, TextView textView2, VolleyError volleyError) {
        textView.setVisibility(8);
        textView2.setVisibility(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"ClickableViewAccessibility"})
    public View o00000o0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = 0;
        View viewInflate = layoutInflater.inflate(C1201Yi.C1204OooO0oO.OooOOOO, viewGroup, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(C1201Yi.OooO0o.Ooooo00);
        com.bumptech.glide.OooO00o.Oooo00o(this).OooOOOo(Integer.valueOf(C1201Yi.OooO.OooO0O0)).o000O0O0(new OooO00o(imageView)).o000O0Oo(imageView);
        if (MainActivity.OooO0O0 == null) {
            MainActivity.OooO0O0 = o000Oo0o().getSharedPreferences(oO000000.OooO00o, 0);
        }
        try {
            IT.OooOo0o(EncryptorInstance.TextDecryptor(MainActivity.getURL(1)), EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3)));
        } catch (Exception unused) {
        }
        final AppCompatSpinner appCompatSpinner = (AppCompatSpinner) viewInflate.findViewById(C1201Yi.OooO0o.o0000o);
        final TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(C1201Yi.OooO0o.o000OOO);
        final TextInputEditText textInputEditText2 = (TextInputEditText) viewInflate.findViewById(C1201Yi.OooO0o.o0000Ooo);
        final ImageView imageView2 = (ImageView) viewInflate.findViewById(C1201Yi.OooO0o.Oooo0oO);
        final TextView textView = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o0000);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C1201Yi.OooO0o.o00000oo);
        Button button = (Button) viewInflate.findViewById(C1201Yi.OooO0o.OoooOoo);
        View viewFindViewById = viewInflate.findViewById(C1201Yi.OooO0o.OooOO0);
        final ImageView imageView3 = (ImageView) viewInflate.findViewById(C1201Yi.OooO0o.Oooo0oo);
        final ImageView imageView4 = (ImageView) viewInflate.findViewById(C1201Yi.OooO0o.Oooo);
        final ImageView imageView5 = (ImageView) viewInflate.findViewById(C1201Yi.OooO0o.o00000oO);
        final boolean[] zArr = {false};
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.oOo0oo0o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                oOOO0000.o00O0OoO(zArr, textInputEditText2, imageView5, textInputEditText, view);
            }
        });
        final View viewFindViewById2 = viewInflate.findViewById(C1201Yi.OooO0o.OooOo0O);
        final View viewFindViewById3 = viewInflate.findViewById(C1201Yi.OooO0o.OooOo0);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setRotation(0.0f);
            viewFindViewById3.post(new Runnable() { // from class: com.ninja.engine.ooo0ooo
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.o00O0o(viewFindViewById3, viewFindViewById2);
                }
            });
        }
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(o000Oo0o(), C1201Yi.OooO0O0.OooO00o, C1201Yi.C1204OooO0oO.OooOoOO);
        arrayAdapterCreateFromResource.setDropDownViewResource(C1201Yi.C1204OooO0oO.OooOoO);
        appCompatSpinner.setAdapter((SpinnerAdapter) arrayAdapterCreateFromResource);
        String strOooO0O0 = oO000000.OooO0O0(o000Oo0o());
        strOooO0O0.hashCode();
        switch (strOooO0O0) {
            case "Chinese":
                i = 3;
                appCompatSpinner.setSelection(i);
                break;
            case "Russian":
                i = 4;
                appCompatSpinner.setSelection(i);
                break;
            case "Hindi":
                i = 5;
                appCompatSpinner.setSelection(i);
                break;
            case "Turkish":
                appCompatSpinner.setSelection(2);
                break;
            case "Kurdish":
                i = 6;
                appCompatSpinner.setSelection(i);
                break;
            case "Arabic":
                i = 1;
                appCompatSpinner.setSelection(i);
                break;
            default:
                appCompatSpinner.setSelection(i);
                break;
        }
        if (MainActivity.OooO0O0.getString("username-activation", null) != null && MainActivity.OooO0O0.getString("password-activation", null) != null) {
            textInputEditText.setText(MainActivity.OooO0O0.getString("username-activation", null));
            textInputEditText2.setText(MainActivity.OooO0O0.getString("password-activation", null));
            this.o000000 = true;
            imageView2.setImageResource(C1201Yi.C1203OooO0o0.OoooooO);
            textView.setText(C1201Yi.OooOO0.OooOOoo);
        }
        appCompatSpinner.setOnTouchListener(new View.OnTouchListener() { // from class: com.ninja.engine.oOO0OOO0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.OooOOoo.o00O0oO(appCompatSpinner, view, motionEvent);
            }
        });
        C3559OooO0Oo c3559OooO0Oo = new C3559OooO0Oo(textInputEditText, textInputEditText2, imageView2, textView);
        textInputEditText.addTextChangedListener(c3559OooO0Oo);
        textInputEditText2.addTextChangedListener(c3559OooO0Oo);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.oOo0oooo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.o00O0oOO(imageView2, textView, textInputEditText, textInputEditText2, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.OOOO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.o00O(textInputEditText, textInputEditText2, view);
            }
        });
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.OooO0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.o00O0o00(view);
            }
        });
        final String strGenerateTokenKey = MainActivity.generateTokenKey();
        Volley.newRequestQueue(o000Oo0o()).add(new OooO0o(1, EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3)) + "/upload/social-info.php", new Response.Listener() { // from class: com.ninja.engine.OOOO00
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.OooOOoo.o00O0o0O(strGenerateTokenKey, imageView3, imageView4, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ninja.engine.OOo0O
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.OooOOoo.o00O0o0o(volleyError);
            }
        }, strGenerateTokenKey));
        return viewInflate;
    }

    public final /* synthetic */ void o00O(TextInputEditText textInputEditText, TextInputEditText textInputEditText2, View view) {
        ActivityC4194oo0O0000 activityC4194oo0O0000O000Oo0o;
        int i;
        Editable text = textInputEditText.getText();
        Objects.requireNonNull(text);
        final String strTrim = text.toString().trim();
        Editable text2 = textInputEditText2.getText();
        Objects.requireNonNull(text2);
        final String strTrim2 = text2.toString().trim();
        if (strTrim.isEmpty() && strTrim2.isEmpty()) {
            activityC4194oo0O0000O000Oo0o = o000Oo0o();
            i = C1201Yi.OooOO0.OoooOoO;
        } else if (strTrim.isEmpty()) {
            activityC4194oo0O0000O000Oo0o = o000Oo0o();
            i = C1201Yi.OooOO0.o000Oo00;
        } else if (strTrim2.isEmpty()) {
            activityC4194oo0O0000O000Oo0o = o000Oo0o();
            i = C1201Yi.OooOO0.o00000o0;
        } else {
            ConnectivityManager connectivityManager = (ConnectivityManager) o000Oo0o().getSystemService("connectivity");
            if (connectivityManager.getActiveNetworkInfo() != null && connectivityManager.getActiveNetworkInfo().isConnected()) {
                if (o000Oo0o().getCurrentFocus() != null) {
                    ((InputMethodManager) o000Oo0o().getSystemService("input_method")).hideSoftInputFromWindow(o000Oo0o().getCurrentFocus().getWindowToken(), 0);
                }
                final androidx.appcompat.app.OooO00o OooO00o2 = new androidx.appcompat.app.OooO00o.C0001OooO00o(o000Oo0o()).OooO00o();
                OooO00o2.OooOoo(Oooo00O().inflate(C1201Yi.C1204OooO0oO.OooO0oO, (ViewGroup) null));
                if (OooO00o2.getWindow() != null) {
                    OooO00o2.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                }
                OooO00o2.setCancelable(false);
                OooO00o2.setCanceledOnTouchOutside(false);
                OooO00o2.show();
                final String strGenerateTokenKey = MainActivity.generateTokenKey();
                Volley.newRequestQueue(o000Oo0o()).add(new C3560OooO0o0(1, EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3)) + "/upload/login-access.php", new Response.Listener() { // from class: com.ninja.engine.oOo00Ooo
                    @Override // com.android.volley.Response.Listener
                    public final void onResponse(Object obj) {
                        this.OooOOoo.o00O0oo(strGenerateTokenKey, OooO00o2, strTrim, strTrim2, (String) obj);
                    }
                }, new Response.ErrorListener() { // from class: com.ninja.engine.Ooo0Oo0
                    @Override // com.android.volley.Response.ErrorListener
                    public final void onErrorResponse(VolleyError volleyError) {
                        this.OooOOoo.o00O0ooo(OooO00o2, volleyError);
                    }
                }, strGenerateTokenKey, strTrim, strTrim2));
                return;
            }
            activityC4194oo0O0000O000Oo0o = o000Oo0o();
            i = C1201Yi.OooOO0.OooOOo;
        }
        Toast.makeText(activityC4194oo0O0000O000Oo0o, OoooOoO(i), 0).show();
    }

    public final /* synthetic */ void o00O0o(View view, final View view2) {
        int width = view.getWidth();
        int width2 = view2.getWidth() > 0 ? view2.getWidth() : (int) (OoooO0O().getDisplayMetrics().density * 150.0f);
        final float f = (-width2) * 1.7f;
        final float f2 = width + (width2 * 0.7f);
        view2.setTranslationX(f);
        final AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(5000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.oOO0o00O
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                oOOO0000.o00O0Ooo(accelerateDecelerateInterpolator, view2, f, f2, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
        view2.addOnAttachStateChangeListener(new OooO0O0(valueAnimatorOfFloat));
    }

    public final /* synthetic */ void o00O0o0(JSONObject jSONObject, View view) {
        try {
            o00O0000(new Intent("android.intent.action.VIEW", Uri.parse(jSONObject.getString("technical_support"))));
        } catch (JSONException unused) {
        }
    }

    public final /* synthetic */ void o00O0o00(View view) {
        o00OO0O();
    }

    public final /* synthetic */ void o00O0o0O(String str, ImageView imageView, ImageView imageView2, String str2) {
        try {
            final JSONObject jSONObject = (JSONObject) new JSONArray(EncryptorInstance.decryptOpenSSL256bit(str2, str)).get(0);
            try {
                this.o000000O = jSONObject.getString("telegram");
            } catch (JSONException unused) {
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.oOo0o0oo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.o00oOOo(view);
                }
            });
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.OOO0OO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.o00O0o0(jSONObject, view);
                }
            });
        } catch (JSONException unused2) {
            o000Oo0o().finish();
        }
    }

    public final /* synthetic */ void o00O0o0o(VolleyError volleyError) {
        o000Oo0o().finish();
    }

    public final /* synthetic */ boolean o00O0oO(AppCompatSpinner appCompatSpinner, View view, MotionEvent motionEvent) {
        appCompatSpinner.setOnItemSelectedListener(new OooO0OO());
        return false;
    }

    public final /* synthetic */ void o00O0oOO(ImageView imageView, TextView textView, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, View view) {
        String str;
        if (!this.o000000) {
            ClipData primaryClip = ((ClipboardManager) o000Oo0o().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null) {
                String[] strArrSplit = primaryClip.getItemAt(0).getText().toString().split(":");
                if (strArrSplit.length == 2) {
                    this.o000000 = true;
                    imageView.setImageResource(C1201Yi.C1203OooO0o0.OoooooO);
                    textView.setText(C1201Yi.OooOO0.OooOOoo);
                    textInputEditText.setText(strArrSplit[0]);
                    str = strArrSplit[1];
                }
            }
            Toast.makeText(o000Oo0o(), OoooOoO(C1201Yi.OooOO0.OooOo00), 0).show();
            return;
        }
        this.o000000 = false;
        imageView.setImageResource(C1201Yi.C1203OooO0o0.o0OoOo0);
        textView.setText(C1201Yi.OooOO0.o00000oO);
        str = "";
        textInputEditText.setText("");
        textInputEditText2.setText(str);
    }

    public final /* synthetic */ void o00O0oOo(androidx.appcompat.app.OooO00o oooO00o, boolean z, String str, String str2, int i) {
        ActivityC4194oo0O0000 activityC4194oo0O0000O000Oo0o;
        int i2;
        oooO00o.dismiss();
        if (i == 0) {
            if (!z) {
                activityC4194oo0O0000O000Oo0o = o000Oo0o();
                i2 = C1201Yi.OooOO0.o0000OoO;
                Toast.makeText(activityC4194oo0O0000O000Oo0o, OoooOoO(i2), 0).show();
            }
            o00OO0O0();
            return;
        }
        if (i == 2) {
            if (!z) {
                activityC4194oo0O0000O000Oo0o = o000Oo0o();
                i2 = C1201Yi.OooOO0.Ooooo00;
            }
            o00OO0O0();
            return;
        }
        if (i == 3) {
            activityC4194oo0O0000O000Oo0o = o000Oo0o();
            i2 = C1201Yi.OooOO0.OoooOoo;
        } else {
            if (i != 4) {
                MainActivity.OooO0O0.edit().putString("username-activation", str).putString("password-activation", str2).putString("user-device-id", IT.OooOo0O()).putString("user-status", "logged-in").apply();
                long j = i;
                o000000o = j - 123;
                o00000 = 12 + j;
                Bundle bundle = new Bundle();
                bundle.putString("username-activation", str);
                bundle.putString("password-activation", str2);
                bundle.putLong("remaining-time", (j + Long.parseLong(String.valueOf(System.currentTimeMillis()).substring(0, String.valueOf(System.currentTimeMillis()).length() - 3))) - 22);
                bundle.putString("check-user", "success");
                Intent intent = new Intent(o000Oo0o(), (Class<?>) com.ninja.engine.view.main.MainActivity.class);
                intent.putExtras(bundle);
                o00O0000(intent);
                o000Oo0o().finish();
                return;
            }
            activityC4194oo0O0000O000Oo0o = o000Oo0o();
            i2 = C1201Yi.OooOO0.OoooOo0;
        }
        Toast.makeText(activityC4194oo0O0000O000Oo0o, OoooOoO(i2), 0).show();
    }

    public final /* synthetic */ void o00O0oo(String str, final androidx.appcompat.app.OooO00o oooO00o, final String str2, final String str3, String str4) {
        try {
            JSONObject jSONObject = (JSONObject) new JSONArray(EncryptorInstance.decryptOpenSSL256bit(str4, str)).get(0);
            if (jSONObject.optBoolean("geo_restricted", false)) {
                oooO00o.dismiss();
                Toast.makeText(o000Oo0o(), OoooOoO(C1201Yi.OooOO0.OoooOOo), 0).show();
            } else {
                if (jSONObject.has("fk_disabled")) {
                    oooO00o.dismiss();
                    o00OO0O0();
                    return;
                }
                final boolean zHas = jSONObject.has("is_fk");
                if (jSONObject.getString(C5090ra.o0000O0).equals("enable")) {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ninja.engine.Ooo0o0O
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.o00O0oo0(str2, str3, oooO00o, zHas);
                        }
                    }, 1750L);
                } else {
                    oooO00o.dismiss();
                    Toast.makeText(o000Oo0o(), OoooOoO(C1201Yi.OooOO0.o00Ooo), 0).show();
                }
            }
        } catch (JSONException unused) {
            oooO00o.dismiss();
            o000Oo0o().finish();
        }
    }

    public final /* synthetic */ void o00O0oo0(final String str, final String str2, final androidx.appcompat.app.OooO00o oooO00o, final boolean z) {
        IT.OooOo(new ZT(IT.OooOo0O(), str, str2), new LT() { // from class: com.ninja.engine.oOo0o0O0
            @Override // com.ninja.engine.LT
            public final void OooO00o(int i) {
                this.OooO00o.o00O0oOo(oooO00o, z, str, str2, i);
            }
        });
    }

    public final /* synthetic */ void o00O0ooo(androidx.appcompat.app.OooO00o oooO00o, VolleyError volleyError) {
        oooO00o.dismiss();
        o000Oo0o().finish();
    }

    public final /* synthetic */ void o00OO000(androidx.appcompat.app.OooO00o oooO00o, View view) {
        oooO00o.dismiss();
        if (this.o000000O != null) {
            o00O0000(new Intent("android.intent.action.VIEW", Uri.parse(this.o000000O)));
        }
    }

    public final /* synthetic */ void o00OO00o(String str, String str2, TextView textView, TextView textView2, RecyclerView recyclerView, String str3) {
        int i;
        View view;
        TextView textView3 = textView2;
        try {
            int i2 = 0;
            JSONObject jSONObject = (JSONObject) new JSONArray(EncryptorInstance.decryptOpenSSL256bit(str3, str)).get(0);
            if (jSONObject.getInt("result") == 9) {
                String str4 = str2 + "/" + jSONObject.optString("icon_base", "");
                String str5 = str2 + "/" + jSONObject.optString("image_base", "");
                String strOptString = jSONObject.optString("telegram_base", "https://telegram.me/");
                String strOptString2 = jSONObject.optString("whatsapp_base", "https://wa.me/");
                JSONArray jSONArray = jSONObject.getJSONArray("regions");
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                while (i3 < jSONArray.length()) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                    String string = jSONObject2.getString("name");
                    String strOptString3 = jSONObject2.optString("icon", "");
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("resellers");
                    ArrayList arrayList2 = new ArrayList();
                    while (i2 < jSONArray2.length()) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                        arrayList2.add(new C2005km.C2006OooO0Oo(jSONObject3.getString("un"), jSONObject3.optString("telegram_id", ""), jSONObject3.optString("whatsapp_id", "")));
                        i2++;
                        jSONArray = jSONArray;
                        jSONArray2 = jSONArray2;
                        strOptString = strOptString;
                    }
                    arrayList.add(new C2005km.OooO0OO(string, strOptString3, arrayList2));
                    i3++;
                    jSONArray = jSONArray;
                    strOptString = strOptString;
                    i2 = 0;
                }
                String str6 = strOptString;
                if (arrayList.isEmpty()) {
                    textView.setVisibility(8);
                    i = 0;
                    view = textView3;
                } else {
                    C2005km c2005km = new C2005km(o000Oo0o(), str4, str5, str6, strOptString2);
                    RecyclerView recyclerView2 = recyclerView;
                    recyclerView2.setAdapter(c2005km);
                    c2005km.OoooO0(arrayList);
                    textView.setVisibility(8);
                    i = 0;
                    view = recyclerView2;
                }
            } else {
                textView.setVisibility(8);
                i = 0;
                view = textView3;
            }
            view.setVisibility(i);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public final void o00OO0O() {
        androidx.appcompat.app.OooO00o.C0001OooO00o c0001OooO00o = new androidx.appcompat.app.OooO00o.C0001OooO00o(o000Oo0o());
        View viewInflate = Oooo00O().inflate(C1201Yi.C1204OooO0oO.OooOO0, (ViewGroup) null);
        c0001OooO00o.Oooo0o(viewInflate);
        final androidx.appcompat.app.OooO00o OooO00o2 = c0001OooO00o.OooO00o();
        if (OooO00o2.getWindow() != null) {
            OooO00o2.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        final RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C1201Yi.OooO0o.o0000OO0);
        final TextView textView = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000O0O0);
        final TextView textView2 = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000OO0O);
        Button button = (Button) viewInflate.findViewById(C1201Yi.OooO0o.OooO0oO);
        recyclerView.setLayoutManager(new LinearLayoutManager(o000Oo0o()));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.OOO0O0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OooO00o2.dismiss();
            }
        });
        final String str = EncryptorInstance.TextDecryptor(MainActivity.getURL(1)) + EncryptorInstance.TextDecryptor(MainActivity.getApplicationInfo(3));
        final String strGenerateTokenKey = MainActivity.generateTokenKey();
        Volley.newRequestQueue(o000Oo0o()).add(new C3561OooO0oO(1, str + "/upload/reseller-list.php", new Response.Listener() { // from class: com.ninja.engine.OOO0O00
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.OooOOoo.o00OO00o(strGenerateTokenKey, str, textView, textView2, recyclerView, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ninja.engine.oOO0o000
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                oOOO0000.o00OO0(textView, textView2, volleyError);
            }
        }, strGenerateTokenKey));
        OooO00o2.show();
        if (OooO00o2.getWindow() != null) {
            OooO00o2.getWindow().setLayout((int) (((double) OoooO0O().getDisplayMetrics().widthPixels) * 0.85d), (int) (((double) OoooO0O().getDisplayMetrics().heightPixels) * 0.7d));
        }
    }

    public final void o00OO0O0() {
        androidx.appcompat.app.OooO00o.C0001OooO00o c0001OooO00o = new androidx.appcompat.app.OooO00o.C0001OooO00o(o000Oo0o());
        View viewInflate = Oooo00O().inflate(C1201Yi.C1204OooO0oO.OooO0o0, (ViewGroup) null);
        c0001OooO00o.Oooo0o(viewInflate);
        final androidx.appcompat.app.OooO00o OooO00o2 = c0001OooO00o.OooO00o();
        if (OooO00o2.getWindow() != null) {
            OooO00o2.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        OooO00o2.setCancelable(false);
        OooO00o2.setCanceledOnTouchOutside(false);
        ((Button) viewInflate.findViewById(C1201Yi.OooO0o.OooOOO0)).setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.oOO0OO00
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.o00OO000(OooO00o2, view);
            }
        });
        OooO00o2.show();
    }

    public final /* synthetic */ void o00oOOo(View view) {
        if (this.o000000O != null) {
            o00O0000(new Intent("android.intent.action.VIEW", Uri.parse(this.o000000O)));
        }
    }

    public class OooO0O0 implements View.OnAttachStateChangeListener {
        public final /* synthetic */ ValueAnimator OooOOoo;

        public OooO0O0(ValueAnimator valueAnimator) {
            this.OooOOoo = valueAnimator;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.OooOOoo.cancel();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    public class OooO0OO implements AdapterView.OnItemSelectedListener {
        public OooO0OO() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            String[] strArr = {"English", "Arabic", "Turkish", "Chinese", "Russian", "Hindi", "Kurdish"};
            if (i < 0 || i >= 7) {
                return;
            }
            oO000000.OooO0o0(oOOO0000.this.o000Oo0o(), strArr[i]);
            oOOO0000.this.o000Oo0o().finish();
            oOOO0000 oooo0000 = oOOO0000.this;
            oooo0000.o00O0000(oooo0000.o000Oo0o().getPackageManager().getLaunchIntentForPackage(oOOO0000.this.o000Oo0o().getPackageName()));
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0000$OooO0Oo, reason: case insensitive filesystem */
    public class C3559OooO0Oo implements TextWatcher {
        public final /* synthetic */ TextInputEditText OooOOoo;
        public final /* synthetic */ ImageView OooOo0;
        public final /* synthetic */ TextInputEditText OooOo00;
        public final /* synthetic */ TextView OooOo0O;

        public C3559OooO0Oo(TextInputEditText textInputEditText, TextInputEditText textInputEditText2, ImageView imageView, TextView textView) {
            this.OooOOoo = textInputEditText;
            this.OooOo00 = textInputEditText2;
            this.OooOo0 = imageView;
            this.OooOo0O = textView;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x003f  */
        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            TextView textView;
            int i4;
            Editable text = this.OooOOoo.getText();
            Objects.requireNonNull(text);
            if (text.toString().isEmpty()) {
                Editable text2 = this.OooOo00.getText();
                Objects.requireNonNull(text2);
                if (text2.toString().isEmpty()) {
                    oOOO0000.this.o000000 = false;
                    this.OooOo0.setImageResource(C1201Yi.C1203OooO0o0.o0OoOo0);
                    textView = this.OooOo0O;
                    i4 = C1201Yi.OooOO0.o00000oO;
                } else {
                    oOOO0000.this.o000000 = true;
                    this.OooOo0.setImageResource(C1201Yi.C1203OooO0o0.OoooooO);
                    textView = this.OooOo0O;
                    i4 = C1201Yi.OooOO0.OooOOoo;
                }
            } else {
                oOOO0000.this.o000000 = true;
                this.OooOo0.setImageResource(C1201Yi.C1203OooO0o0.OoooooO);
                textView = this.OooOo0O;
                i4 = C1201Yi.OooOO0.OooOOoo;
            }
            textView.setText(i4);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
