package com.ninja.engine;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;

/* JADX INFO: renamed from: com.ninja.engine.o00OOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(29)
public final class InspectionCompanionC2419o00OOOO implements InspectionCompanion<C2421o00OOOOo> {
    public boolean OooO00o = false;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o0;

    @Override // android.view.inspector.InspectionCompanion
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void readProperties(@InterfaceC1485da C2421o00OOOOo c2421o00OOOOo, @InterfaceC1485da PropertyReader propertyReader) {
        if (!this.OooO00o) {
            throw C2420o00OOOO0.OooO00o();
        }
        propertyReader.readObject(this.OooO0O0, c2421o00OOOOo.getBackgroundTintList());
        propertyReader.readObject(this.OooO0OO, c2421o00OOOOo.getBackgroundTintMode());
        propertyReader.readObject(this.OooO0Oo, c2421o00OOOOo.getCompoundDrawableTintList());
        propertyReader.readObject(this.OooO0o0, c2421o00OOOOo.getCompoundDrawableTintMode());
    }

    @Override // android.view.inspector.InspectionCompanion
    public void mapProperties(@InterfaceC1485da PropertyMapper propertyMapper) {
        this.OooO0O0 = propertyMapper.mapObject("backgroundTint", C5554yj.OooO0O0.Ooooo00);
        this.OooO0OO = propertyMapper.mapObject("backgroundTintMode", C5554yj.OooO0O0.Ooooo0o);
        this.OooO0Oo = propertyMapper.mapObject("drawableTint", C5554yj.OooO0O0.o0000oo0);
        this.OooO0o0 = propertyMapper.mapObject("drawableTintMode", C5554yj.OooO0O0.o0000ooO);
        this.OooO00o = true;
    }
}
