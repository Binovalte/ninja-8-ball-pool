package com.ninja.engine;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class GI implements Window.Callback {
    public final Window.Callback OooOOoo;

    @InterfaceC1300am(23)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static boolean OooO00o(Window.Callback callback, SearchEvent searchEvent) {
            return callback.onSearchRequested(searchEvent);
        }

        @InterfaceC3578oOOO0o0
        public static ActionMode OooO0O0(Window.Callback callback, ActionMode.Callback callback2, int i) {
            return callback.onWindowStartingActionMode(callback2, i);
        }
    }

    @InterfaceC1300am(24)
    public static class OooO0O0 {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(Window.Callback callback, List<KeyboardShortcutGroup> list, Menu menu, int i) {
            callback.onProvideKeyboardShortcuts(list, menu, i);
        }
    }

    @InterfaceC1300am(26)
    public static class OooO0OO {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(Window.Callback callback, boolean z) {
            callback.onPointerCaptureChanged(z);
        }
    }

    public GI(Window.Callback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.OooOOoo = callback;
    }

    public final Window.Callback OooO00o() {
        return this.OooOOoo;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.OooOOoo.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.OooOOoo.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.OooOOoo.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.OooOOoo.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.OooOOoo.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.OooOOoo.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        this.OooOOoo.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
        this.OooOOoo.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.OooOOoo.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.OooOOoo.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        return this.OooOOoo.onCreatePanelMenu(i, menu);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i) {
        return this.OooOOoo.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.OooOOoo.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.OooOOoo.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return this.OooOOoo.onMenuOpened(i, menu);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        this.OooOOoo.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    @InterfaceC1300am(26)
    public void onPointerCaptureChanged(boolean z) {
        OooO0OO.OooO00o(this.OooOOoo, z);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return this.OooOOoo.onPreparePanel(i, view, menu);
    }

    @Override // android.view.Window.Callback
    @InterfaceC1300am(24)
    public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
        OooO0O0.OooO00o(this.OooOOoo, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.OooOOoo.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.OooOOoo.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        this.OooOOoo.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.OooOOoo.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    @InterfaceC1300am(23)
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return OooO00o.OooO00o(this.OooOOoo, searchEvent);
    }

    @Override // android.view.Window.Callback
    @InterfaceC1300am(23)
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        return OooO00o.OooO0O0(this.OooOOoo, callback, i);
    }
}
