package com.ninja.engine;

import android.content.Context;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.oooooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4905oooooOO {
    public static final int OooO0O0 = -1;
    public static final String OooO0OO = "CustomMethod";
    public static final String OooO0Oo = "CustomAttribute";
    public static final String OooO0o = "KeyFrames";
    public static HashMap<String, Constructor<? extends AbstractC4893ooooOoo>> OooO0o0;
    public HashMap<Integer, ArrayList<AbstractC4893ooooOoo>> OooO00o = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends AbstractC4893ooooOoo>> map = new HashMap<>();
        OooO0o0 = map;
        try {
            map.put("KeyAttribute", C4899ooooo000.class.getConstructor(null));
            OooO0o0.put("KeyPosition", C4919ooooooOO.class.getConstructor(null));
            OooO0o0.put("KeyCycle", C4901oooooO0.class.getConstructor(null));
            OooO0o0.put("KeyTimeCycle", C4922oooooooo.class.getConstructor(null));
            OooO0o0.put("KeyTrigger", O.class.getConstructor(null));
        } catch (NoSuchMethodException unused) {
        }
    }

    public C4905oooooOO() {
    }

    public static String OooO0o(int i, Context context) {
        return context.getResources().getResourceEntryName(i);
    }

    public void OooO00o(Z6 z6) {
        ArrayList<AbstractC4893ooooOoo> arrayList = this.OooO00o.get(-1);
        if (arrayList != null) {
            z6.OooO0O0(arrayList);
        }
    }

    public void OooO0O0(Z6 z6) {
        ArrayList<AbstractC4893ooooOoo> arrayList = this.OooO00o.get(Integer.valueOf(z6.OooO0OO));
        if (arrayList != null) {
            z6.OooO0O0(arrayList);
        }
        ArrayList<AbstractC4893ooooOoo> arrayList2 = this.OooO00o.get(-1);
        if (arrayList2 != null) {
            for (AbstractC4893ooooOoo abstractC4893ooooOoo : arrayList2) {
                if (abstractC4893ooooOoo.OooO0oO(((ConstraintLayout.OooO0O0) z6.OooO0O0.getLayoutParams()).Ooooo0o)) {
                    z6.OooO00o(abstractC4893ooooOoo);
                }
            }
        }
    }

    public void OooO0OO(AbstractC4893ooooOoo abstractC4893ooooOoo) {
        if (!this.OooO00o.containsKey(Integer.valueOf(abstractC4893ooooOoo.OooO0O0))) {
            this.OooO00o.put(Integer.valueOf(abstractC4893ooooOoo.OooO0O0), new ArrayList<>());
        }
        ArrayList<AbstractC4893ooooOoo> arrayList = this.OooO00o.get(Integer.valueOf(abstractC4893ooooOoo.OooO0O0));
        if (arrayList != null) {
            arrayList.add(abstractC4893ooooOoo);
        }
    }

    public ArrayList<AbstractC4893ooooOoo> OooO0Oo(int i) {
        return this.OooO00o.get(Integer.valueOf(i));
    }

    public Set<Integer> OooO0o0() {
        return this.OooO00o.keySet();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C4905oooooOO(Context context, XmlPullParser xmlPullParser) {
        HashMap<String, androidx.constraintlayout.widget.OooO0O0> map;
        byte b;
        AbstractC4893ooooOoo c4899ooooo000;
        try {
            int eventType = xmlPullParser.getEventType();
            AbstractC4893ooooOoo abstractC4893ooooOoo = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (OooO0o0.containsKey(name)) {
                        switch (name.hashCode()) {
                            case -300573030:
                                if (!name.equals("KeyTimeCycle")) {
                                    b = -1;
                                } else {
                                    b = 3;
                                }
                                break;
                            case -298435811:
                                if (!name.equals("KeyAttribute")) {
                                    b = -1;
                                } else {
                                    b = 0;
                                }
                                break;
                            case 540053991:
                                if (!name.equals("KeyCycle")) {
                                    b = -1;
                                } else {
                                    b = 2;
                                }
                                break;
                            case 1153397896:
                                if (!name.equals("KeyPosition")) {
                                    b = -1;
                                } else {
                                    b = 1;
                                }
                                break;
                            case 1308496505:
                                if (!name.equals("KeyTrigger")) {
                                    b = -1;
                                } else {
                                    b = 4;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        if (b == 0) {
                            c4899ooooo000 = new C4899ooooo000();
                        } else if (b == 1) {
                            c4899ooooo000 = new C4919ooooooOO();
                        } else if (b == 2) {
                            c4899ooooo000 = new C4901oooooO0();
                        } else if (b == 3) {
                            c4899ooooo000 = new C4922oooooooo();
                        } else {
                            if (b != 4) {
                                throw new NullPointerException("Key " + name + " not found");
                            }
                            c4899ooooo000 = new O();
                        }
                        c4899ooooo000.OooO0o(context, Xml.asAttributeSet(xmlPullParser));
                        OooO0OO(c4899ooooo000);
                        abstractC4893ooooOoo = c4899ooooo000;
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (abstractC4893ooooOoo != null && (map = abstractC4893ooooOoo.OooO0o0) != null) {
                            androidx.constraintlayout.widget.OooO0O0.OooOOo0(context, xmlPullParser, map);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && abstractC4893ooooOoo != null && (map = abstractC4893ooooOoo.OooO0o0) != null) {
                        androidx.constraintlayout.widget.OooO0O0.OooOOo0(context, xmlPullParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }
}
