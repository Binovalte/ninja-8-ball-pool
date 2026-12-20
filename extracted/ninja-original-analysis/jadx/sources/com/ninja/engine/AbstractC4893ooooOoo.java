package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: com.ninja.engine.ooooOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4893ooooOoo {
    public static final String OooO = "rotation";
    public static int OooO0o = -1;
    public static final String OooO0oO = "alpha";
    public static final String OooO0oo = "elevation";
    public static final String OooOO0 = "rotationX";
    public static final String OooOO0O = "rotationY";
    public static final String OooOO0o = "transformPivotX";
    public static final String OooOOO = "transitionPathRotate";
    public static final String OooOOO0 = "transformPivotY";
    public static final String OooOOOO = "scaleX";
    public static final String OooOOOo = "scaleY";
    public static final String OooOOo = "waveOffset";
    public static final String OooOOo0 = "wavePeriod";
    public static final String OooOOoo = "wavePhase";
    public static final String OooOo = "progress";
    public static final String OooOo0 = "translationX";
    public static final String OooOo00 = "waveVariesBy";
    public static final String OooOo0O = "translationY";
    public static final String OooOo0o = "translationZ";
    public static final String OooOoO = "curveFit";
    public static final String OooOoO0 = "CUSTOM";
    public static final String OooOoOO = "motionProgress";
    public static final String OooOoo = "visibility";
    public static final String OooOoo0 = "transitionEasing";
    public int OooO00o;
    public int OooO0O0;
    public String OooO0OO;
    public int OooO0Oo;
    public HashMap<String, androidx.constraintlayout.widget.OooO0O0> OooO0o0;

    public AbstractC4893ooooOoo() {
        int i = OooO0o;
        this.OooO00o = i;
        this.OooO0O0 = i;
        this.OooO0OO = null;
    }

    public abstract void OooO00o(HashMap<String, YG> map);

    @Override // 
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC4893ooooOoo clone();

    public AbstractC4893ooooOoo OooO0OO(AbstractC4893ooooOoo abstractC4893ooooOoo) {
        this.OooO00o = abstractC4893ooooOoo.OooO00o;
        this.OooO0O0 = abstractC4893ooooOoo.OooO0O0;
        this.OooO0OO = abstractC4893ooooOoo.OooO0OO;
        this.OooO0Oo = abstractC4893ooooOoo.OooO0Oo;
        this.OooO0o0 = abstractC4893ooooOoo.OooO0o0;
        return this;
    }

    public abstract void OooO0Oo(HashSet<String> hashSet);

    public abstract void OooO0o(Context context, AttributeSet attributeSet);

    public int OooO0o0() {
        return this.OooO00o;
    }

    public boolean OooO0oO(String str) {
        String str2 = this.OooO0OO;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void OooO0oo(int i) {
        this.OooO00o = i;
    }

    public abstract void OooOO0(String str, Object obj);

    public AbstractC4893ooooOoo OooOO0O(int i) {
        this.OooO0O0 = i;
        return this;
    }

    public boolean OooOO0o(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    public int OooOOO(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }

    public float OooOOO0(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    public void OooO(HashMap<String, Integer> map) {
    }
}
