package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.oOOOOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3608oOOOOooO {
    public static volatile boolean OooO00o = true;

    public static Drawable OooO00o(Context context, @InterfaceC3612oOOOo00 int i, @InterfaceC0711Ka Resources.Theme theme) {
        return OooO0OO(context, context, i, theme);
    }

    public static Drawable OooO0O0(Context context, Context context2, @InterfaceC3612oOOOo00 int i) {
        return OooO0OO(context, context2, i, null);
    }

    public static Drawable OooO0OO(Context context, Context context2, @InterfaceC3612oOOOo00 int i, @InterfaceC0711Ka Resources.Theme theme) {
        try {
            if (OooO00o) {
                return OooO0o0(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return C3284oO0O0oO.OooOO0o(context2, i);
        } catch (NoClassDefFoundError unused2) {
            OooO00o = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return OooO0Oo(context2, i, theme);
    }

    public static Drawable OooO0Oo(Context context, @InterfaceC3612oOOOo00 int i, @InterfaceC0711Ka Resources.Theme theme) {
        return C0752Lm.OooO0oO(context.getResources(), i, theme);
    }

    public static Drawable OooO0o0(Context context, @InterfaceC3612oOOOo00 int i, @InterfaceC0711Ka Resources.Theme theme) {
        if (theme != null) {
            C3788oOo00OOo c3788oOo00OOo = new C3788oOo00OOo(context, theme);
            c3788oOo00OOo.OooO00o(theme.getResources().getConfiguration());
            context = c3788oOo00OOo;
        }
        return C2503o00o0o0O.OooO0O0(context, i);
    }
}
