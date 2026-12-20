package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0000o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2263o0000o0O {
    public final AccessibilityRecord OooO00o;

    @Deprecated
    public C2263o0000o0O(Object obj) {
        this.OooO00o = (AccessibilityRecord) obj;
    }

    @InterfaceC0698Jl(expression = "record.getMaxScrollX()")
    @Deprecated
    public static int OooOO0(@InterfaceC1485da AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollX();
    }

    @InterfaceC0698Jl(expression = "record.getMaxScrollY()")
    @Deprecated
    public static int OooOO0o(@InterfaceC1485da AccessibilityRecord accessibilityRecord) {
        return accessibilityRecord.getMaxScrollY();
    }

    @Deprecated
    public static C2263o0000o0O OooOoO() {
        return new C2263o0000o0O(AccessibilityRecord.obtain());
    }

    @Deprecated
    public static C2263o0000o0O OooOoOO(C2263o0000o0O c2263o0000o0O) {
        return new C2263o0000o0O(AccessibilityRecord.obtain(c2263o0000o0O.OooO00o));
    }

    @InterfaceC0698Jl(expression = "record.setMaxScrollY(maxScrollY)")
    @Deprecated
    public static void Oooo(@InterfaceC1485da AccessibilityRecord accessibilityRecord, int i) {
        accessibilityRecord.setMaxScrollY(i);
    }

    @InterfaceC0698Jl(expression = "record.setMaxScrollX(maxScrollX)")
    @Deprecated
    public static void Oooo0oO(@InterfaceC1485da AccessibilityRecord accessibilityRecord, int i) {
        accessibilityRecord.setMaxScrollX(i);
    }

    @InterfaceC0698Jl(expression = "record.setSource(root, virtualDescendantId)")
    @Deprecated
    public static void OoooOo0(@InterfaceC1485da AccessibilityRecord accessibilityRecord, @InterfaceC0711Ka View view, int i) {
        accessibilityRecord.setSource(view, i);
    }

    @Deprecated
    public int OooO() {
        return OooOO0(this.OooO00o);
    }

    @Deprecated
    public int OooO00o() {
        return this.OooO00o.getAddedCount();
    }

    @Deprecated
    public CharSequence OooO0O0() {
        return this.OooO00o.getBeforeText();
    }

    @Deprecated
    public CharSequence OooO0OO() {
        return this.OooO00o.getClassName();
    }

    @Deprecated
    public CharSequence OooO0Oo() {
        return this.OooO00o.getContentDescription();
    }

    @Deprecated
    public int OooO0o() {
        return this.OooO00o.getFromIndex();
    }

    @Deprecated
    public int OooO0o0() {
        return this.OooO00o.getCurrentItemIndex();
    }

    @Deprecated
    public Object OooO0oO() {
        return this.OooO00o;
    }

    @Deprecated
    public int OooO0oo() {
        return this.OooO00o.getItemCount();
    }

    @Deprecated
    public int OooOO0O() {
        return OooOO0o(this.OooO00o);
    }

    @Deprecated
    public int OooOOO() {
        return this.OooO00o.getRemovedCount();
    }

    @Deprecated
    public Parcelable OooOOO0() {
        return this.OooO00o.getParcelableData();
    }

    @Deprecated
    public int OooOOOO() {
        return this.OooO00o.getScrollX();
    }

    @Deprecated
    public int OooOOOo() {
        return this.OooO00o.getScrollY();
    }

    @Deprecated
    public List<CharSequence> OooOOo() {
        return this.OooO00o.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public C2247o0000OOO OooOOo0() {
        return C2247o0000OOO.o000oooo(this.OooO00o.getSource());
    }

    @Deprecated
    public int OooOOoo() {
        return this.OooO00o.getToIndex();
    }

    @Deprecated
    public boolean OooOo() {
        return this.OooO00o.isPassword();
    }

    @Deprecated
    public boolean OooOo0() {
        return this.OooO00o.isChecked();
    }

    @Deprecated
    public int OooOo00() {
        return this.OooO00o.getWindowId();
    }

    @Deprecated
    public boolean OooOo0O() {
        return this.OooO00o.isEnabled();
    }

    @Deprecated
    public boolean OooOo0o() {
        return this.OooO00o.isFullScreen();
    }

    @Deprecated
    public boolean OooOoO0() {
        return this.OooO00o.isScrollable();
    }

    @Deprecated
    public void OooOoo(int i) {
        this.OooO00o.setAddedCount(i);
    }

    @Deprecated
    public void OooOoo0() {
        this.OooO00o.recycle();
    }

    @Deprecated
    public void OooOooO(CharSequence charSequence) {
        this.OooO00o.setBeforeText(charSequence);
    }

    @Deprecated
    public void OooOooo(boolean z) {
        this.OooO00o.setChecked(z);
    }

    @Deprecated
    public void Oooo0(boolean z) {
        this.OooO00o.setEnabled(z);
    }

    @Deprecated
    public void Oooo000(CharSequence charSequence) {
        this.OooO00o.setClassName(charSequence);
    }

    @Deprecated
    public void Oooo00O(CharSequence charSequence) {
        this.OooO00o.setContentDescription(charSequence);
    }

    @Deprecated
    public void Oooo00o(int i) {
        this.OooO00o.setCurrentItemIndex(i);
    }

    @Deprecated
    public void Oooo0O0(int i) {
        this.OooO00o.setFromIndex(i);
    }

    @Deprecated
    public void Oooo0OO(boolean z) {
        this.OooO00o.setFullScreen(z);
    }

    @Deprecated
    public void Oooo0o(int i) {
        Oooo0oO(this.OooO00o, i);
    }

    @Deprecated
    public void Oooo0o0(int i) {
        this.OooO00o.setItemCount(i);
    }

    @Deprecated
    public void Oooo0oo(int i) {
        Oooo(this.OooO00o, i);
    }

    @Deprecated
    public void OoooO(int i) {
        this.OooO00o.setScrollX(i);
    }

    @Deprecated
    public void OoooO0(boolean z) {
        this.OooO00o.setPassword(z);
    }

    @Deprecated
    public void OoooO00(Parcelable parcelable) {
        this.OooO00o.setParcelableData(parcelable);
    }

    @Deprecated
    public void OoooO0O(int i) {
        this.OooO00o.setRemovedCount(i);
    }

    @Deprecated
    public void OoooOO0(int i) {
        this.OooO00o.setScrollY(i);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Deprecated
    public void OoooOOO(View view) {
        this.OooO00o.setSource(view);
    }

    @Deprecated
    public void OoooOOo(View view, int i) {
        OoooOo0(this.OooO00o, view, i);
    }

    @Deprecated
    public void OoooOoO(int i) {
        this.OooO00o.setToIndex(i);
    }

    @Deprecated
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2263o0000o0O)) {
            return false;
        }
        AccessibilityRecord accessibilityRecord = this.OooO00o;
        AccessibilityRecord accessibilityRecord2 = ((C2263o0000o0O) obj).OooO00o;
        if (accessibilityRecord == null) {
            return accessibilityRecord2 == null;
        }
        return accessibilityRecord.equals(accessibilityRecord2);
    }

    @Deprecated
    public int hashCode() {
        AccessibilityRecord accessibilityRecord = this.OooO00o;
        if (accessibilityRecord == null) {
            return 0;
        }
        return accessibilityRecord.hashCode();
    }

    @Deprecated
    public void o000oOoO(boolean z) {
        this.OooO00o.setScrollable(z);
    }
}
