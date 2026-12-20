package com.ninja.engine;

import android.graphics.Insets;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3554oOOO0 {
    public final DisplayCutout OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0$OooO00o */
    @InterfaceC1300am(28)
    public static class OooO00o {
        public static DisplayCutout OooO00o(Rect rect, List<Rect> list) {
            return new DisplayCutout(rect, list);
        }

        public static List<Rect> OooO0O0(DisplayCutout displayCutout) {
            return displayCutout.getBoundingRects();
        }

        public static int OooO0OO(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        public static int OooO0Oo(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        public static int OooO0o(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }

        public static int OooO0o0(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        public static DisplayCutout OooO00o(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0$OooO0OO */
    @InterfaceC1300am(30)
    public static class OooO0OO {
        public static DisplayCutout OooO00o(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4, insets2);
        }

        public static Insets OooO0O0(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(31)
    public static class C3555OooO0Oo {
        @InterfaceC0711Ka
        public static Path OooO00o(DisplayCutout displayCutout) {
            return displayCutout.getCutoutPath();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOO0$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(33)
    public static class C3556OooO0o0 {
        public static DisplayCutout OooO00o(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2, Path path) {
            return new DisplayCutout.Builder().setSafeInsets(insets).setBoundingRectLeft(rect).setBoundingRectTop(rect2).setBoundingRectRight(rect3).setBoundingRectBottom(rect4).setWaterfallInsets(insets2).setCutoutPath(path).build();
        }
    }

    public C3554oOOO0(@InterfaceC0711Ka Rect rect, @InterfaceC0711Ka List<Rect> list) {
        this(Build.VERSION.SDK_INT >= 28 ? OooO00o.OooO00o(rect, list) : null);
    }

    public static DisplayCutout OooO00o(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC0711Ka Rect rect, @InterfaceC0711Ka Rect rect2, @InterfaceC0711Ka Rect rect3, @InterfaceC0711Ka Rect rect4, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO2, @InterfaceC0711Ka Path path) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            return C3556OooO0o0.OooO00o(c4659ooOoOoOO.OooO0oo(), rect, rect2, rect3, rect4, c4659ooOoOoOO2.OooO0oo(), path);
        }
        if (i >= 30) {
            return OooO0OO.OooO00o(c4659ooOoOoOO.OooO0oo(), rect, rect2, rect3, rect4, c4659ooOoOoOO2.OooO0oo());
        }
        if (i >= 29) {
            return OooO0O0.OooO00o(c4659ooOoOoOO.OooO0oo(), rect, rect2, rect3, rect4);
        }
        if (i < 28) {
            return null;
        }
        Rect rect5 = new Rect(c4659ooOoOoOO.OooO00o, c4659ooOoOoOO.OooO0O0, c4659ooOoOoOO.OooO0OO, c4659ooOoOoOO.OooO0Oo);
        ArrayList arrayList = new ArrayList();
        if (rect != null) {
            arrayList.add(rect);
        }
        if (rect2 != null) {
            arrayList.add(rect2);
        }
        if (rect3 != null) {
            arrayList.add(rect3);
        }
        if (rect4 != null) {
            arrayList.add(rect4);
        }
        return OooO00o.OooO00o(rect5, arrayList);
    }

    public static C3554oOOO0 OooOO0(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C3554oOOO0(displayCutout);
    }

    @InterfaceC1300am(28)
    public DisplayCutout OooO() {
        return this.OooO00o;
    }

    @InterfaceC1485da
    public List<Rect> OooO0O0() {
        return Build.VERSION.SDK_INT >= 28 ? OooO00o.OooO0O0(this.OooO00o) : Collections.emptyList();
    }

    @InterfaceC0711Ka
    public Path OooO0OO() {
        if (Build.VERSION.SDK_INT >= 31) {
            return C3555OooO0Oo.OooO00o(this.OooO00o);
        }
        return null;
    }

    public int OooO0Oo() {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO00o.OooO0OO(this.OooO00o);
        }
        return 0;
    }

    public int OooO0o() {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO00o.OooO0o0(this.OooO00o);
        }
        return 0;
    }

    public int OooO0o0() {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO00o.OooO0Oo(this.OooO00o);
        }
        return 0;
    }

    public int OooO0oO() {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO00o.OooO0o(this.OooO00o);
        }
        return 0;
    }

    @InterfaceC1485da
    public C4659ooOoOoOO OooO0oo() {
        return Build.VERSION.SDK_INT >= 30 ? C4659ooOoOoOO.OooO0oO(OooO0OO.OooO0O0(this.OooO00o)) : C4659ooOoOoOO.OooO0o0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3554oOOO0.class != obj.getClass()) {
            return false;
        }
        return C5360vb.OooO00o(this.OooO00o, ((C3554oOOO0) obj).OooO00o);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.OooO00o;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    @InterfaceC1485da
    public String toString() {
        return "DisplayCutoutCompat{" + this.OooO00o + "}";
    }

    public C3554oOOO0(DisplayCutout displayCutout) {
        this.OooO00o = displayCutout;
    }

    public C3554oOOO0(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC0711Ka Rect rect, @InterfaceC0711Ka Rect rect2, @InterfaceC0711Ka Rect rect3, @InterfaceC0711Ka Rect rect4, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO2) {
        this(OooO00o(c4659ooOoOoOO, rect, rect2, rect3, rect4, c4659ooOoOoOO2, null));
    }

    public C3554oOOO0(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC0711Ka Rect rect, @InterfaceC0711Ka Rect rect2, @InterfaceC0711Ka Rect rect3, @InterfaceC0711Ka Rect rect4, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO2, @InterfaceC0711Ka Path path) {
        this(OooO00o(c4659ooOoOoOO, rect, rect2, rect3, rect4, c4659ooOoOoOO2, path));
    }
}
