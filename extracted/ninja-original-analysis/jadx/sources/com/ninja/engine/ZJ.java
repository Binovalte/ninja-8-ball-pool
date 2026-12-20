package com.ninja.engine;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class ZJ {
    public static final String OooO00o = "ZJ";

    public static class OooO00o {
        @InterfaceC1485da
        public static Rect OooO00o(@InterfaceC1485da WindowManager windowManager) {
            int i;
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point pointOooO0O0 = OooO0O0(defaultDisplay);
            Rect rect = new Rect();
            int i2 = pointOooO0O0.x;
            if (i2 == 0 || (i = pointOooO0O0.y) == 0) {
                defaultDisplay.getRectSize(rect);
            } else {
                rect.right = i2;
                rect.bottom = i;
            }
            return rect;
        }

        public static Point OooO0O0(Display display) {
            Point point = new Point();
            try {
                Method declaredMethod = Display.class.getDeclaredMethod("getRealSize", Point.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(display, point);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                String unused2 = ZJ.OooO00o;
            }
            return point;
        }
    }

    @InterfaceC1300am(api = 17)
    public static class OooO0O0 {
        @InterfaceC1485da
        public static Rect OooO00o(@InterfaceC1485da WindowManager windowManager) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Rect rect = new Rect();
            rect.right = point.x;
            rect.bottom = point.y;
            return rect;
        }
    }

    @InterfaceC1300am(api = 30)
    public static class OooO0OO {
        @InterfaceC1485da
        public static Rect OooO00o(@InterfaceC1485da WindowManager windowManager) {
            return windowManager.getCurrentWindowMetrics().getBounds();
        }
    }

    @InterfaceC1485da
    public static Rect OooO0O0(@InterfaceC1485da Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        return Build.VERSION.SDK_INT >= 30 ? OooO0OO.OooO00o(windowManager) : OooO0O0.OooO00o(windowManager);
    }
}
