package com.ninja.engine;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.pa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4966pa {
    public final String OooO00o;
    public CharSequence OooO0O0;
    public String OooO0OO;
    public boolean OooO0Oo;
    public List<C2194na> OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.pa$OooO00o */
    @InterfaceC1300am(26)
    public static class OooO00o {
        public static NotificationChannelGroup OooO00o(String str, CharSequence charSequence) {
            return new NotificationChannelGroup(str, charSequence);
        }

        public static List<NotificationChannel> OooO0O0(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getChannels();
        }

        public static String OooO0OO(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        public static String OooO0Oo(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        public static CharSequence OooO0o0(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getName();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.pa$OooO0O0 */
    @InterfaceC1300am(28)
    public static class OooO0O0 {
        public static String OooO00o(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getDescription();
        }

        public static boolean OooO0O0(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.isBlocked();
        }

        public static void OooO0OO(NotificationChannelGroup notificationChannelGroup, String str) {
            notificationChannelGroup.setDescription(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.pa$OooO0OO */
    public static class OooO0OO {
        public final C4966pa OooO00o;

        public OooO0OO(@InterfaceC1485da String str) {
            this.OooO00o = new C4966pa(str);
        }

        @InterfaceC1485da
        public C4966pa OooO00o() {
            return this.OooO00o;
        }

        @InterfaceC1485da
        public OooO0OO OooO0O0(@InterfaceC0711Ka String str) {
            this.OooO00o.OooO0OO = str;
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0OO(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO00o.OooO0O0 = charSequence;
            return this;
        }
    }

    @InterfaceC1300am(28)
    public C4966pa(@InterfaceC1485da NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.emptyList());
    }

    @InterfaceC1485da
    public List<C2194na> OooO00o() {
        return this.OooO0o0;
    }

    @InterfaceC1300am(26)
    public final List<C2194na> OooO0O0(List<NotificationChannel> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<NotificationChannel> it = list.iterator();
        while (it.hasNext()) {
            NotificationChannel notificationChannelOooO00o = C4014oa.OooO00o(it.next());
            if (this.OooO00o.equals(OooO00o.OooO0OO(notificationChannelOooO00o))) {
                arrayList.add(new C2194na(notificationChannelOooO00o));
            }
        }
        return arrayList;
    }

    @InterfaceC0711Ka
    public String OooO0OO() {
        return this.OooO0OO;
    }

    @InterfaceC1485da
    public String OooO0Oo() {
        return this.OooO00o;
    }

    public NotificationChannelGroup OooO0o() {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return null;
        }
        NotificationChannelGroup notificationChannelGroupOooO00o = OooO00o.OooO00o(this.OooO00o, this.OooO0O0);
        if (i >= 28) {
            OooO0O0.OooO0OO(notificationChannelGroupOooO00o, this.OooO0OO);
        }
        return notificationChannelGroupOooO00o;
    }

    @InterfaceC0711Ka
    public CharSequence OooO0o0() {
        return this.OooO0O0;
    }

    public boolean OooO0oO() {
        return this.OooO0Oo;
    }

    @InterfaceC1485da
    public OooO0OO OooO0oo() {
        return new OooO0OO(this.OooO00o).OooO0OO(this.OooO0O0).OooO0O0(this.OooO0OO);
    }

    @InterfaceC1300am(26)
    public C4966pa(@InterfaceC1485da NotificationChannelGroup notificationChannelGroup, @InterfaceC1485da List<NotificationChannel> list) {
        List<C2194na> listOooO0O0;
        this(OooO00o.OooO0Oo(notificationChannelGroup));
        this.OooO0O0 = OooO00o.OooO0o0(notificationChannelGroup);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.OooO0OO = OooO0O0.OooO00o(notificationChannelGroup);
        }
        if (i >= 28) {
            this.OooO0Oo = OooO0O0.OooO0O0(notificationChannelGroup);
            listOooO0O0 = OooO0O0(OooO00o.OooO0O0(notificationChannelGroup));
        } else {
            listOooO0O0 = OooO0O0(list);
        }
        this.OooO0o0 = listOooO0O0;
    }

    public C4966pa(@InterfaceC1485da String str) {
        this.OooO0o0 = Collections.emptyList();
        this.OooO00o = (String) C1827ih.OooOO0o(str);
    }
}
