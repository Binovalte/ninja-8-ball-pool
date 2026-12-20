package com.ninja.engine;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: com.ninja.engine.mA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(29)
public final class InspectionCompanionC2100mA implements InspectionCompanion<Toolbar> {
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
    public int OooOOOO;
    public int OooOOOo;
    public int OooOOo;
    public int OooOOo0;
    public int OooOOoo;
    public int OooOo0;
    public int OooOo00;

    @Override // android.view.inspector.InspectionCompanion
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void readProperties(@InterfaceC1485da Toolbar toolbar, @InterfaceC1485da PropertyReader propertyReader) {
        if (!this.OooO00o) {
            throw C2420o00OOOO0.OooO00o();
        }
        propertyReader.readObject(this.OooO0O0, toolbar.getCollapseContentDescription());
        propertyReader.readObject(this.OooO0OO, toolbar.getCollapseIcon());
        propertyReader.readInt(this.OooO0Oo, toolbar.getContentInsetEnd());
        propertyReader.readInt(this.OooO0o0, toolbar.getContentInsetEndWithActions());
        propertyReader.readInt(this.OooO0o, toolbar.getContentInsetLeft());
        propertyReader.readInt(this.OooO0oO, toolbar.getContentInsetRight());
        propertyReader.readInt(this.OooO0oo, toolbar.getContentInsetStart());
        propertyReader.readInt(this.OooO, toolbar.getContentInsetStartWithNavigation());
        propertyReader.readObject(this.OooOO0, toolbar.getLogo());
        propertyReader.readObject(this.OooOO0O, toolbar.getLogoDescription());
        propertyReader.readObject(this.OooOO0o, toolbar.getMenu());
        propertyReader.readObject(this.OooOOO0, toolbar.getNavigationContentDescription());
        propertyReader.readObject(this.OooOOO, toolbar.getNavigationIcon());
        propertyReader.readResourceId(this.OooOOOO, toolbar.getPopupTheme());
        propertyReader.readObject(this.OooOOOo, toolbar.getSubtitle());
        propertyReader.readObject(this.OooOOo0, toolbar.getTitle());
        propertyReader.readInt(this.OooOOo, toolbar.getTitleMarginBottom());
        propertyReader.readInt(this.OooOOoo, toolbar.getTitleMarginEnd());
        propertyReader.readInt(this.OooOo00, toolbar.getTitleMarginStart());
        propertyReader.readInt(this.OooOo0, toolbar.getTitleMarginTop());
    }

    @Override // android.view.inspector.InspectionCompanion
    public void mapProperties(@InterfaceC1485da PropertyMapper propertyMapper) {
        this.OooO0O0 = propertyMapper.mapObject("collapseContentDescription", C5554yj.OooO0O0.o0OO00O);
        this.OooO0OO = propertyMapper.mapObject("collapseIcon", C5554yj.OooO0O0.oo0o0Oo);
        this.OooO0Oo = propertyMapper.mapInt("contentInsetEnd", C5554yj.OooO0O0.o00000oo);
        this.OooO0o0 = propertyMapper.mapInt("contentInsetEndWithActions", C5554yj.OooO0O0.o0000);
        this.OooO0o = propertyMapper.mapInt("contentInsetLeft", C5554yj.OooO0O0.o0000O00);
        this.OooO0oO = propertyMapper.mapInt("contentInsetRight", C5554yj.OooO0O0.o0000oo);
        this.OooO0oo = propertyMapper.mapInt("contentInsetStart", C5554yj.OooO0O0.o0000oO);
        this.OooO = propertyMapper.mapInt("contentInsetStartWithNavigation", C5554yj.OooO0O0.o0000O0);
        this.OooOO0 = propertyMapper.mapObject("logo", C5554yj.OooO0O0.o000oo00);
        this.OooOO0O = propertyMapper.mapObject("logoDescription", C5554yj.OooO0O0.o000oo0);
        this.OooOO0o = propertyMapper.mapObject(Pw.OooO0o, C5554yj.OooO0O0.o000oo);
        this.OooOOO0 = propertyMapper.mapObject("navigationContentDescription", C5554yj.OooO0O0.o000ooO);
        this.OooOOO = propertyMapper.mapObject("navigationIcon", C5554yj.OooO0O0.o000ooOO);
        this.OooOOOO = propertyMapper.mapResourceId("popupTheme", C5554yj.OooO0O0.o00O00O);
        this.OooOOOo = propertyMapper.mapObject("subtitle", C5554yj.OooO0O0.o00O0oOO);
        this.OooOOo0 = propertyMapper.mapObject(C0441Aa.OooO0o0, C5554yj.OooO0O0.o00OOoo);
        this.OooOOo = propertyMapper.mapInt("titleMarginBottom", C5554yj.OooO0O0.o00OOooo);
        this.OooOOoo = propertyMapper.mapInt("titleMarginEnd", C5554yj.OooO0O0.o00OoOoO);
        this.OooOo00 = propertyMapper.mapInt("titleMarginStart", C5554yj.OooO0O0.o00Oo000);
        this.OooOo0 = propertyMapper.mapInt("titleMarginTop", C5554yj.OooO0O0.o00Oo00);
        this.OooO00o = true;
    }
}
