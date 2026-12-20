package com.ninja.engine;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: com.ninja.engine.sp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(29)
public final class InspectionCompanionC5186sp implements InspectionCompanion<SearchView> {
    public boolean OooO00o = false;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o0;

    @Override // android.view.inspector.InspectionCompanion
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void readProperties(@InterfaceC1485da SearchView searchView, @InterfaceC1485da PropertyReader propertyReader) {
        if (!this.OooO00o) {
            throw C2420o00OOOO0.OooO00o();
        }
        propertyReader.readInt(this.OooO0O0, searchView.getImeOptions());
        propertyReader.readInt(this.OooO0OO, searchView.getMaxWidth());
        propertyReader.readBoolean(this.OooO0Oo, searchView.Oooo());
        propertyReader.readObject(this.OooO0o0, searchView.getQueryHint());
    }

    @Override // android.view.inspector.InspectionCompanion
    public void mapProperties(@InterfaceC1485da PropertyMapper propertyMapper) {
        this.OooO0O0 = propertyMapper.mapInt("imeOptions", android.R.attr.imeOptions);
        this.OooO0OO = propertyMapper.mapInt("maxWidth", android.R.attr.maxWidth);
        this.OooO0Oo = propertyMapper.mapBoolean("iconifiedByDefault", C5554yj.OooO0O0.o000OOoO);
        this.OooO0o0 = propertyMapper.mapObject("queryHint", C5554yj.OooO0O0.o00O00oO);
        this.OooO00o = true;
    }
}
