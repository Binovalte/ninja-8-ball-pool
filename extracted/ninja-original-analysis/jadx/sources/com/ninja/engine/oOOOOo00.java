package com.ninja.engine;

import android.app.Activity;
import android.os.Build;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;

/* JADX INFO: loaded from: classes.dex */
public final class oOOOOo00 {
    public final DragAndDropPermissions OooO00o;

    @InterfaceC1300am(24)
    public static class OooO00o {
        public static void OooO00o(DragAndDropPermissions dragAndDropPermissions) {
            dragAndDropPermissions.release();
        }

        public static DragAndDropPermissions OooO0O0(Activity activity, DragEvent dragEvent) {
            return activity.requestDragAndDropPermissions(dragEvent);
        }
    }

    public oOOOOo00(DragAndDropPermissions dragAndDropPermissions) {
        this.OooO00o = dragAndDropPermissions;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public static oOOOOo00 OooO0O0(@InterfaceC1485da Activity activity, @InterfaceC1485da DragEvent dragEvent) {
        DragAndDropPermissions dragAndDropPermissionsOooO0O0;
        if (Build.VERSION.SDK_INT < 24 || (dragAndDropPermissionsOooO0O0 = OooO00o.OooO0O0(activity, dragEvent)) == null) {
            return null;
        }
        return new oOOOOo00(dragAndDropPermissionsOooO0O0);
    }

    public void OooO00o() {
        if (Build.VERSION.SDK_INT >= 24) {
            OooO00o.OooO00o(this.OooO00o);
        }
    }
}
