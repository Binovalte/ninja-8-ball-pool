package com.ninja.engine;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import java.util.function.IntFunction;

/* JADX INFO: renamed from: com.ninja.engine.o00OoOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(29)
public final class InspectionCompanionC2463o00OoOoO implements InspectionCompanion<C2431o00Oo000> {
    public int OooO;
    public boolean OooO00o = false;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public int OooO0oo;

    /* JADX INFO: renamed from: com.ninja.engine.o00OoOoO$OooO00o */
    public class OooO00o implements IntFunction<String> {
        public OooO00o() {
        }

        @Override // java.util.function.IntFunction
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public String apply(int i) {
            if (i != 0) {
                return i != 1 ? String.valueOf(i) : "uniform";
            }
            return "none";
        }
    }

    @Override // android.view.inspector.InspectionCompanion
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void readProperties(@InterfaceC1485da C2431o00Oo000 c2431o00Oo000, @InterfaceC1485da PropertyReader propertyReader) {
        if (!this.OooO00o) {
            throw C2420o00OOOO0.OooO00o();
        }
        propertyReader.readInt(this.OooO0O0, c2431o00Oo000.getAutoSizeMaxTextSize());
        propertyReader.readInt(this.OooO0OO, c2431o00Oo000.getAutoSizeMinTextSize());
        propertyReader.readInt(this.OooO0Oo, c2431o00Oo000.getAutoSizeStepGranularity());
        propertyReader.readIntEnum(this.OooO0o0, c2431o00Oo000.getAutoSizeTextType());
        propertyReader.readObject(this.OooO0o, c2431o00Oo000.getBackgroundTintList());
        propertyReader.readObject(this.OooO0oO, c2431o00Oo000.getBackgroundTintMode());
        propertyReader.readObject(this.OooO0oo, c2431o00Oo000.getCompoundDrawableTintList());
        propertyReader.readObject(this.OooO, c2431o00Oo000.getCompoundDrawableTintMode());
    }

    @Override // android.view.inspector.InspectionCompanion
    public void mapProperties(@InterfaceC1485da PropertyMapper propertyMapper) {
        this.OooO0O0 = propertyMapper.mapInt("autoSizeMaxTextSize", C5554yj.OooO0O0.OoooO);
        this.OooO0OO = propertyMapper.mapInt("autoSizeMinTextSize", C5554yj.OooO0O0.OoooOO0);
        this.OooO0Oo = propertyMapper.mapInt("autoSizeStepGranularity", C5554yj.OooO0O0.OoooOOO);
        this.OooO0o0 = propertyMapper.mapIntEnum("autoSizeTextType", C5554yj.OooO0O0.OoooOOo, new OooO00o());
        this.OooO0o = propertyMapper.mapObject("backgroundTint", C5554yj.OooO0O0.Ooooo00);
        this.OooO0oO = propertyMapper.mapObject("backgroundTintMode", C5554yj.OooO0O0.Ooooo0o);
        this.OooO0oo = propertyMapper.mapObject("drawableTint", C5554yj.OooO0O0.o0000oo0);
        this.OooO = propertyMapper.mapObject("drawableTintMode", C5554yj.OooO0O0.o0000ooO);
        this.OooO00o = true;
    }
}
