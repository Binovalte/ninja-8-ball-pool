package com.ninja.engine;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: renamed from: com.ninja.engine.o00o0oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(29)
public final class InspectionCompanionC2508o00o0oOo implements InspectionCompanion<AppCompatSpinner> {
    public boolean OooO00o = false;
    public int OooO0O0;
    public int OooO0OO;

    @Override // android.view.inspector.InspectionCompanion
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void readProperties(@InterfaceC1485da AppCompatSpinner appCompatSpinner, @InterfaceC1485da PropertyReader propertyReader) {
        if (!this.OooO00o) {
            throw C2420o00OOOO0.OooO00o();
        }
        propertyReader.readObject(this.OooO0O0, appCompatSpinner.getBackgroundTintList());
        propertyReader.readObject(this.OooO0OO, appCompatSpinner.getBackgroundTintMode());
    }

    @Override // android.view.inspector.InspectionCompanion
    public void mapProperties(@InterfaceC1485da PropertyMapper propertyMapper) {
        this.OooO0O0 = propertyMapper.mapObject("backgroundTint", C5554yj.OooO0O0.Ooooo00);
        this.OooO0OO = propertyMapper.mapObject("backgroundTintMode", C5554yj.OooO0O0.Ooooo0o);
        this.OooO00o = true;
    }
}
