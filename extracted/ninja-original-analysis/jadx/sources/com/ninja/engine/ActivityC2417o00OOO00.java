package com.ninja.engine;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: com.ninja.engine.o00OOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC2417o00OOO00 extends ActivityC4194oo0O0000 implements InterfaceC2430o00Oo00, C1312ay.OooO00o, C2283o000O0o0.OooO0OO {
    public static final String OoooOOO = "androidx:appcompat";
    public AbstractC2443o00OoO0o OoooOO0;
    public Resources o000oOoO;

    /* JADX INFO: renamed from: com.ninja.engine.o00OOO00$OooO00o */
    public class OooO00o implements androidx.savedstate.OooO00o.OooO0OO {
        public OooO00o() {
        }

        @Override // androidx.savedstate.OooO00o.OooO0OO
        @InterfaceC1485da
        public Bundle OooO00o() {
            Bundle bundle = new Bundle();
            ActivityC2417o00OOO00.this.o0O0O00().OoooO00(bundle);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00OOO00$OooO0O0 */
    public class OooO0O0 implements InterfaceC0799Nb {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC0799Nb
        public void OooO00o(@InterfaceC1485da Context context) {
            AbstractC2443o00OoO0o abstractC2443o00OoO0oO0O0O00 = ActivityC2417o00OOO00.this.o0O0O00();
            abstractC2443o00OoO0oO0O0O00.OooOooo();
            abstractC2443o00OoO0oO0O0O00.Oooo0o(ActivityC2417o00OOO00.this.OooOo().OooO0O0(ActivityC2417o00OOO00.OoooOOO));
        }
    }

    public ActivityC2417o00OOO00() {
        o000000();
    }

    @Override // com.ninja.engine.C2283o000O0o0.OooO0OO
    @InterfaceC0711Ka
    public C2283o000O0o0.OooO0O0 OooOO0O() {
        return o0O0O00().OooOo0o();
    }

    @Override // com.ninja.engine.InterfaceC2430o00Oo00
    @InterfaceC0711Ka
    public AbstractC2274o000O OooOO0o(@InterfaceC1485da AbstractC2274o000O.OooO00o oooO00o) {
        return null;
    }

    @Override // com.ninja.engine.C1312ay.OooO00o
    @InterfaceC0711Ka
    public Intent OooOOoo() {
        return W8.OooO00o(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        o000000O();
        o0O0O00().OooO0o(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(o0O0O00().OooOOO0(context));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        AbstractC2290o000OO0O abstractC2290o000OO0OO000OOo = o000OOo();
        if (getWindow().hasFeature(0)) {
            if (abstractC2290o000OO0OO000OOo == null || !abstractC2290o000OO0OO000OOo.OooOO0o()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // com.ninja.engine.ActivityC3211oO00OoO0, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        AbstractC2290o000OO0O abstractC2290o000OO0OO000OOo = o000OOo();
        if (keyCode == 82 && abstractC2290o000OO0OO000OOo != null && abstractC2290o000OO0OO000OOo.Oooo0o0(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(@InterfaceC4558ooOOOoO int i) {
        return (T) o0O0O00().OooOOoo(i);
    }

    @Override // android.app.Activity
    @InterfaceC1485da
    public MenuInflater getMenuInflater() {
        return o0O0O00().OooOoO();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.o000oOoO == null && NF.OooO0Oo()) {
            this.o000oOoO = new NF(this, super.getResources());
        }
        Resources resources = this.o000oOoO;
        return resources == null ? super.getResources() : resources;
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        o0O0O00().Oooo000();
    }

    public final void o000000() {
        OooOo().OooOO0(OoooOOO, new OooO00o());
        OooOOo(new OooO0O0());
    }

    public final void o000000O() {
        C1976kH.OooO0O0(getWindow().getDecorView(), this);
        C3146oH.OooO0O0(getWindow().getDecorView(), this);
        C2107mH.OooO0O0(getWindow().getDecorView(), this);
        C2043lH.OooO0O0(getWindow().getDecorView(), this);
    }

    public void o000000o(@InterfaceC1485da C1312ay c1312ay) {
        c1312ay.OooO0OO(this);
    }

    public boolean o00000Oo() {
        Intent intentOooOOoo = OooOOoo();
        if (intentOooOOoo == null) {
            return false;
        }
        if (!o0000O0O(intentOooOOoo)) {
            o0000oO(intentOooOOoo);
            return true;
        }
        C1312ay c1312ayOooO0o = C1312ay.OooO0o(this);
        o000000o(c1312ayOooO0o);
        o00000O(c1312ayOooO0o);
        c1312ayOooO0o.OooOOO();
        try {
            C2298o000OOo0.OooOooO(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    public final boolean o00000o0(KeyEvent keyEvent) {
        Window window;
        return (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) ? false : true;
    }

    public boolean o0000O0(int i) {
        return o0O0O00().o000oOoO(i);
    }

    public boolean o0000O0O(@InterfaceC1485da Intent intent) {
        return W8.OooO0oo(this, intent);
    }

    public void o0000Ooo(@InterfaceC0711Ka Toolbar toolbar) {
        o0O0O00().Oooooo(toolbar);
    }

    public void o0000oO(@InterfaceC1485da Intent intent) {
        W8.OooO0oO(this, intent);
    }

    @InterfaceC0711Ka
    public AbstractC2274o000O o0000oo(@InterfaceC1485da AbstractC2274o000O.OooO00o oooO00o) {
        return o0O0O00().o0OoOo0(oooO00o);
    }

    @InterfaceC0711Ka
    public AbstractC2290o000OO0O o000OOo() {
        return o0O0O00().OooOoo();
    }

    @InterfaceC1485da
    public AbstractC2443o00OoO0o o0O0O00() {
        if (this.OoooOO0 == null) {
            this.OoooOO0 = AbstractC2443o00OoO0o.OooOOO(this, this);
        }
        return this.OoooOO0;
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000
    public void o0Oo0oo() {
        o0O0O00().Oooo000();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@InterfaceC1485da Configuration configuration) {
        super.onConfigurationChanged(configuration);
        o0O0O00().Oooo0o0(configuration);
        if (this.o000oOoO != null) {
            this.o000oOoO.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        o00000OO();
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o0O0O00().Oooo0oO();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (o00000o0(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, @InterfaceC1485da MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        AbstractC2290o000OO0O abstractC2290o000OO0OO000OOo = o000OOo();
        if (menuItem.getItemId() != 16908332 || abstractC2290o000OO0OO000OOo == null || (abstractC2290o000OO0OO000OOo.OooOOOo() & 4) == 0) {
            return false;
        }
        return o00000Oo();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, @InterfaceC1485da Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(@InterfaceC0711Ka Bundle bundle) {
        super.onPostCreate(bundle);
        o0O0O00().Oooo0oo(bundle);
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        o0O0O00().Oooo();
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000, android.app.Activity
    public void onStart() {
        super.onStart();
        o0O0O00().OoooO0();
    }

    @Override // com.ninja.engine.ActivityC4194oo0O0000, android.app.Activity
    public void onStop() {
        super.onStop();
        o0O0O00().OoooO0O();
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        o0O0O00().Ooooooo(charSequence);
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        AbstractC2290o000OO0O abstractC2290o000OO0OO000OOo = o000OOo();
        if (getWindow().hasFeature(0)) {
            if (abstractC2290o000OO0OO000OOo == null || !abstractC2290o000OO0OO000OOo.Oooo0o()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(@O00O00OO int i) {
        o000000O();
        o0O0O00().OoooOoO(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(@InterfaceC5439ww int i) {
        super.setTheme(i);
        o0O0O00().OoooooO(i);
    }

    @InterfaceC3816oOo0oooO
    public ActivityC2417o00OOO00(@O00O00OO int i) {
        super(i);
        o000000();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        o000000O();
        o0O0O00().OoooOoo(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        o000000O();
        o0O0O00().Ooooo00(view, layoutParams);
    }

    @Deprecated
    public void o00000OO() {
    }

    @Override // com.ninja.engine.InterfaceC2430o00Oo00
    @InterfaceC2877o0o000O0
    public void OooOOOo(@InterfaceC1485da AbstractC2274o000O abstractC2274o000O) {
    }

    @Override // com.ninja.engine.InterfaceC2430o00Oo00
    @InterfaceC2877o0o000O0
    public void Oooo0(@InterfaceC1485da AbstractC2274o000O abstractC2274o000O) {
    }

    @Deprecated
    public void o0000(boolean z) {
    }

    public void o00000(@InterfaceC1485da oO0000OO oo0000oo) {
    }

    public void o00000O(@InterfaceC1485da C1312ay c1312ay) {
    }

    public void o00000O0(int i) {
    }

    @Deprecated
    public void o00000oO(int i) {
    }

    @Deprecated
    public void o00000oo(boolean z) {
    }

    @Deprecated
    public void o0000O00(boolean z) {
    }
}
