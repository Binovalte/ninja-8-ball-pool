package com.ninja.engine;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.yn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5566yn {
    public static final String OooO00o = "RoundedBitmapDrawableFa";

    /* JADX INFO: renamed from: com.ninja.engine.yn$OooO00o */
    public static class OooO00o extends AbstractC5492xn {
        public OooO00o(Resources resources, Bitmap bitmap) {
            super(resources, bitmap);
        }

        @Override // com.ninja.engine.AbstractC5492xn
        public void OooO0o(int i, int i2, int i3, Rect rect, Rect rect2) {
            C4373oo0oo0oo.OooO0O0(i, i2, i3, rect, rect2, 0);
        }

        @Override // com.ninja.engine.AbstractC5492xn
        public boolean OooO0oo() {
            Bitmap bitmap = this.OooO00o;
            return bitmap != null && C2720o0OOO0Oo.OooO0OO(bitmap);
        }

        @Override // com.ninja.engine.AbstractC5492xn
        public void OooOOOO(boolean z) {
            Bitmap bitmap = this.OooO00o;
            if (bitmap != null) {
                C2720o0OOO0Oo.OooO0Oo(bitmap, z);
                invalidateSelf();
            }
        }
    }

    @InterfaceC1485da
    public static AbstractC5492xn OooO00o(@InterfaceC1485da Resources resources, @InterfaceC0711Ka Bitmap bitmap) {
        return new C5430wn(resources, bitmap);
    }

    @InterfaceC1485da
    public static AbstractC5492xn OooO0O0(@InterfaceC1485da Resources resources, @InterfaceC1485da InputStream inputStream) {
        AbstractC5492xn abstractC5492xnOooO00o = OooO00o(resources, BitmapFactory.decodeStream(inputStream));
        if (abstractC5492xnOooO00o.OooO0O0() == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("RoundedBitmapDrawable cannot decode ");
            sb.append(inputStream);
        }
        return abstractC5492xnOooO00o;
    }

    @InterfaceC1485da
    public static AbstractC5492xn OooO0OO(@InterfaceC1485da Resources resources, @InterfaceC1485da String str) {
        AbstractC5492xn abstractC5492xnOooO00o = OooO00o(resources, BitmapFactory.decodeFile(str));
        if (abstractC5492xnOooO00o.OooO0O0() == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("RoundedBitmapDrawable cannot decode ");
            sb.append(str);
        }
        return abstractC5492xnOooO00o;
    }
}
