package com.ninja.engine;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.o00O0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2388o00O0o00 extends C2016kv implements Oz {
    public static final String OoooO = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";
    public static final String OoooO0 = "transition";
    public static final String OoooO00 = "o00O0o00";
    public static final String OoooO0O = "item";
    public static final String OoooOO0 = ": <transition> tag requires 'fromId' & 'toId' attributes";
    public static final String o000oOoO = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";
    public boolean Oooo;
    public AbstractC2391OooO0oO Oooo0o;
    public OooO0OO Oooo0o0;
    public int Oooo0oO;
    public int Oooo0oo;

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o00$OooO0O0 */
    public static class OooO0O0 extends AbstractC2391OooO0oO {
        public final Animatable OooO00o;

        public OooO0O0(Animatable animatable) {
            super();
            this.OooO00o = animatable;
        }

        @Override // com.ninja.engine.C2388o00O0o00.AbstractC2391OooO0oO
        public void OooO0OO() {
            this.OooO00o.start();
        }

        @Override // com.ninja.engine.C2388o00O0o00.AbstractC2391OooO0oO
        public void OooO0Oo() {
            this.OooO00o.stop();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o00$OooO0OO */
    public static class OooO0OO extends C2016kv.OooO00o {
        public static final long Oooo0o = 4294967296L;
        public static final long Oooo0oO = 8589934592L;
        public C4579ooOOoO00<Long> Oooo0OO;
        public C2015ku<Integer> Oooo0o0;

        public OooO0OO(@InterfaceC0711Ka OooO0OO oooO0OO, @InterfaceC1485da C2388o00O0o00 c2388o00O0o00, @InterfaceC0711Ka Resources resources) {
            C2015ku<Integer> c2015ku;
            super(oooO0OO, c2388o00O0o00, resources);
            if (oooO0OO != null) {
                this.Oooo0OO = oooO0OO.Oooo0OO;
                c2015ku = oooO0OO.Oooo0o0;
            } else {
                this.Oooo0OO = new C4579ooOOoO00<>();
                c2015ku = new C2015ku<>();
            }
            this.Oooo0o0 = c2015ku;
        }

        public static long Oooo00o(int i, int i2) {
            return ((long) i2) | (((long) i) << 32);
        }

        @Override // com.ninja.engine.C2016kv.OooO00o, com.ninja.engine.C3604oOOOOoOO.AbstractC3605OooO0Oo
        public void OooOo0O() {
            this.Oooo0OO = this.Oooo0OO.clone();
            this.Oooo0o0 = this.Oooo0o0.clone();
        }

        public int Oooo0(int i) {
            if (i < 0) {
                return 0;
            }
            return this.Oooo0o0.OooOOO(i, 0).intValue();
        }

        public int Oooo000(@InterfaceC1485da int[] iArr, @InterfaceC1485da Drawable drawable, int i) {
            int iOooOooO = super.OooOooO(iArr, drawable);
            this.Oooo0o0.OooOo0(iOooOooO, Integer.valueOf(i));
            return iOooOooO;
        }

        public int Oooo00O(int i, int i2, @InterfaceC1485da Drawable drawable, boolean z) {
            int iOooO00o = super.OooO00o(drawable);
            long jOooo00o = Oooo00o(i, i2);
            long j = z ? Oooo0oO : 0L;
            long j2 = iOooO00o;
            this.Oooo0OO.OooO0OO(jOooo00o, Long.valueOf(j2 | j));
            if (z) {
                this.Oooo0OO.OooO0OO(Oooo00o(i2, i), Long.valueOf(Oooo0o | j2 | j));
            }
            return iOooO00o;
        }

        public int Oooo0O0(@InterfaceC1485da int[] iArr) {
            int iOooOooo = super.OooOooo(iArr);
            return iOooOooo >= 0 ? iOooOooo : super.OooOooo(StateSet.WILD_CARD);
        }

        public int Oooo0OO(int i, int i2) {
            return (int) this.Oooo0OO.OooOOO(Oooo00o(i, i2), -1L).longValue();
        }

        public boolean Oooo0o(int i, int i2) {
            return (this.Oooo0OO.OooOOO(Oooo00o(i, i2), -1L).longValue() & Oooo0oO) != 0;
        }

        public boolean Oooo0o0(int i, int i2) {
            return (this.Oooo0OO.OooOOO(Oooo00o(i, i2), -1L).longValue() & Oooo0o) != 0;
        }

        @Override // com.ninja.engine.C2016kv.OooO00o, android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable() {
            return new C2388o00O0o00(this, null);
        }

        @Override // com.ninja.engine.C2016kv.OooO00o, android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable(Resources resources) {
            return new C2388o00O0o00(this, resources);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o00$OooO0Oo, reason: case insensitive filesystem */
    public static class C2389OooO0Oo extends AbstractC2391OooO0oO {
        public final C2393o00O0o0o OooO00o;

        public C2389OooO0Oo(C2393o00O0o0o c2393o00O0o0o) {
            super();
            this.OooO00o = c2393o00O0o0o;
        }

        @Override // com.ninja.engine.C2388o00O0o00.AbstractC2391OooO0oO
        public void OooO0OO() {
            this.OooO00o.start();
        }

        @Override // com.ninja.engine.C2388o00O0o00.AbstractC2391OooO0oO
        public void OooO0Oo() {
            this.OooO00o.stop();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o00$OooO0o */
    public static class OooO0o implements TimeInterpolator {
        public int[] OooO00o;
        public int OooO0O0;
        public int OooO0OO;

        public OooO0o(AnimationDrawable animationDrawable, boolean z) {
            OooO0O0(animationDrawable, z);
        }

        public int OooO00o() {
            return this.OooO0OO;
        }

        public int OooO0O0(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.OooO0O0 = numberOfFrames;
            int[] iArr = this.OooO00o;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.OooO00o = new int[numberOfFrames];
            }
            int[] iArr2 = this.OooO00o;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.OooO0OO = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.OooO0OO) + 0.5f);
            int i2 = this.OooO0O0;
            int[] iArr = this.OooO00o;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = iArr[i3];
                if (i < i4) {
                    break;
                }
                i -= i4;
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.OooO0OO : 0.0f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o00$OooO0o0, reason: case insensitive filesystem */
    public static class C2390OooO0o0 extends AbstractC2391OooO0oO {
        public final ObjectAnimator OooO00o;
        public final boolean OooO0O0;

        public C2390OooO0o0(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            OooO0o oooO0o = new OooO0o(animationDrawable, z);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(oooO0o.OooO00o());
            objectAnimatorOfInt.setInterpolator(oooO0o);
            this.OooO0O0 = z2;
            this.OooO00o = objectAnimatorOfInt;
        }

        @Override // com.ninja.engine.C2388o00O0o00.AbstractC2391OooO0oO
        public boolean OooO00o() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.C2388o00O0o00.AbstractC2391OooO0oO
        public void OooO0O0() {
            this.OooO00o.reverse();
        }

        @Override // com.ninja.engine.C2388o00O0o00.AbstractC2391OooO0oO
        public void OooO0OO() {
            this.OooO00o.start();
        }

        @Override // com.ninja.engine.C2388o00O0o00.AbstractC2391OooO0oO
        public void OooO0Oo() {
            this.OooO00o.cancel();
        }
    }

    public C2388o00O0o00() {
        this(null, null);
    }

    @InterfaceC1485da
    public static C2388o00O0o00 OooOoo(@InterfaceC1485da Context context, @InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            C2388o00O0o00 c2388o00O0o00 = new C2388o00O0o00();
            c2388o00O0o00.OooOo0O(context, resources, xmlPullParser, attributeSet, theme);
            return c2388o00O0o00;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    @InterfaceC0711Ka
    public static C2388o00O0o00 OooOoo0(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i, @InterfaceC0711Ka Resources.Theme theme) {
        int next;
        try {
            Resources resources = context.getResources();
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return OooOoo(context, resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    private void OooOooO() {
        onStateChange(getState());
    }

    @Override // com.ninja.engine.C2016kv, com.ninja.engine.C3604oOOOOoOO
    public void OooO(@InterfaceC1485da C3604oOOOOoOO.AbstractC3605OooO0Oo abstractC3605OooO0Oo) {
        super.OooO(abstractC3605OooO0Oo);
        if (abstractC3605OooO0Oo instanceof OooO0OO) {
            this.Oooo0o0 = (OooO0OO) abstractC3605OooO0Oo;
        }
    }

    @Override // com.ninja.engine.C2016kv, com.ninja.engine.C3604oOOOOoOO
    public void OooO0O0() {
        super.OooO0O0();
        this.Oooo = false;
    }

    public final void OooOo(TypedArray typedArray) {
        OooO0OO oooO0OO = this.Oooo0o0;
        oooO0OO.OooO0Oo |= C3276oO0O0OOo.OooO00o.OooO0O0(typedArray);
        oooO0OO.OooOoo0(typedArray.getBoolean(C0721Kj.OooO0O0.OooO0Oo, oooO0OO.OooO));
        oooO0OO.OooOo(typedArray.getBoolean(C0721Kj.OooO0O0.OooO0o0, oooO0OO.OooOO0o));
        oooO0OO.OooOoO0(typedArray.getInt(C0721Kj.OooO0O0.OooO0o, oooO0OO.OooOoOO));
        oooO0OO.OooOoO(typedArray.getInt(C0721Kj.OooO0O0.OooO0oO, oooO0OO.OooOoo0));
        setDither(typedArray.getBoolean(C0721Kj.OooO0O0.OooO0O0, oooO0OO.OooOo));
    }

    @Override // com.ninja.engine.C2016kv
    public void OooOo0O(@InterfaceC1485da Context context, @InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C0721Kj.OooO0O0.OooO00o);
        setVisible(typedArrayOooOOoo.getBoolean(C0721Kj.OooO0O0.OooO0OO, true), true);
        OooOo(typedArrayOooOOoo);
        OooOOO0(resources);
        typedArrayOooOOoo.recycle();
        OooOo0o(context, resources, xmlPullParser, attributeSet, theme);
        OooOooO();
    }

    public final void OooOo0o(@InterfaceC1485da Context context, @InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    OooOooo(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals(OoooO0)) {
                    Oooo000(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    public <T extends Drawable & Animatable> void OooOoO(int i, int i2, @InterfaceC1485da T t, boolean z) {
        C5360vb.OooO0Oo(t);
        this.Oooo0o0.Oooo00O(i, i2, t, z);
    }

    public void OooOoO0(@InterfaceC1485da int[] iArr, @InterfaceC1485da Drawable drawable, int i) {
        C5360vb.OooO0Oo(drawable);
        this.Oooo0o0.Oooo000(iArr, drawable, i);
        onStateChange(getState());
    }

    @Override // com.ninja.engine.C2016kv
    /* JADX INFO: renamed from: OooOoOO, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public OooO0OO OooOOOO() {
        return new OooO0OO(this.Oooo0o0, this, null);
    }

    public final int OooOooo(@InterfaceC1485da Context context, @InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C0721Kj.OooO0O0.OooO0oo);
        int resourceId = typedArrayOooOOoo.getResourceId(C0721Kj.OooO0O0.OooO, 0);
        int resourceId2 = typedArrayOooOOoo.getResourceId(C0721Kj.OooO0O0.OooOO0, -1);
        Drawable drawableOooOO0 = resourceId2 > 0 ? C0628Hm.OooO0oo().OooOO0(context, resourceId2) : null;
        typedArrayOooOOoo.recycle();
        int[] iArrOooOOOo = OooOOOo(attributeSet);
        if (drawableOooOO0 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + o000oOoO);
            }
            drawableOooOO0 = xmlPullParser.getName().equals(MF.Oooo00o) ? MF.OooO0o(resources, xmlPullParser, attributeSet, theme) : C3276oO0O0OOo.OooO00o.OooO00o(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableOooOO0 != null) {
            return this.Oooo0o0.Oooo000(iArrOooOOOo, drawableOooOO0, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + o000oOoO);
    }

    public final int Oooo000(@InterfaceC1485da Context context, @InterfaceC1485da Resources resources, @InterfaceC1485da XmlPullParser xmlPullParser, @InterfaceC1485da AttributeSet attributeSet, @InterfaceC0711Ka Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayOooOOoo = C1666gC.OooOOoo(resources, theme, attributeSet, C0721Kj.OooO0O0.OooOO0O);
        int resourceId = typedArrayOooOOoo.getResourceId(C0721Kj.OooO0O0.OooOOO, -1);
        int resourceId2 = typedArrayOooOOoo.getResourceId(C0721Kj.OooO0O0.OooOOO0, -1);
        int resourceId3 = typedArrayOooOOoo.getResourceId(C0721Kj.OooO0O0.OooOO0o, -1);
        Drawable drawableOooOO0 = resourceId3 > 0 ? C0628Hm.OooO0oo().OooOO0(context, resourceId3) : null;
        boolean z = typedArrayOooOOoo.getBoolean(C0721Kj.OooO0O0.OooOOOO, false);
        typedArrayOooOOoo.recycle();
        if (drawableOooOO0 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + OoooO);
            }
            drawableOooOO0 = xmlPullParser.getName().equals(C2393o00O0o0o.OooOoo0) ? C2393o00O0o0o.OooO0o(context, resources, xmlPullParser, attributeSet, theme) : C3276oO0O0OOo.OooO00o.OooO00o(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableOooOO0 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + OoooO);
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.Oooo0o0.Oooo00O(resourceId, resourceId2, drawableOooOO0, z);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + OoooOO0);
    }

    public final boolean Oooo00O(int i) {
        int iOooO0Oo;
        int iOooo0OO;
        AbstractC2391OooO0oO oooO0O0;
        AbstractC2391OooO0oO abstractC2391OooO0oO = this.Oooo0o;
        if (abstractC2391OooO0oO == null) {
            iOooO0Oo = OooO0Oo();
        } else {
            if (i == this.Oooo0oO) {
                return true;
            }
            if (i == this.Oooo0oo && abstractC2391OooO0oO.OooO00o()) {
                abstractC2391OooO0oO.OooO0O0();
                this.Oooo0oO = this.Oooo0oo;
                this.Oooo0oo = i;
                return true;
            }
            iOooO0Oo = this.Oooo0oO;
            abstractC2391OooO0oO.OooO0Oo();
        }
        this.Oooo0o = null;
        this.Oooo0oo = -1;
        this.Oooo0oO = -1;
        OooO0OO oooO0OO = this.Oooo0o0;
        int iOooo0 = oooO0OO.Oooo0(iOooO0Oo);
        int iOooo1 = oooO0OO.Oooo0(i);
        if (iOooo1 == 0 || iOooo0 == 0 || (iOooo0OO = oooO0OO.Oooo0OO(iOooo0, iOooo1)) < 0) {
            return false;
        }
        boolean zOooo0o = oooO0OO.Oooo0o(iOooo0, iOooo1);
        OooO0oo(iOooo0OO);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            oooO0O0 = new C2390OooO0o0((AnimationDrawable) current, oooO0OO.Oooo0o0(iOooo0, iOooo1), zOooo0o);
        } else {
            if (!(current instanceof C2393o00O0o0o)) {
                if (current instanceof Animatable) {
                    oooO0O0 = new OooO0O0((Animatable) current);
                }
                return false;
            }
            oooO0O0 = new C2389OooO0Oo((C2393o00O0o0o) current);
        }
        oooO0O0.OooO0OO();
        this.Oooo0o = oooO0O0;
        this.Oooo0oo = iOooO0Oo;
        this.Oooo0oO = i;
        return true;
    }

    @Override // com.ninja.engine.C2016kv, com.ninja.engine.C3604oOOOOoOO, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // com.ninja.engine.C3604oOOOOoOO, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC2391OooO0oO abstractC2391OooO0oO = this.Oooo0o;
        if (abstractC2391OooO0oO != null) {
            abstractC2391OooO0oO.OooO0Oo();
            this.Oooo0o = null;
            OooO0oo(this.Oooo0oO);
            this.Oooo0oO = -1;
            this.Oooo0oo = -1;
        }
    }

    @Override // com.ninja.engine.C2016kv, com.ninja.engine.C3604oOOOOoOO, android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Drawable mutate() {
        if (!this.Oooo && super.mutate() == this) {
            this.Oooo0o0.OooOo0O();
            this.Oooo = true;
        }
        return this;
    }

    @Override // com.ninja.engine.C2016kv, com.ninja.engine.C3604oOOOOoOO, android.graphics.drawable.Drawable
    public boolean onStateChange(@InterfaceC1485da int[] iArr) {
        int iOooo0O0 = this.Oooo0o0.Oooo0O0(iArr);
        boolean z = iOooo0O0 != OooO0Oo() && (Oooo00O(iOooo0O0) || OooO0oo(iOooo0O0));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    @Override // com.ninja.engine.C3604oOOOOoOO, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        AbstractC2391OooO0oO abstractC2391OooO0oO = this.Oooo0o;
        if (abstractC2391OooO0oO != null && (visible || z2)) {
            if (z) {
                abstractC2391OooO0oO.OooO0OO();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    public C2388o00O0o00(@InterfaceC0711Ka OooO0OO oooO0OO, @InterfaceC0711Ka Resources resources) {
        super(null);
        this.Oooo0oO = -1;
        this.Oooo0oo = -1;
        OooO(new OooO0OO(oooO0OO, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o00$OooO0oO, reason: case insensitive filesystem */
    public static abstract class AbstractC2391OooO0oO {
        public AbstractC2391OooO0oO() {
        }

        public boolean OooO00o() {
            return false;
        }

        public abstract void OooO0OO();

        public abstract void OooO0Oo();

        public void OooO0O0() {
        }
    }
}
