package com.ninja.engine;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: renamed from: com.ninja.engine.na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2194na {
    public static final String OooOOoo = "miscellaneous";
    public static final int OooOo0 = 0;
    public static final boolean OooOo00 = true;
    public boolean OooO;

    @InterfaceC1485da
    public final String OooO00o;
    public CharSequence OooO0O0;
    public int OooO0OO;
    public String OooO0Oo;
    public boolean OooO0o;
    public String OooO0o0;
    public Uri OooO0oO;
    public AudioAttributes OooO0oo;
    public int OooOO0;
    public boolean OooOO0O;
    public long[] OooOO0o;
    public String OooOOO;
    public String OooOOO0;
    public boolean OooOOOO;
    public int OooOOOo;
    public boolean OooOOo;
    public boolean OooOOo0;

    /* JADX INFO: renamed from: com.ninja.engine.na$OooO00o */
    @InterfaceC1300am(26)
    public static class OooO00o {
        public static String OooO(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        public static boolean OooO00o(NotificationChannel notificationChannel) {
            return notificationChannel.canBypassDnd();
        }

        public static boolean OooO0O0(NotificationChannel notificationChannel) {
            return notificationChannel.canShowBadge();
        }

        public static NotificationChannel OooO0OO(String str, CharSequence charSequence, int i) {
            return new NotificationChannel(str, charSequence, i);
        }

        public static void OooO0Oo(NotificationChannel notificationChannel, boolean z) {
            notificationChannel.enableLights(z);
        }

        public static AudioAttributes OooO0o(NotificationChannel notificationChannel) {
            return notificationChannel.getAudioAttributes();
        }

        public static void OooO0o0(NotificationChannel notificationChannel, boolean z) {
            notificationChannel.enableVibration(z);
        }

        public static String OooO0oO(NotificationChannel notificationChannel) {
            return notificationChannel.getDescription();
        }

        public static String OooO0oo(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        public static int OooOO0(NotificationChannel notificationChannel) {
            return notificationChannel.getImportance();
        }

        public static int OooOO0O(NotificationChannel notificationChannel) {
            return notificationChannel.getLightColor();
        }

        public static int OooOO0o(NotificationChannel notificationChannel) {
            return notificationChannel.getLockscreenVisibility();
        }

        public static Uri OooOOO(NotificationChannel notificationChannel) {
            return notificationChannel.getSound();
        }

        public static CharSequence OooOOO0(NotificationChannel notificationChannel) {
            return notificationChannel.getName();
        }

        public static long[] OooOOOO(NotificationChannel notificationChannel) {
            return notificationChannel.getVibrationPattern();
        }

        public static void OooOOOo(NotificationChannel notificationChannel, String str) {
            notificationChannel.setDescription(str);
        }

        public static void OooOOo(NotificationChannel notificationChannel, int i) {
            notificationChannel.setLightColor(i);
        }

        public static void OooOOo0(NotificationChannel notificationChannel, String str) {
            notificationChannel.setGroup(str);
        }

        public static void OooOOoo(NotificationChannel notificationChannel, boolean z) {
            notificationChannel.setShowBadge(z);
        }

        public static void OooOo0(NotificationChannel notificationChannel, long[] jArr) {
            notificationChannel.setVibrationPattern(jArr);
        }

        public static void OooOo00(NotificationChannel notificationChannel, Uri uri, AudioAttributes audioAttributes) {
            notificationChannel.setSound(uri, audioAttributes);
        }

        public static boolean OooOo0O(NotificationChannel notificationChannel) {
            return notificationChannel.shouldShowLights();
        }

        public static boolean OooOo0o(NotificationChannel notificationChannel) {
            return notificationChannel.shouldVibrate();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.na$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        public static boolean OooO00o(NotificationChannel notificationChannel) {
            return notificationChannel.canBubble();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.na$OooO0OO */
    @InterfaceC1300am(30)
    public static class OooO0OO {
        public static String OooO00o(NotificationChannel notificationChannel) {
            return notificationChannel.getConversationId();
        }

        public static String OooO0O0(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }

        public static boolean OooO0OO(NotificationChannel notificationChannel) {
            return notificationChannel.isImportantConversation();
        }

        public static void OooO0Oo(NotificationChannel notificationChannel, String str, String str2) {
            notificationChannel.setConversationId(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.na$OooO0Oo, reason: case insensitive filesystem */
    public static class C2195OooO0Oo {
        public final C2194na OooO00o;

        public C2195OooO0Oo(@InterfaceC1485da String str, int i) {
            this.OooO00o = new C2194na(str, i);
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooO(boolean z) {
            this.OooO00o.OooO0o = z;
            return this;
        }

        @InterfaceC1485da
        public C2194na OooO00o() {
            return this.OooO00o;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooO0O0(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
            if (Build.VERSION.SDK_INT >= 30) {
                C2194na c2194na = this.OooO00o;
                c2194na.OooOOO0 = str;
                c2194na.OooOOO = str2;
            }
            return this;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooO0OO(@InterfaceC0711Ka String str) {
            this.OooO00o.OooO0Oo = str;
            return this;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooO0Oo(@InterfaceC0711Ka String str) {
            this.OooO00o.OooO0o0 = str;
            return this;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooO0o(int i) {
            this.OooO00o.OooOO0 = i;
            return this;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooO0o0(int i) {
            this.OooO00o.OooO0OO = i;
            return this;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooO0oO(boolean z) {
            this.OooO00o.OooO = z;
            return this;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooO0oo(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO00o.OooO0O0 = charSequence;
            return this;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooOO0(@InterfaceC0711Ka Uri uri, @InterfaceC0711Ka AudioAttributes audioAttributes) {
            C2194na c2194na = this.OooO00o;
            c2194na.OooO0oO = uri;
            c2194na.OooO0oo = audioAttributes;
            return this;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooOO0O(boolean z) {
            this.OooO00o.OooOO0O = z;
            return this;
        }

        @InterfaceC1485da
        public C2195OooO0Oo OooOO0o(@InterfaceC0711Ka long[] jArr) {
            C2194na c2194na = this.OooO00o;
            c2194na.OooOO0O = jArr != null && jArr.length > 0;
            c2194na.OooOO0o = jArr;
            return this;
        }
    }

    @InterfaceC1300am(26)
    public C2194na(@InterfaceC1485da NotificationChannel notificationChannel) {
        this(OooO00o.OooO(notificationChannel), OooO00o.OooOO0(notificationChannel));
        this.OooO0O0 = OooO00o.OooOOO0(notificationChannel);
        this.OooO0Oo = OooO00o.OooO0oO(notificationChannel);
        this.OooO0o0 = OooO00o.OooO0oo(notificationChannel);
        this.OooO0o = OooO00o.OooO0O0(notificationChannel);
        this.OooO0oO = OooO00o.OooOOO(notificationChannel);
        this.OooO0oo = OooO00o.OooO0o(notificationChannel);
        this.OooO = OooO00o.OooOo0O(notificationChannel);
        this.OooOO0 = OooO00o.OooOO0O(notificationChannel);
        this.OooOO0O = OooO00o.OooOo0o(notificationChannel);
        this.OooOO0o = OooO00o.OooOOOO(notificationChannel);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.OooOOO0 = OooO0OO.OooO0O0(notificationChannel);
            this.OooOOO = OooO0OO.OooO00o(notificationChannel);
        }
        this.OooOOOO = OooO00o.OooO00o(notificationChannel);
        this.OooOOOo = OooO00o.OooOO0o(notificationChannel);
        if (i >= 29) {
            this.OooOOo0 = OooO0O0.OooO00o(notificationChannel);
        }
        if (i >= 30) {
            this.OooOOo = OooO0OO.OooO0OO(notificationChannel);
        }
    }

    public int OooO() {
        return this.OooO0OO;
    }

    public boolean OooO00o() {
        return this.OooOOo0;
    }

    public boolean OooO0O0() {
        return this.OooOOOO;
    }

    public boolean OooO0OO() {
        return this.OooO0o;
    }

    @InterfaceC0711Ka
    public AudioAttributes OooO0Oo() {
        return this.OooO0oo;
    }

    @InterfaceC0711Ka
    public String OooO0o() {
        return this.OooO0Oo;
    }

    @InterfaceC0711Ka
    public String OooO0o0() {
        return this.OooOOO;
    }

    @InterfaceC0711Ka
    public String OooO0oO() {
        return this.OooO0o0;
    }

    @InterfaceC1485da
    public String OooO0oo() {
        return this.OooO00o;
    }

    public int OooOO0() {
        return this.OooOO0;
    }

    public int OooOO0O() {
        return this.OooOOOo;
    }

    @InterfaceC0711Ka
    public CharSequence OooOO0o() {
        return this.OooO0O0;
    }

    @InterfaceC0711Ka
    public String OooOOO() {
        return this.OooOOO0;
    }

    public NotificationChannel OooOOO0() {
        String str;
        String str2;
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return null;
        }
        NotificationChannel notificationChannelOooO0OO = OooO00o.OooO0OO(this.OooO00o, this.OooO0O0, this.OooO0OO);
        OooO00o.OooOOOo(notificationChannelOooO0OO, this.OooO0Oo);
        OooO00o.OooOOo0(notificationChannelOooO0OO, this.OooO0o0);
        OooO00o.OooOOoo(notificationChannelOooO0OO, this.OooO0o);
        OooO00o.OooOo00(notificationChannelOooO0OO, this.OooO0oO, this.OooO0oo);
        OooO00o.OooO0Oo(notificationChannelOooO0OO, this.OooO);
        OooO00o.OooOOo(notificationChannelOooO0OO, this.OooOO0);
        OooO00o.OooOo0(notificationChannelOooO0OO, this.OooOO0o);
        OooO00o.OooO0o0(notificationChannelOooO0OO, this.OooOO0O);
        if (i >= 30 && (str = this.OooOOO0) != null && (str2 = this.OooOOO) != null) {
            OooO0OO.OooO0Oo(notificationChannelOooO0OO, str, str2);
        }
        return notificationChannelOooO0OO;
    }

    @InterfaceC0711Ka
    public Uri OooOOOO() {
        return this.OooO0oO;
    }

    @InterfaceC0711Ka
    public long[] OooOOOo() {
        return this.OooOO0o;
    }

    public boolean OooOOo() {
        return this.OooO;
    }

    public boolean OooOOo0() {
        return this.OooOOo;
    }

    public boolean OooOOoo() {
        return this.OooOO0O;
    }

    @InterfaceC1485da
    public C2195OooO0Oo OooOo00() {
        return new C2195OooO0Oo(this.OooO00o, this.OooO0OO).OooO0oo(this.OooO0O0).OooO0OO(this.OooO0Oo).OooO0Oo(this.OooO0o0).OooO(this.OooO0o).OooOO0(this.OooO0oO, this.OooO0oo).OooO0oO(this.OooO).OooO0o(this.OooOO0).OooOO0O(this.OooOO0O).OooOO0o(this.OooOO0o).OooO0O0(this.OooOOO0, this.OooOOO);
    }

    public C2194na(@InterfaceC1485da String str, int i) {
        this.OooO0o = true;
        this.OooO0oO = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.OooOO0 = 0;
        this.OooO00o = (String) C1827ih.OooOO0o(str);
        this.OooO0OO = i;
        this.OooO0oo = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }
}
