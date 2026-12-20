package com.ninja.engine;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class Pw extends MenuInflater {
    public static final int OooO = 0;
    public static final String OooO0o = "menu";
    public static final String OooO0o0 = "SupportMenuInflater";
    public static final String OooO0oO = "group";
    public static final String OooO0oo = "item";
    public static final Class<?>[] OooOO0;
    public static final Class<?>[] OooOO0O;
    public final Object[] OooO00o;
    public final Object[] OooO0O0;
    public Context OooO0OO;
    public Object OooO0Oo;

    public static class OooO00o implements MenuItem.OnMenuItemClickListener {
        public static final Class<?>[] OooO0OO = {MenuItem.class};
        public Object OooO00o;
        public Method OooO0O0;

        public OooO00o(Object obj, String str) {
            this.OooO00o = obj;
            Class<?> cls = obj.getClass();
            try {
                this.OooO0O0 = cls.getMethod(str, OooO0OO);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.OooO0O0.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.OooO0O0.invoke(this.OooO00o, menuItem)).booleanValue();
                }
                this.OooO0O0.invoke(this.OooO00o, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public class OooO0O0 {
        public static final int Oooo0 = 0;
        public static final int Oooo00O = 0;
        public static final int Oooo00o = 0;
        public static final int Oooo0O0 = 0;
        public static final int Oooo0OO = 0;
        public static final boolean Oooo0o = true;
        public static final boolean Oooo0o0 = false;
        public static final boolean Oooo0oO = true;
        public int OooO;
        public Menu OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public boolean OooO0o;
        public int OooO0o0;
        public boolean OooO0oO;
        public boolean OooO0oo;
        public int OooOO0;
        public CharSequence OooOO0O;
        public CharSequence OooOO0o;
        public char OooOOO;
        public int OooOOO0;
        public int OooOOOO;
        public char OooOOOo;
        public int OooOOo;
        public int OooOOo0;
        public boolean OooOOoo;
        public String OooOo;
        public boolean OooOo0;
        public boolean OooOo00;
        public int OooOo0O;
        public int OooOo0o;
        public String OooOoO;
        public String OooOoO0;
        public AbstractC2289o000OO00 OooOoOO;
        public CharSequence OooOoo;
        public CharSequence OooOoo0;
        public ColorStateList OooOooO = null;
        public PorterDuff.Mode OooOooo = null;

        public OooO0O0(Menu menu) {
            this.OooO00o = menu;
            OooO0oo();
        }

        public final void OooO(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.OooOOoo).setVisible(this.OooOo00).setEnabled(this.OooOo0).setCheckable(this.OooOOo >= 1).setTitleCondensed(this.OooOO0o).setIcon(this.OooOOO0);
            int i = this.OooOo0O;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.OooOoO != null) {
                if (Pw.this.OooO0OO.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new OooO00o(Pw.this.OooO0O0(), this.OooOoO));
            }
            if (this.OooOOo >= 2) {
                if (menuItem instanceof C0179OooO0oo) {
                    ((C0179OooO0oo) menuItem).OooOo0o(true);
                } else if (menuItem instanceof MenuItemC1524e6) {
                    ((MenuItemC1524e6) menuItem).OooOO0(true);
                }
            }
            String str = this.OooOo;
            if (str != null) {
                menuItem.setActionView((View) OooO0o0(str, Pw.OooOO0, Pw.this.OooO00o));
                z = true;
            }
            int i2 = this.OooOo0o;
            if (i2 > 0 && !z) {
                menuItem.setActionView(i2);
            }
            AbstractC2289o000OO00 abstractC2289o000OO00 = this.OooOoOO;
            if (abstractC2289o000OO00 != null) {
                C1383c6.OooOO0o(menuItem, abstractC2289o000OO00);
            }
            C1383c6.OooOOOo(menuItem, this.OooOoo0);
            C1383c6.OooOo0o(menuItem, this.OooOoo);
            C1383c6.OooOOOO(menuItem, this.OooOOO, this.OooOOOO);
            C1383c6.OooOOoo(menuItem, this.OooOOOo, this.OooOOo0);
            PorterDuff.Mode mode = this.OooOooo;
            if (mode != null) {
                C1383c6.OooOOo(menuItem, mode);
            }
            ColorStateList colorStateList = this.OooOooO;
            if (colorStateList != null) {
                C1383c6.OooOOo0(menuItem, colorStateList);
            }
        }

        public void OooO00o() {
            this.OooO0oo = true;
            OooO(this.OooO00o.add(this.OooO0O0, this.OooO, this.OooOO0, this.OooOO0O));
        }

        public SubMenu OooO0O0() {
            this.OooO0oo = true;
            SubMenu subMenuAddSubMenu = this.OooO00o.addSubMenu(this.OooO0O0, this.OooO, this.OooOO0, this.OooOO0O);
            OooO(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public final char OooO0OO(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        public boolean OooO0Oo() {
            return this.OooO0oo;
        }

        public void OooO0o(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = Pw.this.OooO0OO.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.o00OoOO0);
            this.OooO0O0 = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.o00OoOOO, 0);
            this.OooO0OO = typedArrayObtainStyledAttributes.getInt(C5554yj.OooOOO0.o00OoOo0, 0);
            this.OooO0Oo = typedArrayObtainStyledAttributes.getInt(C5554yj.OooOOO0.o00OoOo, 0);
            this.OooO0o0 = typedArrayObtainStyledAttributes.getInt(C5554yj.OooOOO0.o00OoOoo, 0);
            this.OooO0o = typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00OoOOo, true);
            this.OooO0oO = typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.o00OoOO, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public final <T> T OooO0o0(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, Pw.this.OooO0OO.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception unused) {
                StringBuilder sb = new StringBuilder();
                sb.append("Cannot instantiate class: ");
                sb.append(str);
                return null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void OooO0oO(AttributeSet attributeSet) {
            Sz szOooo000 = Sz.Oooo000(Pw.this.OooO0OO, attributeSet, C5554yj.OooOOO0.o00Ooo00);
            this.OooO = szOooo000.OooOo0(C5554yj.OooOOO0.o00Ooo0o, 0);
            this.OooOO0 = (szOooo000.OooOOOO(C5554yj.OooOOO0.o00OooOO, this.OooO0OO) & (-65536)) | (szOooo000.OooOOOO(C5554yj.OooOOO0.o00OooOo, this.OooO0Oo) & 65535);
            this.OooOO0O = szOooo000.OooOo(C5554yj.OooOOO0.o0O00o0);
            this.OooOO0o = szOooo000.OooOo(C5554yj.OooOOO0.o00OoooO);
            this.OooOOO0 = szOooo000.OooOo0(C5554yj.OooOOO0.o00Ooo0, 0);
            this.OooOOO = OooO0OO(szOooo000.OooOo0o(C5554yj.OooOOO0.o00Ooooo));
            this.OooOOOO = szOooo000.OooOOOO(C5554yj.OooOOO0.o00o00O0, 4096);
            this.OooOOOo = OooO0OO(szOooo000.OooOo0o(C5554yj.OooOOO0.o00o0000));
            this.OooOOo0 = szOooo000.OooOOOO(C5554yj.OooOOO0.o00o00oO, 4096);
            this.OooOOo = szOooo000.OooOoo(C5554yj.OooOOO0.o00o000) ? szOooo000.OooO00o(C5554yj.OooOOO0.o00o000, false) : this.OooO0o0;
            this.OooOOoo = szOooo000.OooO00o(C5554yj.OooOOO0.o00OooO0, false);
            this.OooOo00 = szOooo000.OooO00o(C5554yj.OooOOO0.o00OooO, this.OooO0o);
            this.OooOo0 = szOooo000.OooO00o(C5554yj.OooOOO0.o00Ooo0O, this.OooO0oO);
            this.OooOo0O = szOooo000.OooOOOO(C5554yj.OooOOO0.o00o00oo, -1);
            this.OooOoO = szOooo000.OooOo0o(C5554yj.OooOOO0.o00o000O);
            this.OooOo0o = szOooo000.OooOo0(C5554yj.OooOOO0.o00o000o, 0);
            this.OooOo = szOooo000.OooOo0o(C5554yj.OooOOO0.o00o00);
            String strOooOo0o = szOooo000.OooOo0o(C5554yj.OooOOO0.oo00oO);
            this.OooOoO0 = strOooOo0o;
            if (strOooOo0o != null && this.OooOo0o == 0 && this.OooOo == null) {
                this.OooOoOO = (AbstractC2289o000OO00) OooO0o0(strOooOo0o, Pw.OooOO0O, Pw.this.OooO0O0);
            } else {
                this.OooOoOO = null;
            }
            this.OooOoo0 = szOooo000.OooOo(C5554yj.OooOOO0.o00o00Oo);
            this.OooOoo = szOooo000.OooOo(C5554yj.OooOOO0.o00o0);
            if (szOooo000.OooOoo(C5554yj.OooOOO0.o00o00o)) {
                this.OooOooo = C3627oOOOoOO.OooO0o0(szOooo000.OooOOOO(C5554yj.OooOOO0.o00o00o, -1), this.OooOooo);
            } else {
                this.OooOooo = null;
            }
            if (szOooo000.OooOoo(C5554yj.OooOOO0.o00o00o0)) {
                this.OooOooO = szOooo000.OooO0Oo(C5554yj.OooOOO0.o00o00o0);
            } else {
                this.OooOooO = null;
            }
            szOooo000.Oooo0();
            this.OooO0oo = false;
        }

        public void OooO0oo() {
            this.OooO0O0 = 0;
            this.OooO0OO = 0;
            this.OooO0Oo = 0;
            this.OooO0o0 = 0;
            this.OooO0o = true;
            this.OooO0oO = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        OooOO0 = clsArr;
        OooOO0O = clsArr;
    }

    public Pw(Context context) {
        super(context);
        this.OooO0OO = context;
        Object[] objArr = {context};
        this.OooO00o = objArr;
        this.OooO0O0 = objArr;
    }

    public final Object OooO00o(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? OooO00o(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public Object OooO0O0() {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = OooO00o(this.OooO0OO);
        }
        return this.OooO0Oo;
    }

    public final void OooO0OO(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        OooO0O0 oooO0O0 = new OooO0O0(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals(OooO0o)) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        str = null;
                        z2 = false;
                    } else if (name2.equals("group")) {
                        oooO0O0.OooO0oo();
                    } else if (name2.equals("item")) {
                        if (!oooO0O0.OooO0Oo()) {
                            AbstractC2289o000OO00 abstractC2289o000OO00 = oooO0O0.OooOoOO;
                            if (abstractC2289o000OO00 == null || !abstractC2289o000OO00.OooO0O0()) {
                                oooO0O0.OooO00o();
                            } else {
                                oooO0O0.OooO0O0();
                            }
                        }
                    } else if (name2.equals(OooO0o)) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    oooO0O0.OooO0o(attributeSet);
                } else if (name3.equals("item")) {
                    oooO0O0.OooO0oO(attributeSet);
                } else if (name3.equals(OooO0o)) {
                    OooO0OO(xmlPullParser, attributeSet, oooO0O0.OooO0O0());
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(@O00O00OO int i, Menu menu) {
        if (!(menu instanceof Ow)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.OooO0OO.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof C0177OooO0o0) {
                    C0177OooO0o0 c0177OooO0o0 = (C0177OooO0o0) menu;
                    if (c0177OooO0o0.Oooo0()) {
                        c0177OooO0o0.o00Oo0();
                        z = true;
                    }
                }
                OooO0OO(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((C0177OooO0o0) menu).o00O0O();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (z) {
                ((C0177OooO0o0) menu).o00O0O();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
