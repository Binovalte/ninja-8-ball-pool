package com.ninja.engine;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;

/* JADX INFO: renamed from: com.ninja.engine.bx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(29)
public final class InspectionCompanionC1374bx implements InspectionCompanion<C1311ax> {
    public int OooO;
    public boolean OooO00o = false;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public int OooO0oo;
    public int OooOO0;
    public int OooOO0O;
    public int OooOO0o;
    public int OooOOO;
    public int OooOOO0;

    @Override // android.view.inspector.InspectionCompanion
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void readProperties(@InterfaceC1485da C1311ax c1311ax, @InterfaceC1485da PropertyReader propertyReader) {
        if (!this.OooO00o) {
            throw C2420o00OOOO0.OooO00o();
        }
        propertyReader.readObject(this.OooO0O0, c1311ax.getTextOff());
        propertyReader.readObject(this.OooO0OO, c1311ax.getTextOn());
        propertyReader.readObject(this.OooO0Oo, c1311ax.getThumbDrawable());
        propertyReader.readBoolean(this.OooO0o0, c1311ax.getShowText());
        propertyReader.readBoolean(this.OooO0o, c1311ax.getSplitTrack());
        propertyReader.readInt(this.OooO0oO, c1311ax.getSwitchMinWidth());
        propertyReader.readInt(this.OooO0oo, c1311ax.getSwitchPadding());
        propertyReader.readInt(this.OooO, c1311ax.getThumbTextPadding());
        propertyReader.readObject(this.OooOO0, c1311ax.getThumbTintList());
        propertyReader.readObject(this.OooOO0O, c1311ax.getThumbTintMode());
        propertyReader.readObject(this.OooOO0o, c1311ax.getTrackDrawable());
        propertyReader.readObject(this.OooOOO0, c1311ax.getTrackTintList());
        propertyReader.readObject(this.OooOOO, c1311ax.getTrackTintMode());
    }

    @Override // android.view.inspector.InspectionCompanion
    public void mapProperties(@InterfaceC1485da PropertyMapper propertyMapper) {
        this.OooO0O0 = propertyMapper.mapObject("textOff", android.R.attr.textOff);
        this.OooO0OO = propertyMapper.mapObject("textOn", android.R.attr.textOn);
        this.OooO0Oo = propertyMapper.mapObject("thumb", android.R.attr.thumb);
        this.OooO0o0 = propertyMapper.mapBoolean("showText", C5554yj.OooO0O0.oo0oOO0);
        this.OooO0o = propertyMapper.mapBoolean("splitTrack", C5554yj.OooO0O0.o00O0o0);
        this.OooO0oO = propertyMapper.mapInt("switchMinWidth", C5554yj.OooO0O0.o00O);
        this.OooO0oo = propertyMapper.mapInt("switchPadding", C5554yj.OooO0O0.o00OO000);
        this.OooO = propertyMapper.mapInt("thumbTextPadding", C5554yj.OooO0O0.o00OOO);
        this.OooOO0 = propertyMapper.mapObject("thumbTint", C5554yj.OooO0O0.o00OOOO0);
        this.OooOO0O = propertyMapper.mapObject("thumbTintMode", C5554yj.OooO0O0.o00OOOO);
        this.OooOO0o = propertyMapper.mapObject("track", C5554yj.OooO0O0.o00Oo);
        this.OooOOO0 = propertyMapper.mapObject("trackTint", C5554yj.OooO0O0.o00OoO00);
        this.OooOOO = propertyMapper.mapObject("trackTintMode", C5554yj.OooO0O0.o00OoO0);
        this.OooO00o = true;
    }
}
