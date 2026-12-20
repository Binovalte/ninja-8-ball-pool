package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.KeyEvent;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.zk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5621zk extends AbstractC2704o0OO0o00<C5621zk, OooO0O0, OooO0OO> {
    public float o0000oOO;
    public int o0000oOo;

    /* JADX INFO: renamed from: com.ninja.engine.zk$OooO0O0 */
    public interface OooO0O0 extends InterfaceC2700o0OO0O0<C5621zk> {
        @Override // com.ninja.engine.InterfaceC2700o0OO0O0
        /* bridge */ /* synthetic */ void OooO00o(@InterfaceC1485da C5621zk c5621zk, float f, boolean z);

        void OooO0O0(@InterfaceC1485da C5621zk c5621zk, float f, boolean z);
    }

    /* JADX INFO: renamed from: com.ninja.engine.zk$OooO0OO */
    public interface OooO0OO extends o0OO0O0O<C5621zk> {
        @Override // com.ninja.engine.o0OO0O0O
        /* bridge */ /* synthetic */ void OooO00o(@InterfaceC1485da C5621zk c5621zk);

        @Override // com.ninja.engine.o0OO0O0O
        /* bridge */ /* synthetic */ void OooO0O0(@InterfaceC1485da C5621zk c5621zk);

        void OooO0OO(@InterfaceC1485da C5621zk c5621zk);

        void OooO0o(@InterfaceC1485da C5621zk c5621zk);
    }

    public C5621zk(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static List<Float> o00000oo(TypedArray typedArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < typedArray.length(); i++) {
            arrayList.add(Float.valueOf(typedArray.getFloat(i, -1.0f)));
        }
        return arrayList;
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void OooO(@InterfaceC1485da o0OO0O0O o0oo0o0o) {
        super.OooO(o0oo0o0o);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void OooO0oo(@InterfaceC1485da InterfaceC2700o0OO0O0 interfaceC2700o0OO0O0) {
        super.OooO0oo(interfaceC2700o0OO0O0);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void OooOOOo() {
        super.OooOOOo();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void OooOOo0() {
        super.OooOOo0();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ boolean Oooo0oo() {
        return super.Oooo0oo();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ boolean OoooOOo() {
        return super.OoooOOo();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00, android.view.View
    public /* bridge */ /* synthetic */ boolean dispatchHoverEvent(@InterfaceC1485da MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00, android.view.View
    public /* bridge */ /* synthetic */ boolean dispatchKeyEvent(@InterfaceC1485da KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00, android.view.View
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ CharSequence getAccessibilityClassName() {
        return super.getAccessibilityClassName();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ int getActiveThumbIndex() {
        return super.getActiveThumbIndex();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ int getFocusedThumbIndex() {
        return super.getFocusedThumbIndex();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC5553yi
    public /* bridge */ /* synthetic */ int getHaloRadius() {
        return super.getHaloRadius();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ ColorStateList getHaloTintList() {
        return super.getHaloTintList();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ int getLabelBehavior() {
        return super.getLabelBehavior();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public float getMinSeparation() {
        return this.o0000oOO;
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ float getStepSize() {
        return super.getStepSize();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ float getThumbElevation() {
        return super.getThumbElevation();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC5553yi
    public /* bridge */ /* synthetic */ int getThumbHeight() {
        return super.getThumbHeight();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC5553yi
    public /* bridge */ /* synthetic */ int getThumbRadius() {
        return super.getThumbRadius();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ ColorStateList getThumbStrokeColor() {
        return super.getThumbStrokeColor();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ float getThumbStrokeWidth() {
        return super.getThumbStrokeWidth();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ ColorStateList getThumbTintList() {
        return super.getThumbTintList();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ int getThumbTrackGapSize() {
        return super.getThumbTrackGapSize();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC5553yi
    public /* bridge */ /* synthetic */ int getThumbWidth() {
        return super.getThumbWidth();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC5553yi
    public /* bridge */ /* synthetic */ int getTickActiveRadius() {
        return super.getTickActiveRadius();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ ColorStateList getTickActiveTintList() {
        return super.getTickActiveTintList();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC5553yi
    public /* bridge */ /* synthetic */ int getTickInactiveRadius() {
        return super.getTickInactiveRadius();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ ColorStateList getTickInactiveTintList() {
        return super.getTickInactiveTintList();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ ColorStateList getTickTintList() {
        return super.getTickTintList();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ ColorStateList getTrackActiveTintList() {
        return super.getTrackActiveTintList();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC5553yi
    public /* bridge */ /* synthetic */ int getTrackHeight() {
        return super.getTrackHeight();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ ColorStateList getTrackInactiveTintList() {
        return super.getTrackInactiveTintList();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ int getTrackInsideCornerSize() {
        return super.getTrackInsideCornerSize();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC5553yi
    public /* bridge */ /* synthetic */ int getTrackSidePadding() {
        return super.getTrackSidePadding();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ int getTrackStopIndicatorSize() {
        return super.getTrackStopIndicatorSize();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ ColorStateList getTrackTintList() {
        return super.getTrackTintList();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC5553yi
    public /* bridge */ /* synthetic */ int getTrackWidth() {
        return super.getTrackWidth();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ float getValueFrom() {
        return super.getValueFrom();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ float getValueTo() {
        return super.getValueTo();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    @InterfaceC1485da
    public List<Float> getValues() {
        return super.getValues();
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void o00Ooo(@InterfaceC1485da InterfaceC2700o0OO0O0 interfaceC2700o0OO0O0) {
        super.o00Ooo(interfaceC2700o0OO0O0);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void o00o0O(@InterfaceC1485da o0OO0O0O o0oo0o0o) {
        super.o00o0O(o0oo0o0o);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i, @InterfaceC1485da KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i, @InterfaceC1485da KeyEvent keyEvent) {
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00, android.view.View
    public void onRestoreInstanceState(@InterfaceC0711Ka Parcelable parcelable) {
        C5622OooO0Oo c5622OooO0Oo = (C5622OooO0Oo) parcelable;
        super.onRestoreInstanceState(c5622OooO0Oo.getSuperState());
        this.o0000oOO = c5622OooO0Oo.OooOOoo;
        int i = c5622OooO0Oo.OooOo00;
        this.o0000oOo = i;
        setSeparationUnit(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00, android.view.View
    @InterfaceC1485da
    public Parcelable onSaveInstanceState() {
        C5622OooO0Oo c5622OooO0Oo = new C5622OooO0Oo(super.onSaveInstanceState());
        c5622OooO0Oo.OooOOoo = this.o0000oOO;
        c5622OooO0Oo.OooOo00 = this.o0000oOo;
        return c5622OooO0Oo;
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(@InterfaceC1485da MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public void setCustomThumbDrawable(@InterfaceC3612oOOOo00 int i) {
        super.setCustomThumbDrawable(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public void setCustomThumbDrawablesForValues(@InterfaceC3612oOOOo00 @InterfaceC1485da int... iArr) {
        super.setCustomThumbDrawablesForValues(iArr);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setFocusedThumbIndex(int i) {
        super.setFocusedThumbIndex(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setHaloRadius(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        super.setHaloRadius(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setHaloRadiusResource(@InterfaceC3522oOO0o0oo int i) {
        super.setHaloRadiusResource(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setHaloTintList(@InterfaceC1485da ColorStateList colorStateList) {
        super.setHaloTintList(colorStateList);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setLabelBehavior(int i) {
        super.setLabelBehavior(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setLabelFormatter(@InterfaceC0711Ka O000OO0 o000oo0) {
        super.setLabelFormatter(o000oo0);
    }

    public void setMinSeparation(@InterfaceC3525oOO0oO00 float f) {
        this.o0000oOO = f;
        this.o0000oOo = 0;
        setSeparationUnit(0);
    }

    public void setMinSeparationValue(float f) {
        this.o0000oOO = f;
        this.o0000oOo = 1;
        setSeparationUnit(1);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setStepSize(float f) {
        super.setStepSize(f);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbElevation(float f) {
        super.setThumbElevation(f);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbElevationResource(@InterfaceC3522oOO0o0oo int i) {
        super.setThumbElevationResource(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbHeight(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        super.setThumbHeight(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbHeightResource(@InterfaceC3522oOO0o0oo int i) {
        super.setThumbHeightResource(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbRadius(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        super.setThumbRadius(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbRadiusResource(@InterfaceC3522oOO0o0oo int i) {
        super.setThumbRadiusResource(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbStrokeColor(@InterfaceC0711Ka ColorStateList colorStateList) {
        super.setThumbStrokeColor(colorStateList);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbStrokeColorResource(@InterfaceC4555ooOOOOoo int i) {
        super.setThumbStrokeColorResource(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbStrokeWidth(float f) {
        super.setThumbStrokeWidth(f);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbStrokeWidthResource(@InterfaceC3522oOO0o0oo int i) {
        super.setThumbStrokeWidthResource(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbTintList(@InterfaceC1485da ColorStateList colorStateList) {
        super.setThumbTintList(colorStateList);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbTrackGapSize(@InterfaceC5553yi int i) {
        super.setThumbTrackGapSize(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbWidth(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        super.setThumbWidth(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setThumbWidthResource(@InterfaceC3522oOO0o0oo int i) {
        super.setThumbWidthResource(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTickActiveRadius(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        super.setTickActiveRadius(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTickActiveTintList(@InterfaceC1485da ColorStateList colorStateList) {
        super.setTickActiveTintList(colorStateList);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTickInactiveRadius(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        super.setTickInactiveRadius(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTickInactiveTintList(@InterfaceC1485da ColorStateList colorStateList) {
        super.setTickInactiveTintList(colorStateList);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTickTintList(@InterfaceC1485da ColorStateList colorStateList) {
        super.setTickTintList(colorStateList);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTickVisible(boolean z) {
        super.setTickVisible(z);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTrackActiveTintList(@InterfaceC1485da ColorStateList colorStateList) {
        super.setTrackActiveTintList(colorStateList);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTrackHeight(@InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        super.setTrackHeight(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTrackInactiveTintList(@InterfaceC1485da ColorStateList colorStateList) {
        super.setTrackInactiveTintList(colorStateList);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTrackInsideCornerSize(@InterfaceC5553yi int i) {
        super.setTrackInsideCornerSize(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTrackStopIndicatorSize(@InterfaceC5553yi int i) {
        super.setTrackStopIndicatorSize(i);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setTrackTintList(@InterfaceC1485da ColorStateList colorStateList) {
        super.setTrackTintList(colorStateList);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setValueFrom(float f) {
        super.setValueFrom(f);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public /* bridge */ /* synthetic */ void setValueTo(float f) {
        super.setValueTo(f);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public void setValues(@InterfaceC1485da List<Float> list) {
        super.setValues(list);
    }

    /* JADX INFO: renamed from: com.ninja.engine.zk$OooO0Oo, reason: case insensitive filesystem */
    public static class C5622OooO0Oo extends AbsSavedState {
        public static final Parcelable.Creator<C5622OooO0Oo> CREATOR = new OooO00o();
        public float OooOOoo;
        public int OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.zk$OooO0Oo$OooO00o */
        public class OooO00o implements Parcelable.Creator<C5622OooO0Oo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C5622OooO0Oo createFromParcel(Parcel parcel) {
                return new C5622OooO0Oo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C5622OooO0Oo[] newArray(int i) {
                return new C5622OooO0Oo[i];
            }
        }

        public C5622OooO0Oo(Parcel parcel) {
            super(parcel.readParcelable(C5622OooO0Oo.class.getClassLoader()));
            this.OooOOoo = parcel.readFloat();
            this.OooOo00 = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.OooOOoo);
            parcel.writeInt(this.OooOo00);
        }

        public C5622OooO0Oo(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public C5621zk(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.oO00Oo0o);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public void setCustomThumbDrawable(@InterfaceC1485da Drawable drawable) {
        super.setCustomThumbDrawable(drawable);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public void setCustomThumbDrawablesForValues(@InterfaceC1485da Drawable... drawableArr) {
        super.setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // com.ninja.engine.AbstractC2704o0OO0o00
    public void setValues(@InterfaceC1485da Float... fArr) {
        super.setValues(fArr);
    }

    public C5621zk(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.oOoOo00, i, AbstractC2704o0OO0o00.o0000OOO, new int[0]);
        if (typedArrayOooOO0O.hasValue(C1293ak.OooOOOO.oOoOo0)) {
            setValues(o00000oo(typedArrayOooOO0O.getResources().obtainTypedArray(typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oOoOo0, 0))));
        }
        this.o0000oOO = typedArrayOooOO0O.getDimension(C1293ak.OooOOOO.oOoOo00O, 0.0f);
        typedArrayOooOO0O.recycle();
    }
}
