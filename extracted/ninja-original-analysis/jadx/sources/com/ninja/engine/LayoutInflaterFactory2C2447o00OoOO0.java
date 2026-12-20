package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.lifecycle.AbstractC0265OooO0oo;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.ninja.engine.o00OoOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class LayoutInflaterFactory2C2447o00OoOO0 extends AbstractC2443o00OoO0o implements C0177OooO0o0.OooO00o, LayoutInflater.Factory2 {
    public static final String o0000O0 = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";
    public static boolean o0000oO;
    public final Context Oooo;
    public final Object Oooo0oo;
    public AbstractC2290o000OO0O OoooO;
    public C2453OooOOOo OoooO0;
    public Window OoooO00;
    public final InterfaceC2430o00Oo00 OoooO0O;
    public MenuInflater OoooOO0;
    public InterfaceC3464oOO0000o OoooOOO;
    public OooOO0 OoooOOo;
    public C2458OooOo0O OoooOo0;
    public AbstractC2274o000O OoooOoO;
    public ActionBarContextView OoooOoo;
    public PopupWindow Ooooo00;
    public Runnable Ooooo0o;
    public SG OooooO0;
    public boolean OooooOO;
    public boolean OooooOo;
    public TextView Oooooo;
    public ViewGroup Oooooo0;
    public View OoooooO;
    public boolean Ooooooo;
    public final Runnable o00000;
    public AbstractC2454OooOOo o000000;
    public boolean o000000O;
    public int o000000o;
    public Rect o00000O;
    public boolean o00000O0;
    public Rect o00000OO;
    public C2524o00oOOO0 o00000Oo;
    public O00O000O o00000o0;
    public OnBackInvokedCallback o00000oO;
    public OnBackInvokedDispatcher o0000Ooo;
    public AbstractC2454OooOOo o000OOo;
    public CharSequence o000oOoO;
    public boolean o00O0O;
    public boolean o00Oo0;
    public boolean o00Ooo;
    public boolean o00o0O;
    public boolean o00oO0O;
    public C2457OooOo0 o00oO0o;
    public boolean o00ooo;
    public boolean o0O0O00;
    public int o0OO00O;
    public Configuration o0OOO0o;
    public int o0Oo0oo;
    public boolean o0OoOo0;
    public boolean o0ooOO0;
    public boolean o0ooOOo;
    public boolean o0ooOoO;
    public C2457OooOo0[] oo000o;
    public int oo0o0Oo;
    public boolean ooOO;
    public static final C1714gt<String, Integer> o00000oo = new C1714gt<>();
    public static final boolean o0000 = false;
    public static final int[] o0000O00 = {android.R.attr.windowBackground};
    public static final boolean o0000oo = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO */
    public interface OooO {
        boolean OooO00o(int i);

        @InterfaceC0711Ka
        View onCreatePanelView(int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO00o */
    public class OooO00o implements Thread.UncaughtExceptionHandler {
        public final /* synthetic */ Thread.UncaughtExceptionHandler OooO00o;

        public OooO00o(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.OooO00o = uncaughtExceptionHandler;
        }

        public final boolean OooO00o(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@InterfaceC1485da Thread thread, @InterfaceC1485da Throwable th) {
            if (!OooO00o(th)) {
                this.OooO00o.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + LayoutInflaterFactory2C2447o00OoOO0.o0000O0);
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.OooO00o.uncaughtException(thread, notFoundException);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO0 = LayoutInflaterFactory2C2447o00OoOO0.this;
            if ((layoutInflaterFactory2C2447o00OoOO0.o000000o & 1) != 0) {
                layoutInflaterFactory2C2447o00OoOO0.o000OOo(0);
            }
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO1 = LayoutInflaterFactory2C2447o00OoOO0.this;
            if ((layoutInflaterFactory2C2447o00OoOO1.o000000o & 4096) != 0) {
                layoutInflaterFactory2C2447o00OoOO1.o000OOo(AbstractC2443o00OoO0o.Oooo0o0);
            }
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO2 = LayoutInflaterFactory2C2447o00OoOO0.this;
            layoutInflaterFactory2C2447o00OoOO2.o000000O = false;
            layoutInflaterFactory2C2447o00OoOO2.o000000o = 0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO0OO */
    public class OooO0OO implements InterfaceC0567Fb {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        public C2109mJ OooO00o(View view, C2109mJ c2109mJ) {
            int iOooOOo = c2109mJ.OooOOo();
            int iO000O0O0 = LayoutInflaterFactory2C2447o00OoOO0.this.o000O0O0(c2109mJ, null);
            if (iOooOOo != iO000O0O0) {
                c2109mJ = c2109mJ.OooOooO(c2109mJ.OooOOOo(), iO000O0O0, c2109mJ.OooOOo0(), c2109mJ.OooOOOO());
            }
            return C1864jG.o0000oOo(view, c2109mJ);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO0Oo, reason: case insensitive filesystem */
    public class C2448OooO0Oo implements androidx.appcompat.widget.OooO0OO.OooO00o {
        public C2448OooO0Oo() {
        }

        @Override // androidx.appcompat.widget.OooO0OO.OooO00o
        public void OooO00o(Rect rect) {
            rect.top = LayoutInflaterFactory2C2447o00OoOO0.this.o000O0O0(null, rect);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO0o */
    public class OooO0o implements Runnable {

        /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO0o$OooO00o */
        public class OooO00o extends VG {
            public OooO00o() {
            }

            @Override // com.ninja.engine.VG, com.ninja.engine.UG
            public void OooO0O0(View view) {
                LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.setAlpha(1.0f);
                LayoutInflaterFactory2C2447o00OoOO0.this.OooooO0.OooOo0(null);
                LayoutInflaterFactory2C2447o00OoOO0.this.OooooO0 = null;
            }

            @Override // com.ninja.engine.VG, com.ninja.engine.UG
            public void OooO0OO(View view) {
                LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.setVisibility(0);
            }
        }

        public OooO0o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO0 = LayoutInflaterFactory2C2447o00OoOO0.this;
            layoutInflaterFactory2C2447o00OoOO0.Ooooo00.showAtLocation(layoutInflaterFactory2C2447o00OoOO0.OoooOoo, 55, 0, 0);
            LayoutInflaterFactory2C2447o00OoOO0.this.o000000();
            if (!LayoutInflaterFactory2C2447o00OoOO0.this.o000OoO()) {
                LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.setAlpha(1.0f);
                LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.setVisibility(0);
            } else {
                LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.setAlpha(0.0f);
                LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO1 = LayoutInflaterFactory2C2447o00OoOO0.this;
                layoutInflaterFactory2C2447o00OoOO1.OooooO0 = C1864jG.OooO0oO(layoutInflaterFactory2C2447o00OoOO1.OoooOoo).OooO0O0(1.0f);
                LayoutInflaterFactory2C2447o00OoOO0.this.OooooO0.OooOo0(new OooO00o());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO0oO, reason: case insensitive filesystem */
    public class C2450OooO0oO extends VG {
        public C2450OooO0oO() {
        }

        @Override // com.ninja.engine.VG, com.ninja.engine.UG
        public void OooO0O0(View view) {
            LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.setAlpha(1.0f);
            LayoutInflaterFactory2C2447o00OoOO0.this.OooooO0.OooOo0(null);
            LayoutInflaterFactory2C2447o00OoOO0.this.OooooO0 = null;
        }

        @Override // com.ninja.engine.VG, com.ninja.engine.UG
        public void OooO0OO(View view) {
            LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.setVisibility(0);
            if (LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.getParent() instanceof View) {
                C1864jG.o000O0oO((View) LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.getParent());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO0oo, reason: case insensitive filesystem */
    public class C2451OooO0oo implements C2283o000O0o0.OooO0O0 {
        public C2451OooO0oo() {
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public boolean OooO00o() {
            AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = LayoutInflaterFactory2C2447o00OoOO0.this.OooOoo();
            return (abstractC2290o000OO0OOooOoo == null || (abstractC2290o000OO0OOooOoo.OooOOOo() & 4) == 0) ? false : true;
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public Context OooO0O0() {
            return LayoutInflaterFactory2C2447o00OoOO0.this.o00000O();
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public void OooO0OO(Drawable drawable, int i) {
            AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = LayoutInflaterFactory2C2447o00OoOO0.this.OooOoo();
            if (abstractC2290o000OO0OOooOoo != null) {
                abstractC2290o000OO0OOooOoo.ooOO(drawable);
                abstractC2290o000OO0OOooOoo.OoooooO(i);
            }
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public Drawable OooO0Oo() {
            Sz szOooo000 = Sz.Oooo000(OooO0O0(), null, new int[]{C5554yj.OooO0O0.o000OO00});
            Drawable drawableOooO0oo = szOooo000.OooO0oo(0);
            szOooo000.Oooo0();
            return drawableOooO0oo;
        }

        @Override // com.ninja.engine.C2283o000O0o0.OooO0O0
        public void OooO0o0(int i) {
            AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = LayoutInflaterFactory2C2447o00OoOO0.this.OooOoo();
            if (abstractC2290o000OO0OOooOoo != null) {
                abstractC2290o000OO0OOooOoo.OoooooO(i);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOO0 */
    public final class OooOO0 implements androidx.appcompat.view.menu.OooOO0.OooO00o {
        public OooOO0() {
        }

        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, boolean z) {
            LayoutInflaterFactory2C2447o00OoOO0.this.o0ooOO0(c0177OooO0o0);
        }

        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public boolean OooO0OO(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
            Window.Callback callbackO0000oo = LayoutInflaterFactory2C2447o00OoOO0.this.o0000oo();
            if (callbackO0000oo == null) {
                return true;
            }
            callbackO0000oo.onMenuOpened(AbstractC2443o00OoO0o.Oooo0o0, c0177OooO0o0);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOO0O */
    public class OooOO0O implements AbstractC2274o000O.OooO00o {
        public AbstractC2274o000O.OooO00o OooO00o;

        /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOO0O$OooO00o */
        public class OooO00o extends VG {
            public OooO00o() {
            }

            @Override // com.ninja.engine.VG, com.ninja.engine.UG
            public void OooO0O0(View view) {
                LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.setVisibility(8);
                LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO0 = LayoutInflaterFactory2C2447o00OoOO0.this;
                PopupWindow popupWindow = layoutInflaterFactory2C2447o00OoOO0.Ooooo00;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C2447o00OoOO0.OoooOoo.getParent() instanceof View) {
                    C1864jG.o000O0oO((View) LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.getParent());
                }
                LayoutInflaterFactory2C2447o00OoOO0.this.OoooOoo.OooOo00();
                LayoutInflaterFactory2C2447o00OoOO0.this.OooooO0.OooOo0(null);
                LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO1 = LayoutInflaterFactory2C2447o00OoOO0.this;
                layoutInflaterFactory2C2447o00OoOO1.OooooO0 = null;
                C1864jG.o000O0oO(layoutInflaterFactory2C2447o00OoOO1.Oooooo0);
            }
        }

        public OooOO0O(AbstractC2274o000O.OooO00o oooO00o) {
            this.OooO00o = oooO00o;
        }

        @Override // com.ninja.engine.AbstractC2274o000O.OooO00o
        public boolean OooO00o(AbstractC2274o000O abstractC2274o000O, Menu menu) {
            return this.OooO00o.OooO00o(abstractC2274o000O, menu);
        }

        @Override // com.ninja.engine.AbstractC2274o000O.OooO00o
        public boolean OooO0O0(AbstractC2274o000O abstractC2274o000O, Menu menu) {
            C1864jG.o000O0oO(LayoutInflaterFactory2C2447o00OoOO0.this.Oooooo0);
            return this.OooO00o.OooO0O0(abstractC2274o000O, menu);
        }

        @Override // com.ninja.engine.AbstractC2274o000O.OooO00o
        public boolean OooO0OO(AbstractC2274o000O abstractC2274o000O, MenuItem menuItem) {
            return this.OooO00o.OooO0OO(abstractC2274o000O, menuItem);
        }

        @Override // com.ninja.engine.AbstractC2274o000O.OooO00o
        public void OooO0Oo(AbstractC2274o000O abstractC2274o000O) {
            this.OooO00o.OooO0Oo(abstractC2274o000O);
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO0 = LayoutInflaterFactory2C2447o00OoOO0.this;
            if (layoutInflaterFactory2C2447o00OoOO0.Ooooo00 != null) {
                layoutInflaterFactory2C2447o00OoOO0.OoooO00.getDecorView().removeCallbacks(LayoutInflaterFactory2C2447o00OoOO0.this.Ooooo0o);
            }
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO1 = LayoutInflaterFactory2C2447o00OoOO0.this;
            if (layoutInflaterFactory2C2447o00OoOO1.OoooOoo != null) {
                layoutInflaterFactory2C2447o00OoOO1.o000000();
                LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO2 = LayoutInflaterFactory2C2447o00OoOO0.this;
                layoutInflaterFactory2C2447o00OoOO2.OooooO0 = C1864jG.OooO0oO(layoutInflaterFactory2C2447o00OoOO2.OoooOoo).OooO0O0(0.0f);
                LayoutInflaterFactory2C2447o00OoOO0.this.OooooO0.OooOo0(new OooO00o());
            }
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO3 = LayoutInflaterFactory2C2447o00OoOO0.this;
            InterfaceC2430o00Oo00 interfaceC2430o00Oo00 = layoutInflaterFactory2C2447o00OoOO3.OoooO0O;
            if (interfaceC2430o00Oo00 != null) {
                interfaceC2430o00Oo00.OooOOOo(layoutInflaterFactory2C2447o00OoOO3.OoooOoO);
            }
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO4 = LayoutInflaterFactory2C2447o00OoOO0.this;
            layoutInflaterFactory2C2447o00OoOO4.OoooOoO = null;
            C1864jG.o000O0oO(layoutInflaterFactory2C2447o00OoOO4.Oooooo0);
            LayoutInflaterFactory2C2447o00OoOO0.this.o000O0Oo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1300am(21)
    public static class C2452OooOO0o {
        @InterfaceC3578oOOO0o0
        public static boolean OooO00o(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        @InterfaceC3578oOOO0o0
        public static String OooO0O0(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOOO */
    @InterfaceC1300am(26)
    public static class OooOOO {
        public static void OooO00o(@InterfaceC1485da Configuration configuration, @InterfaceC1485da Configuration configuration2, @InterfaceC1485da Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOOO0 */
    @InterfaceC1300am(24)
    public static class OooOOO0 {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(@InterfaceC1485da Configuration configuration, @InterfaceC1485da Configuration configuration2, @InterfaceC1485da Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        @InterfaceC3578oOOO0o0
        public static oO0000OO OooO0O0(Configuration configuration) {
            return oO0000OO.OooO0OO(configuration.getLocales().toLanguageTags());
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0OO(oO0000OO oo0000oo) {
            LocaleList.setDefault(LocaleList.forLanguageTags(oo0000oo.OooOOO0()));
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0Oo(Configuration configuration, oO0000OO oo0000oo) {
            configuration.setLocales(LocaleList.forLanguageTags(oo0000oo.OooOOO0()));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOOOO */
    @InterfaceC1300am(33)
    public static class OooOOOO {
        @InterfaceC3578oOOO0o0
        public static OnBackInvokedDispatcher OooO00o(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        @InterfaceC3578oOOO0o0
        public static OnBackInvokedCallback OooO0O0(Object obj, final LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO0) {
            Objects.requireNonNull(layoutInflaterFactory2C2447o00OoOO0);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: com.ninja.engine.o00OooOo
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    layoutInflaterFactory2C2447o00OoOO0.o0000OO();
                }
            };
            C2469o00Ooo0o.OooO00o(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0OO(Object obj, Object obj2) {
            C2469o00Ooo0o.OooO00o(obj).unregisterOnBackInvokedCallback(C2468o00Ooo0O.OooO00o(obj2));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOOOo, reason: case insensitive filesystem */
    public class C2453OooOOOo extends GI {
        public boolean OooOo0;
        public OooO OooOo00;
        public boolean OooOo0O;
        public boolean OooOo0o;

        public C2453OooOOOo(Window.Callback callback) {
            super(callback);
        }

        public boolean OooO0O0(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.OooOo0O = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.OooOo0O = false;
            }
        }

        public void OooO0OO(Window.Callback callback) {
            try {
                this.OooOo0 = true;
                callback.onContentChanged();
            } finally {
                this.OooOo0 = false;
            }
        }

        public void OooO0Oo(Window.Callback callback, int i, Menu menu) {
            try {
                this.OooOo0o = true;
                callback.onPanelClosed(i, menu);
            } finally {
                this.OooOo0o = false;
            }
        }

        public final ActionMode OooO0o(ActionMode.Callback callback) {
            Nw.OooO00o oooO00o = new Nw.OooO00o(LayoutInflaterFactory2C2447o00OoOO0.this.Oooo, callback);
            AbstractC2274o000O abstractC2274o000OO0OoOo0 = LayoutInflaterFactory2C2447o00OoOO0.this.o0OoOo0(oooO00o);
            if (abstractC2274o000OO0OoOo0 != null) {
                return oooO00o.OooO0o0(abstractC2274o000OO0OoOo0);
            }
            return null;
        }

        public void OooO0o0(@InterfaceC0711Ka OooO oooO) {
            this.OooOo00 = oooO;
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.OooOo0O) {
                return OooO00o().dispatchKeyEvent(keyEvent);
            }
            return LayoutInflaterFactory2C2447o00OoOO0.this.o0O0O00(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || LayoutInflaterFactory2C2447o00OoOO0.this.o0000Oo0(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        public void onContentChanged() {
            if (this.OooOo0) {
                OooO00o().onContentChanged();
            }
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof C0177OooO0o0)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            View viewOnCreatePanelView;
            OooO oooO = this.OooOo00;
            return (oooO == null || (viewOnCreatePanelView = oooO.onCreatePanelView(i)) == null) ? super.onCreatePanelView(i) : viewOnCreatePanelView;
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            LayoutInflaterFactory2C2447o00OoOO0.this.o0000o0(i);
            return true;
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            if (this.OooOo0o) {
                OooO00o().onPanelClosed(i, menu);
            } else {
                super.onPanelClosed(i, menu);
                LayoutInflaterFactory2C2447o00OoOO0.this.o0000o0O(i);
            }
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            C0177OooO0o0 c0177OooO0o0 = menu instanceof C0177OooO0o0 ? (C0177OooO0o0) menu : null;
            if (i == 0 && c0177OooO0o0 == null) {
                return false;
            }
            if (c0177OooO0o0 != null) {
                c0177OooO0o0.Ooooooo(true);
            }
            OooO oooO = this.OooOo00;
            boolean zOnPreparePanel = oooO != null && oooO.OooO00o(i);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i, view, menu);
            }
            if (c0177OooO0o0 != null) {
                c0177OooO0o0.Ooooooo(false);
            }
            return zOnPreparePanel;
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        @InterfaceC1300am(24)
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            C0177OooO0o0 c0177OooO0o0;
            C2457OooOo0 c2457OooOo0O00000oo = LayoutInflaterFactory2C2447o00OoOO0.this.o00000oo(0, true);
            if (c2457OooOo0O00000oo == null || (c0177OooO0o0 = c2457OooOo0O00000oo.OooOO0) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, c0177OooO0o0, i);
            }
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return LayoutInflaterFactory2C2447o00OoOO0.this.Oooo0() ? OooO0o(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // com.ninja.engine.GI, android.view.Window.Callback
        @InterfaceC1300am(23)
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            return (LayoutInflaterFactory2C2447o00OoOO0.this.Oooo0() && i == 0) ? OooO0o(callback) : super.onWindowStartingActionMode(callback, i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOOo, reason: case insensitive filesystem */
    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public abstract class AbstractC2454OooOOo {
        public BroadcastReceiver OooO00o;

        /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOOo$OooO00o */
        public class OooO00o extends BroadcastReceiver {
            public OooO00o() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AbstractC2454OooOOo.this.OooO0o0();
            }
        }

        public AbstractC2454OooOOo() {
        }

        public void OooO00o() {
            BroadcastReceiver broadcastReceiver = this.OooO00o;
            if (broadcastReceiver != null) {
                try {
                    LayoutInflaterFactory2C2447o00OoOO0.this.Oooo.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.OooO00o = null;
            }
        }

        @InterfaceC0711Ka
        public abstract IntentFilter OooO0O0();

        public abstract int OooO0OO();

        public boolean OooO0Oo() {
            return this.OooO00o != null;
        }

        public void OooO0o() {
            OooO00o();
            IntentFilter intentFilterOooO0O0 = OooO0O0();
            if (intentFilterOooO0O0 == null || intentFilterOooO0O0.countActions() == 0) {
                return;
            }
            if (this.OooO00o == null) {
                this.OooO00o = new OooO00o();
            }
            LayoutInflaterFactory2C2447o00OoOO0.this.Oooo.registerReceiver(this.OooO00o, intentFilterOooO0O0);
        }

        public abstract void OooO0o0();
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOOo0, reason: case insensitive filesystem */
    public class C2455OooOOo0 extends AbstractC2454OooOOo {
        public final PowerManager OooO0OO;

        public C2455OooOOo0(Context context) {
            super();
            this.OooO0OO = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // com.ninja.engine.LayoutInflaterFactory2C2447o00OoOO0.AbstractC2454OooOOo
        public IntentFilter OooO0O0() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // com.ninja.engine.LayoutInflaterFactory2C2447o00OoOO0.AbstractC2454OooOOo
        public int OooO0OO() {
            return C2452OooOO0o.OooO00o(this.OooO0OO) ? 2 : 1;
        }

        @Override // com.ninja.engine.LayoutInflaterFactory2C2447o00OoOO0.AbstractC2454OooOOo
        public void OooO0o0() {
            LayoutInflaterFactory2C2447o00OoOO0.this.OooO0oo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOOoo, reason: case insensitive filesystem */
    public class C2456OooOOoo extends AbstractC2454OooOOo {
        public final OB OooO0OO;

        public C2456OooOOoo(OB ob) {
            super();
            this.OooO0OO = ob;
        }

        @Override // com.ninja.engine.LayoutInflaterFactory2C2447o00OoOO0.AbstractC2454OooOOo
        public IntentFilter OooO0O0() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // com.ninja.engine.LayoutInflaterFactory2C2447o00OoOO0.AbstractC2454OooOOo
        public int OooO0OO() {
            return this.OooO0OO.OooO0Oo() ? 2 : 1;
        }

        @Override // com.ninja.engine.LayoutInflaterFactory2C2447o00OoOO0.AbstractC2454OooOOo
        public void OooO0o0() {
            LayoutInflaterFactory2C2447o00OoOO0.this.OooO0oo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOo0, reason: case insensitive filesystem */
    public static final class C2457OooOo0 {
        public View OooO;
        public int OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public ViewGroup OooO0oO;
        public View OooO0oo;
        public C0177OooO0o0 OooOO0;
        public androidx.appcompat.view.menu.OooO0OO OooOO0O;
        public Context OooOO0o;
        public boolean OooOOO;
        public boolean OooOOO0;
        public boolean OooOOOO;
        public boolean OooOOOo;
        public boolean OooOOo;
        public boolean OooOOo0 = false;
        public boolean OooOOoo;
        public Bundle OooOo0;
        public Bundle OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOo0$OooO00o */
        @SuppressLint({"BanParcelableUsage"})
        public static class OooO00o implements Parcelable {
            public static final Parcelable.Creator<OooO00o> CREATOR = new C0085OooO00o();
            public int OooOOoo;
            public Bundle OooOo0;
            public boolean OooOo00;

            /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOo0$OooO00o$OooO00o, reason: collision with other inner class name */
            public class C0085OooO00o implements Parcelable.ClassLoaderCreator<OooO00o> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
                public OooO00o createFromParcel(Parcel parcel) {
                    return OooO00o.OooO00o(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
                public OooO00o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return OooO00o.OooO00o(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
                public OooO00o[] newArray(int i) {
                    return new OooO00o[i];
                }
            }

            public static OooO00o OooO00o(Parcel parcel, ClassLoader classLoader) {
                OooO00o oooO00o = new OooO00o();
                oooO00o.OooOOoo = parcel.readInt();
                boolean z = parcel.readInt() == 1;
                oooO00o.OooOo00 = z;
                if (z) {
                    oooO00o.OooOo0 = parcel.readBundle(classLoader);
                }
                return oooO00o;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.OooOOoo);
                parcel.writeInt(this.OooOo00 ? 1 : 0);
                if (this.OooOo00) {
                    parcel.writeBundle(this.OooOo0);
                }
            }
        }

        public C2457OooOo0(int i) {
            this.OooO00o = i;
        }

        public void OooO00o() {
            Bundle bundle;
            C0177OooO0o0 c0177OooO0o0 = this.OooOO0;
            if (c0177OooO0o0 == null || (bundle = this.OooOo00) == null) {
                return;
            }
            c0177OooO0o0.o000oOoO(bundle);
            this.OooOo00 = null;
        }

        public void OooO0O0() {
            C0177OooO0o0 c0177OooO0o0 = this.OooOO0;
            if (c0177OooO0o0 != null) {
                c0177OooO0o0.OoooO(this.OooOO0O);
            }
            this.OooOO0O = null;
        }

        public androidx.appcompat.view.menu.OooOO0O OooO0OO(androidx.appcompat.view.menu.OooOO0.OooO00o oooO00o) {
            if (this.OooOO0 == null) {
                return null;
            }
            if (this.OooOO0O == null) {
                androidx.appcompat.view.menu.OooO0OO oooO0OO = new androidx.appcompat.view.menu.OooO0OO(this.OooOO0o, C5554yj.OooOO0.OooOOo0);
                this.OooOO0O = oooO0OO;
                oooO0OO.OooO0oo(oooO00o);
                this.OooOO0.OooO0O0(this.OooOO0O);
            }
            return this.OooOO0O.OooOOO0(this.OooO0oO);
        }

        public boolean OooO0Oo() {
            if (this.OooO0oo == null) {
                return false;
            }
            return this.OooO != null || this.OooOO0O.OooO00o().getCount() > 0;
        }

        public Parcelable OooO0o() {
            OooO00o oooO00o = new OooO00o();
            oooO00o.OooOOoo = this.OooO00o;
            oooO00o.OooOo00 = this.OooOOOO;
            if (this.OooOO0 != null) {
                Bundle bundle = new Bundle();
                oooO00o.OooOo0 = bundle;
                this.OooOO0.OoooOOo(bundle);
            }
            return oooO00o;
        }

        public void OooO0o0(Parcelable parcelable) {
            OooO00o oooO00o = (OooO00o) parcelable;
            this.OooO00o = oooO00o.OooOOoo;
            this.OooOOoo = oooO00o.OooOo00;
            this.OooOo00 = oooO00o.OooOo0;
            this.OooO0oo = null;
            this.OooO0oO = null;
        }

        public void OooO0oO(C0177OooO0o0 c0177OooO0o0) {
            androidx.appcompat.view.menu.OooO0OO oooO0OO;
            C0177OooO0o0 c0177OooO0o1 = this.OooOO0;
            if (c0177OooO0o0 == c0177OooO0o1) {
                return;
            }
            if (c0177OooO0o1 != null) {
                c0177OooO0o1.OoooO(this.OooOO0O);
            }
            this.OooOO0 = c0177OooO0o0;
            if (c0177OooO0o0 == null || (oooO0OO = this.OooOO0O) == null) {
                return;
            }
            c0177OooO0o0.OooO0O0(oooO0OO);
        }

        public void OooO0oo(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(C5554yj.OooO0O0.OooO0OO, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                themeNewTheme.applyStyle(i, true);
            }
            themeNewTheme.resolveAttribute(C5554yj.OooO0O0.o00O000, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 == 0) {
                i2 = C5554yj.C5559OooOO0o.o00Oo00o;
            }
            themeNewTheme.applyStyle(i2, true);
            C3788oOo00OOo c3788oOo00OOo = new C3788oOo00OOo(context, 0);
            c3788oOo00OOo.getTheme().setTo(themeNewTheme);
            this.OooOO0o = c3788oOo00OOo;
            TypedArray typedArrayObtainStyledAttributes = c3788oOo00OOo.obtainStyledAttributes(C5554yj.OooOOO0.o0000oO);
            this.OooO0O0 = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.oOO00O, 0);
            this.OooO0o = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.o0000O0O, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOo00 */
    public class OooOo00 extends ContentFrameLayout {
        public OooOo00(Context context) {
            super(context);
        }

        public final boolean OooO0OO(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return LayoutInflaterFactory2C2447o00OoOO0.this.o0O0O00(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !OooO0OO((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            LayoutInflaterFactory2C2447o00OoOO0.this.o0ooOoO(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(C2503o00o0o0O.OooO0O0(getContext(), i));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooOo0O, reason: case insensitive filesystem */
    public final class C2458OooOo0O implements androidx.appcompat.view.menu.OooOO0.OooO00o {
        public C2458OooOo0O() {
        }

        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, boolean z) {
            C0177OooO0o0 c0177OooO0o0Oooo00O = c0177OooO0o0.Oooo00O();
            boolean z2 = c0177OooO0o0Oooo00O != c0177OooO0o0;
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO0 = LayoutInflaterFactory2C2447o00OoOO0.this;
            if (z2) {
                c0177OooO0o0 = c0177OooO0o0Oooo00O;
            }
            C2457OooOo0 c2457OooOo0O00000 = layoutInflaterFactory2C2447o00OoOO0.o00000(c0177OooO0o0);
            if (c2457OooOo0O00000 != null) {
                if (!z2) {
                    LayoutInflaterFactory2C2447o00OoOO0.this.o0OOO0o(c2457OooOo0O00000, z);
                } else {
                    LayoutInflaterFactory2C2447o00OoOO0.this.o00oO0O(c2457OooOo0O00000.OooO00o, c2457OooOo0O00000, c0177OooO0o0Oooo00O);
                    LayoutInflaterFactory2C2447o00OoOO0.this.o0OOO0o(c2457OooOo0O00000, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public boolean OooO0OO(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
            Window.Callback callbackO0000oo;
            if (c0177OooO0o0 != c0177OooO0o0.Oooo00O()) {
                return true;
            }
            LayoutInflaterFactory2C2447o00OoOO0 layoutInflaterFactory2C2447o00OoOO0 = LayoutInflaterFactory2C2447o00OoOO0.this;
            if (!layoutInflaterFactory2C2447o00OoOO0.ooOO || (callbackO0000oo = layoutInflaterFactory2C2447o00OoOO0.o0000oo()) == null || LayoutInflaterFactory2C2447o00OoOO0.this.o0ooOoO) {
                return true;
            }
            callbackO0000oo.onMenuOpened(AbstractC2443o00OoO0o.Oooo0o0, c0177OooO0o0);
            return true;
        }
    }

    public LayoutInflaterFactory2C2447o00OoOO0(Activity activity, InterfaceC2430o00Oo00 interfaceC2430o00Oo00) {
        this(activity, null, interfaceC2430o00Oo00, activity);
    }

    @InterfaceC1485da
    public static Configuration o00000O0(@InterfaceC1485da Configuration configuration, @InterfaceC0711Ka Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f = configuration.fontScale;
            float f2 = configuration2.fontScale;
            if (f != f2) {
                configuration3.fontScale = f2;
            }
            int i = configuration.mcc;
            int i2 = configuration2.mcc;
            if (i != i2) {
                configuration3.mcc = i2;
            }
            int i3 = configuration.mnc;
            int i4 = configuration2.mnc;
            if (i3 != i4) {
                configuration3.mnc = i4;
            }
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 24) {
                OooOOO0.OooO00o(configuration, configuration2, configuration3);
            } else if (!C5360vb.OooO00o(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i6 = configuration.touchscreen;
            int i7 = configuration2.touchscreen;
            if (i6 != i7) {
                configuration3.touchscreen = i7;
            }
            int i8 = configuration.keyboard;
            int i9 = configuration2.keyboard;
            if (i8 != i9) {
                configuration3.keyboard = i9;
            }
            int i10 = configuration.keyboardHidden;
            int i11 = configuration2.keyboardHidden;
            if (i10 != i11) {
                configuration3.keyboardHidden = i11;
            }
            int i12 = configuration.navigation;
            int i13 = configuration2.navigation;
            if (i12 != i13) {
                configuration3.navigation = i13;
            }
            int i14 = configuration.navigationHidden;
            int i15 = configuration2.navigationHidden;
            if (i14 != i15) {
                configuration3.navigationHidden = i15;
            }
            int i16 = configuration.orientation;
            int i17 = configuration2.orientation;
            if (i16 != i17) {
                configuration3.orientation = i17;
            }
            int i18 = configuration.screenLayout & 15;
            int i19 = configuration2.screenLayout;
            if (i18 != (i19 & 15)) {
                configuration3.screenLayout |= i19 & 15;
            }
            int i20 = configuration.screenLayout & 192;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & 192)) {
                configuration3.screenLayout |= i21 & 192;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & C5013qH.OooO00o;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & C5013qH.OooO00o)) {
                configuration3.screenLayout |= i25 & C5013qH.OooO00o;
            }
            if (i5 >= 26) {
                OooOOO.OooO00o(configuration, configuration2, configuration3);
            }
            int i26 = configuration.uiMode & 15;
            int i27 = configuration2.uiMode;
            if (i26 != (i27 & 15)) {
                configuration3.uiMode |= i27 & 15;
            }
            int i28 = configuration.uiMode & 48;
            int i29 = configuration2.uiMode;
            if (i28 != (i29 & 48)) {
                configuration3.uiMode |= i29 & 48;
            }
            int i30 = configuration.screenWidthDp;
            int i31 = configuration2.screenWidthDp;
            if (i30 != i31) {
                configuration3.screenWidthDp = i31;
            }
            int i32 = configuration.screenHeightDp;
            int i33 = configuration2.screenHeightDp;
            if (i32 != i33) {
                configuration3.screenHeightDp = i33;
            }
            int i34 = configuration.smallestScreenWidthDp;
            int i35 = configuration2.smallestScreenWidthDp;
            if (i34 != i35) {
                configuration3.smallestScreenWidthDp = i35;
            }
            int i36 = configuration.densityDpi;
            int i37 = configuration2.densityDpi;
            if (i36 != i37) {
                configuration3.densityDpi = i37;
            }
        }
        return configuration3;
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
    public boolean OooO00o(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
        C2457OooOo0 c2457OooOo0O00000;
        Window.Callback callbackO0000oo = o0000oo();
        if (callbackO0000oo == null || this.o0ooOoO || (c2457OooOo0O00000 = o00000(c0177OooO0o0.Oooo00O())) == null) {
            return false;
        }
        return callbackO0000oo.onMenuItemSelected(c2457OooOo0O00000.OooO00o, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
    public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        o0000oo0(true);
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OooO0o(View view, ViewGroup.LayoutParams layoutParams) {
        o000000O();
        ((ViewGroup) this.Oooooo0.findViewById(android.R.id.content)).addView(view, layoutParams);
        this.OoooO0.OooO0OO(this.OoooO00.getCallback());
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public boolean OooO0oO() {
        if (AbstractC2443o00OoO0o.Oooo00O(this.Oooo) && AbstractC2443o00OoO0o.OooOoOO() != null && !AbstractC2443o00OoO0o.OooOoOO().equals(AbstractC2443o00OoO0o.OooOoo0())) {
            OooOO0O(this.Oooo);
        }
        return o00Oo0(true);
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public boolean OooO0oo() {
        return o00Oo0(true);
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    @InterfaceC1485da
    @InterfaceC2877o0o000O0
    public Context OooOOO0(@InterfaceC1485da Context context) {
        this.o0ooOO0 = true;
        int iO0000OO0 = o0000OO0(context, o00oO0o());
        if (AbstractC2443o00OoO0o.Oooo00O(context)) {
            AbstractC2443o00OoO0o.o00O0O(context);
        }
        oO0000OO oo0000ooOo000o = oo000o(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(o0Oo0oo(context, iO0000OO0, oo0000ooOo000o, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof C3788oOo00OOo) {
            try {
                ((C3788oOo00OOo) context).OooO00o(o0Oo0oo(context, iO0000OO0, oo0000ooOo000o, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!o0000oo) {
            return super.OooOOO0(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationO0Oo0oo = o0Oo0oo(context, iO0000OO0, oo0000ooOo000o, !configuration2.equals(configuration3) ? o00000O0(configuration2, configuration3) : null, true);
        C3788oOo00OOo c3788oOo00OOo = new C3788oOo00OOo(context, C5554yj.C5559OooOO0o.o00OoO0o);
        c3788oOo00OOo.OooO00o(configurationO0Oo0oo);
        try {
            if (context.getTheme() != null) {
                C0752Lm.C0755OooO0oO.OooO00o(c3788oOo00OOo.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.OooOOO0(c3788oOo00OOo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public View OooOOo(View view, String str, @InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        boolean z;
        C2524o00oOOO0 c2524o00oOOO0;
        if (this.o00000Oo == null) {
            TypedArray typedArrayObtainStyledAttributes = this.Oooo.obtainStyledAttributes(C5554yj.OooOOO0.o0000oO);
            String string = typedArrayObtainStyledAttributes.getString(C5554yj.OooOOO0.o00O0oOo);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                c2524o00oOOO0 = new C2524o00oOOO0();
            } else {
                try {
                    this.o00000Oo = (C2524o00oOOO0) this.Oooo.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to instantiate custom view inflater ");
                    sb.append(string);
                    sb.append(". Falling back to default.");
                    c2524o00oOOO0 = new C2524o00oOOO0();
                    this.o00000Oo = c2524o00oOOO0;
                }
            }
            this.o00000Oo = c2524o00oOOO0;
        }
        boolean z2 = o0000;
        boolean zO000O0o = false;
        if (z2) {
            if (this.o00000o0 == null) {
                this.o00000o0 = new O00O000O();
            }
            if (this.o00000o0.OooO00o(attributeSet)) {
                z = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zO000O0o = o000O0o((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zO000O0o = true;
                }
                z = zO000O0o;
            }
        } else {
            z = false;
        }
        return this.o00000Oo.OooOOo(view, str, context, attributeSet, z, z2, true, NF.OooO0Oo());
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    @InterfaceC0711Ka
    public <T extends View> T OooOOoo(@InterfaceC4558ooOOOoO int i) {
        o000000O();
        return (T) this.OoooO00.findViewById(i);
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public int OooOo() {
        return this.o0Oo0oo;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public Context OooOo0() {
        return this.Oooo;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public final C2283o000O0o0.OooO0O0 OooOo0o() {
        return new C2451OooO0oo();
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public MenuInflater OooOoO() {
        if (this.OoooOO0 == null) {
            o0000oO();
            AbstractC2290o000OO0O abstractC2290o000OO0O = this.OoooO;
            this.OoooOO0 = new Pw(abstractC2290o000OO0O != null ? abstractC2290o000OO0O.OooOoOO() : this.Oooo);
        }
        return this.OoooOO0;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public AbstractC2290o000OO0O OooOoo() {
        o0000oO();
        return this.OoooO;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public boolean OooOooO(int i) {
        boolean z;
        int iO0000ooO = o0000ooO(i);
        if (iO0000ooO == 1) {
            z = this.o00o0O;
        } else if (iO0000ooO == 2) {
            z = this.Ooooooo;
        } else if (iO0000ooO == 5) {
            z = this.o0OoOo0;
        } else if (iO0000ooO == 10) {
            z = this.o00Oo0;
        } else if (iO0000ooO != 108) {
            z = iO0000ooO != 109 ? false : this.o00O0O;
        } else {
            z = this.ooOO;
        }
        return z || this.OoooO00.hasFeature(i);
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OooOooo() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.Oooo);
        if (layoutInflaterFrom.getFactory() == null) {
            O00O00O.OooO0Oo(layoutInflaterFrom, this);
        } else {
            boolean z = layoutInflaterFrom.getFactory2() instanceof LayoutInflaterFactory2C2447o00OoOO0;
        }
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void Oooo() {
        AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = OooOoo();
        if (abstractC2290o000OO0OOooOoo != null) {
            abstractC2290o000OO0OOooOoo.o0ooOO0(true);
        }
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public boolean Oooo0() {
        return this.OooooOO;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void Oooo000() {
        if (o0000oO0() == null || OooOoo().OooOooO()) {
            return;
        }
        o0000O(0);
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void Oooo0o(Bundle bundle) {
        String strOooO0Oo;
        this.o0ooOO0 = true;
        o00Oo0(false);
        o000000o();
        Object obj = this.Oooo0oo;
        if (obj instanceof Activity) {
            try {
                strOooO0Oo = W8.OooO0Oo((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strOooO0Oo = null;
            }
            if (strOooO0Oo != null) {
                AbstractC2290o000OO0O abstractC2290o000OO0OO0000oO0 = o0000oO0();
                if (abstractC2290o000OO0OO0000oO0 == null) {
                    this.o00000O0 = true;
                } else {
                    abstractC2290o000OO0OO0000oO0.OoooOOo(true);
                }
            }
            AbstractC2443o00OoO0o.OooO0o0(this);
        }
        this.o0OOO0o = new Configuration(this.Oooo.getResources().getConfiguration());
        this.o0ooOOo = true;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void Oooo0o0(Configuration configuration) {
        AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo;
        if (this.ooOO && this.OooooOo && (abstractC2290o000OO0OOooOoo = OooOoo()) != null) {
            abstractC2290o000OO0OOooOoo.Oooo0(configuration);
        }
        C2480o00o0000.OooO0O0().OooO0oO(this.Oooo);
        this.o0OOO0o = new Configuration(this.Oooo.getResources().getConfiguration());
        o00Ooo(false, false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void Oooo0oO() {
        if (this.Oooo0oo instanceof Activity) {
            AbstractC2443o00OoO0o.OoooO(this);
        }
        if (this.o000000O) {
            this.OoooO00.getDecorView().removeCallbacks(this.o00000);
        }
        this.o0ooOoO = true;
        if (this.o0Oo0oo != -100) {
            Object obj = this.Oooo0oo;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                o00000oo.put(this.Oooo0oo.getClass().getName(), Integer.valueOf(this.o0Oo0oo));
            } else {
                o00000oo.remove(this.Oooo0oo.getClass().getName());
            }
        } else {
            o00000oo.remove(this.Oooo0oo.getClass().getName());
        }
        AbstractC2290o000OO0O abstractC2290o000OO0O = this.OoooO;
        if (abstractC2290o000OO0O != null) {
            abstractC2290o000OO0O.Oooo0O0();
        }
        o0ooOOo();
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void Oooo0oo(Bundle bundle) {
        o000000O();
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OoooO0() {
        o00Ooo(true, false);
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OoooO0O() {
        AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = OooOoo();
        if (abstractC2290o000OO0OOooOoo != null) {
            abstractC2290o000OO0OOooOoo.o0ooOO0(false);
        }
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OoooOoO(int i) {
        o000000O();
        ViewGroup viewGroup = (ViewGroup) this.Oooooo0.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.Oooo).inflate(i, viewGroup);
        this.OoooO0.OooO0OO(this.OoooO00.getCallback());
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OoooOoo(View view) {
        o000000O();
        ViewGroup viewGroup = (ViewGroup) this.Oooooo0.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.OoooO0.OooO0OO(this.OoooO00.getCallback());
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void Ooooo00(View view, ViewGroup.LayoutParams layoutParams) {
        o000000O();
        ViewGroup viewGroup = (ViewGroup) this.Oooooo0.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.OoooO0.OooO0OO(this.OoooO00.getCallback());
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OooooO0(boolean z) {
        this.OooooOO = z;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OooooOo(int i) {
        if (this.o0Oo0oo != i) {
            this.o0Oo0oo = i;
            if (this.o0ooOO0) {
                OooO0oo();
            }
        }
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void Oooooo(Toolbar toolbar) {
        if (this.Oooo0oo instanceof Activity) {
            AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = OooOoo();
            if (abstractC2290o000OO0OOooOoo instanceof JI) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.OoooOO0 = null;
            if (abstractC2290o000OO0OOooOoo != null) {
                abstractC2290o000OO0OOooOoo.Oooo0O0();
            }
            this.OoooO = null;
            if (toolbar != null) {
                C2167nA c2167nA = new C2167nA(toolbar, o0000O00(), this.OoooO0);
                this.OoooO = c2167nA;
                this.OoooO0.OooO0o0(c2167nA.OooOO0O);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.OoooO0.OooO0o0(null);
            }
            Oooo000();
        }
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    @InterfaceC1300am(33)
    public void Oooooo0(@InterfaceC0711Ka OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.Oooooo0(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.o0000Ooo;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.o00000oO) != null) {
            OooOOOO.OooO0OO(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.o00000oO = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.Oooo0oo;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                onBackInvokedDispatcher = OooOOOO.OooO00o((Activity) this.Oooo0oo);
            }
        }
        this.o0000Ooo = onBackInvokedDispatcher;
        o000O0Oo();
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OoooooO(@InterfaceC5439ww int i) {
        this.o0OO00O = i;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public final void Ooooooo(CharSequence charSequence) {
        this.o000oOoO = charSequence;
        InterfaceC3464oOO0000o interfaceC3464oOO0000o = this.OoooOOO;
        if (interfaceC3464oOO0000o != null) {
            interfaceC3464oOO0000o.setWindowTitle(charSequence);
            return;
        }
        if (o0000oO0() != null) {
            o0000oO0().o0O0O00(charSequence);
            return;
        }
        TextView textView = this.Oooooo;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void o000(Configuration configuration, @InterfaceC1485da oO0000OO oo0000oo) {
        if (Build.VERSION.SDK_INT >= 24) {
            OooOOO0.OooO0Oo(configuration, oo0000oo);
        } else {
            configuration.setLocale(oo0000oo.OooO0Oo(0));
            configuration.setLayoutDirection(oo0000oo.OooO0Oo(0));
        }
    }

    public ViewGroup o0000() {
        return this.Oooooo0;
    }

    public C2457OooOo0 o00000(Menu menu) {
        C2457OooOo0[] c2457OooOo0Arr = this.oo000o;
        int length = c2457OooOo0Arr != null ? c2457OooOo0Arr.length : 0;
        for (int i = 0; i < length; i++) {
            C2457OooOo0 c2457OooOo0 = c2457OooOo0Arr[i];
            if (c2457OooOo0 != null && c2457OooOo0.OooOO0 == menu) {
                return c2457OooOo0;
            }
        }
        return null;
    }

    public void o000000() {
        SG sg = this.OooooO0;
        if (sg != null) {
            sg.OooO0Oo();
        }
    }

    public final void o000000O() {
        if (this.OooooOo) {
            return;
        }
        this.Oooooo0 = o0OO00O();
        CharSequence charSequenceO0000O00 = o0000O00();
        if (!TextUtils.isEmpty(charSequenceO0000O00)) {
            InterfaceC3464oOO0000o interfaceC3464oOO0000o = this.OoooOOO;
            if (interfaceC3464oOO0000o != null) {
                interfaceC3464oOO0000o.setWindowTitle(charSequenceO0000O00);
            } else if (o0000oO0() != null) {
                o0000oO0().o0O0O00(charSequenceO0000O00);
            } else {
                TextView textView = this.Oooooo;
                if (textView != null) {
                    textView.setText(charSequenceO0000O00);
                }
            }
        }
        o00o0O();
        o0000o0o(this.Oooooo0);
        this.OooooOo = true;
        C2457OooOo0 c2457OooOo0O00000oo = o00000oo(0, false);
        if (this.o0ooOoO) {
            return;
        }
        if (c2457OooOo0O00000oo == null || c2457OooOo0O00000oo.OooOO0 == null) {
            o0000O(AbstractC2443o00OoO0o.Oooo0o0);
        }
    }

    public final void o000000o() {
        if (this.OoooO00 == null) {
            Object obj = this.Oooo0oo;
            if (obj instanceof Activity) {
                o00ooo(((Activity) obj).getWindow());
            }
        }
        if (this.OoooO00 == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final Context o00000O() {
        AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = OooOoo();
        Context contextOooOoOO = abstractC2290o000OO0OOooOoo != null ? abstractC2290o000OO0OOooOoo.OooOoOO() : null;
        return contextOooOoOO == null ? this.Oooo : contextOooOoOO;
    }

    public final int o00000OO(Context context) {
        int i;
        if (!this.o0O0O00 && (this.Oooo0oo instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    i = 269221888;
                } else {
                    i = i2 >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.Oooo0oo.getClass()), i);
                if (activityInfo != null) {
                    this.oo0o0Oo = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.oo0o0Oo = 0;
            }
        }
        this.o0O0O00 = true;
        return this.oo0o0Oo;
    }

    public final AbstractC2454OooOOo o00000Oo(@InterfaceC1485da Context context) {
        if (this.o000000 == null) {
            this.o000000 = new C2455OooOOo0(context);
        }
        return this.o000000;
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public final AbstractC2454OooOOo o00000o0() {
        return o0000Ooo(this.Oooo);
    }

    public oO0000OO o00000oO(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? OooOOO0.OooO0O0(configuration) : oO0000OO.OooO0OO(C2452OooOO0o.OooO0O0(configuration.locale));
    }

    public C2457OooOo0 o00000oo(int i, boolean z) {
        C2457OooOo0[] c2457OooOo0Arr = this.oo000o;
        if (c2457OooOo0Arr == null || c2457OooOo0Arr.length <= i) {
            C2457OooOo0[] c2457OooOo0Arr2 = new C2457OooOo0[i + 1];
            if (c2457OooOo0Arr != null) {
                System.arraycopy(c2457OooOo0Arr, 0, c2457OooOo0Arr2, 0, c2457OooOo0Arr.length);
            }
            this.oo000o = c2457OooOo0Arr2;
            c2457OooOo0Arr = c2457OooOo0Arr2;
        }
        C2457OooOo0 c2457OooOo0 = c2457OooOo0Arr[i];
        if (c2457OooOo0 != null) {
            return c2457OooOo0;
        }
        C2457OooOo0 c2457OooOo1 = new C2457OooOo0(i);
        c2457OooOo0Arr[i] = c2457OooOo1;
        return c2457OooOo1;
    }

    public final void o0000O(int i) {
        this.o000000o = (1 << i) | this.o000000o;
        if (this.o000000O) {
            return;
        }
        C1864jG.o000O00O(this.OoooO00.getDecorView(), this.o00000);
        this.o000000O = true;
    }

    public final boolean o0000O0(C2457OooOo0 c2457OooOo0) {
        View view = c2457OooOo0.OooO;
        if (view != null) {
            c2457OooOo0.OooO0oo = view;
            return true;
        }
        if (c2457OooOo0.OooOO0 == null) {
            return false;
        }
        if (this.OoooOo0 == null) {
            this.OoooOo0 = new C2458OooOo0O();
        }
        View view2 = (View) c2457OooOo0.OooO0OO(this.OoooOo0);
        c2457OooOo0.OooO0oo = view2;
        return view2 != null;
    }

    public final CharSequence o0000O00() {
        Object obj = this.Oooo0oo;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.o000oOoO;
    }

    public final boolean o0000O0O(C2457OooOo0 c2457OooOo0) {
        c2457OooOo0.OooO0oo(o00000O());
        c2457OooOo0.OooO0oO = new OooOo00(c2457OooOo0.OooOO0o);
        c2457OooOo0.OooO0OO = 81;
        return true;
    }

    public boolean o0000OO() {
        boolean z = this.o00oO0O;
        this.o00oO0O = false;
        C2457OooOo0 c2457OooOo0O00000oo = o00000oo(0, false);
        if (c2457OooOo0O00000oo != null && c2457OooOo0O00000oo.OooOOOO) {
            if (!z) {
                o0OOO0o(c2457OooOo0O00000oo, true);
            }
            return true;
        }
        AbstractC2274o000O abstractC2274o000O = this.OoooOoO;
        if (abstractC2274o000O != null) {
            abstractC2274o000O.OooO0OO();
            return true;
        }
        AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = OooOoo();
        return abstractC2290o000OO0OOooOoo != null && abstractC2290o000OO0OOooOoo.OooOOO0();
    }

    public int o0000OO0(@InterfaceC1485da Context context, int i) {
        AbstractC2454OooOOo abstractC2454OooOOoO0000Ooo;
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i != 0) {
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    abstractC2454OooOOoO0000Ooo = o00000Oo(context);
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                abstractC2454OooOOoO0000Ooo = o0000Ooo(context);
            }
            return abstractC2454OooOOoO0000Ooo.OooO0OO();
        }
        return i;
    }

    public boolean o0000OOO(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.o00oO0O = (keyEvent.getFlags() & 128) != 0;
        } else if (i == 82) {
            o0000OOo(0, keyEvent);
            return true;
        }
        return false;
    }

    public final boolean o0000OOo(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        C2457OooOo0 c2457OooOo0O00000oo = o00000oo(i, true);
        if (c2457OooOo0O00000oo.OooOOOO) {
            return false;
        }
        return o0000oOo(c2457OooOo0O00000oo, keyEvent);
    }

    public boolean o0000Oo(int i, KeyEvent keyEvent) {
        if (i != 4) {
            if (i == 82) {
                o0000OoO(0, keyEvent);
                return true;
            }
        } else if (o0000OO()) {
            return true;
        }
        return false;
    }

    public boolean o0000Oo0(int i, KeyEvent keyEvent) {
        AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = OooOoo();
        if (abstractC2290o000OO0OOooOoo != null && abstractC2290o000OO0OOooOoo.Oooo0OO(i, keyEvent)) {
            return true;
        }
        C2457OooOo0 c2457OooOo0 = this.o00oO0o;
        if (c2457OooOo0 != null && o0000oOO(c2457OooOo0, keyEvent.getKeyCode(), keyEvent, 1)) {
            C2457OooOo0 c2457OooOo1 = this.o00oO0o;
            if (c2457OooOo1 != null) {
                c2457OooOo1.OooOOO = true;
            }
            return true;
        }
        if (this.o00oO0o == null) {
            C2457OooOo0 c2457OooOo0O00000oo = o00000oo(0, true);
            o0000oOo(c2457OooOo0O00000oo, keyEvent);
            boolean zO0000oOO = o0000oOO(c2457OooOo0O00000oo, keyEvent.getKeyCode(), keyEvent, 1);
            c2457OooOo0O00000oo.OooOOO0 = false;
            if (zO0000oOO) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    public final boolean o0000OoO(int i, KeyEvent keyEvent) {
        boolean zO0000oOo;
        AudioManager audioManager;
        InterfaceC3464oOO0000o interfaceC3464oOO0000o;
        if (this.OoooOoO != null) {
            return false;
        }
        boolean zOooOO0o = true;
        C2457OooOo0 c2457OooOo0O00000oo = o00000oo(i, true);
        if (i != 0 || (interfaceC3464oOO0000o = this.OoooOOO) == null || !interfaceC3464oOO0000o.OooO0oo() || ViewConfiguration.get(this.Oooo).hasPermanentMenuKey()) {
            boolean z = c2457OooOo0O00000oo.OooOOOO;
            if (z || c2457OooOo0O00000oo.OooOOO) {
                o0OOO0o(c2457OooOo0O00000oo, true);
                zOooOO0o = z;
            } else if (c2457OooOo0O00000oo.OooOOO0) {
                if (c2457OooOo0O00000oo.OooOOo) {
                    c2457OooOo0O00000oo.OooOOO0 = false;
                    zO0000oOo = o0000oOo(c2457OooOo0O00000oo, keyEvent);
                } else {
                    zO0000oOo = true;
                }
                if (zO0000oOo) {
                    o0000o(c2457OooOo0O00000oo, keyEvent);
                } else {
                    zOooOO0o = false;
                }
            } else {
                zOooOO0o = false;
            }
        } else if (this.OoooOOO.OooO0o0()) {
            zOooOO0o = this.OoooOOO.OooOO0o();
        } else if (this.o0ooOoO || !o0000oOo(c2457OooOo0O00000oo, keyEvent)) {
            zOooOO0o = false;
        } else {
            zOooOO0o = this.OoooOOO.OooOOO0();
        }
        if (zOooOO0o && (audioManager = (AudioManager) this.Oooo.getApplicationContext().getSystemService("audio")) != null) {
            audioManager.playSoundEffect(0);
        }
        return zOooOO0o;
    }

    public final AbstractC2454OooOOo o0000Ooo(@InterfaceC1485da Context context) {
        if (this.o000OOo == null) {
            this.o000OOo = new C2456OooOOoo(OB.OooO00o(context));
        }
        return this.o000OOo;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public final void o0000o(C2457OooOo0 c2457OooOo0, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (c2457OooOo0.OooOOOO || this.o0ooOoO) {
            return;
        }
        if (c2457OooOo0.OooO00o == 0 && (this.Oooo.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackO0000oo = o0000oo();
        if (callbackO0000oo != null && !callbackO0000oo.onMenuOpened(c2457OooOo0.OooO00o, c2457OooOo0.OooOO0)) {
            o0OOO0o(c2457OooOo0, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.Oooo.getSystemService("window");
        if (windowManager != null && o0000oOo(c2457OooOo0, keyEvent)) {
            ViewGroup viewGroup = c2457OooOo0.OooO0oO;
            if (viewGroup != null && !c2457OooOo0.OooOOo0) {
                View view = c2457OooOo0.OooO;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                }
                c2457OooOo0.OooOOO = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, c2457OooOo0.OooO0Oo, c2457OooOo0.OooO0o0, C5118rg.OooO0o0, 8519680, -3);
                layoutParams2.gravity = c2457OooOo0.OooO0OO;
                layoutParams2.windowAnimations = c2457OooOo0.OooO0o;
                windowManager.addView(c2457OooOo0.OooO0oO, layoutParams2);
                c2457OooOo0.OooOOOO = true;
                if (c2457OooOo0.OooO00o == 0) {
                    o000O0Oo();
                }
            }
            if (viewGroup == null) {
                if (!o0000O0O(c2457OooOo0) || c2457OooOo0.OooO0oO == null) {
                    return;
                }
            } else if (c2457OooOo0.OooOOo0 && viewGroup.getChildCount() > 0) {
                c2457OooOo0.OooO0oO.removeAllViews();
            }
            if (!o0000O0(c2457OooOo0) || !c2457OooOo0.OooO0Oo()) {
                c2457OooOo0.OooOOo0 = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = c2457OooOo0.OooO0oo.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            c2457OooOo0.OooO0oO.setBackgroundResource(c2457OooOo0.OooO0O0);
            ViewParent parent = c2457OooOo0.OooO0oo.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(c2457OooOo0.OooO0oo);
            }
            c2457OooOo0.OooO0oO.addView(c2457OooOo0.OooO0oo, layoutParams3);
            if (!c2457OooOo0.OooO0oo.hasFocus()) {
                c2457OooOo0.OooO0oo.requestFocus();
            }
            i = -2;
            c2457OooOo0.OooOOO = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i, -2, c2457OooOo0.OooO0Oo, c2457OooOo0.OooO0o0, C5118rg.OooO0o0, 8519680, -3);
            layoutParams4.gravity = c2457OooOo0.OooO0OO;
            layoutParams4.windowAnimations = c2457OooOo0.OooO0o;
            windowManager.addView(c2457OooOo0.OooO0oO, layoutParams4);
            c2457OooOo0.OooOOOO = true;
            if (c2457OooOo0.OooO00o == 0) {
                o000O0Oo();
            }
        }
    }

    public void o0000o0(int i) {
        AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo;
        if (i != 108 || (abstractC2290o000OO0OOooOoo = OooOoo()) == null) {
            return;
        }
        abstractC2290o000OO0OOooOoo.OooOOO(true);
    }

    public void o0000o0O(int i) {
        if (i == 108) {
            AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = OooOoo();
            if (abstractC2290o000OO0OOooOoo != null) {
                abstractC2290o000OO0OOooOoo.OooOOO(false);
                return;
            }
            return;
        }
        if (i == 0) {
            C2457OooOo0 c2457OooOo0O00000oo = o00000oo(i, true);
            if (c2457OooOo0O00000oo.OooOOOO) {
                o0OOO0o(c2457OooOo0O00000oo, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final void o0000oO() {
        JI ji;
        AbstractC2290o000OO0O abstractC2290o000OO0O;
        o000000O();
        if (this.ooOO && this.OoooO == null) {
            Object obj = this.Oooo0oo;
            if (!(obj instanceof Activity)) {
                if (obj instanceof Dialog) {
                    ji = new JI((Dialog) this.Oooo0oo);
                }
                abstractC2290o000OO0O = this.OoooO;
                if (abstractC2290o000OO0O != null) {
                    abstractC2290o000OO0O.OoooOOo(this.o00000O0);
                }
            }
            ji = new JI((Activity) this.Oooo0oo, this.o00O0O);
            this.OoooO = ji;
            abstractC2290o000OO0O = this.OoooO;
            if (abstractC2290o000OO0O != null) {
                abstractC2290o000OO0O.OoooOOo(this.o00000O0);
            }
        }
    }

    public final AbstractC2290o000OO0O o0000oO0() {
        return this.OoooO;
    }

    public final boolean o0000oOO(C2457OooOo0 c2457OooOo0, int i, KeyEvent keyEvent, int i2) {
        C0177OooO0o0 c0177OooO0o0;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c2457OooOo0.OooOOO0 || o0000oOo(c2457OooOo0, keyEvent)) && (c0177OooO0o0 = c2457OooOo0.OooOO0) != null) {
            zPerformShortcut = c0177OooO0o0.performShortcut(i, keyEvent, i2);
        }
        if (zPerformShortcut && (i2 & 1) == 0 && this.OoooOOO == null) {
            o0OOO0o(c2457OooOo0, true);
        }
        return zPerformShortcut;
    }

    public final boolean o0000oOo(C2457OooOo0 c2457OooOo0, KeyEvent keyEvent) {
        InterfaceC3464oOO0000o interfaceC3464oOO0000o;
        InterfaceC3464oOO0000o interfaceC3464oOO0000o2;
        InterfaceC3464oOO0000o interfaceC3464oOO0000o3;
        if (this.o0ooOoO) {
            return false;
        }
        if (c2457OooOo0.OooOOO0) {
            return true;
        }
        C2457OooOo0 c2457OooOo1 = this.o00oO0o;
        if (c2457OooOo1 != null && c2457OooOo1 != c2457OooOo0) {
            o0OOO0o(c2457OooOo1, false);
        }
        Window.Callback callbackO0000oo = o0000oo();
        if (callbackO0000oo != null) {
            c2457OooOo0.OooO = callbackO0000oo.onCreatePanelView(c2457OooOo0.OooO00o);
        }
        int i = c2457OooOo0.OooO00o;
        boolean z = i == 0 || i == 108;
        if (z && (interfaceC3464oOO0000o3 = this.OoooOOO) != null) {
            interfaceC3464oOO0000o3.OooO0o();
        }
        if (c2457OooOo0.OooO == null && (!z || !(o0000oO0() instanceof C2167nA))) {
            C0177OooO0o0 c0177OooO0o0 = c2457OooOo0.OooOO0;
            if (c0177OooO0o0 == null || c2457OooOo0.OooOOo) {
                if (c0177OooO0o0 == null && (!o000OO(c2457OooOo0) || c2457OooOo0.OooOO0 == null)) {
                    return false;
                }
                if (z && this.OoooOOO != null) {
                    if (this.OoooOOo == null) {
                        this.OoooOOo = new OooOO0();
                    }
                    this.OoooOOO.OooO0Oo(c2457OooOo0.OooOO0, this.OoooOOo);
                }
                c2457OooOo0.OooOO0.o00Oo0();
                if (!callbackO0000oo.onCreatePanelMenu(c2457OooOo0.OooO00o, c2457OooOo0.OooOO0)) {
                    c2457OooOo0.OooO0oO(null);
                    if (z && (interfaceC3464oOO0000o = this.OoooOOO) != null) {
                        interfaceC3464oOO0000o.OooO0Oo(null, this.OoooOOo);
                    }
                    return false;
                }
                c2457OooOo0.OooOOo = false;
            }
            c2457OooOo0.OooOO0.o00Oo0();
            Bundle bundle = c2457OooOo0.OooOo0;
            if (bundle != null) {
                c2457OooOo0.OooOO0.OoooOO0(bundle);
                c2457OooOo0.OooOo0 = null;
            }
            if (!callbackO0000oo.onPreparePanel(0, c2457OooOo0.OooO, c2457OooOo0.OooOO0)) {
                if (z && (interfaceC3464oOO0000o2 = this.OoooOOO) != null) {
                    interfaceC3464oOO0000o2.OooO0Oo(null, this.OoooOOo);
                }
                c2457OooOo0.OooOO0.o00O0O();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            c2457OooOo0.OooOOOo = z2;
            c2457OooOo0.OooOO0.setQwertyMode(z2);
            c2457OooOo0.OooOO0.o00O0O();
        }
        c2457OooOo0.OooOOO0 = true;
        c2457OooOo0.OooOOO = false;
        this.o00oO0o = c2457OooOo0;
        return true;
    }

    public final Window.Callback o0000oo() {
        return this.OoooO00.getCallback();
    }

    public final void o0000oo0(boolean z) {
        InterfaceC3464oOO0000o interfaceC3464oOO0000o = this.OoooOOO;
        if (interfaceC3464oOO0000o == null || !interfaceC3464oOO0000o.OooO0oo() || (ViewConfiguration.get(this.Oooo).hasPermanentMenuKey() && !this.OoooOOO.OooOO0O())) {
            C2457OooOo0 c2457OooOo0O00000oo = o00000oo(0, true);
            c2457OooOo0O00000oo.OooOOo0 = true;
            o0OOO0o(c2457OooOo0O00000oo, false);
            o0000o(c2457OooOo0O00000oo, null);
            return;
        }
        Window.Callback callbackO0000oo = o0000oo();
        if (this.OoooOOO.OooO0o0() && z) {
            this.OoooOOO.OooOO0o();
            if (this.o0ooOoO) {
                return;
            }
            callbackO0000oo.onPanelClosed(AbstractC2443o00OoO0o.Oooo0o0, o00000oo(0, true).OooOO0);
            return;
        }
        if (callbackO0000oo == null || this.o0ooOoO) {
            return;
        }
        if (this.o000000O && (this.o000000o & 1) != 0) {
            this.OoooO00.getDecorView().removeCallbacks(this.o00000);
            this.o00000.run();
        }
        C2457OooOo0 c2457OooOo0O00000oo2 = o00000oo(0, true);
        C0177OooO0o0 c0177OooO0o0 = c2457OooOo0O00000oo2.OooOO0;
        if (c0177OooO0o0 == null || c2457OooOo0O00000oo2.OooOOo || !callbackO0000oo.onPreparePanel(0, c2457OooOo0O00000oo2.OooO, c0177OooO0o0)) {
            return;
        }
        callbackO0000oo.onMenuOpened(AbstractC2443o00OoO0o.Oooo0o0, c2457OooOo0O00000oo2.OooOO0);
        this.OoooOOO.OooOOO0();
    }

    public final int o0000ooO(int i) {
        if (i == 8) {
            return AbstractC2443o00OoO0o.Oooo0o0;
        }
        return i == 9 ? AbstractC2443o00OoO0o.Oooo0o : i;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    public final boolean o000O0(int i, @InterfaceC0711Ka oO0000OO oo0000oo, boolean z) {
        boolean z2;
        Configuration configurationO0Oo0oo = o0Oo0oo(this.Oooo, i, oo0000oo, null, false);
        int iO00000OO = o00000OO(this.Oooo);
        Configuration configuration = this.o0OOO0o;
        if (configuration == null) {
            configuration = this.Oooo.getResources().getConfiguration();
        }
        int i2 = configuration.uiMode & 48;
        int i3 = configurationO0Oo0oo.uiMode & 48;
        oO0000OO oo0000ooO00000oO = o00000oO(configuration);
        oO0000OO oo0000ooO00000oO2 = oo0000oo == null ? null : o00000oO(configurationO0Oo0oo);
        int i4 = i2 != i3 ? 512 : 0;
        if (oo0000ooO00000oO2 != null && !oo0000ooO00000oO.equals(oo0000ooO00000oO2)) {
            i4 |= 8196;
        }
        boolean z3 = true;
        if (((~iO00000OO) & i4) != 0 && z && this.o0ooOO0 && (o0000oo || this.o0ooOOo)) {
            Object obj = this.Oooo0oo;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z2 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i4 & 8192) != 0) {
                    ((Activity) this.Oooo0oo).getWindow().getDecorView().setLayoutDirection(configurationO0Oo0oo.getLayoutDirection());
                }
                C2298o000OOo0.Oooo0o0((Activity) this.Oooo0oo);
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (z2 || i4 == 0) {
            z3 = z2;
        } else {
            o000OO0O(i3, oo0000ooO00000oO2, (i4 & iO00000OO) == i4, null);
        }
        if (z3) {
            Object obj2 = this.Oooo0oo;
            if (obj2 instanceof ActivityC2417o00OOO00) {
                if ((i4 & 512) != 0) {
                    ((ActivityC2417o00OOO00) obj2).o00000O0(i);
                }
                if ((i4 & 4) != 0) {
                    ((ActivityC2417o00OOO00) this.Oooo0oo).o00000(oo0000oo);
                }
            }
        }
        if (oo0000ooO00000oO2 != null) {
            o000O000(o00000oO(this.Oooo.getResources().getConfiguration()));
        }
        return z3;
    }

    @InterfaceC0711Ka
    public final ActivityC2417o00OOO00 o000O00() {
        for (Context baseContext = this.Oooo; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof ActivityC2417o00OOO00) {
                return (ActivityC2417o00OOO00) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    public void o000O000(oO0000OO oo0000oo) {
        if (Build.VERSION.SDK_INT >= 24) {
            OooOOO0.OooO0OO(oo0000oo);
        } else {
            Locale.setDefault(oo0000oo.OooO0Oo(0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o000O00O(Configuration configuration) {
        Activity activity = (Activity) this.Oooo0oo;
        if (activity instanceof O0O000O) {
            if (!((O0O000O) activity).OooO00o().OooO0O0().OooO0Oo(AbstractC0265OooO0oo.OooO0O0.CREATED)) {
                return;
            }
        } else if (!this.o0ooOOo || this.o0ooOoO) {
            return;
        }
        activity.onConfigurationChanged(configuration);
    }

    public AbstractC2274o000O o000O0O(@InterfaceC1485da AbstractC2274o000O.OooO00o oooO00o) {
        AbstractC2274o000O abstractC2274o000OOooOO0o;
        Context c3788oOo00OOo;
        InterfaceC2430o00Oo00 interfaceC2430o00Oo00;
        o000000();
        AbstractC2274o000O abstractC2274o000O = this.OoooOoO;
        if (abstractC2274o000O != null) {
            abstractC2274o000O.OooO0OO();
        }
        if (!(oooO00o instanceof OooOO0O)) {
            oooO00o = new OooOO0O(oooO00o);
        }
        InterfaceC2430o00Oo00 interfaceC2430o00Oo01 = this.OoooO0O;
        if (interfaceC2430o00Oo01 == null || this.o0ooOoO) {
            abstractC2274o000OOooOO0o = null;
        } else {
            try {
                abstractC2274o000OOooOO0o = interfaceC2430o00Oo01.OooOO0o(oooO00o);
            } catch (AbstractMethodError unused) {
                abstractC2274o000OOooOO0o = null;
            }
        }
        if (abstractC2274o000OOooOO0o != null) {
            this.OoooOoO = abstractC2274o000OOooOO0o;
        } else {
            if (this.OoooOoo == null) {
                if (this.o00Ooo) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.Oooo.getTheme();
                    theme.resolveAttribute(C5554yj.OooO0O0.OooOO0, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.Oooo.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        c3788oOo00OOo = new C3788oOo00OOo(this.Oooo, 0);
                        c3788oOo00OOo.getTheme().setTo(themeNewTheme);
                    } else {
                        c3788oOo00OOo = this.Oooo;
                    }
                    this.OoooOoo = new ActionBarContextView(c3788oOo00OOo);
                    PopupWindow popupWindow = new PopupWindow(c3788oOo00OOo, (AttributeSet) null, C5554yj.OooO0O0.OooOoO0);
                    this.Ooooo00 = popupWindow;
                    C0518Dg.OooO0Oo(popupWindow, 2);
                    this.Ooooo00.setContentView(this.OoooOoo);
                    this.Ooooo00.setWidth(-1);
                    c3788oOo00OOo.getTheme().resolveAttribute(C5554yj.OooO0O0.OooO0Oo, typedValue, true);
                    this.OoooOoo.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, c3788oOo00OOo.getResources().getDisplayMetrics()));
                    this.Ooooo00.setHeight(-2);
                    this.Ooooo0o = new OooO0o();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.Oooooo0.findViewById(C5554yj.C5557OooO0oO.OooOO0o);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(o00000O()));
                        this.OoooOoo = (ActionBarContextView) viewStubCompat.OooO00o();
                    }
                }
            }
            if (this.OoooOoo != null) {
                o000000();
                this.OoooOoo.OooOo00();
                Ru ru = new Ru(this.OoooOoo.getContext(), this.OoooOoo, oooO00o, this.Ooooo00 == null);
                if (oooO00o.OooO00o(ru, ru.OooO0o0())) {
                    ru.OooOO0O();
                    this.OoooOoo.OooOOo0(ru);
                    this.OoooOoO = ru;
                    if (o000OoO()) {
                        this.OoooOoo.setAlpha(0.0f);
                        SG sgOooO0O0 = C1864jG.OooO0oO(this.OoooOoo).OooO0O0(1.0f);
                        this.OooooO0 = sgOooO0O0;
                        sgOooO0O0.OooOo0(new C2450OooO0oO());
                    } else {
                        this.OoooOoo.setAlpha(1.0f);
                        this.OoooOoo.setVisibility(0);
                        if (this.OoooOoo.getParent() instanceof View) {
                            C1864jG.o000O0oO((View) this.OoooOoo.getParent());
                        }
                    }
                    if (this.Ooooo00 != null) {
                        this.OoooO00.getDecorView().post(this.Ooooo0o);
                    }
                } else {
                    this.OoooOoO = null;
                }
            }
        }
        AbstractC2274o000O abstractC2274o000O2 = this.OoooOoO;
        if (abstractC2274o000O2 != null && (interfaceC2430o00Oo00 = this.OoooO0O) != null) {
            interfaceC2430o00Oo00.Oooo0(abstractC2274o000O2);
        }
        o000O0Oo();
        return this.OoooOoO;
    }

    public final int o000O0O0(@InterfaceC0711Ka C2109mJ c2109mJ, @InterfaceC0711Ka Rect rect) {
        int iOooOOo;
        boolean z;
        boolean z2;
        if (c2109mJ != null) {
            iOooOOo = c2109mJ.OooOOo();
        } else {
            iOooOOo = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.OoooOoo;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.OoooOoo.getLayoutParams();
            boolean z3 = true;
            if (this.OoooOoo.isShown()) {
                if (this.o00000O == null) {
                    this.o00000O = new Rect();
                    this.o00000OO = new Rect();
                }
                Rect rect2 = this.o00000O;
                Rect rect3 = this.o00000OO;
                if (c2109mJ == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c2109mJ.OooOOOo(), c2109mJ.OooOOo(), c2109mJ.OooOOo0(), c2109mJ.OooOOOO());
                }
                C5076rH.OooO00o(this.Oooooo0, rect2, rect3);
                int i = rect2.top;
                int i2 = rect2.left;
                int i3 = rect2.right;
                C2109mJ c2109mJOo000o = C1864jG.oo000o(this.Oooooo0);
                int iOooOOOo = c2109mJOo000o == null ? 0 : c2109mJOo000o.OooOOOo();
                int iOooOOo0 = c2109mJOo000o == null ? 0 : c2109mJOo000o.OooOOo0();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || this.OoooooO != null) {
                    View view = this.OoooooO;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != iOooOOOo || marginLayoutParams2.rightMargin != iOooOOo0) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = iOooOOOo;
                            marginLayoutParams2.rightMargin = iOooOOo0;
                            this.OoooooO.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.Oooo);
                    this.OoooooO = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iOooOOOo;
                    layoutParams.rightMargin = iOooOOo0;
                    this.Oooooo0.addView(this.OoooooO, -1, layoutParams);
                }
                View view3 = this.OoooooO;
                z3 = view3 != null;
                if (z3 && view3.getVisibility() != 0) {
                    o000O0o0(this.OoooooO);
                }
                if (!this.o00Oo0 && z3) {
                    iOooOOo = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.OoooOoo.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.OoooooO;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        return iOooOOo;
    }

    public void o000O0Oo() {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedCallback onBackInvokedCallbackOooO0O0;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zO000Ooo = o000Ooo();
            if (zO000Ooo && this.o00000oO == null) {
                onBackInvokedCallbackOooO0O0 = OooOOOO.OooO0O0(this.o0000Ooo, this);
            } else {
                if (zO000Ooo || (onBackInvokedCallback = this.o00000oO) == null) {
                    return;
                }
                OooOOOO.OooO0OO(this.o0000Ooo, onBackInvokedCallback);
                onBackInvokedCallbackOooO0O0 = null;
            }
            this.o00000oO = onBackInvokedCallbackOooO0O0;
        }
    }

    public final boolean o000O0o(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.OoooO00.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    public final void o000O0o0(View view) {
        Context context;
        int i;
        if ((C1864jG.o000000o(view) & 8192) != 0) {
            context = this.Oooo;
            i = C5554yj.C5555OooO0Oo.OooO0oO;
        } else {
            context = this.Oooo;
            i = C5554yj.C5555OooO0Oo.OooO0o;
        }
        view.setBackgroundColor(C3284oO0O0oO.OooO0oO(context, i));
    }

    public final boolean o000OO(C2457OooOo0 c2457OooOo0) {
        Resources.Theme themeNewTheme;
        Context context = this.Oooo;
        int i = c2457OooOo0.OooO00o;
        if ((i == 0 || i == 108) && this.OoooOOO != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(C5554yj.OooO0O0.OooOO0, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(C5554yj.OooO0O0.OooOO0O, typedValue, true);
            } else {
                theme.resolveAttribute(C5554yj.OooO0O0.OooOO0O, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                C3788oOo00OOo c3788oOo00OOo = new C3788oOo00OOo(context, 0);
                c3788oOo00OOo.getTheme().setTo(themeNewTheme);
                context = c3788oOo00OOo;
            }
        }
        C0177OooO0o0 c0177OooO0o0 = new C0177OooO0o0(context);
        c0177OooO0o0.OoooOo0(this);
        c2457OooOo0.OooO0oO(c0177OooO0o0);
        return true;
    }

    public final void o000OO0O(int i, @InterfaceC0711Ka oO0000OO oo0000oo, boolean z, @InterfaceC0711Ka Configuration configuration) {
        Resources resources = this.Oooo.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        if (oo0000oo != null) {
            o000(configuration2, oo0000oo);
        }
        resources.updateConfiguration(configuration2, null);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26) {
            C0850Om.OooO00o(resources);
        }
        int i3 = this.o0OO00O;
        if (i3 != 0) {
            this.Oooo.setTheme(i3);
            if (i2 >= 23) {
                this.Oooo.getTheme().applyStyle(this.o0OO00O, true);
            }
        }
        if (z && (this.Oooo0oo instanceof Activity)) {
            o000O00O(configuration2);
        }
    }

    public void o000OOo(int i) {
        C2457OooOo0 c2457OooOo0O00000oo;
        C2457OooOo0 c2457OooOo0O00000oo2 = o00000oo(i, true);
        if (c2457OooOo0O00000oo2.OooOO0 != null) {
            Bundle bundle = new Bundle();
            c2457OooOo0O00000oo2.OooOO0.OoooOOO(bundle);
            if (bundle.size() > 0) {
                c2457OooOo0O00000oo2.OooOo0 = bundle;
            }
            c2457OooOo0O00000oo2.OooOO0.o00Oo0();
            c2457OooOo0O00000oo2.OooOO0.clear();
        }
        c2457OooOo0O00000oo2.OooOOo = true;
        c2457OooOo0O00000oo2.OooOOo0 = true;
        if ((i != 108 && i != 0) || this.OoooOOO == null || (c2457OooOo0O00000oo = o00000oo(0, false)) == null) {
            return;
        }
        c2457OooOo0O00000oo.OooOOO0 = false;
        o0000oOo(c2457OooOo0O00000oo, null);
    }

    public final void o000Oo0() {
        if (this.OooooOo) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final boolean o000OoO() {
        ViewGroup viewGroup;
        return this.OooooOo && (viewGroup = this.Oooooo0) != null && viewGroup.isLaidOut();
    }

    public boolean o000Ooo() {
        if (this.o0000Ooo == null) {
            return false;
        }
        C2457OooOo0 c2457OooOo0O00000oo = o00000oo(0, false);
        return (c2457OooOo0O00000oo != null && c2457OooOo0O00000oo.OooOOOO) || this.OoooOoO != null;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public boolean o000oOoO(int i) {
        int iO0000ooO = o0000ooO(i);
        if (this.o00o0O && iO0000ooO == 108) {
            return false;
        }
        if (this.ooOO && iO0000ooO == 1) {
            this.ooOO = false;
        }
        if (iO0000ooO == 1) {
            o000Oo0();
            this.o00o0O = true;
            return true;
        }
        if (iO0000ooO == 2) {
            o000Oo0();
            this.Ooooooo = true;
            return true;
        }
        if (iO0000ooO == 5) {
            o000Oo0();
            this.o0OoOo0 = true;
            return true;
        }
        if (iO0000ooO == 10) {
            o000Oo0();
            this.o00Oo0 = true;
            return true;
        }
        if (iO0000ooO == 108) {
            o000Oo0();
            this.ooOO = true;
            return true;
        }
        if (iO0000ooO != 109) {
            return this.OoooO00.requestFeature(iO0000ooO);
        }
        o000Oo0();
        this.o00O0O = true;
        return true;
    }

    public final boolean o00Oo0(boolean z) {
        return o00Ooo(z, true);
    }

    public final boolean o00Ooo(boolean z, boolean z2) {
        if (this.o0ooOoO) {
            return false;
        }
        int iO00oO0o = o00oO0o();
        int iO0000OO0 = o0000OO0(this.Oooo, iO00oO0o);
        oO0000OO oo0000ooOo000o = Build.VERSION.SDK_INT < 33 ? oo000o(this.Oooo) : null;
        if (!z2 && oo0000ooOo000o != null) {
            oo0000ooOo000o = o00000oO(this.Oooo.getResources().getConfiguration());
        }
        boolean zO000O0 = o000O0(iO0000OO0, oo0000ooOo000o, z);
        if (iO00oO0o == 0) {
            o0000Ooo(this.Oooo).OooO0o();
        } else {
            AbstractC2454OooOOo abstractC2454OooOOo = this.o000OOo;
            if (abstractC2454OooOOo != null) {
                abstractC2454OooOOo.OooO00o();
            }
        }
        if (iO00oO0o == 3) {
            o00000Oo(this.Oooo).OooO0o();
        } else {
            AbstractC2454OooOOo abstractC2454OooOOo2 = this.o000000;
            if (abstractC2454OooOOo2 != null) {
                abstractC2454OooOOo2.OooO00o();
            }
        }
        return zO000O0;
    }

    public final void o00o0O() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.Oooooo0.findViewById(android.R.id.content);
        View decorView = this.OoooO00.getDecorView();
        contentFrameLayout.OooO0O0(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.Oooo.obtainStyledAttributes(C5554yj.OooOOO0.o0000oO);
        typedArrayObtainStyledAttributes.getValue(C5554yj.OooOOO0.o00OO0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(C5554yj.OooOOO0.o00OO0O0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o00OO00O)) {
            typedArrayObtainStyledAttributes.getValue(C5554yj.OooOOO0.o00OO00O, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o00OO00o)) {
            typedArrayObtainStyledAttributes.getValue(C5554yj.OooOOO0.o00OO00o, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o00O)) {
            typedArrayObtainStyledAttributes.getValue(C5554yj.OooOOO0.o00O, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o00OO000)) {
            typedArrayObtainStyledAttributes.getValue(C5554yj.OooOOO0.o00OO000, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    public void o00oO0O(int i, C2457OooOo0 c2457OooOo0, Menu menu) {
        if (menu == null) {
            if (c2457OooOo0 == null && i >= 0) {
                C2457OooOo0[] c2457OooOo0Arr = this.oo000o;
                if (i < c2457OooOo0Arr.length) {
                    c2457OooOo0 = c2457OooOo0Arr[i];
                }
            }
            if (c2457OooOo0 != null) {
                menu = c2457OooOo0.OooOO0;
            }
        }
        if ((c2457OooOo0 == null || c2457OooOo0.OooOOOO) && !this.o0ooOoO) {
            this.OoooO0.OooO0Oo(this.OoooO00.getCallback(), i, menu);
        }
    }

    public final int o00oO0o() {
        int i = this.o0Oo0oo;
        return i != -100 ? i : AbstractC2443o00OoO0o.OooOo0O();
    }

    public final void o00ooo(@InterfaceC1485da Window window) {
        if (this.OoooO00 != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof C2453OooOOOo) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        C2453OooOOOo c2453OooOOOo = new C2453OooOOOo(callback);
        this.OoooO0 = c2453OooOOOo;
        window.setCallback(c2453OooOOOo);
        Sz szOooo000 = Sz.Oooo000(this.Oooo, null, o0000O00);
        Drawable drawableOooO = szOooo000.OooO(0);
        if (drawableOooO != null) {
            window.setBackgroundDrawable(drawableOooO);
        }
        szOooo000.Oooo0();
        this.OoooO00 = window;
        if (Build.VERSION.SDK_INT < 33 || this.o0000Ooo != null) {
            return;
        }
        Oooooo0(null);
    }

    public boolean o0O0O00(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.Oooo0oo;
        if (((obj instanceof C4904oooooO0o.OooO00o) || (obj instanceof DialogC2474o00OoooO)) && (decorView = this.OoooO00.getDecorView()) != null && C4904oooooO0o.OooO0Oo(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.OoooO0.OooO0O0(this.OoooO00.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? o0000OOO(keyCode, keyEvent) : o0000Oo(keyCode, keyEvent);
    }

    public final ViewGroup o0OO00O() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.Oooo.obtainStyledAttributes(C5554yj.OooOOO0.o0000oO);
        if (!typedArrayObtainStyledAttributes.hasValue(C5554yj.OooOOO0.o00O0oo0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00OO0O, false)) {
            o000oOoO(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00O0oo0, false)) {
            o000oOoO(AbstractC2443o00OoO0o.Oooo0o0);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00O0oo, false)) {
            o000oOoO(AbstractC2443o00OoO0o.Oooo0o);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00O0ooo, false)) {
            o000oOoO(10);
        }
        this.o00Ooo = typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o0000O0, false);
        typedArrayObtainStyledAttributes.recycle();
        o000000o();
        this.OoooO00.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.Oooo);
        if (this.o00o0O) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.o00Oo0 ? C5554yj.OooOO0.OooOo0o : C5554yj.OooOO0.OooOo0O, (ViewGroup) null);
        } else if (this.o00Ooo) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(C5554yj.OooOO0.OooOOO0, (ViewGroup) null);
            this.o00O0O = false;
            this.ooOO = false;
        } else if (this.ooOO) {
            TypedValue typedValue = new TypedValue();
            this.Oooo.getTheme().resolveAttribute(C5554yj.OooO0O0.OooOO0, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C3788oOo00OOo(this.Oooo, typedValue.resourceId) : this.Oooo).inflate(C5554yj.OooOO0.OooOo, (ViewGroup) null);
            InterfaceC3464oOO0000o interfaceC3464oOO0000o = (InterfaceC3464oOO0000o) viewGroup.findViewById(C5554yj.C5557OooO0oO.OooOo);
            this.OoooOOO = interfaceC3464oOO0000o;
            interfaceC3464oOO0000o.setWindowCallback(o0000oo());
            if (this.o00O0O) {
                this.OoooOOO.OooOOOO(AbstractC2443o00OoO0o.Oooo0o);
            }
            if (this.Ooooooo) {
                this.OoooOOO.OooOOOO(2);
            }
            if (this.o0OoOo0) {
                this.OoooOOO.OooOOOO(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.ooOO + ", windowActionBarOverlay: " + this.o00O0O + ", android:windowIsFloating: " + this.o00Ooo + ", windowActionModeOverlay: " + this.o00Oo0 + ", windowNoTitle: " + this.o00o0O + " }");
        }
        C1864jG.o000oo0o(viewGroup, new OooO0OO());
        if (this.OoooOOO == null) {
            this.Oooooo = (TextView) viewGroup.findViewById(C5554yj.C5557OooO0oO.o00oO0o);
        }
        C5076rH.OooO0OO(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C5554yj.C5557OooO0oO.OooO0O0);
        ViewGroup viewGroup2 = (ViewGroup) this.OoooO00.findViewById(android.R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(android.R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.OoooO00.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C2449OooO0o0());
        return viewGroup;
    }

    public void o0OOO0o(C2457OooOo0 c2457OooOo0, boolean z) {
        ViewGroup viewGroup;
        InterfaceC3464oOO0000o interfaceC3464oOO0000o;
        if (z && c2457OooOo0.OooO00o == 0 && (interfaceC3464oOO0000o = this.OoooOOO) != null && interfaceC3464oOO0000o.OooO0o0()) {
            o0ooOO0(c2457OooOo0.OooOO0);
            return;
        }
        WindowManager windowManager = (WindowManager) this.Oooo.getSystemService("window");
        if (windowManager != null && c2457OooOo0.OooOOOO && (viewGroup = c2457OooOo0.OooO0oO) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                o00oO0O(c2457OooOo0.OooO00o, c2457OooOo0, null);
            }
        }
        c2457OooOo0.OooOOO0 = false;
        c2457OooOo0.OooOOO = false;
        c2457OooOo0.OooOOOO = false;
        c2457OooOo0.OooO0oo = null;
        c2457OooOo0.OooOOo0 = true;
        if (this.o00oO0o == c2457OooOo0) {
            this.o00oO0o = null;
        }
        if (c2457OooOo0.OooO00o == 0) {
            o000O0Oo();
        }
    }

    @InterfaceC1485da
    public final Configuration o0Oo0oo(@InterfaceC1485da Context context, int i, @InterfaceC0711Ka oO0000OO oo0000oo, @InterfaceC0711Ka Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (oo0000oo != null) {
            o000(configuration2, oo0000oo);
        }
        return configuration2;
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public AbstractC2274o000O o0OoOo0(@InterfaceC1485da AbstractC2274o000O.OooO00o oooO00o) {
        InterfaceC2430o00Oo00 interfaceC2430o00Oo00;
        if (oooO00o == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC2274o000O abstractC2274o000O = this.OoooOoO;
        if (abstractC2274o000O != null) {
            abstractC2274o000O.OooO0OO();
        }
        OooOO0O oooOO0O = new OooOO0O(oooO00o);
        AbstractC2290o000OO0O abstractC2290o000OO0OOooOoo = OooOoo();
        if (abstractC2290o000OO0OOooOoo != null) {
            AbstractC2274o000O abstractC2274o000OO000000 = abstractC2290o000OO0OOooOoo.o000000(oooOO0O);
            this.OoooOoO = abstractC2274o000OO000000;
            if (abstractC2274o000OO000000 != null && (interfaceC2430o00Oo00 = this.OoooO0O) != null) {
                interfaceC2430o00Oo00.Oooo0(abstractC2274o000OO000000);
            }
        }
        if (this.OoooOoO == null) {
            this.OoooOoO = o000O0O(oooOO0O);
        }
        o000O0Oo();
        return this.OoooOoO;
    }

    public void o0ooOO0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        if (this.o00ooo) {
            return;
        }
        this.o00ooo = true;
        this.OoooOOO.OooOOOo();
        Window.Callback callbackO0000oo = o0000oo();
        if (callbackO0000oo != null && !this.o0ooOoO) {
            callbackO0000oo.onPanelClosed(AbstractC2443o00OoO0o.Oooo0o0, c0177OooO0o0);
        }
        this.o00ooo = false;
    }

    public final void o0ooOOo() {
        AbstractC2454OooOOo abstractC2454OooOOo = this.o000OOo;
        if (abstractC2454OooOOo != null) {
            abstractC2454OooOOo.OooO00o();
        }
        AbstractC2454OooOOo abstractC2454OooOOo2 = this.o000000;
        if (abstractC2454OooOOo2 != null) {
            abstractC2454OooOOo2.OooO00o();
        }
    }

    public void o0ooOoO(int i) {
        o0OOO0o(o00000oo(i, true), true);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return OooOOo(view, str, context, attributeSet);
    }

    @InterfaceC0711Ka
    public oO0000OO oo000o(@InterfaceC1485da Context context) {
        oO0000OO oo0000ooOooOoOO;
        oO0000OO oo0000ooOooO0oO;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 || (oo0000ooOooOoOO = AbstractC2443o00OoO0o.OooOoOO()) == null) {
            return null;
        }
        oO0000OO oo0000ooO00000oO = o00000oO(context.getApplicationContext().getResources().getConfiguration());
        if (i >= 24) {
            oo0000ooOooO0oO = oO00O00O.OooO0OO(oo0000ooOooOoOO, oo0000ooO00000oO);
        } else {
            oo0000ooOooO0oO = oo0000ooOooOoOO.OooOO0() ? oO0000OO.OooO0oO() : oO0000OO.OooO0OO(C2452OooOO0o.OooO0O0(oo0000ooOooOoOO.OooO0Oo(0)));
        }
        return oo0000ooOooO0oO.OooOO0() ? oo0000ooO00000oO : oo0000ooOooO0oO;
    }

    public void oo0o0Oo() {
        C0177OooO0o0 c0177OooO0o0;
        InterfaceC3464oOO0000o interfaceC3464oOO0000o = this.OoooOOO;
        if (interfaceC3464oOO0000o != null) {
            interfaceC3464oOO0000o.OooOOOo();
        }
        if (this.Ooooo00 != null) {
            this.OoooO00.getDecorView().removeCallbacks(this.Ooooo0o);
            if (this.Ooooo00.isShowing()) {
                try {
                    this.Ooooo00.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.Ooooo00 = null;
        }
        o000000();
        C2457OooOo0 c2457OooOo0O00000oo = o00000oo(0, false);
        if (c2457OooOo0O00000oo == null || (c0177OooO0o0 = c2457OooOo0O00000oo.OooOO0) == null) {
            return;
        }
        c0177OooO0o0.close();
    }

    public LayoutInflaterFactory2C2447o00OoOO0(Dialog dialog, InterfaceC2430o00Oo00 interfaceC2430o00Oo00) {
        this(dialog.getContext(), dialog.getWindow(), interfaceC2430o00Oo00, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public LayoutInflaterFactory2C2447o00OoOO0(Context context, Activity activity, InterfaceC2430o00Oo00 interfaceC2430o00Oo00) {
        this(context, null, interfaceC2430o00Oo00, activity);
    }

    public LayoutInflaterFactory2C2447o00OoOO0(Context context, Window window, InterfaceC2430o00Oo00 interfaceC2430o00Oo00) {
        this(context, window, interfaceC2430o00Oo00, context);
    }

    public LayoutInflaterFactory2C2447o00OoOO0(Context context, Window window, InterfaceC2430o00Oo00 interfaceC2430o00Oo00, Object obj) {
        C1714gt<String, Integer> c1714gt;
        Integer num;
        ActivityC2417o00OOO00 activityC2417o00OOO00O000O00;
        this.OooooO0 = null;
        this.OooooOO = true;
        this.o0Oo0oo = -100;
        this.o00000 = new OooO0O0();
        this.Oooo = context;
        this.OoooO0O = interfaceC2430o00Oo00;
        this.Oooo0oo = obj;
        if (this.o0Oo0oo == -100 && (obj instanceof Dialog) && (activityC2417o00OOO00O000O00 = o000O00()) != null) {
            this.o0Oo0oo = activityC2417o00OOO00O000O00.o0O0O00().OooOo();
        }
        if (this.o0Oo0oo == -100 && (num = (c1714gt = o00000oo).get(obj.getClass().getName())) != null) {
            this.o0Oo0oo = num.intValue();
            c1714gt.remove(obj.getClass().getName());
        }
        if (window != null) {
            o00ooo(window);
        }
        C2480o00o0000.OooO();
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOO0$OooO0o0, reason: case insensitive filesystem */
    public class C2449OooO0o0 implements ContentFrameLayout.OooO00o {
        public C2449OooO0o0() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.OooO00o
        public void onDetachedFromWindow() {
            LayoutInflaterFactory2C2447o00OoOO0.this.oo0o0Oo();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.OooO00o
        public void OooO00o() {
        }
    }

    @Override // com.ninja.engine.AbstractC2443o00OoO0o
    public void OoooO00(Bundle bundle) {
    }

    public void o0000o0o(ViewGroup viewGroup) {
    }
}
