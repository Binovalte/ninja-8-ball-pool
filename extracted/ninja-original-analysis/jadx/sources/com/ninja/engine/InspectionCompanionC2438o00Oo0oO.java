package com.ninja.engine;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;

/* JADX INFO: renamed from: com.ninja.engine.o00Oo0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(29)
public final class InspectionCompanionC2438o00Oo0oO implements InspectionCompanion<C2439o00Oo0oo> {
    public boolean OooO00o = false;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;

    @Override // android.view.inspector.InspectionCompanion
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void readProperties(@InterfaceC1485da C2439o00Oo0oo c2439o00Oo0oo, @InterfaceC1485da PropertyReader propertyReader) {
        if (!this.OooO00o) {
            throw C2420o00OOOO0.OooO00o();
        }
        propertyReader.readObject(this.OooO0O0, c2439o00Oo0oo.getBackgroundTintList());
        propertyReader.readObject(this.OooO0OO, c2439o00Oo0oo.getBackgroundTintMode());
        propertyReader.readObject(this.OooO0Oo, c2439o00Oo0oo.getCheckMarkTintList());
        propertyReader.readObject(this.OooO0o0, c2439o00Oo0oo.getCheckMarkTintMode());
        propertyReader.readObject(this.OooO0o, c2439o00Oo0oo.getCompoundDrawableTintList());
        propertyReader.readObject(this.OooO0oO, c2439o00Oo0oo.getCompoundDrawableTintMode());
    }

    @Override // android.view.inspector.InspectionCompanion
    public void mapProperties(@InterfaceC1485da PropertyMapper propertyMapper) {
        this.OooO0O0 = propertyMapper.mapObject("backgroundTint", C5554yj.OooO0O0.Ooooo00);
        this.OooO0OO = propertyMapper.mapObject("backgroundTintMode", C5554yj.OooO0O0.Ooooo0o);
        this.OooO0Oo = propertyMapper.mapObject("checkMarkTint", C5554yj.OooO0O0.o00oO0O);
        this.OooO0o0 = propertyMapper.mapObject("checkMarkTintMode", C5554yj.OooO0O0.o0ooOO0);
        this.OooO0o = propertyMapper.mapObject("drawableTint", C5554yj.OooO0O0.o0000oo0);
        this.OooO0oO = propertyMapper.mapObject("drawableTintMode", C5554yj.OooO0O0.o0000ooO);
        this.OooO00o = true;
    }
}
