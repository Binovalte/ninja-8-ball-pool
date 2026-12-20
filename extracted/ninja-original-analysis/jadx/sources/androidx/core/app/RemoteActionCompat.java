package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import com.ninja.engine.C1827ih;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.WF;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteActionCompat implements WF {

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public IconCompat OooO00o;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public CharSequence OooO0O0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public CharSequence OooO0OO;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public PendingIntent OooO0Oo;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooO0o;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooO0o0;

    @InterfaceC1300am(26)
    public static class OooO00o {
        public static RemoteAction OooO00o(Icon icon, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent) {
            return new RemoteAction(icon, charSequence, charSequence2, pendingIntent);
        }

        public static PendingIntent OooO0O0(RemoteAction remoteAction) {
            return remoteAction.getActionIntent();
        }

        public static CharSequence OooO0OO(RemoteAction remoteAction) {
            return remoteAction.getContentDescription();
        }

        public static Icon OooO0Oo(RemoteAction remoteAction) {
            return remoteAction.getIcon();
        }

        public static boolean OooO0o(RemoteAction remoteAction) {
            return remoteAction.isEnabled();
        }

        public static CharSequence OooO0o0(RemoteAction remoteAction) {
            return remoteAction.getTitle();
        }

        public static void OooO0oO(RemoteAction remoteAction, boolean z) {
            remoteAction.setEnabled(z);
        }
    }

    @InterfaceC1300am(28)
    public static class OooO0O0 {
        public static void OooO00o(RemoteAction remoteAction, boolean z) {
            remoteAction.setShouldShowIcon(z);
        }

        public static boolean OooO0O0(RemoteAction remoteAction) {
            return remoteAction.shouldShowIcon();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public RemoteActionCompat() {
    }

    @InterfaceC1300am(26)
    @InterfaceC1485da
    public static RemoteActionCompat OooO00o(@InterfaceC1485da RemoteAction remoteAction) {
        C1827ih.OooOO0o(remoteAction);
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat(IconCompat.OooO0oO(OooO00o.OooO0Oo(remoteAction)), OooO00o.OooO0o0(remoteAction), OooO00o.OooO0OO(remoteAction), OooO00o.OooO0O0(remoteAction));
        remoteActionCompat.OooO0oO(OooO00o.OooO0o(remoteAction));
        if (Build.VERSION.SDK_INT >= 28) {
            remoteActionCompat.OooO0oo(OooO0O0.OooO0O0(remoteAction));
        }
        return remoteActionCompat;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public boolean OooO() {
        return this.OooO0o;
    }

    @InterfaceC1485da
    public PendingIntent OooO0O0() {
        return this.OooO0Oo;
    }

    @InterfaceC1485da
    public CharSequence OooO0OO() {
        return this.OooO0OO;
    }

    @InterfaceC1485da
    public IconCompat OooO0Oo() {
        return this.OooO00o;
    }

    public boolean OooO0o() {
        return this.OooO0o0;
    }

    @InterfaceC1485da
    public CharSequence OooO0o0() {
        return this.OooO0O0;
    }

    public void OooO0oO(boolean z) {
        this.OooO0o0 = z;
    }

    public void OooO0oo(boolean z) {
        this.OooO0o = z;
    }

    @InterfaceC1300am(26)
    @InterfaceC1485da
    public RemoteAction OooOO0() {
        RemoteAction remoteActionOooO00o = OooO00o.OooO00o(this.OooO00o.Oooo000(), this.OooO0O0, this.OooO0OO, this.OooO0Oo);
        OooO00o.OooO0oO(remoteActionOooO00o, OooO0o());
        if (Build.VERSION.SDK_INT >= 28) {
            OooO0O0.OooO00o(remoteActionOooO00o, OooO());
        }
        return remoteActionOooO00o;
    }

    public RemoteActionCompat(@InterfaceC1485da RemoteActionCompat remoteActionCompat) {
        C1827ih.OooOO0o(remoteActionCompat);
        this.OooO00o = remoteActionCompat.OooO00o;
        this.OooO0O0 = remoteActionCompat.OooO0O0;
        this.OooO0OO = remoteActionCompat.OooO0OO;
        this.OooO0Oo = remoteActionCompat.OooO0Oo;
        this.OooO0o0 = remoteActionCompat.OooO0o0;
        this.OooO0o = remoteActionCompat.OooO0o;
    }

    public RemoteActionCompat(@InterfaceC1485da IconCompat iconCompat, @InterfaceC1485da CharSequence charSequence, @InterfaceC1485da CharSequence charSequence2, @InterfaceC1485da PendingIntent pendingIntent) {
        this.OooO00o = (IconCompat) C1827ih.OooOO0o(iconCompat);
        this.OooO0O0 = (CharSequence) C1827ih.OooOO0o(charSequence);
        this.OooO0OO = (CharSequence) C1827ih.OooOO0o(charSequence2);
        this.OooO0Oo = (PendingIntent) C1827ih.OooOO0o(pendingIntent);
        this.OooO0o0 = true;
        this.OooO0o = true;
    }
}
