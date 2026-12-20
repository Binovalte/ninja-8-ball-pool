package com.ninja.engine;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C5541ya implements InterfaceC2126ma {
    public RemoteViews OooO;
    public final Context OooO00o;
    public final Notification.Builder OooO0O0;
    public final C5090ra.OooOOO OooO0OO;
    public RemoteViews OooO0Oo;
    public RemoteViews OooO0o0;
    public int OooO0oo;
    public final List<Bundle> OooO0o = new ArrayList();
    public final Bundle OooO0oO = new Bundle();

    /* JADX INFO: renamed from: com.ninja.engine.ya$OooO00o */
    @InterfaceC1300am(20)
    public static class OooO00o {
        public static Notification.Builder OooO(Notification.Builder builder, boolean z) {
            return builder.setLocalOnly(z);
        }

        public static Notification.Builder OooO00o(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        public static Notification.Action.Builder OooO0O0(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        public static Notification.Action.Builder OooO0OO(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        public static Notification.Action OooO0Oo(Notification.Action.Builder builder) {
            return builder.build();
        }

        public static String OooO0o(Notification notification) {
            return notification.getGroup();
        }

        public static Notification.Action.Builder OooO0o0(int i, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i, charSequence, pendingIntent);
        }

        public static Notification.Builder OooO0oO(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        public static Notification.Builder OooO0oo(Notification.Builder builder, boolean z) {
            return builder.setGroupSummary(z);
        }

        public static Notification.Builder OooOO0(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ya$OooO0O0 */
    @InterfaceC1300am(21)
    public static class OooO0O0 {
        public static Notification.Builder OooO00o(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        public static Notification.Builder OooO0O0(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        public static Notification.Builder OooO0OO(Notification.Builder builder, int i) {
            return builder.setColor(i);
        }

        public static Notification.Builder OooO0Oo(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        public static Notification.Builder OooO0o(Notification.Builder builder, int i) {
            return builder.setVisibility(i);
        }

        public static Notification.Builder OooO0o0(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ya$OooO0OO */
    @InterfaceC1300am(23)
    public static class OooO0OO {
        public static Notification.Action.Builder OooO00o(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        public static Notification.Builder OooO0O0(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        public static Notification.Builder OooO0OO(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ya$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(24)
    public static class C5542OooO0Oo {
        public static Notification.Action.Builder OooO00o(Notification.Action.Builder builder, boolean z) {
            return builder.setAllowGeneratedReplies(z);
        }

        public static Notification.Builder OooO0O0(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        public static Notification.Builder OooO0OO(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        public static Notification.Builder OooO0Oo(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        public static Notification.Builder OooO0o0(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ya$OooO0o */
    @InterfaceC1300am(28)
    public static class OooO0o {
        public static Notification.Builder OooO00o(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        public static Notification.Action.Builder OooO0O0(Notification.Action.Builder builder, int i) {
            return builder.setSemanticAction(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ya$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(26)
    public static class C5543OooO0o0 {
        public static Notification.Builder OooO00o(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        public static Notification.Builder OooO0O0(Notification.Builder builder, int i) {
            return builder.setBadgeIconType(i);
        }

        public static Notification.Builder OooO0OO(Notification.Builder builder, boolean z) {
            return builder.setColorized(z);
        }

        public static Notification.Builder OooO0Oo(Notification.Builder builder, int i) {
            return builder.setGroupAlertBehavior(i);
        }

        public static Notification.Builder OooO0o(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        public static Notification.Builder OooO0o0(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        public static Notification.Builder OooO0oO(Notification.Builder builder, long j) {
            return builder.setTimeoutAfter(j);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ya$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(29)
    public static class C5544OooO0oO {
        public static Notification.Builder OooO00o(Notification.Builder builder, boolean z) {
            return builder.setAllowSystemGeneratedContextualActions(z);
        }

        public static Notification.Builder OooO0O0(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        public static Notification.Action.Builder OooO0OO(Notification.Action.Builder builder, boolean z) {
            return builder.setContextual(z);
        }

        public static Notification.Builder OooO0Oo(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ya$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1300am(31)
    public static class C5545OooO0oo {
        public static Notification.Action.Builder OooO00o(Notification.Action.Builder builder, boolean z) {
            return builder.setAuthenticationRequired(z);
        }

        public static Notification.Builder OooO0O0(Notification.Builder builder, int i) {
            return builder.setForegroundServiceBehavior(i);
        }
    }

    public C5541ya(C5090ra.OooOOO oooOOO) {
        int i;
        Object obj;
        this.OooO0OO = oooOOO;
        Context context = oooOOO.OooO00o;
        this.OooO00o = context;
        int i2 = Build.VERSION.SDK_INT;
        this.OooO0O0 = i2 >= 26 ? C5543OooO0o0.OooO00o(context, oooOOO.Oooo0o0) : new Notification.Builder(oooOOO.OooO00o);
        Notification notification = oooOOO.OoooOO0;
        this.OooO0O0.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, oooOOO.OooO).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(oooOOO.OooO0o0).setContentText(oooOOO.OooO0o).setContentInfo(oooOOO.OooOO0O).setContentIntent(oooOOO.OooO0oO).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(oooOOO.OooO0oo, (notification.flags & 128) != 0).setNumber(oooOOO.OooOO0o).setProgress(oooOOO.OooOo0, oooOOO.OooOo0O, oooOOO.OooOo0o);
        if (i2 < 23) {
            Notification.Builder builder = this.OooO0O0;
            IconCompat iconCompat = oooOOO.OooOO0;
            builder.setLargeIcon(iconCompat == null ? null : iconCompat.OooOOoo());
        } else {
            Notification.Builder builder2 = this.OooO0O0;
            IconCompat iconCompat2 = oooOOO.OooOO0;
            OooO0OO.OooO0O0(builder2, iconCompat2 == null ? null : iconCompat2.Oooo00O(context));
        }
        this.OooO0O0.setSubText(oooOOO.OooOOo).setUsesChronometer(oooOOO.OooOOOO).setPriority(oooOOO.OooOOO0);
        C5090ra.AbstractC5110OooOoO0 abstractC5110OooOoO0 = oooOOO.OooOOo0;
        if (abstractC5110OooOoO0 instanceof C5090ra.OooOOOO) {
            Iterator<C5090ra.OooO0O0> it = ((C5090ra.OooOOOO) abstractC5110OooOoO0).OooOooO().iterator();
            while (it.hasNext()) {
                OooO0O0(it.next());
            }
        } else {
            Iterator<C5090ra.OooO0O0> it2 = oooOOO.OooO0O0.iterator();
            while (it2.hasNext()) {
                OooO0O0(it2.next());
            }
        }
        Bundle bundle = oooOOO.OooOooo;
        if (bundle != null) {
            this.OooO0oO.putAll(bundle);
        }
        int i3 = Build.VERSION.SDK_INT;
        this.OooO0Oo = oooOOO.Oooo0;
        this.OooO0o0 = oooOOO.Oooo0O0;
        this.OooO0O0.setShowWhen(oooOOO.OooOOO);
        OooO00o.OooO(this.OooO0O0, oooOOO.OooOoOO);
        OooO00o.OooO0oO(this.OooO0O0, oooOOO.OooOo);
        OooO00o.OooOO0(this.OooO0O0, oooOOO.OooOoO);
        OooO00o.OooO0oo(this.OooO0O0, oooOOO.OooOoO0);
        this.OooO0oo = oooOOO.OoooO00;
        OooO0O0.OooO0O0(this.OooO0O0, oooOOO.OooOooO);
        OooO0O0.OooO0OO(this.OooO0O0, oooOOO.Oooo000);
        OooO0O0.OooO0o(this.OooO0O0, oooOOO.Oooo00O);
        OooO0O0.OooO0Oo(this.OooO0O0, oooOOO.Oooo00o);
        OooO0O0.OooO0o0(this.OooO0O0, notification.sound, notification.audioAttributes);
        List listOooO0o0 = i3 < 28 ? OooO0o0(OooO0oO(oooOOO.OooO0OO), oooOOO.OoooOOo) : oooOOO.OoooOOo;
        if (listOooO0o0 != null && !listOooO0o0.isEmpty()) {
            Iterator it3 = listOooO0o0.iterator();
            while (it3.hasNext()) {
                OooO0O0.OooO00o(this.OooO0O0, (String) it3.next());
            }
        }
        this.OooO = oooOOO.Oooo0OO;
        if (oooOOO.OooO0Oo.size() > 0) {
            Bundle bundle2 = oooOOO.OooOo00().getBundle(C5090ra.C5101OooOOOo.OooO0Oo);
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i4 = 0; i4 < oooOOO.OooO0Oo.size(); i4++) {
                bundle4.putBundle(Integer.toString(i4), C0441Aa.OooOO0(oooOOO.OooO0Oo.get(i4)));
            }
            bundle2.putBundle(C5090ra.C5101OooOOOo.OooO0oo, bundle4);
            bundle3.putBundle(C5090ra.C5101OooOOOo.OooO0oo, bundle4);
            oooOOO.OooOo00().putBundle(C5090ra.C5101OooOOOo.OooO0Oo, bundle2);
            this.OooO0oO.putBundle(C5090ra.C5101OooOOOo.OooO0Oo, bundle3);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 23 && (obj = oooOOO.OoooOOO) != null) {
            OooO0OO.OooO0OO(this.OooO0O0, obj);
        }
        if (i5 >= 24) {
            this.OooO0O0.setExtras(oooOOO.OooOooo);
            C5542OooO0Oo.OooO0o0(this.OooO0O0, oooOOO.OooOo00);
            RemoteViews remoteViews = oooOOO.Oooo0;
            if (remoteViews != null) {
                C5542OooO0Oo.OooO0OO(this.OooO0O0, remoteViews);
            }
            RemoteViews remoteViews2 = oooOOO.Oooo0O0;
            if (remoteViews2 != null) {
                C5542OooO0Oo.OooO0O0(this.OooO0O0, remoteViews2);
            }
            RemoteViews remoteViews3 = oooOOO.Oooo0OO;
            if (remoteViews3 != null) {
                C5542OooO0Oo.OooO0Oo(this.OooO0O0, remoteViews3);
            }
        }
        if (i5 >= 26) {
            C5543OooO0o0.OooO0O0(this.OooO0O0, oooOOO.Oooo0o);
            C5543OooO0o0.OooO0o0(this.OooO0O0, oooOOO.OooOOoo);
            C5543OooO0o0.OooO0o(this.OooO0O0, oooOOO.Oooo0oO);
            C5543OooO0o0.OooO0oO(this.OooO0O0, oooOOO.Oooo);
            C5543OooO0o0.OooO0Oo(this.OooO0O0, oooOOO.OoooO00);
            if (oooOOO.OooOoo) {
                C5543OooO0o0.OooO0OO(this.OooO0O0, oooOOO.OooOoo0);
            }
            if (!TextUtils.isEmpty(oooOOO.Oooo0o0)) {
                this.OooO0O0.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i5 >= 28) {
            Iterator<C1167Xf> it4 = oooOOO.OooO0OO.iterator();
            while (it4.hasNext()) {
                OooO0o.OooO00o(this.OooO0O0, it4.next().OooOO0O());
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            C5544OooO0oO.OooO00o(this.OooO0O0, oooOOO.OoooO0O);
            C5544OooO0oO.OooO0O0(this.OooO0O0, C5090ra.OooOOO0.OooOO0O(oooOOO.OoooO));
            OOO00O ooo00o = oooOOO.Oooo0oo;
            if (ooo00o != null) {
                C5544OooO0oO.OooO0Oo(this.OooO0O0, ooo00o.OooO0OO());
            }
        }
        if (i6 >= 31 && (i = oooOOO.OoooO0) != 0) {
            C5545OooO0oo.OooO0O0(this.OooO0O0, i);
        }
        if (oooOOO.o000oOoO) {
            if (this.OooO0OO.OooOoO0) {
                this.OooO0oo = 2;
            } else {
                this.OooO0oo = 1;
            }
            this.OooO0O0.setVibrate(null);
            this.OooO0O0.setSound(null);
            int i7 = notification.defaults & (-4);
            notification.defaults = i7;
            this.OooO0O0.setDefaults(i7);
            if (i6 >= 26) {
                if (TextUtils.isEmpty(this.OooO0OO.OooOo)) {
                    OooO00o.OooO0oO(this.OooO0O0, C5090ra.o0000o0O);
                }
                C5543OooO0o0.OooO0Oo(this.OooO0O0, this.OooO0oo);
            }
        }
    }

    @InterfaceC0711Ka
    public static List<String> OooO0o0(@InterfaceC0711Ka List<String> list, @InterfaceC0711Ka List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        C2578o00ooooo c2578o00ooooo = new C2578o00ooooo(list.size() + list2.size());
        c2578o00ooooo.addAll(list);
        c2578o00ooooo.addAll(list2);
        return new ArrayList(c2578o00ooooo);
    }

    @InterfaceC0711Ka
    public static List<String> OooO0oO(@InterfaceC0711Ka List<C1167Xf> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<C1167Xf> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().OooOO0());
        }
        return arrayList;
    }

    @Override // com.ninja.engine.InterfaceC2126ma
    public Notification.Builder OooO00o() {
        return this.OooO0O0;
    }

    public final void OooO0O0(C5090ra.OooO0O0 oooO0O0) {
        int i = Build.VERSION.SDK_INT;
        IconCompat iconCompatOooO0o = oooO0O0.OooO0o();
        Notification.Action.Builder builderOooO00o = i >= 23 ? OooO0OO.OooO00o(iconCompatOooO0o != null ? iconCompatOooO0o.Oooo000() : null, oooO0O0.OooOO0(), oooO0O0.OooO00o()) : OooO00o.OooO0o0(iconCompatOooO0o != null ? iconCompatOooO0o.OooOo00() : 0, oooO0O0.OooOO0(), oooO0O0.OooO00o());
        if (oooO0O0.OooO0oO() != null) {
            for (RemoteInput remoteInput : C5561yl.OooO0Oo(oooO0O0.OooO0oO())) {
                OooO00o.OooO0OO(builderOooO00o, remoteInput);
            }
        }
        Bundle bundle = oooO0O0.OooO0Oo() != null ? new Bundle(oooO0O0.OooO0Oo()) : new Bundle();
        bundle.putBoolean(C0441Aa.OooO0OO, oooO0O0.OooO0O0());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            C5542OooO0Oo.OooO00o(builderOooO00o, oooO0O0.OooO0O0());
        }
        bundle.putInt(C5090ra.OooO0O0.OooOoO0, oooO0O0.OooO0oo());
        if (i2 >= 28) {
            OooO0o.OooO0O0(builderOooO00o, oooO0O0.OooO0oo());
        }
        if (i2 >= 29) {
            C5544OooO0oO.OooO0OO(builderOooO00o, oooO0O0.OooOO0o());
        }
        if (i2 >= 31) {
            C5545OooO0oo.OooO00o(builderOooO00o, oooO0O0.OooOO0O());
        }
        bundle.putBoolean(C5090ra.OooO0O0.OooOo, oooO0O0.OooO());
        OooO00o.OooO0O0(builderOooO00o, bundle);
        OooO00o.OooO00o(this.OooO0O0, OooO00o.OooO0Oo(builderOooO00o));
    }

    public Notification OooO0OO() {
        Bundle bundleOooOOO;
        RemoteViews remoteViewsOooOo;
        RemoteViews remoteViewsOooOo0O;
        C5090ra.AbstractC5110OooOoO0 abstractC5110OooOoO0 = this.OooO0OO.OooOOo0;
        if (abstractC5110OooOoO0 != null) {
            abstractC5110OooOoO0.OooO0O0(this);
        }
        RemoteViews remoteViewsOooOo0o = abstractC5110OooOoO0 != null ? abstractC5110OooOoO0.OooOo0o(this) : null;
        Notification notificationOooO0Oo = OooO0Oo();
        if (remoteViewsOooOo0o != null || (remoteViewsOooOo0o = this.OooO0OO.Oooo0) != null) {
            notificationOooO0Oo.contentView = remoteViewsOooOo0o;
        }
        if (abstractC5110OooOoO0 != null && (remoteViewsOooOo0O = abstractC5110OooOoO0.OooOo0O(this)) != null) {
            notificationOooO0Oo.bigContentView = remoteViewsOooOo0O;
        }
        if (abstractC5110OooOoO0 != null && (remoteViewsOooOo = this.OooO0OO.OooOOo0.OooOo(this)) != null) {
            notificationOooO0Oo.headsUpContentView = remoteViewsOooOo;
        }
        if (abstractC5110OooOoO0 != null && (bundleOooOOO = C5090ra.OooOOO(notificationOooO0Oo)) != null) {
            abstractC5110OooOoO0.OooO00o(bundleOooOOO);
        }
        return notificationOooO0Oo;
    }

    public Notification OooO0Oo() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return this.OooO0O0.build();
        }
        if (i >= 24) {
            Notification notificationBuild = this.OooO0O0.build();
            if (this.OooO0oo != 0) {
                if (OooO00o.OooO0o(notificationBuild) != null && (notificationBuild.flags & 512) != 0 && this.OooO0oo == 2) {
                    OooO0oo(notificationBuild);
                }
                if (OooO00o.OooO0o(notificationBuild) != null && (notificationBuild.flags & 512) == 0 && this.OooO0oo == 1) {
                    OooO0oo(notificationBuild);
                }
            }
            return notificationBuild;
        }
        this.OooO0O0.setExtras(this.OooO0oO);
        Notification notificationBuild2 = this.OooO0O0.build();
        RemoteViews remoteViews = this.OooO0Oo;
        if (remoteViews != null) {
            notificationBuild2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.OooO0o0;
        if (remoteViews2 != null) {
            notificationBuild2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.OooO;
        if (remoteViews3 != null) {
            notificationBuild2.headsUpContentView = remoteViews3;
        }
        if (this.OooO0oo != 0) {
            if (OooO00o.OooO0o(notificationBuild2) != null && (notificationBuild2.flags & 512) != 0 && this.OooO0oo == 2) {
                OooO0oo(notificationBuild2);
            }
            if (OooO00o.OooO0o(notificationBuild2) != null && (notificationBuild2.flags & 512) == 0 && this.OooO0oo == 1) {
                OooO0oo(notificationBuild2);
            }
        }
        return notificationBuild2;
    }

    public Context OooO0o() {
        return this.OooO00o;
    }

    public final void OooO0oo(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }
}
