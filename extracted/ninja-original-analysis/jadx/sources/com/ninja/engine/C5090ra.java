package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import com.app.framework.utils.ShellUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.ra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5090ra {
    public static final int OooO = 2;
    public static final String OooO00o = "NotifCompat";

    @SuppressLint({"ActionValue"})
    public static final String OooO0O0 = "android.intent.category.NOTIFICATION_PREFERENCES";

    @SuppressLint({"ActionValue"})
    public static final String OooO0OO = "android.intent.extra.CHANNEL_ID";

    @SuppressLint({"ActionValue"})
    public static final String OooO0Oo = "android.intent.extra.CHANNEL_GROUP_ID";

    @SuppressLint({"ActionValue"})
    public static final String OooO0o = "android.intent.extra.NOTIFICATION_ID";

    @SuppressLint({"ActionValue"})
    public static final String OooO0o0 = "android.intent.extra.NOTIFICATION_TAG";
    public static final int OooO0oO = -1;
    public static final int OooO0oo = 1;
    public static final int OooOO0 = 4;
    public static final int OooOO0O = -1;
    public static final int OooOO0o = 1;
    public static final int OooOOO = 4;
    public static final int OooOOO0 = 2;
    public static final int OooOOOO = 8;
    public static final int OooOOOo = 16;
    public static final int OooOOo = 64;
    public static final int OooOOo0 = 32;

    @Deprecated
    public static final int OooOOoo = 128;
    public static final int OooOo = -1;
    public static final int OooOo0 = 512;
    public static final int OooOo00 = 256;
    public static final int OooOo0O = 4096;
    public static final int OooOo0o = 0;
    public static final int OooOoO = 1;
    public static final int OooOoO0 = -2;
    public static final int OooOoOO = 2;

    @SuppressLint({"ActionValue"})
    public static final String OooOoo = "android.title.big";

    @SuppressLint({"ActionValue"})
    public static final String OooOoo0 = "android.title";

    @SuppressLint({"ActionValue"})
    public static final String OooOooO = "android.text";

    @SuppressLint({"ActionValue"})
    public static final String OooOooo = "android.subText";

    @SuppressLint({"ActionValue"})
    public static final String Oooo = "android.showChronometer";

    @SuppressLint({"ActionValue"})
    public static final String Oooo0 = "android.bigText";

    @SuppressLint({"ActionValue"})
    public static final String Oooo000 = "android.remoteInputHistory";

    @SuppressLint({"ActionValue"})
    public static final String Oooo00O = "android.infoText";

    @SuppressLint({"ActionValue"})
    public static final String Oooo00o = "android.summaryText";

    @SuppressLint({"ActionValue"})
    public static final String Oooo0O0 = "android.icon";

    @SuppressLint({"ActionValue"})
    public static final String Oooo0OO = "android.largeIcon";

    @SuppressLint({"ActionValue"})
    public static final String Oooo0o = "android.progress";

    @SuppressLint({"ActionValue"})
    public static final String Oooo0o0 = "android.largeIcon.big";

    @SuppressLint({"ActionValue"})
    public static final String Oooo0oO = "android.progressMax";

    @SuppressLint({"ActionValue"})
    public static final String Oooo0oo = "android.progressIndeterminate";

    @SuppressLint({"ActionValue"})
    public static final String OoooO = "android.picture";

    @SuppressLint({"ActionValue"})
    public static final String OoooO0 = "android.colorized";

    @SuppressLint({"ActionValue"})
    public static final String OoooO00 = "android.chronometerCountDown";

    @SuppressLint({"ActionValue"})
    public static final String OoooO0O = "android.showWhen";

    @SuppressLint({"ActionValue"})
    public static final String OoooOO0 = "android.pictureIcon";

    @SuppressLint({"ActionValue"})
    public static final String OoooOOO = "android.showBigPictureWhenCollapsed";

    @SuppressLint({"ActionValue"})
    public static final String OoooOOo = "android.textLines";

    @SuppressLint({"ActionValue"})
    public static final String OoooOo0 = "android.template";
    public static final String OoooOoO = "androidx.core.app.extra.COMPAT_TEMPLATE";

    @SuppressLint({"ActionValue"})
    @Deprecated
    public static final String OoooOoo = "android.people";

    @SuppressLint({"ActionValue"})
    public static final String Ooooo00 = "android.people.list";

    @SuppressLint({"ActionValue"})
    public static final String Ooooo0o = "android.backgroundImageUri";

    @SuppressLint({"ActionValue"})
    public static final String OooooO0 = "android.mediaSession";

    @SuppressLint({"ActionValue"})
    public static final String OooooOO = "android.compactActions";

    @SuppressLint({"ActionValue"})
    public static final String OooooOo = "android.selfDisplayName";

    @SuppressLint({"ActionValue"})
    public static final String Oooooo = "android.conversationTitle";

    @SuppressLint({"ActionValue"})
    public static final String Oooooo0 = "android.messagingStyleUser";

    @SuppressLint({"ActionValue"})
    public static final String OoooooO = "android.messages";

    @SuppressLint({"ActionValue"})
    public static final String Ooooooo = "android.messages.historic";
    public static final String o0000 = "sys";
    public static final String o00000 = "msg";
    public static final int o000000 = -1;
    public static final String o000000O = "call";
    public static final String o000000o = "navigation";
    public static final String o00000O = "event";
    public static final String o00000O0 = "email";
    public static final String o00000OO = "promo";
    public static final String o00000Oo = "alarm";
    public static final String o00000o0 = "progress";
    public static final String o00000oO = "err";
    public static final String o00000oo = "transport";
    public static final String o0000O = "stopwatch";
    public static final String o0000O0 = "status";
    public static final String o0000O00 = "service";
    public static final String o0000O0O = "workout";
    public static final String o0000OO = "voicemail";
    public static final String o0000OO0 = "missed_call";
    public static final int o0000OOO = 0;
    public static final int o0000OOo = 1;
    public static final int o0000Oo = 0;
    public static final int o0000Oo0 = 2;
    public static final int o0000OoO = 1;
    public static final String o0000Ooo = "social";
    public static final int o0000o = 1;
    public static final int o0000o0 = 2;
    public static final String o0000o0O = "silent";
    public static final int o0000o0o = 0;
    public static final String o0000oO = "recommendation";
    public static final int o0000oO0 = 2;
    public static final String o0000oo = "reminder";
    public static final String o000OO = "location_sharing";
    public static final int o000OOo = 0;

    @SuppressLint({"ActionValue"})
    public static final String o000oOoO = "android.pictureContentDescription";

    @SuppressLint({"ActionValue"})
    public static final String o00O0O = "android.callIsVideo";

    @SuppressLint({"ActionValue"})
    public static final String o00Oo0 = "android.callPerson";

    @SuppressLint({"ActionValue"})
    public static final String o00Ooo = "android.callPersonCompat";

    @SuppressLint({"ActionValue"})
    public static final String o00o0O = "android.verificationIcon";

    @SuppressLint({"ActionValue"})
    public static final String o00oO0O = "android.declineIntent";

    @SuppressLint({"ActionValue"})
    public static final String o00oO0o = "android.answerIntent";

    @SuppressLint({"ActionValue"})
    public static final String o00ooo = "android.verificationIconCompat";
    public static final int o0O0O00 = 1;

    @InterfaceC3158oO0000O
    public static final int o0OO00O = 0;

    @SuppressLint({"ActionValue"})
    public static final String o0OOO0o = "android.hiddenConversationTitle";

    @SuppressLint({"ActionValue"})
    public static final String o0Oo0oo = "android.audioContents";

    @SuppressLint({"ActionValue"})
    public static final String o0OoOo0 = "android.isGroupConversation";

    @SuppressLint({"ActionValue"})
    public static final String o0ooOO0 = "android.hangUpIntent";

    @SuppressLint({"ActionValue"})
    public static final String o0ooOOo = "android.answerColor";

    @SuppressLint({"ActionValue"})
    public static final String o0ooOoO = "android.declineColor";

    @SuppressLint({"ActionValue"})
    public static final String oo000o = "android.verificationText";

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static final int oo0o0Oo = 3;

    @SuppressLint({"ActionValue"})
    public static final String ooOO = "android.callType";

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooO */
    @InterfaceC1300am(31)
    public static class OooO {
        public static boolean OooO00o(Notification.Action action) {
            return action.isAuthenticationRequired();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0 */
    public static class OooO0O0 {
        public static final int OooOOO = 1;
        public static final int OooOOO0 = 0;
        public static final int OooOOOO = 2;
        public static final int OooOOOo = 3;
        public static final int OooOOo = 5;
        public static final int OooOOo0 = 4;
        public static final int OooOOoo = 6;
        public static final String OooOo = "android.support.action.showsUserInterface";
        public static final int OooOo0 = 8;
        public static final int OooOo00 = 7;
        public static final int OooOo0O = 9;
        public static final int OooOo0o = 10;
        public static final String OooOoO0 = "android.support.action.semanticAction";

        @Deprecated
        public int OooO;
        public final Bundle OooO00o;

        @InterfaceC0711Ka
        public IconCompat OooO0O0;
        public final C5561yl[] OooO0OO;
        public final C5561yl[] OooO0Oo;
        public boolean OooO0o;
        public boolean OooO0o0;
        public final int OooO0oO;
        public final boolean OooO0oo;
        public CharSequence OooOO0;

        @InterfaceC0711Ka
        public PendingIntent OooOO0O;
        public boolean OooOO0o;

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO00o */
        public static final class OooO00o {
            public boolean OooO;
            public final IconCompat OooO00o;
            public final CharSequence OooO0O0;
            public final PendingIntent OooO0OO;
            public boolean OooO0Oo;
            public ArrayList<C5561yl> OooO0o;
            public final Bundle OooO0o0;
            public int OooO0oO;
            public boolean OooO0oo;
            public boolean OooOO0;

            /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO00o$OooO00o, reason: collision with other inner class name */
            @InterfaceC1300am(20)
            public static class C0142OooO00o {
                private C0142OooO00o() {
                }

                public static Bundle OooO00o(Notification.Action action) {
                    return action.getExtras();
                }

                public static RemoteInput[] OooO0O0(Notification.Action action) {
                    return action.getRemoteInputs();
                }
            }

            /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO00o$OooO0O0, reason: collision with other inner class name */
            @InterfaceC1300am(23)
            public static class C0143OooO0O0 {
                private C0143OooO0O0() {
                }

                public static Icon OooO00o(Notification.Action action) {
                    return action.getIcon();
                }
            }

            /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO00o$OooO0OO */
            @InterfaceC1300am(24)
            public static class OooO0OO {
                private OooO0OO() {
                }

                public static boolean OooO00o(Notification.Action action) {
                    return action.getAllowGeneratedReplies();
                }
            }

            /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO00o$OooO0Oo, reason: case insensitive filesystem */
            @InterfaceC1300am(28)
            public static class C5091OooO0Oo {
                private C5091OooO0Oo() {
                }

                public static int OooO00o(Notification.Action action) {
                    return action.getSemanticAction();
                }
            }

            /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO00o$OooO0o */
            @InterfaceC1300am(31)
            public static class OooO0o {
                private OooO0o() {
                }

                public static boolean OooO00o(Notification.Action action) {
                    return action.isAuthenticationRequired();
                }
            }

            /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO00o$OooO0o0 */
            @InterfaceC1300am(29)
            public static class OooO0o0 {
                private OooO0o0() {
                }

                public static boolean OooO00o(Notification.Action action) {
                    return action.isContextual();
                }
            }

            public OooO00o(int i, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka PendingIntent pendingIntent) {
                this(i != 0 ? IconCompat.OooOOo(null, "", i) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
            @InterfaceC1485da
            public static OooO00o OooO0o(@InterfaceC1485da Notification.Action action) {
                OooO00o oooO00o = (Build.VERSION.SDK_INT < 23 || C0143OooO0O0.OooO00o(action) == null) ? new OooO00o(action.icon, action.title, action.actionIntent) : new OooO00o(IconCompat.OooO0oo(C0143OooO0O0.OooO00o(action)), action.title, action.actionIntent);
                RemoteInput[] remoteInputArrOooO0O0 = C0142OooO00o.OooO0O0(action);
                if (remoteInputArrOooO0O0 != null && remoteInputArrOooO0O0.length != 0) {
                    for (RemoteInput remoteInput : remoteInputArrOooO0O0) {
                        oooO00o.OooO0O0(C5561yl.OooO0o0(remoteInput));
                    }
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 24) {
                    oooO00o.OooO0Oo = OooO0OO.OooO00o(action);
                }
                if (i >= 28) {
                    oooO00o.OooOO0O(C5091OooO0Oo.OooO00o(action));
                }
                if (i >= 29) {
                    oooO00o.OooOO0(OooO0o0.OooO00o(action));
                }
                if (i >= 31) {
                    oooO00o.OooO(OooO0o.OooO00o(action));
                }
                oooO00o.OooO00o(C0142OooO00o.OooO00o(action));
                return oooO00o;
            }

            @InterfaceC1485da
            public OooO00o OooO(boolean z) {
                this.OooOO0 = z;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO00o(@InterfaceC0711Ka Bundle bundle) {
                if (bundle != null) {
                    this.OooO0o0.putAll(bundle);
                }
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooO0O0(@InterfaceC0711Ka C5561yl c5561yl) {
                if (this.OooO0o == null) {
                    this.OooO0o = new ArrayList<>();
                }
                if (c5561yl != null) {
                    this.OooO0o.add(c5561yl);
                }
                return this;
            }

            @InterfaceC1485da
            public OooO0O0 OooO0OO() {
                OooO0Oo();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<C5561yl> arrayList3 = this.OooO0o;
                if (arrayList3 != null) {
                    for (C5561yl c5561yl : arrayList3) {
                        if (c5561yl.OooOOo()) {
                            arrayList.add(c5561yl);
                        } else {
                            arrayList2.add(c5561yl);
                        }
                    }
                }
                return new OooO0O0(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0o0, arrayList2.isEmpty() ? null : (C5561yl[]) arrayList2.toArray(new C5561yl[arrayList2.size()]), arrayList.isEmpty() ? null : (C5561yl[]) arrayList.toArray(new C5561yl[arrayList.size()]), this.OooO0Oo, this.OooO0oO, this.OooO0oo, this.OooO, this.OooOO0);
            }

            public final void OooO0Oo() {
                if (this.OooO && this.OooO0OO == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            @InterfaceC1485da
            public OooO00o OooO0o0(@InterfaceC1485da InterfaceC0144OooO0O0 interfaceC0144OooO0O0) {
                interfaceC0144OooO0O0.OooO00o(this);
                return this;
            }

            @InterfaceC1485da
            public Bundle OooO0oO() {
                return this.OooO0o0;
            }

            @InterfaceC1485da
            public OooO00o OooO0oo(boolean z) {
                this.OooO0Oo = z;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooOO0(boolean z) {
                this.OooO = z;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooOO0O(int i) {
                this.OooO0oO = i;
                return this;
            }

            @InterfaceC1485da
            public OooO00o OooOO0o(boolean z) {
                this.OooO0oo = z;
                return this;
            }

            public OooO00o(@InterfaceC0711Ka IconCompat iconCompat, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            public OooO00o(@InterfaceC0711Ka IconCompat iconCompat, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka PendingIntent pendingIntent, @InterfaceC1485da Bundle bundle, @InterfaceC0711Ka C5561yl[] c5561ylArr, boolean z, int i, boolean z2, boolean z3, boolean z4) {
                this.OooO0Oo = true;
                this.OooO0oo = true;
                this.OooO00o = iconCompat;
                this.OooO0O0 = OooOOO.OooOoOO(charSequence);
                this.OooO0OO = pendingIntent;
                this.OooO0o0 = bundle;
                this.OooO0o = c5561ylArr == null ? null : new ArrayList<>(Arrays.asList(c5561ylArr));
                this.OooO0Oo = z;
                this.OooO0oO = i;
                this.OooO0oo = z2;
                this.OooO = z3;
                this.OooOO0 = z4;
            }

            public OooO00o(@InterfaceC1485da OooO0O0 oooO0O0) {
                this(oooO0O0.OooO0o(), oooO0O0.OooOO0, oooO0O0.OooOO0O, new Bundle(oooO0O0.OooO00o), oooO0O0.OooO0oO(), oooO0O0.OooO0O0(), oooO0O0.OooO0oo(), oooO0O0.OooO0o, oooO0O0.OooOO0o(), oooO0O0.OooOO0O());
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO0O0, reason: collision with other inner class name */
        public interface InterfaceC0144OooO0O0 {
            @InterfaceC1485da
            OooO00o OooO00o(@InterfaceC1485da OooO00o oooO00o);
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO0OO */
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO0OO {
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0O0$OooO0Oo, reason: case insensitive filesystem */
        public static final class C5092OooO0Oo implements InterfaceC0144OooO0O0 {
            public static final String OooO = "cancelLabel";
            public static final String OooO0o = "flags";
            public static final String OooO0o0 = "android.wearable.EXTENSIONS";
            public static final String OooO0oO = "inProgressLabel";
            public static final String OooO0oo = "confirmLabel";
            public static final int OooOO0 = 1;
            public static final int OooOO0O = 2;
            public static final int OooOO0o = 4;
            public static final int OooOOO0 = 1;
            public int OooO00o;
            public CharSequence OooO0O0;
            public CharSequence OooO0OO;
            public CharSequence OooO0Oo;

            public C5092OooO0Oo() {
                this.OooO00o = 1;
            }

            @InterfaceC1485da
            public C5092OooO0Oo OooO(boolean z) {
                OooOO0o(1, z);
                return this;
            }

            @Override // com.ninja.engine.C5090ra.OooO0O0.InterfaceC0144OooO0O0
            @InterfaceC1485da
            public OooO00o OooO00o(@InterfaceC1485da OooO00o oooO00o) {
                Bundle bundle = new Bundle();
                int i = this.OooO00o;
                if (i != 1) {
                    bundle.putInt("flags", i);
                }
                CharSequence charSequence = this.OooO0O0;
                if (charSequence != null) {
                    bundle.putCharSequence(OooO0oO, charSequence);
                }
                CharSequence charSequence2 = this.OooO0OO;
                if (charSequence2 != null) {
                    bundle.putCharSequence(OooO0oo, charSequence2);
                }
                CharSequence charSequence3 = this.OooO0Oo;
                if (charSequence3 != null) {
                    bundle.putCharSequence(OooO, charSequence3);
                }
                oooO00o.OooO0oO().putBundle("android.wearable.EXTENSIONS", bundle);
                return oooO00o;
            }

            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C5092OooO0Oo clone() {
                C5092OooO0Oo c5092OooO0Oo = new C5092OooO0Oo();
                c5092OooO0Oo.OooO00o = this.OooO00o;
                c5092OooO0Oo.OooO0O0 = this.OooO0O0;
                c5092OooO0Oo.OooO0OO = this.OooO0OO;
                c5092OooO0Oo.OooO0Oo = this.OooO0Oo;
                return c5092OooO0Oo;
            }

            @InterfaceC0711Ka
            @Deprecated
            public CharSequence OooO0OO() {
                return this.OooO0Oo;
            }

            @InterfaceC0711Ka
            @Deprecated
            public CharSequence OooO0Oo() {
                return this.OooO0OO;
            }

            public boolean OooO0o() {
                return (this.OooO00o & 2) != 0;
            }

            public boolean OooO0o0() {
                return (this.OooO00o & 4) != 0;
            }

            @InterfaceC0711Ka
            @Deprecated
            public CharSequence OooO0oO() {
                return this.OooO0O0;
            }

            public boolean OooO0oo() {
                return (this.OooO00o & 1) != 0;
            }

            @InterfaceC1485da
            @Deprecated
            public C5092OooO0Oo OooOO0(@InterfaceC0711Ka CharSequence charSequence) {
                this.OooO0Oo = charSequence;
                return this;
            }

            @InterfaceC1485da
            @Deprecated
            public C5092OooO0Oo OooOO0O(@InterfaceC0711Ka CharSequence charSequence) {
                this.OooO0OO = charSequence;
                return this;
            }

            public final void OooOO0o(int i, boolean z) {
                int i2;
                if (z) {
                    i2 = i | this.OooO00o;
                } else {
                    i2 = (~i) & this.OooO00o;
                }
                this.OooO00o = i2;
            }

            @InterfaceC1485da
            public C5092OooO0Oo OooOOO(boolean z) {
                OooOO0o(2, z);
                return this;
            }

            @InterfaceC1485da
            public C5092OooO0Oo OooOOO0(boolean z) {
                OooOO0o(4, z);
                return this;
            }

            @InterfaceC1485da
            @Deprecated
            public C5092OooO0Oo OooOOOO(@InterfaceC0711Ka CharSequence charSequence) {
                this.OooO0O0 = charSequence;
                return this;
            }

            public C5092OooO0Oo(@InterfaceC1485da OooO0O0 oooO0O0) {
                this.OooO00o = 1;
                Bundle bundle = oooO0O0.OooO0Oo().getBundle("android.wearable.EXTENSIONS");
                if (bundle != null) {
                    this.OooO00o = bundle.getInt("flags", 1);
                    this.OooO0O0 = bundle.getCharSequence(OooO0oO);
                    this.OooO0OO = bundle.getCharSequence(OooO0oo);
                    this.OooO0Oo = bundle.getCharSequence(OooO);
                }
            }
        }

        public OooO0O0(int i, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka PendingIntent pendingIntent) {
            this(i != 0 ? IconCompat.OooOOo(null, "", i) : null, charSequence, pendingIntent);
        }

        public boolean OooO() {
            return this.OooO0o;
        }

        @InterfaceC0711Ka
        public PendingIntent OooO00o() {
            return this.OooOO0O;
        }

        public boolean OooO0O0() {
            return this.OooO0o0;
        }

        @InterfaceC0711Ka
        public C5561yl[] OooO0OO() {
            return this.OooO0Oo;
        }

        @InterfaceC1485da
        public Bundle OooO0Oo() {
            return this.OooO00o;
        }

        @InterfaceC0711Ka
        public IconCompat OooO0o() {
            int i;
            if (this.OooO0O0 == null && (i = this.OooO) != 0) {
                this.OooO0O0 = IconCompat.OooOOo(null, "", i);
            }
            return this.OooO0O0;
        }

        @Deprecated
        public int OooO0o0() {
            return this.OooO;
        }

        @InterfaceC0711Ka
        public C5561yl[] OooO0oO() {
            return this.OooO0OO;
        }

        public int OooO0oo() {
            return this.OooO0oO;
        }

        @InterfaceC0711Ka
        public CharSequence OooOO0() {
            return this.OooOO0;
        }

        public boolean OooOO0O() {
            return this.OooOO0o;
        }

        public boolean OooOO0o() {
            return this.OooO0oo;
        }

        public OooO0O0(int i, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka PendingIntent pendingIntent, @InterfaceC0711Ka Bundle bundle, @InterfaceC0711Ka C5561yl[] c5561ylArr, @InterfaceC0711Ka C5561yl[] c5561ylArr2, boolean z, int i2, boolean z2, boolean z3, boolean z4) {
            this(i != 0 ? IconCompat.OooOOo(null, "", i) : null, charSequence, pendingIntent, bundle, c5561ylArr, c5561ylArr2, z, i2, z2, z3, z4);
        }

        public OooO0O0(@InterfaceC0711Ka IconCompat iconCompat, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), (C5561yl[]) null, (C5561yl[]) null, true, 0, true, false, false);
        }

        public OooO0O0(@InterfaceC0711Ka IconCompat iconCompat, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka PendingIntent pendingIntent, @InterfaceC0711Ka Bundle bundle, @InterfaceC0711Ka C5561yl[] c5561ylArr, @InterfaceC0711Ka C5561yl[] c5561ylArr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
            this.OooO0o = true;
            this.OooO0O0 = iconCompat;
            if (iconCompat != null && iconCompat.OooOo0o() == 2) {
                this.OooO = iconCompat.OooOo00();
            }
            this.OooOO0 = OooOOO.OooOoOO(charSequence);
            this.OooOO0O = pendingIntent;
            this.OooO00o = bundle == null ? new Bundle() : bundle;
            this.OooO0OO = c5561ylArr;
            this.OooO0Oo = c5561ylArr2;
            this.OooO0o0 = z;
            this.OooO0oO = i;
            this.OooO0o = z2;
            this.OooO0oo = z3;
            this.OooOO0o = z4;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0OO */
    @InterfaceC1300am(20)
    public static class OooO0OO {
        public static String OooO(Notification notification) {
            return notification.getSortKey();
        }

        public static boolean OooO00o(RemoteInput remoteInput) {
            return remoteInput.getAllowFreeFormInput();
        }

        public static CharSequence[] OooO0O0(RemoteInput remoteInput) {
            return remoteInput.getChoices();
        }

        public static Bundle OooO0OO(Notification.Action action) {
            return action.getExtras();
        }

        public static Bundle OooO0Oo(RemoteInput remoteInput) {
            return remoteInput.getExtras();
        }

        public static CharSequence OooO0o(RemoteInput remoteInput) {
            return remoteInput.getLabel();
        }

        public static String OooO0o0(Notification notification) {
            return notification.getGroup();
        }

        public static RemoteInput[] OooO0oO(Notification.Action action) {
            return action.getRemoteInputs();
        }

        public static String OooO0oo(RemoteInput remoteInput) {
            return remoteInput.getResultKey();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(23)
    public static class C5093OooO0Oo {
        public static Icon OooO00o(Notification.Action action) {
            return action.getIcon();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0o */
    @InterfaceC1300am(26)
    public static class OooO0o {
        public static int OooO00o(Notification notification) {
            return notification.getBadgeIconType();
        }

        public static String OooO0O0(Notification notification) {
            return notification.getChannelId();
        }

        public static int OooO0OO(Notification notification) {
            return notification.getGroupAlertBehavior();
        }

        public static CharSequence OooO0Oo(Notification notification) {
            return notification.getSettingsText();
        }

        public static long OooO0o(Notification notification) {
            return notification.getTimeoutAfter();
        }

        public static String OooO0o0(Notification notification) {
            return notification.getShortcutId();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(24)
    public static class C5094OooO0o0 {
        public static boolean OooO00o(Notification.Action action) {
            return action.getAllowGeneratedReplies();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(28)
    public static class C5095OooO0oO {
        public static int OooO00o(Notification.Action action) {
            return action.getSemanticAction();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1300am(29)
    public static class C5096OooO0oo {
        public static boolean OooO00o(Notification notification) {
            return notification.getAllowSystemGeneratedContextualActions();
        }

        public static Notification.BubbleMetadata OooO0O0(Notification notification) {
            return notification.getBubbleMetadata();
        }

        public static int OooO0OO(RemoteInput remoteInput) {
            return remoteInput.getEditChoicesBeforeSending();
        }

        public static LocusId OooO0Oo(Notification notification) {
            return notification.getLocusId();
        }

        public static boolean OooO0o0(Notification.Action action) {
            return action.isContextual();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOO0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOO0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOO0O */
    public static class OooOO0O extends AbstractC5110OooOoO0 {
        public static final String OooOO0 = "androidx.core.app.NotificationCompat$BigPictureStyle";
        public boolean OooO;
        public IconCompat OooO0o;
        public IconCompat OooO0o0;
        public boolean OooO0oO;
        public CharSequence OooO0oo;

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOO0O$OooO00o */
        @InterfaceC1300am(23)
        public static class OooO00o {
            private OooO00o() {
            }

            @InterfaceC1300am(23)
            public static void OooO00o(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOO0O$OooO0O0 */
        @InterfaceC1300am(31)
        public static class OooO0O0 {
            private OooO0O0() {
            }

            @InterfaceC1300am(31)
            public static void OooO00o(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            @InterfaceC1300am(31)
            public static void OooO0O0(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            @InterfaceC1300am(31)
            public static void OooO0OO(Notification.BigPictureStyle bigPictureStyle, boolean z) {
                bigPictureStyle.showBigPictureWhenCollapsed(z);
            }
        }

        public OooOO0O() {
        }

        @InterfaceC0711Ka
        public static IconCompat OooOoOO(@InterfaceC0711Ka Parcelable parcelable) {
            if (parcelable == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 23 && C5171sa.OooO00o(parcelable)) {
                return IconCompat.OooO0oO(C5233ta.OooO00o(parcelable));
            }
            if (parcelable instanceof Bitmap) {
                return IconCompat.OooOOO0((Bitmap) parcelable);
            }
            return null;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC0711Ka
        public static IconCompat Oooo000(@InterfaceC0711Ka Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            Parcelable parcelable = bundle.getParcelable(C5090ra.OoooO);
            return parcelable != null ? OooOoOO(parcelable) : OooOoOO(bundle.getParcelable(C5090ra.OoooOO0));
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004a  */
        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0O0(InterfaceC2126ma interfaceC2126ma) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(interfaceC2126ma.OooO00o()).setBigContentTitle(this.OooO0O0);
            IconCompat iconCompat = this.OooO0o0;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    OooO0O0.OooO00o(bigContentTitle, this.OooO0o0.Oooo00O(interfaceC2126ma instanceof C5541ya ? ((C5541ya) interfaceC2126ma).OooO0o() : null));
                } else if (iconCompat.OooOo0o() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.OooO0o0.OooOOoo());
                }
            }
            if (this.OooO0oO) {
                IconCompat iconCompat2 = this.OooO0o;
                if (iconCompat2 == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else if (Build.VERSION.SDK_INT >= 23) {
                    OooO00o.OooO00o(bigContentTitle, this.OooO0o.Oooo00O(interfaceC2126ma instanceof C5541ya ? ((C5541ya) interfaceC2126ma).OooO0o() : null));
                } else if (iconCompat2.OooOo0o() == 1) {
                    bigContentTitle.bigLargeIcon(this.OooO0o.OooOOoo());
                } else {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                }
            }
            if (this.OooO0Oo) {
                bigContentTitle.setSummaryText(this.OooO0OO);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                OooO0O0.OooO0OO(bigContentTitle, this.OooO);
                OooO0O0.OooO0O0(bigContentTitle, this.OooO0oo);
            }
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0oO(@InterfaceC1485da Bundle bundle) {
            super.OooO0oO(bundle);
            bundle.remove(C5090ra.Oooo0o0);
            bundle.remove(C5090ra.OoooO);
            bundle.remove(C5090ra.OoooOO0);
            bundle.remove(C5090ra.OoooOOO);
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1485da
        public String OooOo00() {
            return OooOO0;
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooOoO0(@InterfaceC1485da Bundle bundle) {
            super.OooOoO0(bundle);
            if (bundle.containsKey(C5090ra.Oooo0o0)) {
                this.OooO0o = OooOoOO(bundle.getParcelable(C5090ra.Oooo0o0));
                this.OooO0oO = true;
            }
            this.OooO0o0 = Oooo000(bundle);
            this.OooO = bundle.getBoolean(C5090ra.OoooOOO);
        }

        @InterfaceC1300am(23)
        @InterfaceC1485da
        public OooOO0O OooOoo(@InterfaceC0711Ka Icon icon) {
            this.OooO0o = icon == null ? null : IconCompat.OooO0oO(icon);
            this.OooO0oO = true;
            return this;
        }

        @InterfaceC1485da
        public OooOO0O OooOoo0(@InterfaceC0711Ka Bitmap bitmap) {
            this.OooO0o = bitmap == null ? null : IconCompat.OooOOO0(bitmap);
            this.OooO0oO = true;
            return this;
        }

        @InterfaceC1485da
        public OooOO0O OooOooO(@InterfaceC0711Ka Bitmap bitmap) {
            this.OooO0o0 = bitmap == null ? null : IconCompat.OooOOO0(bitmap);
            return this;
        }

        @InterfaceC1300am(31)
        @InterfaceC1485da
        public OooOO0O OooOooo(@InterfaceC0711Ka Icon icon) {
            this.OooO0o0 = IconCompat.OooO0oO(icon);
            return this;
        }

        @InterfaceC1485da
        public OooOO0O Oooo0(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0OO = OooOOO.OooOoOO(charSequence);
            this.OooO0Oo = true;
            return this;
        }

        @InterfaceC1485da
        public OooOO0O Oooo00O(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0O0 = OooOOO.OooOoOO(charSequence);
            return this;
        }

        @InterfaceC1300am(31)
        @InterfaceC1485da
        public OooOO0O Oooo00o(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0oo = charSequence;
            return this;
        }

        @InterfaceC1300am(31)
        @InterfaceC1485da
        public OooOO0O Oooo0O0(boolean z) {
            this.OooO = z;
            return this;
        }

        public OooOO0O(@InterfaceC0711Ka OooOOO oooOOO) {
            OooOoO(oooOOO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOO0o, reason: case insensitive filesystem */
    public static class C5097OooOO0o extends AbstractC5110OooOoO0 {
        public static final String OooO0o = "androidx.core.app.NotificationCompat$BigTextStyle";
        public CharSequence OooO0o0;

        public C5097OooOO0o() {
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO00o(@InterfaceC1485da Bundle bundle) {
            super.OooO00o(bundle);
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0O0(InterfaceC2126ma interfaceC2126ma) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(interfaceC2126ma.OooO00o()).setBigContentTitle(this.OooO0O0).bigText(this.OooO0o0);
            if (this.OooO0Oo) {
                bigTextStyleBigText.setSummaryText(this.OooO0OO);
            }
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0oO(@InterfaceC1485da Bundle bundle) {
            super.OooO0oO(bundle);
            bundle.remove(C5090ra.Oooo0);
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1485da
        public String OooOo00() {
            return OooO0o;
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooOoO0(@InterfaceC1485da Bundle bundle) {
            super.OooOoO0(bundle);
            this.OooO0o0 = bundle.getCharSequence(C5090ra.Oooo0);
        }

        @InterfaceC1485da
        public C5097OooOO0o OooOoOO(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0o0 = OooOOO.OooOoOO(charSequence);
            return this;
        }

        @InterfaceC1485da
        public C5097OooOO0o OooOoo(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0OO = OooOOO.OooOoOO(charSequence);
            this.OooO0Oo = true;
            return this;
        }

        @InterfaceC1485da
        public C5097OooOO0o OooOoo0(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0O0 = OooOOO.OooOoOO(charSequence);
            return this;
        }

        public C5097OooOO0o(@InterfaceC0711Ka OooOOO oooOOO) {
            OooOoO(oooOOO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOO */
    public static class OooOOO {
        public static final int OoooOo0 = 5120;
        public RemoteViews OooO;

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public Context OooO00o;

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public ArrayList<OooO0O0> OooO0O0;

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1485da
        public ArrayList<C1167Xf> OooO0OO;
        public ArrayList<OooO0O0> OooO0Oo;
        public CharSequence OooO0o;
        public CharSequence OooO0o0;
        public PendingIntent OooO0oO;
        public PendingIntent OooO0oo;
        public IconCompat OooOO0;
        public CharSequence OooOO0O;
        public int OooOO0o;
        public boolean OooOOO;
        public int OooOOO0;
        public boolean OooOOOO;
        public boolean OooOOOo;
        public CharSequence OooOOo;
        public AbstractC5110OooOoO0 OooOOo0;
        public CharSequence OooOOoo;
        public String OooOo;
        public int OooOo0;
        public CharSequence[] OooOo00;
        public int OooOo0O;
        public boolean OooOo0o;
        public String OooOoO;
        public boolean OooOoO0;
        public boolean OooOoOO;
        public boolean OooOoo;
        public boolean OooOoo0;
        public String OooOooO;
        public Bundle OooOooo;
        public long Oooo;
        public RemoteViews Oooo0;
        public int Oooo000;
        public int Oooo00O;
        public Notification Oooo00o;
        public RemoteViews Oooo0O0;
        public RemoteViews Oooo0OO;
        public int Oooo0o;
        public String Oooo0o0;
        public String Oooo0oO;
        public OOO00O Oooo0oo;
        public OooOOO0 OoooO;
        public int OoooO0;
        public int OoooO00;
        public boolean OoooO0O;
        public Notification OoooOO0;
        public Object OoooOOO;

        @Deprecated
        public ArrayList<String> OoooOOo;
        public boolean o000oOoO;

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOO$OooO00o */
        @InterfaceC1300am(21)
        public static class OooO00o {
            private OooO00o() {
            }

            public static AudioAttributes OooO00o(AudioAttributes.Builder builder) {
                return builder.build();
            }

            public static AudioAttributes.Builder OooO0O0() {
                return new AudioAttributes.Builder();
            }

            public static AudioAttributes.Builder OooO0OO(AudioAttributes.Builder builder, int i) {
                return builder.setContentType(i);
            }

            public static AudioAttributes.Builder OooO0Oo(AudioAttributes.Builder builder, int i) {
                return builder.setLegacyStreamType(i);
            }

            public static AudioAttributes.Builder OooO0o0(AudioAttributes.Builder builder, int i) {
                return builder.setUsage(i);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOO$OooO0O0 */
        @InterfaceC1300am(23)
        public static class OooO0O0 {
            private OooO0O0() {
            }

            public static Icon OooO00o(Notification notification) {
                return notification.getLargeIcon();
            }

            public static Icon OooO0O0(Notification notification) {
                return notification.getSmallIcon();
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOO$OooO0OO */
        @InterfaceC1300am(24)
        public static class OooO0OO {
            private OooO0OO() {
            }

            public static RemoteViews OooO00o(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }

            public static RemoteViews OooO0O0(Notification.Builder builder) {
                return builder.createContentView();
            }

            public static RemoteViews OooO0OO(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }

            public static Notification.Builder OooO0Oo(Context context, Notification notification) {
                return Notification.Builder.recoverBuilder(context, notification);
            }
        }

        @Deprecated
        public OooOOO(@InterfaceC1485da Context context) {
            this(context, (String) null);
        }

        @InterfaceC0711Ka
        public static Bundle OooOo0(@InterfaceC1485da Notification notification, @InterfaceC0711Ka AbstractC5110OooOoO0 abstractC5110OooOoO0) {
            if (notification.extras == null) {
                return null;
            }
            Bundle bundle = new Bundle(notification.extras);
            bundle.remove(C5090ra.OooOoo0);
            bundle.remove(C5090ra.OooOooO);
            bundle.remove(C5090ra.Oooo00O);
            bundle.remove(C5090ra.OooOooo);
            bundle.remove(C5090ra.OooO0OO);
            bundle.remove(C5090ra.OooO0Oo);
            bundle.remove(C5090ra.OoooO0O);
            bundle.remove(C5090ra.Oooo0o);
            bundle.remove(C5090ra.Oooo0oO);
            bundle.remove(C5090ra.Oooo0oo);
            bundle.remove(C5090ra.OoooO00);
            bundle.remove(C5090ra.OoooO0);
            bundle.remove(C5090ra.Ooooo00);
            bundle.remove(C5090ra.OoooOoo);
            bundle.remove(C5611za.OooO0Oo);
            bundle.remove(C5611za.OooO0O0);
            bundle.remove(C5611za.OooO0OO);
            bundle.remove(C5611za.OooO00o);
            bundle.remove(C5611za.OooO0o0);
            Bundle bundle2 = bundle.getBundle(C5101OooOOOo.OooO0Oo);
            if (bundle2 != null) {
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.remove(C5101OooOOOo.OooO0oo);
                bundle.putBundle(C5101OooOOOo.OooO0Oo, bundle3);
            }
            if (abstractC5110OooOoO0 != null) {
                abstractC5110OooOoO0.OooO0oO(bundle);
            }
            return bundle;
        }

        @InterfaceC0711Ka
        public static CharSequence OooOoOO(@InterfaceC0711Ka CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, OoooOo0) : charSequence;
        }

        @InterfaceC1485da
        public OooOOO OooO() {
            this.OooO0O0.clear();
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooO00o(int i, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka PendingIntent pendingIntent) {
            this.OooO0O0.add(new OooO0O0(i, charSequence, pendingIntent));
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooO0O0(@InterfaceC0711Ka OooO0O0 oooO0O0) {
            if (oooO0O0 != null) {
                this.OooO0O0.add(oooO0O0);
            }
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooO0OO(@InterfaceC0711Ka Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.OooOooo;
                if (bundle2 == null) {
                    this.OooOooo = new Bundle(bundle);
                } else {
                    bundle2.putAll(bundle);
                }
            }
            return this;
        }

        @InterfaceC1300am(21)
        @InterfaceC1485da
        public OooOOO OooO0Oo(int i, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka PendingIntent pendingIntent) {
            this.OooO0Oo.add(new OooO0O0(i, charSequence, pendingIntent));
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooO0o(@InterfaceC0711Ka C1167Xf c1167Xf) {
            if (c1167Xf != null) {
                this.OooO0OO.add(c1167Xf);
            }
            return this;
        }

        @InterfaceC1300am(21)
        @InterfaceC1485da
        public OooOOO OooO0o0(@InterfaceC0711Ka OooO0O0 oooO0O0) {
            if (oooO0O0 != null) {
                this.OooO0Oo.add(oooO0O0);
            }
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public OooOOO OooO0oO(@InterfaceC0711Ka String str) {
            if (str != null && !str.isEmpty()) {
                this.OoooOOo.add(str);
            }
            return this;
        }

        @InterfaceC1485da
        public Notification OooO0oo() {
            return new C5541ya(this).OooO0OO();
        }

        @InterfaceC1485da
        public OooOOO OooOO0() {
            this.OooO0Oo.clear();
            Bundle bundle = this.OooOooo.getBundle(C5101OooOOOo.OooO0Oo);
            if (bundle != null) {
                Bundle bundle2 = new Bundle(bundle);
                bundle2.remove(C5101OooOOOo.OooO0oo);
                this.OooOooo.putBundle(C5101OooOOOo.OooO0Oo, bundle2);
            }
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooOO0O() {
            this.OooO0OO.clear();
            this.OoooOOo.clear();
            return this;
        }

        @InterfaceC0711Ka
        @SuppressLint({"BuilderSetStyle"})
        public RemoteViews OooOO0o() {
            RemoteViews remoteViewsOooOo0O;
            if (this.Oooo0O0 != null && o00000O()) {
                return this.Oooo0O0;
            }
            C5541ya c5541ya = new C5541ya(this);
            AbstractC5110OooOoO0 abstractC5110OooOoO0 = this.OooOOo0;
            if (abstractC5110OooOoO0 != null && (remoteViewsOooOo0O = abstractC5110OooOoO0.OooOo0O(c5541ya)) != null) {
                return remoteViewsOooOo0O;
            }
            Notification notificationOooO0OO = c5541ya.OooO0OO();
            return Build.VERSION.SDK_INT >= 24 ? OooO0OO.OooO00o(OooO0OO.OooO0Oo(this.OooO00o, notificationOooO0OO)) : notificationOooO0OO.bigContentView;
        }

        @InterfaceC0711Ka
        @SuppressLint({"BuilderSetStyle"})
        public RemoteViews OooOOO() {
            RemoteViews remoteViewsOooOo;
            int i = Build.VERSION.SDK_INT;
            if (this.Oooo0OO != null && o00000O()) {
                return this.Oooo0OO;
            }
            C5541ya c5541ya = new C5541ya(this);
            AbstractC5110OooOoO0 abstractC5110OooOoO0 = this.OooOOo0;
            if (abstractC5110OooOoO0 != null && (remoteViewsOooOo = abstractC5110OooOoO0.OooOo(c5541ya)) != null) {
                return remoteViewsOooOo;
            }
            Notification notificationOooO0OO = c5541ya.OooO0OO();
            return i >= 24 ? OooO0OO.OooO0OO(OooO0OO.OooO0Oo(this.OooO00o, notificationOooO0OO)) : notificationOooO0OO.headsUpContentView;
        }

        @InterfaceC0711Ka
        @SuppressLint({"BuilderSetStyle"})
        public RemoteViews OooOOO0() {
            RemoteViews remoteViewsOooOo0o;
            if (this.Oooo0 != null && o00000O()) {
                return this.Oooo0;
            }
            C5541ya c5541ya = new C5541ya(this);
            AbstractC5110OooOoO0 abstractC5110OooOoO0 = this.OooOOo0;
            if (abstractC5110OooOoO0 != null && (remoteViewsOooOo0o = abstractC5110OooOoO0.OooOo0o(c5541ya)) != null) {
                return remoteViewsOooOo0o;
            }
            Notification notificationOooO0OO = c5541ya.OooO0OO();
            return Build.VERSION.SDK_INT >= 24 ? OooO0OO.OooO0O0(OooO0OO.OooO0Oo(this.OooO00o, notificationOooO0OO)) : notificationOooO0OO.contentView;
        }

        @InterfaceC1485da
        public OooOOO OooOOOO(@InterfaceC1485da InterfaceC5102OooOOo interfaceC5102OooOOo) {
            interfaceC5102OooOOo.OooO00o(this);
            return this;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public RemoteViews OooOOOo() {
            return this.Oooo0O0;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC3158oO0000O
        public int OooOOo() {
            return this.Oooo000;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC0711Ka
        public OooOOO0 OooOOo0() {
            return this.OoooO;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public RemoteViews OooOOoo() {
            return this.Oooo0;
        }

        @InterfaceC1485da
        @Deprecated
        public Notification OooOo() {
            return OooO0oo();
        }

        @InterfaceC1485da
        public Bundle OooOo00() {
            if (this.OooOooo == null) {
                this.OooOooo = new Bundle();
            }
            return this.OooOooo;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public int OooOo0O() {
            return this.OoooO0;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public RemoteViews OooOo0o() {
            return this.Oooo0OO;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public long OooOoO() {
            if (this.OooOOO) {
                return this.OoooOO0.when;
            }
            return 0L;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public int OooOoO0() {
            return this.OooOOO0;
        }

        @InterfaceC1485da
        public OooOOO OooOoo(boolean z) {
            o000oOoO(16, z);
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooOoo0(boolean z) {
            this.OoooO0O = z;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooOooO(int i) {
            this.Oooo0o = i;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooOooo(@InterfaceC0711Ka OooOOO0 oooOOO0) {
            this.OoooO = oooOOO0;
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo(@InterfaceC0711Ka RemoteViews remoteViews) {
            this.Oooo0O0 = remoteViews;
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo0(@InterfaceC3158oO0000O int i) {
            this.Oooo000 = i;
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo000(@InterfaceC0711Ka String str) {
            this.OooOooO = str;
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo00O(@InterfaceC1485da String str) {
            this.Oooo0o0 = str;
            return this;
        }

        @InterfaceC1300am(24)
        @InterfaceC1485da
        public OooOOO Oooo00o(boolean z) {
            this.OooOOOo = z;
            OooOo00().putBoolean(C5090ra.OoooO00, z);
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo0O0(boolean z) {
            this.OooOoo0 = z;
            this.OooOoo = true;
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo0OO(@InterfaceC0711Ka RemoteViews remoteViews) {
            this.OoooOO0.contentView = remoteViews;
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo0o(@InterfaceC0711Ka PendingIntent pendingIntent) {
            this.OooO0oO = pendingIntent;
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo0o0(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooOO0O = OooOoOO(charSequence);
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo0oO(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0o = OooOoOO(charSequence);
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooo0oo(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0o0 = OooOoOO(charSequence);
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooO(@InterfaceC0711Ka PendingIntent pendingIntent) {
            this.OoooOO0.deleteIntent = pendingIntent;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooO0(@InterfaceC0711Ka RemoteViews remoteViews) {
            this.Oooo0OO = remoteViews;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooO00(@InterfaceC0711Ka RemoteViews remoteViews) {
            this.Oooo0 = remoteViews;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooO0O(int i) {
            Notification notification = this.OoooOO0;
            notification.defaults = i;
            if ((i & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooOO0(@InterfaceC0711Ka Bundle bundle) {
            this.OooOooo = bundle;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooOOO(int i) {
            this.OoooO0 = i;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooOOo(@InterfaceC0711Ka PendingIntent pendingIntent, boolean z) {
            this.OooO0oo = pendingIntent;
            o000oOoO(128, z);
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooOo0(@InterfaceC0711Ka String str) {
            this.OooOo = str;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooOoO(int i) {
            this.OoooO00 = i;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooOoo(boolean z) {
            this.OooOoO0 = z;
            return this;
        }

        @InterfaceC1485da
        public OooOOO Ooooo00(@InterfaceC0711Ka Bitmap bitmap) {
            this.OooOO0 = bitmap == null ? null : IconCompat.OooOOO0(C5090ra.Oooo0(this.OooO00o, bitmap));
            return this;
        }

        @InterfaceC1300am(23)
        @InterfaceC1485da
        public OooOOO Ooooo0o(@InterfaceC0711Ka Icon icon) {
            this.OooOO0 = icon == null ? null : IconCompat.OooO0oO(icon);
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooooO0(@InterfaceC3158oO0000O int i, int i2, int i3) {
            Notification notification = this.OoooOO0;
            notification.ledARGB = i;
            notification.ledOnMS = i2;
            notification.ledOffMS = i3;
            notification.flags = ((i2 == 0 || i3 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooooOO(boolean z) {
            this.OooOoOO = z;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OooooOo(@InterfaceC0711Ka OOO00O ooo00o) {
            this.Oooo0oo = ooo00o;
            return this;
        }

        @InterfaceC1485da
        public OooOOO Oooooo(int i) {
            this.OooOO0o = i;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public OooOOO Oooooo0() {
            this.o000oOoO = true;
            return this;
        }

        @InterfaceC1485da
        public OooOOO OoooooO(boolean z) {
            o000oOoO(2, z);
            return this;
        }

        @InterfaceC1485da
        public OooOOO Ooooooo(boolean z) {
            o000oOoO(8, z);
            return this;
        }

        @InterfaceC1485da
        public OooOOO o00000(int i) {
            this.Oooo00O = i;
            return this;
        }

        @InterfaceC1485da
        public OooOOO o000000(long j) {
            this.Oooo = j;
            return this;
        }

        @InterfaceC1485da
        public OooOOO o000000O(boolean z) {
            this.OooOOOO = z;
            return this;
        }

        @InterfaceC1485da
        public OooOOO o000000o(@InterfaceC0711Ka long[] jArr) {
            this.OoooOO0.vibrate = jArr;
            return this;
        }

        public final boolean o00000O() {
            AbstractC5110OooOoO0 abstractC5110OooOoO0 = this.OooOOo0;
            return abstractC5110OooOoO0 == null || !abstractC5110OooOoO0.OooOOo();
        }

        @InterfaceC1485da
        public OooOOO o00000O0(long j) {
            this.OoooOO0.when = j;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public OooOOO o000OOo(@InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka RemoteViews remoteViews) {
            this.OoooOO0.tickerText = OooOoOO(charSequence);
            this.OooO = remoteViews;
            return this;
        }

        public final void o000oOoO(int i, boolean z) {
            Notification notification;
            int i2;
            if (z) {
                notification = this.OoooOO0;
                i2 = i | notification.flags;
            } else {
                notification = this.OoooOO0;
                i2 = (~i) & notification.flags;
            }
            notification.flags = i2;
        }

        @InterfaceC1485da
        public OooOOO o00O0O(@InterfaceC0711Ka Notification notification) {
            this.Oooo00o = notification;
            return this;
        }

        @InterfaceC1485da
        public OooOOO o00Oo0(@InterfaceC0711Ka CharSequence[] charSequenceArr) {
            this.OooOo00 = charSequenceArr;
            return this;
        }

        @InterfaceC1485da
        public OooOOO o00Ooo(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooOOoo = OooOoOO(charSequence);
            return this;
        }

        @InterfaceC1485da
        public OooOOO o00o0O(@InterfaceC0711Ka String str) {
            this.Oooo0oO = str;
            return this;
        }

        @InterfaceC1485da
        public OooOOO o00oO0O(int i) {
            this.OoooOO0.icon = i;
            return this;
        }

        @InterfaceC1485da
        public OooOOO o00oO0o(boolean z) {
            this.o000oOoO = z;
            return this;
        }

        @InterfaceC1485da
        public OooOOO o00ooo(@InterfaceC0711Ka C1246Zr c1246Zr) {
            OOO00O ooo00o;
            if (c1246Zr == null) {
                return this;
            }
            this.Oooo0oO = c1246Zr.OooOO0O();
            if (this.Oooo0oo == null) {
                if (c1246Zr.OooOOOO() != null) {
                    ooo00o = c1246Zr.OooOOOO();
                } else if (c1246Zr.OooOO0O() != null) {
                    ooo00o = new OOO00O(c1246Zr.OooOO0O());
                }
                this.Oooo0oo = ooo00o;
            }
            if (this.OooO0o0 == null) {
                Oooo0oo(c1246Zr.OooOo0o());
            }
            return this;
        }

        @InterfaceC1485da
        public OooOOO o0O0O00(@InterfaceC0711Ka CharSequence charSequence) {
            this.OoooOO0.tickerText = OooOoOO(charSequence);
            return this;
        }

        @InterfaceC1485da
        public OooOOO o0OO00O(@InterfaceC0711Ka AbstractC5110OooOoO0 abstractC5110OooOoO0) {
            if (this.OooOOo0 != abstractC5110OooOoO0) {
                this.OooOOo0 = abstractC5110OooOoO0;
                if (abstractC5110OooOoO0 != null) {
                    abstractC5110OooOoO0.OooOoO(this);
                }
            }
            return this;
        }

        @InterfaceC1485da
        public OooOOO o0OOO0o(@InterfaceC0711Ka Uri uri) {
            Notification notification = this.OoooOO0;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderOooO0o0 = OooO00o.OooO0o0(OooO00o.OooO0OO(OooO00o.OooO0O0(), 4), 5);
            this.OoooOO0.audioAttributes = OooO00o.OooO00o(builderOooO0o0);
            return this;
        }

        @InterfaceC1485da
        public OooOOO o0Oo0oo(@InterfaceC0711Ka Uri uri, int i) {
            Notification notification = this.OoooOO0;
            notification.sound = uri;
            notification.audioStreamType = i;
            AudioAttributes.Builder builderOooO0Oo = OooO00o.OooO0Oo(OooO00o.OooO0OO(OooO00o.OooO0O0(), 4), i);
            this.OoooOO0.audioAttributes = OooO00o.OooO00o(builderOooO0Oo);
            return this;
        }

        @InterfaceC1485da
        public OooOOO o0OoOo0(int i) {
            this.OooOOO0 = i;
            return this;
        }

        @InterfaceC1485da
        public OooOOO o0ooOO0(int i, int i2) {
            Notification notification = this.OoooOO0;
            notification.icon = i;
            notification.iconLevel = i2;
            return this;
        }

        @InterfaceC1300am(23)
        @InterfaceC1485da
        public OooOOO o0ooOOo(@InterfaceC1485da IconCompat iconCompat) {
            this.OoooOOO = iconCompat.Oooo00O(this.OooO00o);
            return this;
        }

        @InterfaceC1485da
        public OooOOO o0ooOoO(@InterfaceC0711Ka String str) {
            this.OooOoO = str;
            return this;
        }

        @InterfaceC1485da
        public OooOOO oo000o(boolean z) {
            this.OooOOO = z;
            return this;
        }

        @InterfaceC1485da
        public OooOOO oo0o0Oo(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooOOo = OooOoOO(charSequence);
            return this;
        }

        @InterfaceC1485da
        public OooOOO ooOO(int i, int i2, boolean z) {
            this.OooOo0 = i;
            this.OooOo0O = i2;
            this.OooOo0o = z;
            return this;
        }

        public OooOOO(@InterfaceC1485da Context context, @InterfaceC1485da Notification notification) {
            ArrayList parcelableArrayList;
            this(context, C5090ra.OooO(notification));
            Bundle bundle = notification.extras;
            AbstractC5110OooOoO0 abstractC5110OooOoO0OooOOoo = AbstractC5110OooOoO0.OooOOoo(notification);
            Oooo0oo(C5090ra.OooOOO0(notification)).Oooo0oO(C5090ra.OooOO0o(notification)).Oooo0o0(C5090ra.OooOO0O(notification)).oo0o0Oo(C5090ra.OooOooO(notification)).o00Ooo(C5090ra.OooOoO(notification)).o0OO00O(abstractC5110OooOoO0OooOOoo).OoooOo0(C5090ra.OooOOOO(notification)).OoooOoo(C5090ra.Oooo00o(notification)).OooooOo(C5090ra.OooOo00(notification)).o00000O0(notification.when).oo000o(C5090ra.OooOoo0(notification)).o000000O(C5090ra.Oooo000(notification)).OooOoo(C5090ra.OooO0o0(notification)).Ooooooo(C5090ra.OooOo0o(notification)).OoooooO(C5090ra.OooOo0O(notification)).OooooOO(C5090ra.OooOOoo(notification)).Ooooo00(notification.largeIcon).OooOooO(C5090ra.OooO0o(notification)).Oooo000(C5090ra.OooO0oo(notification)).OooOooo(C5090ra.OooO0oO(notification)).Oooooo(notification.number).o0O0O00(notification.tickerText).Oooo0o(notification.contentIntent).OoooO(notification.deleteIntent).OoooOOo(notification.fullScreenIntent, C5090ra.OooOOo0(notification)).o0Oo0oo(notification.sound, notification.audioStreamType).o000000o(notification.vibrate).OooooO0(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).OoooO0O(notification.defaults).o0OoOo0(notification.priority).Oooo0(C5090ra.OooOO0(notification)).o00000(C5090ra.Oooo00O(notification)).o00O0O(C5090ra.OooOoO0(notification)).o0ooOoO(C5090ra.OooOoo(notification)).o000000(C5090ra.OooOooo(notification)).o00o0O(C5090ra.OooOoOO(notification)).ooOO(bundle.getInt(C5090ra.Oooo0oO), bundle.getInt(C5090ra.Oooo0o), bundle.getBoolean(C5090ra.Oooo0oo)).OooOoo0(C5090ra.OooO0Oo(notification)).o0ooOO0(notification.icon, notification.iconLevel).OooO0OO(OooOo0(notification, abstractC5110OooOoO0OooOOoo));
            if (Build.VERSION.SDK_INT >= 23) {
                this.OoooOOO = OooO0O0.OooO0O0(notification);
                Icon iconOooO00o = OooO0O0.OooO00o(notification);
                if (iconOooO00o != null) {
                    this.OooOO0 = IconCompat.OooO0oO(iconOooO00o);
                }
            }
            Notification.Action[] actionArr = notification.actions;
            if (actionArr != null && actionArr.length != 0) {
                for (Notification.Action action : actionArr) {
                    OooO0O0(OooO0O0.OooO00o.OooO0o(action).OooO0OO());
                }
            }
            List<OooO0O0> listOooOOo = C5090ra.OooOOo(notification);
            if (!listOooOOo.isEmpty()) {
                Iterator<OooO0O0> it = listOooOOo.iterator();
                while (it.hasNext()) {
                    OooO0o0(it.next());
                }
            }
            String[] stringArray = notification.extras.getStringArray(C5090ra.OoooOoo);
            if (stringArray != null && stringArray.length != 0) {
                for (String str : stringArray) {
                    OooO0oO(str);
                }
            }
            if (Build.VERSION.SDK_INT >= 28 && (parcelableArrayList = notification.extras.getParcelableArrayList(C5090ra.Ooooo00)) != null && !parcelableArrayList.isEmpty()) {
                Iterator it2 = parcelableArrayList.iterator();
                while (it2.hasNext()) {
                    OooO0o(C1167Xf.OooO00o(C5029qa.OooO00o(it2.next())));
                }
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 24 && bundle.containsKey(C5090ra.OoooO00)) {
                Oooo00o(bundle.getBoolean(C5090ra.OoooO00));
            }
            if (i < 26 || !bundle.containsKey(C5090ra.OoooO0)) {
                return;
            }
            Oooo0O0(bundle.getBoolean(C5090ra.OoooO0));
        }

        public OooOOO(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
            this.OooO0O0 = new ArrayList<>();
            this.OooO0OO = new ArrayList<>();
            this.OooO0Oo = new ArrayList<>();
            this.OooOOO = true;
            this.OooOoOO = false;
            this.Oooo000 = 0;
            this.Oooo00O = 0;
            this.Oooo0o = 0;
            this.OoooO00 = 0;
            this.OoooO0 = 0;
            Notification notification = new Notification();
            this.OoooOO0 = notification;
            this.OooO00o = context;
            this.Oooo0o0 = str;
            notification.when = System.currentTimeMillis();
            this.OoooOO0.audioStreamType = -1;
            this.OooOOO0 = 0;
            this.OoooOOo = new ArrayList<>();
            this.OoooO0O = true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOO0 */
    public static final class OooOOO0 {
        public static final int OooO = 2;
        public static final int OooO0oo = 1;
        public PendingIntent OooO00o;
        public PendingIntent OooO0O0;
        public IconCompat OooO0OO;
        public int OooO0Oo;
        public int OooO0o;

        @InterfaceC3522oOO0o0oo
        public int OooO0o0;
        public String OooO0oO;

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOO0$OooO00o */
        @InterfaceC1300am(29)
        public static class OooO00o {
            private OooO00o() {
            }

            @InterfaceC1300am(29)
            @InterfaceC0711Ka
            public static OooOOO0 OooO00o(@InterfaceC0711Ka Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null || bubbleMetadata.getIntent() == null) {
                    return null;
                }
                OooO0OO oooO0OOOooO = new OooO0OO(bubbleMetadata.getIntent(), IconCompat.OooO0oO(bubbleMetadata.getIcon())).OooO0O0(bubbleMetadata.getAutoExpandBubble()).OooO0OO(bubbleMetadata.getDeleteIntent()).OooO(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    oooO0OOOooO.OooO0Oo(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    oooO0OOOooO.OooO0o0(bubbleMetadata.getDesiredHeightResId());
                }
                return oooO0OOOooO.OooO00o();
            }

            @InterfaceC1300am(29)
            @InterfaceC0711Ka
            public static Notification.BubbleMetadata OooO0O0(@InterfaceC0711Ka OooOOO0 oooOOO0) {
                if (oooOOO0 == null || oooOOO0.OooO0oO() == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setIcon(oooOOO0.OooO0o().Oooo000()).setIntent(oooOOO0.OooO0oO()).setDeleteIntent(oooOOO0.OooO0OO()).setAutoExpandBubble(oooOOO0.OooO0O0()).setSuppressNotification(oooOOO0.OooO());
                if (oooOOO0.OooO0Oo() != 0) {
                    suppressNotification.setDesiredHeight(oooOOO0.OooO0Oo());
                }
                if (oooOOO0.OooO0o0() != 0) {
                    suppressNotification.setDesiredHeightResId(oooOOO0.OooO0o0());
                }
                return suppressNotification.build();
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOO0$OooO0O0 */
        @InterfaceC1300am(30)
        public static class OooO0O0 {
            private OooO0O0() {
            }

            @InterfaceC1300am(30)
            @InterfaceC0711Ka
            public static OooOOO0 OooO00o(@InterfaceC0711Ka Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null) {
                    return null;
                }
                OooO0OO oooO0OO = bubbleMetadata.getShortcutId() != null ? new OooO0OO(bubbleMetadata.getShortcutId()) : new OooO0OO(bubbleMetadata.getIntent(), IconCompat.OooO0oO(bubbleMetadata.getIcon()));
                oooO0OO.OooO0O0(bubbleMetadata.getAutoExpandBubble()).OooO0OO(bubbleMetadata.getDeleteIntent()).OooO(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    oooO0OO.OooO0Oo(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    oooO0OO.OooO0o0(bubbleMetadata.getDesiredHeightResId());
                }
                return oooO0OO.OooO00o();
            }

            @InterfaceC1300am(30)
            @InterfaceC0711Ka
            public static Notification.BubbleMetadata OooO0O0(@InterfaceC0711Ka OooOOO0 oooOOO0) {
                if (oooOOO0 == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder builder = oooOOO0.OooO0oo() != null ? new Notification.BubbleMetadata.Builder(oooOOO0.OooO0oo()) : new Notification.BubbleMetadata.Builder(oooOOO0.OooO0oO(), oooOOO0.OooO0o().Oooo000());
                builder.setDeleteIntent(oooOOO0.OooO0OO()).setAutoExpandBubble(oooOOO0.OooO0O0()).setSuppressNotification(oooOOO0.OooO());
                if (oooOOO0.OooO0Oo() != 0) {
                    builder.setDesiredHeight(oooOOO0.OooO0Oo());
                }
                if (oooOOO0.OooO0o0() != 0) {
                    builder.setDesiredHeightResId(oooOOO0.OooO0o0());
                }
                return builder.build();
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOO0$OooO0OO */
        public static final class OooO0OO {
            public PendingIntent OooO00o;
            public IconCompat OooO0O0;
            public int OooO0OO;

            @InterfaceC3522oOO0o0oo
            public int OooO0Oo;
            public PendingIntent OooO0o;
            public int OooO0o0;
            public String OooO0oO;

            @Deprecated
            public OooO0OO() {
            }

            @InterfaceC1485da
            public OooO0OO OooO(boolean z) {
                OooO0o(2, z);
                return this;
            }

            @InterfaceC1485da
            public OooOOO0 OooO00o() {
                String str = this.OooO0oO;
                if (str == null && this.OooO00o == null) {
                    throw new NullPointerException("Must supply pending intent or shortcut to bubble");
                }
                if (str == null && this.OooO0O0 == null) {
                    throw new NullPointerException("Must supply an icon or shortcut for the bubble");
                }
                OooOOO0 oooOOO0 = new OooOOO0(this.OooO00o, this.OooO0o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, str);
                oooOOO0.OooOO0(this.OooO0o0);
                return oooOOO0;
            }

            @InterfaceC1485da
            public OooO0OO OooO0O0(boolean z) {
                OooO0o(1, z);
                return this;
            }

            @InterfaceC1485da
            public OooO0OO OooO0OO(@InterfaceC0711Ka PendingIntent pendingIntent) {
                this.OooO0o = pendingIntent;
                return this;
            }

            @InterfaceC1485da
            public OooO0OO OooO0Oo(@InterfaceC3525oOO0oO00(unit = 0) int i) {
                this.OooO0OO = Math.max(i, 0);
                this.OooO0Oo = 0;
                return this;
            }

            @InterfaceC1485da
            public final OooO0OO OooO0o(int i, boolean z) {
                int i2;
                if (z) {
                    i2 = i | this.OooO0o0;
                } else {
                    i2 = (~i) & this.OooO0o0;
                }
                this.OooO0o0 = i2;
                return this;
            }

            @InterfaceC1485da
            public OooO0OO OooO0o0(@InterfaceC3522oOO0o0oo int i) {
                this.OooO0Oo = i;
                this.OooO0OO = 0;
                return this;
            }

            @InterfaceC1485da
            public OooO0OO OooO0oO(@InterfaceC1485da IconCompat iconCompat) {
                if (this.OooO0oO != null) {
                    throw new IllegalStateException("Created as a shortcut bubble, cannot set an Icon. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
                }
                if (iconCompat == null) {
                    throw new NullPointerException("Bubbles require non-null icon");
                }
                this.OooO0O0 = iconCompat;
                return this;
            }

            @InterfaceC1485da
            public OooO0OO OooO0oo(@InterfaceC1485da PendingIntent pendingIntent) {
                if (this.OooO0oO != null) {
                    throw new IllegalStateException("Created as a shortcut bubble, cannot set a PendingIntent. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
                }
                if (pendingIntent == null) {
                    throw new NullPointerException("Bubble requires non-null pending intent");
                }
                this.OooO00o = pendingIntent;
                return this;
            }

            public OooO0OO(@InterfaceC1485da PendingIntent pendingIntent, @InterfaceC1485da IconCompat iconCompat) {
                if (pendingIntent == null) {
                    throw new NullPointerException("Bubble requires non-null pending intent");
                }
                if (iconCompat == null) {
                    throw new NullPointerException("Bubbles require non-null icon");
                }
                this.OooO00o = pendingIntent;
                this.OooO0O0 = iconCompat;
            }

            @InterfaceC1300am(30)
            public OooO0OO(@InterfaceC1485da String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new NullPointerException("Bubble requires a non-null shortcut id");
                }
                this.OooO0oO = str;
            }
        }

        public OooOOO0(@InterfaceC0711Ka PendingIntent pendingIntent, @InterfaceC0711Ka PendingIntent pendingIntent2, @InterfaceC0711Ka IconCompat iconCompat, int i, @InterfaceC3522oOO0o0oo int i2, int i3, @InterfaceC0711Ka String str) {
            this.OooO00o = pendingIntent;
            this.OooO0OO = iconCompat;
            this.OooO0Oo = i;
            this.OooO0o0 = i2;
            this.OooO0O0 = pendingIntent2;
            this.OooO0o = i3;
            this.OooO0oO = str;
        }

        @InterfaceC0711Ka
        public static OooOOO0 OooO00o(@InterfaceC0711Ka Notification.BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                return OooO0O0.OooO00o(bubbleMetadata);
            }
            if (i == 29) {
                return OooO00o.OooO00o(bubbleMetadata);
            }
            return null;
        }

        @InterfaceC0711Ka
        public static Notification.BubbleMetadata OooOO0O(@InterfaceC0711Ka OooOOO0 oooOOO0) {
            if (oooOOO0 == null) {
                return null;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                return OooO0O0.OooO0O0(oooOOO0);
            }
            if (i == 29) {
                return OooO00o.OooO0O0(oooOOO0);
            }
            return null;
        }

        public boolean OooO() {
            return (this.OooO0o & 2) != 0;
        }

        public boolean OooO0O0() {
            return (this.OooO0o & 1) != 0;
        }

        @InterfaceC0711Ka
        public PendingIntent OooO0OO() {
            return this.OooO0O0;
        }

        @InterfaceC3525oOO0oO00(unit = 0)
        public int OooO0Oo() {
            return this.OooO0Oo;
        }

        @InterfaceC0711Ka
        @SuppressLint({"InvalidNullConversion"})
        public IconCompat OooO0o() {
            return this.OooO0OO;
        }

        @InterfaceC3522oOO0o0oo
        public int OooO0o0() {
            return this.OooO0o0;
        }

        @InterfaceC0711Ka
        @SuppressLint({"InvalidNullConversion"})
        public PendingIntent OooO0oO() {
            return this.OooO00o;
        }

        @InterfaceC0711Ka
        public String OooO0oo() {
            return this.OooO0oO;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooOO0(int i) {
            this.OooO0o = i;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOO */
    public static class OooOOOO extends AbstractC5110OooOoO0 {
        public static final String OooOOOO = "androidx.core.app.NotificationCompat$CallStyle";
        public static final int OooOOOo = 0;
        public static final int OooOOo = 2;
        public static final int OooOOo0 = 1;
        public static final int OooOOoo = 3;
        public static final String OooOo00 = "key_action_priority";
        public PendingIntent OooO;
        public C1167Xf OooO0o;
        public int OooO0o0;
        public PendingIntent OooO0oO;
        public PendingIntent OooO0oo;
        public boolean OooOO0;
        public Integer OooOO0O;
        public Integer OooOO0o;
        public CharSequence OooOOO;
        public IconCompat OooOOO0;

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOO$OooO00o */
        @InterfaceC1300am(20)
        public static class OooO00o {
            private OooO00o() {
            }

            public static Notification.Action.Builder OooO00o(Notification.Action.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            public static Notification.Action.Builder OooO0O0(Notification.Action.Builder builder, RemoteInput remoteInput) {
                return builder.addRemoteInput(remoteInput);
            }

            public static Notification.Action OooO0OO(Notification.Action.Builder builder) {
                return builder.build();
            }

            public static Notification.Action.Builder OooO0Oo(int i, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(i, charSequence, pendingIntent);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOO$OooO0O0 */
        @InterfaceC1300am(21)
        public static class OooO0O0 {
            private OooO0O0() {
            }

            public static Notification.Builder OooO00o(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            public static Notification.Builder OooO0O0(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOO$OooO0Oo, reason: case insensitive filesystem */
        @InterfaceC1300am(24)
        public static class C5098OooO0Oo {
            private C5098OooO0Oo() {
            }

            public static Notification.Action.Builder OooO00o(Notification.Action.Builder builder, boolean z) {
                return builder.setAllowGeneratedReplies(z);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOO$OooO0o */
        @InterfaceC1300am(31)
        public static class OooO0o {
            private OooO0o() {
            }

            public static Notification.CallStyle OooO(Notification.CallStyle callStyle, @InterfaceC0711Ka CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }

            public static Notification.CallStyle OooO00o(@InterfaceC1485da Person person, @InterfaceC1485da PendingIntent pendingIntent, @InterfaceC1485da PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            public static Notification.CallStyle OooO0O0(@InterfaceC1485da Person person, @InterfaceC1485da PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            public static Notification.CallStyle OooO0OO(@InterfaceC1485da Person person, @InterfaceC1485da PendingIntent pendingIntent, @InterfaceC1485da PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            public static Notification.CallStyle OooO0Oo(Notification.CallStyle callStyle, @InterfaceC3158oO0000O int i) {
                return callStyle.setAnswerButtonColorHint(i);
            }

            public static Notification.CallStyle OooO0o(Notification.CallStyle callStyle, @InterfaceC3158oO0000O int i) {
                return callStyle.setDeclineButtonColorHint(i);
            }

            public static Notification.Action.Builder OooO0o0(Notification.Action.Builder builder, boolean z) {
                return builder.setAuthenticationRequired(z);
            }

            public static Notification.CallStyle OooO0oO(Notification.CallStyle callStyle, boolean z) {
                return callStyle.setIsVideo(z);
            }

            public static Notification.CallStyle OooO0oo(Notification.CallStyle callStyle, @InterfaceC0711Ka Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOO$OooO0oO, reason: case insensitive filesystem */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC5100OooO0oO {
        }

        public OooOOOO() {
        }

        @InterfaceC1485da
        public static OooOOOO OooOoOO(@InterfaceC1485da C1167Xf c1167Xf, @InterfaceC1485da PendingIntent pendingIntent, @InterfaceC1485da PendingIntent pendingIntent2) {
            Objects.requireNonNull(pendingIntent, "declineIntent is required");
            Objects.requireNonNull(pendingIntent2, "answerIntent is required");
            return new OooOOOO(1, c1167Xf, null, pendingIntent, pendingIntent2);
        }

        @InterfaceC1485da
        public static OooOOOO OooOoo(@InterfaceC1485da C1167Xf c1167Xf, @InterfaceC1485da PendingIntent pendingIntent, @InterfaceC1485da PendingIntent pendingIntent2) {
            Objects.requireNonNull(pendingIntent, "hangUpIntent is required");
            Objects.requireNonNull(pendingIntent2, "answerIntent is required");
            return new OooOOOO(3, c1167Xf, pendingIntent, null, pendingIntent2);
        }

        @InterfaceC1485da
        public static OooOOOO OooOoo0(@InterfaceC1485da C1167Xf c1167Xf, @InterfaceC1485da PendingIntent pendingIntent) {
            Objects.requireNonNull(pendingIntent, "hangUpIntent is required");
            return new OooOOOO(2, c1167Xf, pendingIntent, null, null);
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO00o(@InterfaceC1485da Bundle bundle) {
            String str;
            Parcelable parcelableOooOooo;
            String str2;
            Parcelable parcelableOooOOO0;
            super.OooO00o(bundle);
            bundle.putInt(C5090ra.ooOO, this.OooO0o0);
            bundle.putBoolean(C5090ra.o00O0O, this.OooOO0);
            C1167Xf c1167Xf = this.OooO0o;
            if (c1167Xf != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    parcelableOooOOO0 = C5099OooO0o0.OooO0O0(c1167Xf.OooOO0O());
                    str2 = C5090ra.o00Oo0;
                } else {
                    str2 = C5090ra.o00Ooo;
                    parcelableOooOOO0 = c1167Xf.OooOOO0();
                }
                bundle.putParcelable(str2, parcelableOooOOO0);
            }
            IconCompat iconCompat = this.OooOOO0;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    parcelableOooOooo = OooO0OO.OooO00o(iconCompat.Oooo00O(this.OooO00o.OooO00o));
                    str = C5090ra.o00o0O;
                } else {
                    str = C5090ra.o00ooo;
                    parcelableOooOooo = iconCompat.OooOooo();
                }
                bundle.putParcelable(str, parcelableOooOooo);
            }
            bundle.putCharSequence(C5090ra.oo000o, this.OooOOO);
            bundle.putParcelable(C5090ra.o00oO0o, this.OooO0oO);
            bundle.putParcelable(C5090ra.o00oO0O, this.OooO0oo);
            bundle.putParcelable(C5090ra.o0ooOO0, this.OooO);
            Integer num = this.OooOO0O;
            if (num != null) {
                bundle.putInt(C5090ra.o0ooOOo, num.intValue());
            }
            Integer num2 = this.OooOO0o;
            if (num2 != null) {
                bundle.putInt(C5090ra.o0ooOoO, num2.intValue());
            }
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0O0(InterfaceC2126ma interfaceC2126ma) {
            int i = Build.VERSION.SDK_INT;
            CharSequence charSequenceOooOooo = null;
            callStyleOooO00o = null;
            Notification.CallStyle callStyleOooO00o = null;
            charSequenceOooOooo = null;
            if (i < 31) {
                Notification.Builder builderOooO00o = interfaceC2126ma.OooO00o();
                C1167Xf c1167Xf = this.OooO0o;
                builderOooO00o.setContentTitle(c1167Xf != null ? c1167Xf.OooO0o() : null);
                Bundle bundle = this.OooO00o.OooOooo;
                if (bundle != null && bundle.containsKey(C5090ra.OooOooO)) {
                    charSequenceOooOooo = this.OooO00o.OooOooo.getCharSequence(C5090ra.OooOooO);
                }
                if (charSequenceOooOooo == null) {
                    charSequenceOooOooo = OooOooo();
                }
                builderOooO00o.setContentText(charSequenceOooOooo);
                C1167Xf c1167Xf2 = this.OooO0o;
                if (c1167Xf2 != null) {
                    if (i >= 23 && c1167Xf2.OooO0Oo() != null) {
                        OooO0OO.OooO0OO(builderOooO00o, this.OooO0o.OooO0Oo().Oooo00O(this.OooO00o.OooO00o));
                    }
                    if (i >= 28) {
                        C5099OooO0o0.OooO00o(builderOooO00o, this.OooO0o.OooOO0O());
                    } else {
                        OooO0O0.OooO00o(builderOooO00o, this.OooO0o.OooO0oO());
                    }
                }
                OooO0O0.OooO0O0(builderOooO00o, C5090ra.o000000O);
                return;
            }
            int i2 = this.OooO0o0;
            if (i2 == 1) {
                callStyleOooO00o = OooO0o.OooO00o(this.OooO0o.OooOO0O(), this.OooO0oo, this.OooO0oO);
            } else if (i2 == 2) {
                callStyleOooO00o = OooO0o.OooO0O0(this.OooO0o.OooOO0O(), this.OooO);
            } else if (i2 == 3) {
                callStyleOooO00o = OooO0o.OooO0OO(this.OooO0o.OooOO0O(), this.OooO, this.OooO0oO);
            } else if (Log.isLoggable(C5090ra.OooO00o, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unrecognized call type in CallStyle: ");
                sb.append(String.valueOf(this.OooO0o0));
            }
            if (callStyleOooO00o != null) {
                callStyleOooO00o.setBuilder(interfaceC2126ma.OooO00o());
                Integer num = this.OooOO0O;
                if (num != null) {
                    OooO0o.OooO0Oo(callStyleOooO00o, num.intValue());
                }
                Integer num2 = this.OooOO0o;
                if (num2 != null) {
                    OooO0o.OooO0o(callStyleOooO00o, num2.intValue());
                }
                OooO0o.OooO(callStyleOooO00o, this.OooOOO);
                IconCompat iconCompat = this.OooOOO0;
                if (iconCompat != null) {
                    OooO0o.OooO0oo(callStyleOooO00o, iconCompat.Oooo00O(this.OooO00o.OooO00o));
                }
                OooO0o.OooO0oO(callStyleOooO00o, this.OooOO0);
            }
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public boolean OooOOo() {
            return true;
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1485da
        public String OooOo00() {
            return OooOOOO;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x005c  */
        /* JADX WARN: Code duplicated, block: B:19:0x0064  */
        /* JADX WARN: Code duplicated, block: B:22:0x009c  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:26:0x00b0  */
        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooOoO0(@InterfaceC1485da Bundle bundle) {
            C1167Xf c1167XfOooO0O0;
            IconCompat iconCompatOooO0o0;
            Integer numValueOf;
            super.OooOoO0(bundle);
            this.OooO0o0 = bundle.getInt(C5090ra.ooOO);
            this.OooOO0 = bundle.getBoolean(C5090ra.o00O0O);
            int i = Build.VERSION.SDK_INT;
            if (i < 28 || !bundle.containsKey(C5090ra.o00Oo0)) {
                if (bundle.containsKey(C5090ra.o00Ooo)) {
                    c1167XfOooO0O0 = C1167Xf.OooO0O0(bundle.getBundle(C5090ra.o00Ooo));
                }
                if (i >= 23 || !bundle.containsKey(C5090ra.o00o0O)) {
                    if (bundle.containsKey(C5090ra.o00ooo)) {
                        iconCompatOooO0o0 = IconCompat.OooO0o0(bundle.getBundle(C5090ra.o00ooo));
                    }
                    this.OooOOO = bundle.getCharSequence(C5090ra.oo000o);
                    this.OooO0oO = (PendingIntent) bundle.getParcelable(C5090ra.o00oO0o);
                    this.OooO0oo = (PendingIntent) bundle.getParcelable(C5090ra.o00oO0O);
                    this.OooO = (PendingIntent) bundle.getParcelable(C5090ra.o0ooOO0);
                    if (bundle.containsKey(C5090ra.o0ooOOo)) {
                        numValueOf = Integer.valueOf(bundle.getInt(C5090ra.o0ooOOo));
                    } else {
                        numValueOf = null;
                    }
                    this.OooOO0O = numValueOf;
                    this.OooOO0o = bundle.containsKey(C5090ra.o0ooOoO) ? Integer.valueOf(bundle.getInt(C5090ra.o0ooOoO)) : null;
                }
                iconCompatOooO0o0 = IconCompat.OooO0oO(C5233ta.OooO00o(bundle.getParcelable(C5090ra.o00o0O)));
                this.OooOOO0 = iconCompatOooO0o0;
                this.OooOOO = bundle.getCharSequence(C5090ra.oo000o);
                this.OooO0oO = (PendingIntent) bundle.getParcelable(C5090ra.o00oO0o);
                this.OooO0oo = (PendingIntent) bundle.getParcelable(C5090ra.o00oO0O);
                this.OooO = (PendingIntent) bundle.getParcelable(C5090ra.o0ooOO0);
                if (bundle.containsKey(C5090ra.o0ooOOo)) {
                    numValueOf = Integer.valueOf(bundle.getInt(C5090ra.o0ooOOo));
                } else {
                    numValueOf = null;
                }
                this.OooOO0O = numValueOf;
                this.OooOO0o = bundle.containsKey(C5090ra.o0ooOoO) ? Integer.valueOf(bundle.getInt(C5090ra.o0ooOoO)) : null;
            }
            c1167XfOooO0O0 = C1167Xf.OooO00o(C5029qa.OooO00o(bundle.getParcelable(C5090ra.o00Oo0)));
            this.OooO0o = c1167XfOooO0O0;
            if (i >= 23) {
                if (bundle.containsKey(C5090ra.o00ooo)) {
                    iconCompatOooO0o0 = IconCompat.OooO0o0(bundle.getBundle(C5090ra.o00ooo));
                    this.OooOOO0 = iconCompatOooO0o0;
                }
            } else if (bundle.containsKey(C5090ra.o00ooo)) {
                iconCompatOooO0o0 = IconCompat.OooO0o0(bundle.getBundle(C5090ra.o00ooo));
                this.OooOOO0 = iconCompatOooO0o0;
            }
            this.OooOOO = bundle.getCharSequence(C5090ra.oo000o);
            this.OooO0oO = (PendingIntent) bundle.getParcelable(C5090ra.o00oO0o);
            this.OooO0oo = (PendingIntent) bundle.getParcelable(C5090ra.o00oO0O);
            this.OooO = (PendingIntent) bundle.getParcelable(C5090ra.o0ooOO0);
            if (bundle.containsKey(C5090ra.o0ooOOo)) {
                numValueOf = Integer.valueOf(bundle.getInt(C5090ra.o0ooOOo));
            } else {
                numValueOf = null;
            }
            this.OooOO0O = numValueOf;
            this.OooOO0o = bundle.containsKey(C5090ra.o0ooOoO) ? Integer.valueOf(bundle.getInt(C5090ra.o0ooOoO)) : null;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1300am(20)
        @InterfaceC1485da
        public ArrayList<OooO0O0> OooOooO() {
            OooO0O0 oooO0O0Oooo0 = Oooo0();
            OooO0O0 oooO0O0Oooo00o = Oooo00o();
            ArrayList<OooO0O0> arrayList = new ArrayList<>(3);
            arrayList.add(oooO0O0Oooo0);
            ArrayList<OooO0O0> arrayList2 = this.OooO00o.OooO0O0;
            int i = 2;
            if (arrayList2 != null) {
                for (OooO0O0 oooO0O0 : arrayList2) {
                    if (oooO0O0.OooOO0o()) {
                        arrayList.add(oooO0O0);
                    } else if (!Oooo000(oooO0O0) && i > 1) {
                        arrayList.add(oooO0O0);
                        i--;
                    }
                    if (oooO0O0Oooo00o != null && i == 1) {
                        arrayList.add(oooO0O0Oooo00o);
                        i--;
                    }
                }
            }
            if (oooO0O0Oooo00o != null && i >= 1) {
                arrayList.add(oooO0O0Oooo00o);
            }
            return arrayList;
        }

        @InterfaceC0711Ka
        public final String OooOooo() {
            Resources resources;
            int i;
            int i2 = this.OooO0o0;
            if (i2 == 1) {
                resources = this.OooO00o.OooO00o.getResources();
                i = C4024ok.C4028OooO0oo.OooO0o0;
            } else if (i2 == 2) {
                resources = this.OooO00o.OooO00o.getResources();
                i = C4024ok.C4028OooO0oo.OooO0o;
            } else {
                if (i2 != 3) {
                    return null;
                }
                resources = this.OooO00o.OooO00o.getResources();
                i = C4024ok.C4028OooO0oo.OooO0oO;
            }
            return resources.getString(i);
        }

        @InterfaceC1300am(20)
        @InterfaceC1485da
        public final OooO0O0 Oooo0() {
            int i;
            Integer num;
            int i2;
            int i3 = C4024ok.C4025OooO0Oo.OooO0o0;
            PendingIntent pendingIntent = this.OooO0oo;
            if (pendingIntent == null) {
                i = C4024ok.C4028OooO0oo.OooO0Oo;
                num = this.OooOO0o;
                i2 = C4024ok.OooO0O0.OooO0Oo;
                pendingIntent = this.OooO;
            } else {
                i = C4024ok.C4028OooO0oo.OooO0OO;
                num = this.OooOO0o;
                i2 = C4024ok.OooO0O0.OooO0Oo;
            }
            return Oooo00O(i3, i, num, i2, pendingIntent);
        }

        public final boolean Oooo000(OooO0O0 oooO0O0) {
            return oooO0O0 != null && oooO0O0.OooO0Oo().getBoolean(OooOo00);
        }

        @InterfaceC1300am(20)
        @InterfaceC1485da
        public final OooO0O0 Oooo00O(int i, int i2, Integer num, int i3, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(C3284oO0O0oO.OooO0oO(this.OooO00o.OooO00o, i3));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.OooO00o.OooO00o.getResources().getString(i2));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            OooO0O0 oooO0O0OooO0OO = new OooO0O0.OooO00o(IconCompat.OooOOo0(this.OooO00o.OooO00o, i), spannableStringBuilder, pendingIntent).OooO0OO();
            oooO0O0OooO0OO.OooO0Oo().putBoolean(OooOo00, true);
            return oooO0O0OooO0OO;
        }

        @InterfaceC1300am(20)
        @InterfaceC0711Ka
        public final OooO0O0 Oooo00o() {
            int i = C4024ok.C4025OooO0Oo.OooO0OO;
            int i2 = C4024ok.C4025OooO0Oo.OooO00o;
            PendingIntent pendingIntent = this.OooO0oO;
            if (pendingIntent == null) {
                return null;
            }
            boolean z = this.OooOO0;
            return Oooo00O(z ? i : i2, z ? C4024ok.C4028OooO0oo.OooO0O0 : C4024ok.C4028OooO0oo.OooO00o, this.OooOO0O, C4024ok.OooO0O0.OooO0OO, pendingIntent);
        }

        @InterfaceC1485da
        public OooOOOO Oooo0O0(@InterfaceC3158oO0000O int i) {
            this.OooOO0O = Integer.valueOf(i);
            return this;
        }

        @InterfaceC1485da
        public OooOOOO Oooo0OO(@InterfaceC3158oO0000O int i) {
            this.OooOO0o = Integer.valueOf(i);
            return this;
        }

        @InterfaceC1485da
        public OooOOOO Oooo0o(@InterfaceC0711Ka Bitmap bitmap) {
            this.OooOOO0 = IconCompat.OooOOO0(bitmap);
            return this;
        }

        @InterfaceC1485da
        public OooOOOO Oooo0o0(boolean z) {
            this.OooOO0 = z;
            return this;
        }

        @InterfaceC1300am(23)
        @InterfaceC1485da
        public OooOOOO Oooo0oO(@InterfaceC0711Ka Icon icon) {
            this.OooOOO0 = icon == null ? null : IconCompat.OooO0oO(icon);
            return this;
        }

        @InterfaceC1485da
        public OooOOOO Oooo0oo(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooOOO = charSequence;
            return this;
        }

        public OooOOOO(int i, @InterfaceC1485da C1167Xf c1167Xf, @InterfaceC0711Ka PendingIntent pendingIntent, @InterfaceC0711Ka PendingIntent pendingIntent2, @InterfaceC0711Ka PendingIntent pendingIntent3) {
            if (c1167Xf == null || TextUtils.isEmpty(c1167Xf.OooO0o())) {
                throw new IllegalArgumentException("person must have a non-empty a name");
            }
            this.OooO0o0 = i;
            this.OooO0o = c1167Xf;
            this.OooO0oO = pendingIntent3;
            this.OooO0oo = pendingIntent2;
            this.OooO = pendingIntent;
        }

        public OooOOOO(@InterfaceC0711Ka OooOOO oooOOO) {
            OooOoO(oooOOO);
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOO$OooO0OO */
        @InterfaceC1300am(23)
        public static class OooO0OO {
            private OooO0OO() {
            }

            public static Notification.Action.Builder OooO0O0(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }

            public static void OooO0OO(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }

            public static Parcelable OooO00o(Icon icon) {
                return icon;
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOO$OooO0o0, reason: case insensitive filesystem */
        @InterfaceC1300am(28)
        public static class C5099OooO0o0 {
            private C5099OooO0o0() {
            }

            public static Notification.Builder OooO00o(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            public static Parcelable OooO0O0(Person person) {
                return person;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOo, reason: case insensitive filesystem */
    public static final class C5101OooOOOo implements InterfaceC5102OooOOo {
        public static final String OooO = "author";

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public static final String OooO0Oo = "android.car.EXTENSIONS";
        public static final String OooO0o = "car_conversation";
        public static final String OooO0o0 = "large_icon";
        public static final String OooO0oO = "app_color";

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public static final String OooO0oo = "invisible_actions";
        public static final String OooOO0 = "text";
        public static final String OooOO0O = "messages";
        public static final String OooOO0o = "remote_input";
        public static final String OooOOO = "on_read";
        public static final String OooOOO0 = "on_reply";
        public static final String OooOOOO = "participants";
        public static final String OooOOOo = "timestamp";
        public Bitmap OooO00o;
        public OooO0OO OooO0O0;
        public int OooO0OO;

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOo$OooO0O0 */
        @InterfaceC1300am(29)
        public static class OooO0O0 {
            private OooO0O0() {
            }

            public static int OooO00o(RemoteInput remoteInput) {
                return remoteInput.getEditChoicesBeforeSending();
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOo$OooO0OO */
        @Deprecated
        public static class OooO0OO {
            public final String[] OooO00o;
            public final C5561yl OooO0O0;
            public final PendingIntent OooO0OO;
            public final PendingIntent OooO0Oo;
            public final long OooO0o;
            public final String[] OooO0o0;

            /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOo$OooO0OO$OooO00o */
            public static class OooO00o {
                public final List<String> OooO00o = new ArrayList();
                public final String OooO0O0;
                public C5561yl OooO0OO;
                public PendingIntent OooO0Oo;
                public long OooO0o;
                public PendingIntent OooO0o0;

                public OooO00o(@InterfaceC1485da String str) {
                    this.OooO0O0 = str;
                }

                @InterfaceC1485da
                public OooO00o OooO00o(@InterfaceC0711Ka String str) {
                    if (str != null) {
                        this.OooO00o.add(str);
                    }
                    return this;
                }

                @InterfaceC1485da
                public OooO0OO OooO0O0() {
                    List<String> list = this.OooO00o;
                    return new OooO0OO((String[]) list.toArray(new String[list.size()]), this.OooO0OO, this.OooO0o0, this.OooO0Oo, new String[]{this.OooO0O0}, this.OooO0o);
                }

                @InterfaceC1485da
                public OooO00o OooO0OO(long j) {
                    this.OooO0o = j;
                    return this;
                }

                @InterfaceC1485da
                public OooO00o OooO0Oo(@InterfaceC0711Ka PendingIntent pendingIntent) {
                    this.OooO0Oo = pendingIntent;
                    return this;
                }

                @InterfaceC1485da
                public OooO00o OooO0o0(@InterfaceC0711Ka PendingIntent pendingIntent, @InterfaceC0711Ka C5561yl c5561yl) {
                    this.OooO0OO = c5561yl;
                    this.OooO0o0 = pendingIntent;
                    return this;
                }
            }

            public OooO0OO(@InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka C5561yl c5561yl, @InterfaceC0711Ka PendingIntent pendingIntent, @InterfaceC0711Ka PendingIntent pendingIntent2, @InterfaceC0711Ka String[] strArr2, long j) {
                this.OooO00o = strArr;
                this.OooO0O0 = c5561yl;
                this.OooO0Oo = pendingIntent2;
                this.OooO0OO = pendingIntent;
                this.OooO0o0 = strArr2;
                this.OooO0o = j;
            }

            public long OooO00o() {
                return this.OooO0o;
            }

            @InterfaceC0711Ka
            public String[] OooO0O0() {
                return this.OooO00o;
            }

            @InterfaceC0711Ka
            public String OooO0OO() {
                String[] strArr = this.OooO0o0;
                if (strArr.length > 0) {
                    return strArr[0];
                }
                return null;
            }

            @InterfaceC0711Ka
            public String[] OooO0Oo() {
                return this.OooO0o0;
            }

            @InterfaceC0711Ka
            public C5561yl OooO0o() {
                return this.OooO0O0;
            }

            @InterfaceC0711Ka
            public PendingIntent OooO0o0() {
                return this.OooO0Oo;
            }

            @InterfaceC0711Ka
            public PendingIntent OooO0oO() {
                return this.OooO0OO;
            }
        }

        public C5101OooOOOo() {
            this.OooO0OO = 0;
        }

        @InterfaceC1300am(21)
        public static Bundle OooO0O0(@InterfaceC1485da OooO0OO oooO0OO) {
            Bundle bundle = new Bundle();
            String str = (oooO0OO.OooO0Oo() == null || oooO0OO.OooO0Oo().length <= 1) ? null : oooO0OO.OooO0Oo()[0];
            int length = oooO0OO.OooO0O0().length;
            Parcelable[] parcelableArr = new Parcelable[length];
            for (int i = 0; i < length; i++) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("text", oooO0OO.OooO0O0()[i]);
                bundle2.putString(OooO, str);
                parcelableArr[i] = bundle2;
            }
            bundle.putParcelableArray(OooOO0O, parcelableArr);
            C5561yl c5561ylOooO0o = oooO0OO.OooO0o();
            if (c5561ylOooO0o != null) {
                RemoteInput.Builder builderOooO0Oo = OooO00o.OooO0Oo(c5561ylOooO0o.OooOOOO());
                OooO00o.OooOO0o(builderOooO0Oo, c5561ylOooO0o.OooOOO());
                OooO00o.OooOO0O(builderOooO0Oo, c5561ylOooO0o.OooO0oo());
                OooO00o.OooOO0(builderOooO0Oo, c5561ylOooO0o.OooO0o());
                OooO00o.OooO00o(builderOooO0Oo, c5561ylOooO0o.OooOOO0());
                bundle.putParcelable(OooOO0o, OooO00o.OooO0OO(OooO00o.OooO0O0(builderOooO0Oo)));
            }
            bundle.putParcelable(OooOOO0, oooO0OO.OooO0oO());
            bundle.putParcelable(OooOOO, oooO0OO.OooO0o0());
            bundle.putStringArray(OooOOOO, oooO0OO.OooO0Oo());
            bundle.putLong(OooOOOo, oooO0OO.OooO00o());
            return bundle;
        }

        @InterfaceC1300am(21)
        public static OooO0OO OooO0o(@InterfaceC0711Ka Bundle bundle) {
            String[] strArr;
            if (bundle == null) {
                return null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(OooOO0O);
            if (parcelableArray != null) {
                int length = parcelableArray.length;
                String[] strArr2 = new String[length];
                for (int i = 0; i < length; i++) {
                    Parcelable parcelable = parcelableArray[i];
                    if (parcelable instanceof Bundle) {
                        String string = ((Bundle) parcelable).getString("text");
                        strArr2[i] = string;
                        if (string != null) {
                        }
                    }
                    return null;
                }
                strArr = strArr2;
            } else {
                strArr = null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(OooOOO);
            PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable(OooOOO0);
            RemoteInput remoteInput = (RemoteInput) bundle.getParcelable(OooOO0o);
            String[] stringArray = bundle.getStringArray(OooOOOO);
            if (stringArray == null || stringArray.length != 1) {
                return null;
            }
            return new OooO0OO(strArr, remoteInput != null ? new C5561yl(OooO00o.OooO(remoteInput), OooO00o.OooO0oo(remoteInput), OooO00o.OooO0o(remoteInput), OooO00o.OooO0o0(remoteInput), Build.VERSION.SDK_INT >= 29 ? OooO0O0.OooO00o(remoteInput) : 0, OooO00o.OooO0oO(remoteInput), null) : null, pendingIntent2, pendingIntent, stringArray, bundle.getLong(OooOOOo));
        }

        @InterfaceC1485da
        @Deprecated
        public C5101OooOOOo OooO(@InterfaceC0711Ka OooO0OO oooO0OO) {
            this.OooO0O0 = oooO0OO;
            return this;
        }

        @Override // com.ninja.engine.C5090ra.InterfaceC5102OooOOo
        @InterfaceC1485da
        public OooOOO OooO00o(@InterfaceC1485da OooOOO oooOOO) {
            Bundle bundle = new Bundle();
            Bitmap bitmap = this.OooO00o;
            if (bitmap != null) {
                bundle.putParcelable(OooO0o0, bitmap);
            }
            int i = this.OooO0OO;
            if (i != 0) {
                bundle.putInt(OooO0oO, i);
            }
            OooO0OO oooO0OO = this.OooO0O0;
            if (oooO0OO != null) {
                bundle.putBundle(OooO0o, OooO0O0(oooO0OO));
            }
            oooOOO.OooOo00().putBundle(OooO0Oo, bundle);
            return oooOOO;
        }

        @InterfaceC3158oO0000O
        public int OooO0OO() {
            return this.OooO0OO;
        }

        @InterfaceC0711Ka
        public Bitmap OooO0Oo() {
            return this.OooO00o;
        }

        @InterfaceC0711Ka
        @Deprecated
        public OooO0OO OooO0o0() {
            return this.OooO0O0;
        }

        @InterfaceC1485da
        public C5101OooOOOo OooO0oO(@InterfaceC3158oO0000O int i) {
            this.OooO0OO = i;
            return this;
        }

        @InterfaceC1485da
        public C5101OooOOOo OooO0oo(@InterfaceC0711Ka Bitmap bitmap) {
            this.OooO00o = bitmap;
            return this;
        }

        public C5101OooOOOo(@InterfaceC1485da Notification notification) {
            this.OooO0OO = 0;
            Bundle bundle = C5090ra.OooOOO(notification) == null ? null : C5090ra.OooOOO(notification).getBundle(OooO0Oo);
            if (bundle != null) {
                this.OooO00o = (Bitmap) bundle.getParcelable(OooO0o0);
                this.OooO0OO = bundle.getInt(OooO0oO, 0);
                this.OooO0O0 = OooO0o(bundle.getBundle(OooO0o));
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOOo$OooO00o */
        @InterfaceC1300am(20)
        public static class OooO00o {
            private OooO00o() {
            }

            public static String OooO(RemoteInput remoteInput) {
                return remoteInput.getResultKey();
            }

            public static RemoteInput.Builder OooO00o(RemoteInput.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            public static RemoteInput OooO0O0(RemoteInput.Builder builder) {
                return builder.build();
            }

            public static RemoteInput.Builder OooO0Oo(String str) {
                return new RemoteInput.Builder(str);
            }

            public static CharSequence[] OooO0o(RemoteInput remoteInput) {
                return remoteInput.getChoices();
            }

            public static boolean OooO0o0(RemoteInput remoteInput) {
                return remoteInput.getAllowFreeFormInput();
            }

            public static Bundle OooO0oO(RemoteInput remoteInput) {
                return remoteInput.getExtras();
            }

            public static CharSequence OooO0oo(RemoteInput remoteInput) {
                return remoteInput.getLabel();
            }

            public static RemoteInput.Builder OooOO0(RemoteInput.Builder builder, boolean z) {
                return builder.setAllowFreeFormInput(z);
            }

            public static RemoteInput.Builder OooOO0O(RemoteInput.Builder builder, CharSequence[] charSequenceArr) {
                return builder.setChoices(charSequenceArr);
            }

            public static RemoteInput.Builder OooOO0o(RemoteInput.Builder builder, CharSequence charSequence) {
                return builder.setLabel(charSequence);
            }

            public static Parcelable OooO0OO(RemoteInput remoteInput) {
                return remoteInput;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOo, reason: case insensitive filesystem */
    public interface InterfaceC5102OooOOo {
        @InterfaceC1485da
        OooOOO OooO00o(@InterfaceC1485da OooOOO oooOOO);
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOo0, reason: case insensitive filesystem */
    public static class C5103OooOOo0 extends AbstractC5110OooOoO0 {
        public static final int OooO0o = 3;
        public static final String OooO0o0 = "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOo0$OooO00o */
        @InterfaceC1300am(24)
        public static class OooO00o {
            private OooO00o() {
            }

            public static Notification.Style OooO00o() {
                return new Notification.DecoratedCustomViewStyle();
            }
        }

        public static List<OooO0O0> OooOoo(List<OooO0O0> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (OooO0O0 oooO0O0 : list) {
                if (!oooO0O0.OooOO0o()) {
                    arrayList.add(oooO0O0);
                }
            }
            return arrayList;
        }

        @InterfaceC1300am(24)
        @InterfaceC1485da
        public static List<CharSequence> OooOooO(@InterfaceC1485da Context context, @InterfaceC1485da Notification notification) {
            if (!C5359va.OooO00o().getName().equals(notification.extras.getString(C5090ra.OoooOo0))) {
                return Collections.emptyList();
            }
            RemoteViews remoteViews = notification.contentView;
            if (remoteViews == null && notification.bigContentView == null && notification.headsUpContentView == null) {
                return Collections.emptyList();
            }
            RemoteViews remoteViews2 = notification.bigContentView;
            if (remoteViews2 != null) {
                remoteViews = remoteViews2;
            } else if (remoteViews == null) {
                remoteViews = notification.headsUpContentView;
            }
            String str = remoteViews.getPackage();
            try {
                Context contextCreatePackageContext = context.createPackageContext(str, 0);
                contextCreatePackageContext.setTheme(context.getPackageManager().getApplicationInfo(str, 0).theme);
                View viewApply = remoteViews.apply(contextCreatePackageContext, null);
                ArrayList arrayList = new ArrayList();
                OooOooo(viewApply, arrayList);
                return arrayList;
            } catch (PackageManager.NameNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        public static void OooOooo(View view, ArrayList<CharSequence> arrayList) {
            CharSequence text;
            if (!(view instanceof ViewGroup)) {
                return;
            }
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    return;
                }
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof TextView) && (text = ((TextView) childAt).getText()) != null && text.length() > 0) {
                    arrayList.add(text);
                }
                if (childAt instanceof ViewGroup) {
                    OooOooo(childAt, arrayList);
                }
                i++;
            }
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0O0(InterfaceC2126ma interfaceC2126ma) {
            if (Build.VERSION.SDK_INT >= 24) {
                interfaceC2126ma.OooO00o().setStyle(OooO00o.OooO00o());
            }
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public boolean OooOOo() {
            return true;
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public RemoteViews OooOo(InterfaceC2126ma interfaceC2126ma) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsOooOo0o = this.OooO00o.OooOo0o();
            RemoteViews remoteViewsOooOOoo = remoteViewsOooOo0o != null ? remoteViewsOooOo0o : this.OooO00o.OooOOoo();
            if (remoteViewsOooOo0o == null) {
                return null;
            }
            return OooOoOO(remoteViewsOooOOoo, true);
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1485da
        public String OooOo00() {
            return OooO0o0;
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public RemoteViews OooOo0O(InterfaceC2126ma interfaceC2126ma) {
            if (Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViewsOooOOOo = this.OooO00o.OooOOOo();
            if (remoteViewsOooOOOo == null) {
                remoteViewsOooOOOo = this.OooO00o.OooOOoo();
            }
            if (remoteViewsOooOOOo == null) {
                return null;
            }
            return OooOoOO(remoteViewsOooOOOo, true);
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public RemoteViews OooOo0o(InterfaceC2126ma interfaceC2126ma) {
            if (Build.VERSION.SDK_INT < 24 && this.OooO00o.OooOOoo() != null) {
                return OooOoOO(this.OooO00o.OooOOoo(), false);
            }
            return null;
        }

        public final RemoteViews OooOoOO(RemoteViews remoteViews, boolean z) {
            int iMin;
            int i = 0;
            RemoteViews remoteViewsOooO0OO = OooO0OO(true, C4024ok.C4027OooO0oO.OooO0o, false);
            remoteViewsOooO0OO.removeAllViews(C4024ok.C4026OooO0o0.Oooo0o0);
            List<OooO0O0> listOooOoo = OooOoo(this.OooO00o.OooO0O0);
            if (!z || listOooOoo == null || (iMin = Math.min(listOooOoo.size(), 3)) <= 0) {
                i = 8;
            } else {
                for (int i2 = 0; i2 < iMin; i2++) {
                    remoteViewsOooO0OO.addView(C4024ok.C4026OooO0o0.Oooo0o0, OooOoo0(listOooOoo.get(i2)));
                }
            }
            remoteViewsOooO0OO.setViewVisibility(C4024ok.C4026OooO0o0.Oooo0o0, i);
            remoteViewsOooO0OO.setViewVisibility(C4024ok.C4026OooO0o0.Oooo0, i);
            OooO0o0(remoteViewsOooO0OO, remoteViews);
            return remoteViewsOooO0OO;
        }

        public final RemoteViews OooOoo0(OooO0O0 oooO0O0) {
            boolean z = oooO0O0.OooOO0O == null;
            RemoteViews remoteViews = new RemoteViews(this.OooO00o.OooO00o.getPackageName(), z ? C4024ok.C4027OooO0oO.OooO0o0 : C4024ok.C4027OooO0oO.OooO0Oo);
            IconCompat iconCompatOooO0o = oooO0O0.OooO0o();
            if (iconCompatOooO0o != null) {
                remoteViews.setImageViewBitmap(C4024ok.C4026OooO0o0.Oooo0O0, OooOOOO(iconCompatOooO0o, C4024ok.OooO0O0.OooO0o0));
            }
            remoteViews.setTextViewText(C4024ok.C4026OooO0o0.Oooo0OO, oooO0O0.OooOO0);
            if (!z) {
                remoteViews.setOnClickPendingIntent(C4024ok.C4026OooO0o0.Oooo00o, oooO0O0.OooOO0O);
            }
            remoteViews.setContentDescription(C4024ok.C4026OooO0o0.Oooo00o, oooO0O0.OooOO0);
            return remoteViews;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOOoo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC5104OooOOoo {
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOo {
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo0, reason: case insensitive filesystem */
    public static class C5105OooOo0 extends AbstractC5110OooOoO0 {
        public static final String OooOO0 = "androidx.core.app.NotificationCompat$MessagingStyle";
        public static final int OooOO0O = 25;

        @InterfaceC0711Ka
        public Boolean OooO;
        public C1167Xf OooO0oO;

        @InterfaceC0711Ka
        public CharSequence OooO0oo;
        public final List<C5106OooO0Oo> OooO0o0 = new ArrayList();
        public final List<C5106OooO0Oo> OooO0o = new ArrayList();

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo0$OooO00o */
        @InterfaceC1300am(24)
        public static class OooO00o {
            private OooO00o() {
            }

            public static Notification.MessagingStyle OooO00o(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            public static Notification.MessagingStyle OooO0O0(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            public static Notification.MessagingStyle OooO0OO(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo0$OooO0O0 */
        @InterfaceC1300am(26)
        public static class OooO0O0 {
            private OooO0O0() {
            }

            public static Notification.MessagingStyle OooO00o(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo0$OooO0OO */
        @InterfaceC1300am(28)
        public static class OooO0OO {
            private OooO0OO() {
            }

            public static Notification.MessagingStyle OooO00o(Person person) {
                return new Notification.MessagingStyle(person);
            }

            public static Notification.MessagingStyle OooO0O0(Notification.MessagingStyle messagingStyle, boolean z) {
                return messagingStyle.setGroupConversation(z);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo0$OooO0Oo, reason: case insensitive filesystem */
        public static final class C5106OooO0Oo {
            public static final String OooO = "sender";
            public static final String OooO0oO = "text";
            public static final String OooO0oo = "time";
            public static final String OooOO0 = "type";
            public static final String OooOO0O = "uri";
            public static final String OooOO0o = "extras";
            public static final String OooOOO = "sender_person";
            public static final String OooOOO0 = "person";
            public final CharSequence OooO00o;
            public final long OooO0O0;

            @InterfaceC0711Ka
            public final C1167Xf OooO0OO;
            public Bundle OooO0Oo;

            @InterfaceC0711Ka
            public Uri OooO0o;

            @InterfaceC0711Ka
            public String OooO0o0;

            /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo0$OooO0Oo$OooO00o */
            @InterfaceC1300am(24)
            public static class OooO00o {
                private OooO00o() {
                }

                public static Notification.MessagingStyle.Message OooO00o(CharSequence charSequence, long j, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j, charSequence2);
                }

                public static Notification.MessagingStyle.Message OooO0O0(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            public C5106OooO0Oo(@InterfaceC0711Ka CharSequence charSequence, long j, @InterfaceC0711Ka C1167Xf c1167Xf) {
                this.OooO0Oo = new Bundle();
                this.OooO00o = charSequence;
                this.OooO0O0 = j;
                this.OooO0OO = c1167Xf;
            }

            @InterfaceC1485da
            public static Bundle[] OooO00o(@InterfaceC1485da List<C5106OooO0Oo> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bundleArr[i] = list.get(i).OooOOO0();
                }
                return bundleArr;
            }

            @InterfaceC1485da
            public static List<C5106OooO0Oo> OooO0o(@InterfaceC1485da Parcelable[] parcelableArr) {
                C5106OooO0Oo c5106OooO0OoOooO0o0;
                ArrayList arrayList = new ArrayList(parcelableArr.length);
                for (Parcelable parcelable : parcelableArr) {
                    if ((parcelable instanceof Bundle) && (c5106OooO0OoOooO0o0 = OooO0o0((Bundle) parcelable)) != null) {
                        arrayList.add(c5106OooO0OoOooO0o0);
                    }
                }
                return arrayList;
            }

            @InterfaceC0711Ka
            public static C5106OooO0Oo OooO0o0(@InterfaceC1485da Bundle bundle) {
                C1167Xf c1167XfOooO00o;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey(OooOOO0)) {
                            c1167XfOooO00o = C1167Xf.OooO0O0(bundle.getBundle(OooOOO0));
                        } else if (!bundle.containsKey(OooOOO) || Build.VERSION.SDK_INT < 28) {
                            c1167XfOooO00o = bundle.containsKey(OooO) ? new C1167Xf.OooO0OO().OooO0o(bundle.getCharSequence(OooO)).OooO00o() : null;
                        } else {
                            c1167XfOooO00o = C1167Xf.OooO00o(C5029qa.OooO00o(bundle.getParcelable(OooOOO)));
                        }
                        C5106OooO0Oo c5106OooO0Oo = new C5106OooO0Oo(bundle.getCharSequence("text"), bundle.getLong("time"), c1167XfOooO00o);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            c5106OooO0Oo.OooOO0O(bundle.getString("type"), (Uri) bundle.getParcelable("uri"));
                        }
                        if (bundle.containsKey("extras")) {
                            c5106OooO0Oo.OooO0Oo().putAll(bundle.getBundle("extras"));
                        }
                        return c5106OooO0Oo;
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            @InterfaceC0711Ka
            public CharSequence OooO() {
                return this.OooO00o;
            }

            @InterfaceC0711Ka
            public String OooO0O0() {
                return this.OooO0o0;
            }

            @InterfaceC0711Ka
            public Uri OooO0OO() {
                return this.OooO0o;
            }

            @InterfaceC1485da
            public Bundle OooO0Oo() {
                return this.OooO0Oo;
            }

            @InterfaceC0711Ka
            public C1167Xf OooO0oO() {
                return this.OooO0OO;
            }

            @InterfaceC0711Ka
            @Deprecated
            public CharSequence OooO0oo() {
                C1167Xf c1167Xf = this.OooO0OO;
                if (c1167Xf == null) {
                    return null;
                }
                return c1167Xf.OooO0o();
            }

            public long OooOO0() {
                return this.OooO0O0;
            }

            @InterfaceC1485da
            public C5106OooO0Oo OooOO0O(@InterfaceC0711Ka String str, @InterfaceC0711Ka Uri uri) {
                this.OooO0o0 = str;
                this.OooO0o = uri;
                return this;
            }

            @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
            @InterfaceC1300am(24)
            @InterfaceC1485da
            public Notification.MessagingStyle.Message OooOO0o() {
                Notification.MessagingStyle.Message messageOooO00o;
                C1167Xf c1167XfOooO0oO = OooO0oO();
                if (Build.VERSION.SDK_INT >= 28) {
                    messageOooO00o = OooO0O0.OooO0O0(OooO(), OooOO0(), c1167XfOooO0oO != null ? c1167XfOooO0oO.OooOO0O() : null);
                } else {
                    messageOooO00o = OooO00o.OooO00o(OooO(), OooOO0(), c1167XfOooO0oO != null ? c1167XfOooO0oO.OooO0o() : null);
                }
                if (OooO0O0() != null) {
                    OooO00o.OooO0O0(messageOooO00o, OooO0O0(), OooO0OO());
                }
                return messageOooO00o;
            }

            @InterfaceC1485da
            public final Bundle OooOOO0() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.OooO00o;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.OooO0O0);
                C1167Xf c1167Xf = this.OooO0OO;
                if (c1167Xf != null) {
                    bundle.putCharSequence(OooO, c1167Xf.OooO0o());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable(OooOOO, OooO0O0.OooO00o(this.OooO0OO.OooOO0O()));
                    } else {
                        bundle.putBundle(OooOOO0, this.OooO0OO.OooOOO0());
                    }
                }
                String str = this.OooO0o0;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.OooO0o;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.OooO0Oo;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            @Deprecated
            public C5106OooO0Oo(@InterfaceC0711Ka CharSequence charSequence, long j, @InterfaceC0711Ka CharSequence charSequence2) {
                this(charSequence, j, new C1167Xf.OooO0OO().OooO0o(charSequence2).OooO00o());
            }

            /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo0$OooO0Oo$OooO0O0 */
            @InterfaceC1300am(28)
            public static class OooO0O0 {
                private OooO0O0() {
                }

                public static Notification.MessagingStyle.Message OooO0O0(CharSequence charSequence, long j, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j, person);
                }

                public static Parcelable OooO00o(Person person) {
                    return person;
                }
            }
        }

        public C5105OooOo0() {
        }

        @InterfaceC0711Ka
        public static C5105OooOo0 OooOooo(@InterfaceC1485da Notification notification) {
            AbstractC5110OooOoO0 abstractC5110OooOoO0OooOOoo = AbstractC5110OooOoO0.OooOOoo(notification);
            if (abstractC5110OooOoO0OooOOoo instanceof C5105OooOo0) {
                return (C5105OooOo0) abstractC5110OooOoO0OooOOoo;
            }
            return null;
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        public void OooO00o(@InterfaceC1485da Bundle bundle) {
            super.OooO00o(bundle);
            bundle.putCharSequence(C5090ra.OooooOo, this.OooO0oO.OooO0o());
            bundle.putBundle(C5090ra.Oooooo0, this.OooO0oO.OooOOO0());
            bundle.putCharSequence(C5090ra.o0OOO0o, this.OooO0oo);
            if (this.OooO0oo != null && this.OooO.booleanValue()) {
                bundle.putCharSequence(C5090ra.Oooooo, this.OooO0oo);
            }
            if (!this.OooO0o0.isEmpty()) {
                bundle.putParcelableArray(C5090ra.OoooooO, C5106OooO0Oo.OooO00o(this.OooO0o0));
            }
            if (!this.OooO0o.isEmpty()) {
                bundle.putParcelableArray(C5090ra.Ooooooo, C5106OooO0Oo.OooO00o(this.OooO0o));
            }
            Boolean bool = this.OooO;
            if (bool != null) {
                bundle.putBoolean(C5090ra.o0OoOo0, bool.booleanValue());
            }
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:41:0x00de  */
        /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:52:0x0103  */
        /* JADX WARN: Code duplicated, block: B:54:0x010d  */
        /* JADX WARN: Code duplicated, block: B:55:0x0112  */
        /* JADX WARN: Code duplicated, block: B:58:0x011f  */
        /* JADX WARN: Code duplicated, block: B:66:0x0124 A[SYNTHETIC] */
        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0O0(InterfaceC2126ma interfaceC2126ma) {
            Notification.Builder builderOooO00o;
            CharSequence charSequenceOooO0o;
            SpannableStringBuilder spannableStringBuilder;
            boolean z;
            int size;
            C5106OooO0Oo c5106OooO0Oo;
            CharSequence charSequenceOooO;
            CharSequence charSequenceOooO2;
            OoooO00(Oooo0o());
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                Notification.MessagingStyle messagingStyleOooO00o = i >= 28 ? OooO0OO.OooO00o(this.OooO0oO.OooOO0O()) : OooO00o.OooO0O0(this.OooO0oO.OooO0o());
                Iterator<C5106OooO0Oo> it = this.OooO0o0.iterator();
                while (it.hasNext()) {
                    OooO00o.OooO00o(C5417wa.OooO00o(messagingStyleOooO00o), it.next().OooOO0o());
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    Iterator<C5106OooO0Oo> it2 = this.OooO0o.iterator();
                    while (it2.hasNext()) {
                        OooO0O0.OooO00o(C5417wa.OooO00o(messagingStyleOooO00o), it2.next().OooOO0o());
                    }
                }
                if (this.OooO.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                    OooO00o.OooO0OO(C5417wa.OooO00o(messagingStyleOooO00o), this.OooO0oo);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    OooO0OO.OooO0O0(C5417wa.OooO00o(messagingStyleOooO00o), this.OooO.booleanValue());
                }
                messagingStyleOooO00o.setBuilder(interfaceC2126ma.OooO00o());
                return;
            }
            C5106OooO0Oo c5106OooO0OoOooo000 = Oooo000();
            if (this.OooO0oo == null || !this.OooO.booleanValue()) {
                if (c5106OooO0OoOooo000 != null) {
                    interfaceC2126ma.OooO00o().setContentTitle("");
                    if (c5106OooO0OoOooo000.OooO0oO() != null) {
                        builderOooO00o = interfaceC2126ma.OooO00o();
                        charSequenceOooO0o = c5106OooO0OoOooo000.OooO0oO().OooO0o();
                    }
                }
                if (c5106OooO0OoOooo000 != null) {
                    Notification.Builder builderOooO00o2 = interfaceC2126ma.OooO00o();
                    if (this.OooO0oo != null) {
                        charSequenceOooO2 = Oooo0oo(c5106OooO0OoOooo000);
                    } else {
                        charSequenceOooO2 = c5106OooO0OoOooo000.OooO();
                    }
                    builderOooO00o2.setContentText(charSequenceOooO2);
                }
                spannableStringBuilder = new SpannableStringBuilder();
                if (this.OooO0oo == null || Oooo0o0()) {
                    z = true;
                } else {
                    z = false;
                }
                for (size = this.OooO0o0.size() - 1; size >= 0; size--) {
                    c5106OooO0Oo = this.OooO0o0.get(size);
                    if (z) {
                        charSequenceOooO = Oooo0oo(c5106OooO0Oo);
                    } else {
                        charSequenceOooO = c5106OooO0Oo.OooO();
                    }
                    if (size != this.OooO0o0.size() - 1) {
                        spannableStringBuilder.insert(0, (CharSequence) ShellUtils.COMMAND_LINE_END);
                    }
                    spannableStringBuilder.insert(0, charSequenceOooO);
                }
                new Notification.BigTextStyle(interfaceC2126ma.OooO00o()).setBigContentTitle(null).bigText(spannableStringBuilder);
            }
            builderOooO00o = interfaceC2126ma.OooO00o();
            charSequenceOooO0o = this.OooO0oo;
            builderOooO00o.setContentTitle(charSequenceOooO0o);
            if (c5106OooO0OoOooo000 != null) {
                Notification.Builder builderOooO00o3 = interfaceC2126ma.OooO00o();
                if (this.OooO0oo != null) {
                    charSequenceOooO2 = Oooo0oo(c5106OooO0OoOooo000);
                } else {
                    charSequenceOooO2 = c5106OooO0OoOooo000.OooO();
                }
                builderOooO00o3.setContentText(charSequenceOooO2);
            }
            spannableStringBuilder = new SpannableStringBuilder();
            if (this.OooO0oo == null) {
                z = true;
            } else {
                z = true;
            }
            while (size >= 0) {
                c5106OooO0Oo = this.OooO0o0.get(size);
                if (z) {
                    charSequenceOooO = Oooo0oo(c5106OooO0Oo);
                } else {
                    charSequenceOooO = c5106OooO0Oo.OooO();
                }
                if (size != this.OooO0o0.size() - 1) {
                    spannableStringBuilder.insert(0, (CharSequence) ShellUtils.COMMAND_LINE_END);
                }
                spannableStringBuilder.insert(0, charSequenceOooO);
            }
            new Notification.BigTextStyle(interfaceC2126ma.OooO00o()).setBigContentTitle(null).bigText(spannableStringBuilder);
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0oO(@InterfaceC1485da Bundle bundle) {
            super.OooO0oO(bundle);
            bundle.remove(C5090ra.Oooooo0);
            bundle.remove(C5090ra.OooooOo);
            bundle.remove(C5090ra.Oooooo);
            bundle.remove(C5090ra.o0OOO0o);
            bundle.remove(C5090ra.OoooooO);
            bundle.remove(C5090ra.Ooooooo);
            bundle.remove(C5090ra.o0OoOo0);
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1485da
        public String OooOo00() {
            return OooOO0;
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooOoO0(@InterfaceC1485da Bundle bundle) {
            super.OooOoO0(bundle);
            this.OooO0o0.clear();
            this.OooO0oO = bundle.containsKey(C5090ra.Oooooo0) ? C1167Xf.OooO0O0(bundle.getBundle(C5090ra.Oooooo0)) : new C1167Xf.OooO0OO().OooO0o(bundle.getString(C5090ra.OooooOo)).OooO00o();
            CharSequence charSequence = bundle.getCharSequence(C5090ra.Oooooo);
            this.OooO0oo = charSequence;
            if (charSequence == null) {
                this.OooO0oo = bundle.getCharSequence(C5090ra.o0OOO0o);
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(C5090ra.OoooooO);
            if (parcelableArray != null) {
                this.OooO0o0.addAll(C5106OooO0Oo.OooO0o(parcelableArray));
            }
            Parcelable[] parcelableArray2 = bundle.getParcelableArray(C5090ra.Ooooooo);
            if (parcelableArray2 != null) {
                this.OooO0o.addAll(C5106OooO0Oo.OooO0o(parcelableArray2));
            }
            if (bundle.containsKey(C5090ra.o0OoOo0)) {
                this.OooO = Boolean.valueOf(bundle.getBoolean(C5090ra.o0OoOo0));
            }
        }

        @InterfaceC1485da
        public C5105OooOo0 OooOoOO(@InterfaceC0711Ka C5106OooO0Oo c5106OooO0Oo) {
            if (c5106OooO0Oo != null) {
                this.OooO0o.add(c5106OooO0Oo);
                if (this.OooO0o.size() > 25) {
                    this.OooO0o.remove(0);
                }
            }
            return this;
        }

        @InterfaceC1485da
        public C5105OooOo0 OooOoo(@InterfaceC0711Ka CharSequence charSequence, long j, @InterfaceC0711Ka C1167Xf c1167Xf) {
            OooOoo0(new C5106OooO0Oo(charSequence, j, c1167Xf));
            return this;
        }

        @InterfaceC1485da
        public C5105OooOo0 OooOoo0(@InterfaceC0711Ka C5106OooO0Oo c5106OooO0Oo) {
            if (c5106OooO0Oo != null) {
                this.OooO0o0.add(c5106OooO0Oo);
                if (this.OooO0o0.size() > 25) {
                    this.OooO0o0.remove(0);
                }
            }
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5105OooOo0 OooOooO(@InterfaceC0711Ka CharSequence charSequence, long j, @InterfaceC0711Ka CharSequence charSequence2) {
            this.OooO0o0.add(new C5106OooO0Oo(charSequence, j, new C1167Xf.OooO0OO().OooO0o(charSequence2).OooO00o()));
            if (this.OooO0o0.size() > 25) {
                this.OooO0o0.remove(0);
            }
            return this;
        }

        @InterfaceC1485da
        public C5105OooOo0 Oooo(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0oo = charSequence;
            return this;
        }

        @InterfaceC1485da
        public List<C5106OooO0Oo> Oooo0() {
            return this.OooO0o0;
        }

        @InterfaceC0711Ka
        public final C5106OooO0Oo Oooo000() {
            for (int size = this.OooO0o0.size() - 1; size >= 0; size--) {
                C5106OooO0Oo c5106OooO0Oo = this.OooO0o0.get(size);
                if (c5106OooO0Oo.OooO0oO() != null && !TextUtils.isEmpty(c5106OooO0Oo.OooO0oO().OooO0o())) {
                    return c5106OooO0Oo;
                }
            }
            if (this.OooO0o0.isEmpty()) {
                return null;
            }
            List<C5106OooO0Oo> list = this.OooO0o0;
            return list.get(list.size() - 1);
        }

        @InterfaceC0711Ka
        public CharSequence Oooo00O() {
            return this.OooO0oo;
        }

        @InterfaceC1485da
        public List<C5106OooO0Oo> Oooo00o() {
            return this.OooO0o;
        }

        @InterfaceC1485da
        public C1167Xf Oooo0O0() {
            return this.OooO0oO;
        }

        @InterfaceC0711Ka
        @Deprecated
        public CharSequence Oooo0OO() {
            return this.OooO0oO.OooO0o();
        }

        public boolean Oooo0o() {
            OooOOO oooOOO = this.OooO00o;
            if (oooOOO != null && oooOOO.OooO00o.getApplicationInfo().targetSdkVersion < 28 && this.OooO == null) {
                return this.OooO0oo != null;
            }
            Boolean bool = this.OooO;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public final boolean Oooo0o0() {
            for (int size = this.OooO0o0.size() - 1; size >= 0; size--) {
                C5106OooO0Oo c5106OooO0Oo = this.OooO0o0.get(size);
                if (c5106OooO0Oo.OooO0oO() != null && c5106OooO0Oo.OooO0oO().OooO0o() == null) {
                    return true;
                }
            }
            return false;
        }

        @InterfaceC1485da
        public final TextAppearanceSpan Oooo0oO(int i) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null);
        }

        public final CharSequence Oooo0oo(@InterfaceC1485da C5106OooO0Oo c5106OooO0Oo) {
            o0OOO0O0 o0ooo0o0OooO0OO = o0OOO0O0.OooO0OO();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CharSequence charSequenceOooO0o = c5106OooO0Oo.OooO0oO() == null ? "" : c5106OooO0Oo.OooO0oO().OooO0o();
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceOooO0o);
            int iOooOOo = C1864jG.OooOoO0;
            if (zIsEmpty) {
                charSequenceOooO0o = this.OooO0oO.OooO0o();
                if (this.OooO00o.OooOOo() != 0) {
                    iOooOOo = this.OooO00o.OooOOo();
                }
            }
            CharSequence charSequenceOooOOO0 = o0ooo0o0OooO0OO.OooOOO0(charSequenceOooO0o);
            spannableStringBuilder.append(charSequenceOooOOO0);
            spannableStringBuilder.setSpan(Oooo0oO(iOooOOo), spannableStringBuilder.length() - charSequenceOooOOO0.length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) C4316oo0o0OO0.OooO00o.OooOo0O).append(o0ooo0o0OooO0OO.OooOOO0(c5106OooO0Oo.OooO() != null ? c5106OooO0Oo.OooO() : ""));
            return spannableStringBuilder;
        }

        @InterfaceC1485da
        public C5105OooOo0 OoooO00(boolean z) {
            this.OooO = Boolean.valueOf(z);
            return this;
        }

        public C5105OooOo0(@InterfaceC1485da C1167Xf c1167Xf) {
            if (TextUtils.isEmpty(c1167Xf.OooO0o())) {
                throw new IllegalArgumentException("User's name must not be empty.");
            }
            this.OooO0oO = c1167Xf;
        }

        @Deprecated
        public C5105OooOo0(@InterfaceC1485da CharSequence charSequence) {
            this.OooO0oO = new C1167Xf.OooO0OO().OooO0o(charSequence).OooO00o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo00 */
    public static class OooOo00 extends AbstractC5110OooOoO0 {
        public static final String OooO0o = "androidx.core.app.NotificationCompat$InboxStyle";
        public ArrayList<CharSequence> OooO0o0 = new ArrayList<>();

        public OooOo00() {
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0O0(InterfaceC2126ma interfaceC2126ma) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(interfaceC2126ma.OooO00o()).setBigContentTitle(this.OooO0O0);
            if (this.OooO0Oo) {
                bigContentTitle.setSummaryText(this.OooO0OO);
            }
            Iterator<CharSequence> it = this.OooO0o0.iterator();
            while (it.hasNext()) {
                bigContentTitle.addLine(it.next());
            }
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0oO(@InterfaceC1485da Bundle bundle) {
            super.OooO0oO(bundle);
            bundle.remove(C5090ra.OoooOOo);
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1485da
        public String OooOo00() {
            return OooO0o;
        }

        @Override // com.ninja.engine.C5090ra.AbstractC5110OooOoO0
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooOoO0(@InterfaceC1485da Bundle bundle) {
            super.OooOoO0(bundle);
            this.OooO0o0.clear();
            if (bundle.containsKey(C5090ra.OoooOOo)) {
                Collections.addAll(this.OooO0o0, bundle.getCharSequenceArray(C5090ra.OoooOOo));
            }
        }

        @InterfaceC1485da
        public OooOo00 OooOoOO(@InterfaceC0711Ka CharSequence charSequence) {
            if (charSequence != null) {
                this.OooO0o0.add(OooOOO.OooOoOO(charSequence));
            }
            return this;
        }

        @InterfaceC1485da
        public OooOo00 OooOoo(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0OO = OooOOO.OooOoOO(charSequence);
            this.OooO0Oo = true;
            return this;
        }

        @InterfaceC1485da
        public OooOo00 OooOoo0(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0O0 = OooOOO.OooOoOO(charSequence);
            return this;
        }

        public OooOo00(@InterfaceC0711Ka OooOOO oooOOO) {
            OooOoO(oooOOO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo0O, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC5107OooOo0O {
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOo0o, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC5108OooOo0o {
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOoO, reason: case insensitive filesystem */
    public static final class C5109OooOoO implements InterfaceC5102OooOOo {
        public static final String OooO = "content_intent";
        public static final String OooO0o = "TvExtender";

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public static final String OooO0oO = "android.tv.EXTENSIONS";

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public static final String OooO0oo = "flags";
        public static final String OooOO0 = "delete_intent";
        public static final String OooOO0O = "channel_id";
        public static final String OooOO0o = "suppressShowOverApps";
        public static final int OooOOO0 = 1;
        public int OooO00o;
        public String OooO0O0;
        public PendingIntent OooO0OO;
        public PendingIntent OooO0Oo;
        public boolean OooO0o0;

        public C5109OooOoO() {
            this.OooO00o = 1;
        }

        @InterfaceC1485da
        public C5109OooOoO OooO(@InterfaceC0711Ka PendingIntent pendingIntent) {
            this.OooO0Oo = pendingIntent;
            return this;
        }

        @Override // com.ninja.engine.C5090ra.InterfaceC5102OooOOo
        @InterfaceC1485da
        public OooOOO OooO00o(@InterfaceC1485da OooOOO oooOOO) {
            if (Build.VERSION.SDK_INT < 26) {
                return oooOOO;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("flags", this.OooO00o);
            bundle.putString(OooOO0O, this.OooO0O0);
            bundle.putBoolean(OooOO0o, this.OooO0o0);
            PendingIntent pendingIntent = this.OooO0OO;
            if (pendingIntent != null) {
                bundle.putParcelable(OooO, pendingIntent);
            }
            PendingIntent pendingIntent2 = this.OooO0Oo;
            if (pendingIntent2 != null) {
                bundle.putParcelable(OooOO0, pendingIntent2);
            }
            oooOOO.OooOo00().putBundle(OooO0oO, bundle);
            return oooOOO;
        }

        @InterfaceC0711Ka
        public String OooO0O0() {
            return this.OooO0O0;
        }

        @InterfaceC0711Ka
        public PendingIntent OooO0OO() {
            return this.OooO0OO;
        }

        @InterfaceC0711Ka
        public PendingIntent OooO0Oo() {
            return this.OooO0Oo;
        }

        public boolean OooO0o() {
            return this.OooO0o0;
        }

        public boolean OooO0o0() {
            return (this.OooO00o & 1) != 0;
        }

        @InterfaceC1485da
        public C5109OooOoO OooO0oO(@InterfaceC0711Ka String str) {
            this.OooO0O0 = str;
            return this;
        }

        @InterfaceC1485da
        public C5109OooOoO OooO0oo(@InterfaceC0711Ka PendingIntent pendingIntent) {
            this.OooO0OO = pendingIntent;
            return this;
        }

        @InterfaceC1485da
        public C5109OooOoO OooOO0(boolean z) {
            this.OooO0o0 = z;
            return this;
        }

        public C5109OooOoO(@InterfaceC1485da Notification notification) {
            if (Build.VERSION.SDK_INT < 26) {
                return;
            }
            Bundle bundle = notification.extras;
            Bundle bundle2 = bundle == null ? null : bundle.getBundle(OooO0oO);
            if (bundle2 != null) {
                this.OooO00o = bundle2.getInt("flags");
                this.OooO0O0 = bundle2.getString(OooOO0O);
                this.OooO0o0 = bundle2.getBoolean(OooOO0o);
                this.OooO0OO = (PendingIntent) bundle2.getParcelable(OooO);
                this.OooO0Oo = (PendingIntent) bundle2.getParcelable(OooOO0);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOoOO, reason: case insensitive filesystem */
    public static final class C5111OooOoOO implements InterfaceC5102OooOOo {
        public static final int OooOOOO = -1;

        @Deprecated
        public static final int OooOOOo = 0;

        @Deprecated
        public static final int OooOOo = 2;

        @Deprecated
        public static final int OooOOo0 = 1;

        @Deprecated
        public static final int OooOOoo = 3;
        public static final String OooOo = "android.wearable.EXTENSIONS";

        @Deprecated
        public static final int OooOo0 = 5;

        @Deprecated
        public static final int OooOo00 = 4;

        @Deprecated
        public static final int OooOo0O = 0;

        @Deprecated
        public static final int OooOo0o = -1;
        public static final String OooOoO = "flags";
        public static final String OooOoO0 = "actions";
        public static final String OooOoOO = "displayIntent";
        public static final String OooOoo = "background";
        public static final String OooOoo0 = "pages";
        public static final String OooOooO = "contentIcon";
        public static final String OooOooo = "contentIconGravity";
        public static final int Oooo = 8;
        public static final String Oooo0 = "gravity";
        public static final String Oooo000 = "contentActionIndex";
        public static final String Oooo00O = "customSizePreset";
        public static final String Oooo00o = "customContentHeight";
        public static final String Oooo0O0 = "hintScreenTimeout";
        public static final String Oooo0OO = "dismissalId";
        public static final int Oooo0o = 1;
        public static final String Oooo0o0 = "bridgeTag";
        public static final int Oooo0oO = 2;
        public static final int Oooo0oo = 4;
        public static final int OoooO = 1;
        public static final int OoooO0 = 32;
        public static final int OoooO00 = 16;
        public static final int OoooO0O = 64;
        public static final int OoooOO0 = 8388613;
        public static final int o000oOoO = 80;
        public int OooO;
        public ArrayList<OooO0O0> OooO00o;
        public int OooO0O0;
        public PendingIntent OooO0OO;
        public ArrayList<Notification> OooO0Oo;
        public int OooO0o;
        public Bitmap OooO0o0;
        public int OooO0oO;
        public int OooO0oo;
        public int OooOO0;
        public int OooOO0O;
        public int OooOO0o;
        public String OooOOO;
        public String OooOOO0;

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOoOO$OooO00o */
        @InterfaceC1300am(20)
        public static class OooO00o {
            private OooO00o() {
            }

            public static Notification.Action.Builder OooO00o(Notification.Action.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            public static Notification.Action.Builder OooO0O0(Notification.Action.Builder builder, RemoteInput remoteInput) {
                return builder.addRemoteInput(remoteInput);
            }

            public static Notification.Action OooO0OO(Notification.Action.Builder builder) {
                return builder.build();
            }

            public static Notification.Action.Builder OooO0Oo(int i, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(i, charSequence, pendingIntent);
            }

            public static OooO0O0 OooO0o0(ArrayList<Parcelable> arrayList, int i) {
                return C5090ra.OooO0O0((Notification.Action) arrayList.get(i));
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOoOO$OooO0O0 */
        @InterfaceC1300am(23)
        public static class OooO0O0 {
            private OooO0O0() {
            }

            public static Notification.Action.Builder OooO00o(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOoOO$OooO0OO */
        @InterfaceC1300am(24)
        public static class OooO0OO {
            private OooO0OO() {
            }

            public static Notification.Action.Builder OooO00o(Notification.Action.Builder builder, boolean z) {
                return builder.setAllowGeneratedReplies(z);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOoOO$OooO0Oo, reason: case insensitive filesystem */
        @InterfaceC1300am(31)
        public static class C5112OooO0Oo {
            private C5112OooO0Oo() {
            }

            public static Notification.Action.Builder OooO00o(Notification.Action.Builder builder, boolean z) {
                return builder.setAuthenticationRequired(z);
            }
        }

        public C5111OooOoOO() {
            this.OooO00o = new ArrayList<>();
            this.OooO0O0 = 1;
            this.OooO0Oo = new ArrayList<>();
            this.OooO0oO = 8388613;
            this.OooO0oo = -1;
            this.OooO = 0;
            this.OooOO0O = 80;
        }

        @InterfaceC1300am(20)
        public static Notification.Action OooO(OooO0O0 oooO0O0) {
            Notification.Action.Builder builderOooO0Oo;
            int i = Build.VERSION.SDK_INT;
            if (i >= 23) {
                IconCompat iconCompatOooO0o = oooO0O0.OooO0o();
                builderOooO0Oo = OooO0O0.OooO00o(iconCompatOooO0o == null ? null : iconCompatOooO0o.Oooo000(), oooO0O0.OooOO0(), oooO0O0.OooO00o());
            } else {
                IconCompat iconCompatOooO0o2 = oooO0O0.OooO0o();
                builderOooO0Oo = OooO00o.OooO0Oo((iconCompatOooO0o2 == null || iconCompatOooO0o2.OooOo0o() != 2) ? 0 : iconCompatOooO0o2.OooOo00(), oooO0O0.OooOO0(), oooO0O0.OooO00o());
            }
            Bundle bundle = oooO0O0.OooO0Oo() != null ? new Bundle(oooO0O0.OooO0Oo()) : new Bundle();
            bundle.putBoolean(C0441Aa.OooO0OO, oooO0O0.OooO0O0());
            if (i >= 24) {
                OooO0OO.OooO00o(builderOooO0Oo, oooO0O0.OooO0O0());
            }
            if (i >= 31) {
                C5112OooO0Oo.OooO00o(builderOooO0Oo, oooO0O0.OooOO0O());
            }
            OooO00o.OooO00o(builderOooO0Oo, bundle);
            C5561yl[] c5561ylArrOooO0oO = oooO0O0.OooO0oO();
            if (c5561ylArrOooO0oO != null) {
                for (RemoteInput remoteInput : C5561yl.OooO0Oo(c5561ylArrOooO0oO)) {
                    OooO00o.OooO0O0(builderOooO0Oo, remoteInput);
                }
            }
            return OooO00o.OooO0OO(builderOooO0Oo);
        }

        @Override // com.ninja.engine.C5090ra.InterfaceC5102OooOOo
        @InterfaceC1485da
        public OooOOO OooO00o(@InterfaceC1485da OooOOO oooOOO) {
            Bundle bundle = new Bundle();
            if (!this.OooO00o.isEmpty()) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.OooO00o.size());
                Iterator<OooO0O0> it = this.OooO00o.iterator();
                while (it.hasNext()) {
                    arrayList.add(OooO(it.next()));
                }
                bundle.putParcelableArrayList(OooOoO0, arrayList);
            }
            int i = this.OooO0O0;
            if (i != 1) {
                bundle.putInt("flags", i);
            }
            PendingIntent pendingIntent = this.OooO0OO;
            if (pendingIntent != null) {
                bundle.putParcelable(OooOoOO, pendingIntent);
            }
            if (!this.OooO0Oo.isEmpty()) {
                ArrayList<Notification> arrayList2 = this.OooO0Oo;
                bundle.putParcelableArray(OooOoo0, (Parcelable[]) arrayList2.toArray(new Notification[arrayList2.size()]));
            }
            Bitmap bitmap = this.OooO0o0;
            if (bitmap != null) {
                bundle.putParcelable(OooOoo, bitmap);
            }
            int i2 = this.OooO0o;
            if (i2 != 0) {
                bundle.putInt(OooOooO, i2);
            }
            int i3 = this.OooO0oO;
            if (i3 != 8388613) {
                bundle.putInt(OooOooo, i3);
            }
            int i4 = this.OooO0oo;
            if (i4 != -1) {
                bundle.putInt(Oooo000, i4);
            }
            int i5 = this.OooO;
            if (i5 != 0) {
                bundle.putInt(Oooo00O, i5);
            }
            int i6 = this.OooOO0;
            if (i6 != 0) {
                bundle.putInt(Oooo00o, i6);
            }
            int i7 = this.OooOO0O;
            if (i7 != 80) {
                bundle.putInt(Oooo0, i7);
            }
            int i8 = this.OooOO0o;
            if (i8 != 0) {
                bundle.putInt(Oooo0O0, i8);
            }
            String str = this.OooOOO0;
            if (str != null) {
                bundle.putString(Oooo0OO, str);
            }
            String str2 = this.OooOOO;
            if (str2 != null) {
                bundle.putString(Oooo0o0, str2);
            }
            oooOOO.OooOo00().putBundle("android.wearable.EXTENSIONS", bundle);
            return oooOOO;
        }

        @InterfaceC1485da
        public C5111OooOoOO OooO0O0(@InterfaceC1485da OooO0O0 oooO0O0) {
            this.OooO00o.add(oooO0O0);
            return this;
        }

        @InterfaceC1485da
        public C5111OooOoOO OooO0OO(@InterfaceC1485da List<OooO0O0> list) {
            this.OooO00o.addAll(list);
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO OooO0Oo(@InterfaceC1485da Notification notification) {
            this.OooO0Oo.add(notification);
            return this;
        }

        @InterfaceC1485da
        public C5111OooOoOO OooO0o() {
            this.OooO00o.clear();
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO OooO0o0(@InterfaceC1485da List<Notification> list) {
            this.OooO0Oo.addAll(list);
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO OooO0oO() {
            this.OooO0Oo.clear();
            return this;
        }

        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
        public C5111OooOoOO clone() {
            C5111OooOoOO c5111OooOoOO = new C5111OooOoOO();
            c5111OooOoOO.OooO00o = new ArrayList<>(this.OooO00o);
            c5111OooOoOO.OooO0O0 = this.OooO0O0;
            c5111OooOoOO.OooO0OO = this.OooO0OO;
            c5111OooOoOO.OooO0Oo = new ArrayList<>(this.OooO0Oo);
            c5111OooOoOO.OooO0o0 = this.OooO0o0;
            c5111OooOoOO.OooO0o = this.OooO0o;
            c5111OooOoOO.OooO0oO = this.OooO0oO;
            c5111OooOoOO.OooO0oo = this.OooO0oo;
            c5111OooOoOO.OooO = this.OooO;
            c5111OooOoOO.OooOO0 = this.OooOO0;
            c5111OooOoOO.OooOO0O = this.OooOO0O;
            c5111OooOoOO.OooOO0o = this.OooOO0o;
            c5111OooOoOO.OooOOO0 = this.OooOOO0;
            c5111OooOoOO.OooOOO = this.OooOOO;
            return c5111OooOoOO;
        }

        @InterfaceC1485da
        public List<OooO0O0> OooOO0() {
            return this.OooO00o;
        }

        @InterfaceC0711Ka
        @Deprecated
        public Bitmap OooOO0O() {
            return this.OooO0o0;
        }

        @InterfaceC0711Ka
        public String OooOO0o() {
            return this.OooOOO;
        }

        @Deprecated
        public int OooOOO() {
            return this.OooO0o;
        }

        public int OooOOO0() {
            return this.OooO0oo;
        }

        @Deprecated
        public int OooOOOO() {
            return this.OooO0oO;
        }

        public boolean OooOOOo() {
            return (this.OooO0O0 & 1) != 0;
        }

        @Deprecated
        public int OooOOo() {
            return this.OooO;
        }

        @Deprecated
        public int OooOOo0() {
            return this.OooOO0;
        }

        @InterfaceC0711Ka
        public String OooOOoo() {
            return this.OooOOO0;
        }

        public boolean OooOo() {
            return (this.OooO0O0 & 64) != 0;
        }

        @Deprecated
        public int OooOo0() {
            return this.OooOO0O;
        }

        @InterfaceC0711Ka
        @Deprecated
        public PendingIntent OooOo00() {
            return this.OooO0OO;
        }

        @Deprecated
        public boolean OooOo0O() {
            return (this.OooO0O0 & 32) != 0;
        }

        @Deprecated
        public boolean OooOo0o() {
            return (this.OooO0O0 & 16) != 0;
        }

        @Deprecated
        public int OooOoO() {
            return this.OooOO0o;
        }

        @Deprecated
        public boolean OooOoO0() {
            return (this.OooO0O0 & 2) != 0;
        }

        @Deprecated
        public boolean OooOoOO() {
            return (this.OooO0O0 & 4) != 0;
        }

        public boolean OooOoo() {
            return (this.OooO0O0 & 8) != 0;
        }

        @InterfaceC1485da
        @Deprecated
        public List<Notification> OooOoo0() {
            return this.OooO0Oo;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO OooOooO(@InterfaceC0711Ka Bitmap bitmap) {
            this.OooO0o0 = bitmap;
            return this;
        }

        @InterfaceC1485da
        public C5111OooOoOO OooOooo(@InterfaceC0711Ka String str) {
            this.OooOOO = str;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO Oooo(boolean z) {
            Oooo0oO(32, z);
            return this;
        }

        @InterfaceC1485da
        public C5111OooOoOO Oooo0(boolean z) {
            Oooo0oO(1, z);
            return this;
        }

        @InterfaceC1485da
        public C5111OooOoOO Oooo000(int i) {
            this.OooO0oo = i;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO Oooo00O(int i) {
            this.OooO0o = i;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO Oooo00o(int i) {
            this.OooO0oO = i;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO Oooo0O0(int i) {
            this.OooOO0 = i;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO Oooo0OO(int i) {
            this.OooO = i;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO Oooo0o(@InterfaceC0711Ka PendingIntent pendingIntent) {
            this.OooO0OO = pendingIntent;
            return this;
        }

        @InterfaceC1485da
        public C5111OooOoOO Oooo0o0(@InterfaceC0711Ka String str) {
            this.OooOOO0 = str;
            return this;
        }

        public final void Oooo0oO(int i, boolean z) {
            int i2;
            if (z) {
                i2 = i | this.OooO0O0;
            } else {
                i2 = (~i) & this.OooO0O0;
            }
            this.OooO0O0 = i2;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO Oooo0oo(int i) {
            this.OooOO0O = i;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO OoooO(int i) {
            this.OooOO0o = i;
            return this;
        }

        @InterfaceC1485da
        public C5111OooOoOO OoooO0(boolean z) {
            Oooo0oO(64, z);
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO OoooO00(boolean z) {
            Oooo0oO(16, z);
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO OoooO0O(boolean z) {
            Oooo0oO(2, z);
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public C5111OooOoOO OoooOO0(boolean z) {
            Oooo0oO(4, z);
            return this;
        }

        @InterfaceC1485da
        public C5111OooOoOO o000oOoO(boolean z) {
            Oooo0oO(8, z);
            return this;
        }

        public C5111OooOoOO(@InterfaceC1485da Notification notification) {
            this.OooO00o = new ArrayList<>();
            this.OooO0O0 = 1;
            this.OooO0Oo = new ArrayList<>();
            this.OooO0oO = 8388613;
            this.OooO0oo = -1;
            this.OooO = 0;
            this.OooOO0O = 80;
            Bundle bundleOooOOO = C5090ra.OooOOO(notification);
            Bundle bundle = bundleOooOOO != null ? bundleOooOOO.getBundle("android.wearable.EXTENSIONS") : null;
            if (bundle != null) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(OooOoO0);
                if (parcelableArrayList != null) {
                    int size = parcelableArrayList.size();
                    OooO0O0[] oooO0O0Arr = new OooO0O0[size];
                    for (int i = 0; i < size; i++) {
                        oooO0O0Arr[i] = OooO00o.OooO0o0(parcelableArrayList, i);
                    }
                    Collections.addAll(this.OooO00o, oooO0O0Arr);
                }
                this.OooO0O0 = bundle.getInt("flags", 1);
                this.OooO0OO = (PendingIntent) bundle.getParcelable(OooOoOO);
                Notification[] notificationArrOooOo0 = C5090ra.OooOo0(bundle, OooOoo0);
                if (notificationArrOooOo0 != null) {
                    Collections.addAll(this.OooO0Oo, notificationArrOooOo0);
                }
                this.OooO0o0 = (Bitmap) bundle.getParcelable(OooOoo);
                this.OooO0o = bundle.getInt(OooOooO);
                this.OooO0oO = bundle.getInt(OooOooo, 8388613);
                this.OooO0oo = bundle.getInt(Oooo000, -1);
                this.OooO = bundle.getInt(Oooo00O, 0);
                this.OooOO0 = bundle.getInt(Oooo00o);
                this.OooOO0O = bundle.getInt(Oooo0, 80);
                this.OooOO0o = bundle.getInt(Oooo0O0);
                this.OooOOO0 = bundle.getString(Oooo0OO);
                this.OooOOO = bundle.getString(Oooo0o0);
            }
        }
    }

    @Deprecated
    public C5090ra() {
    }

    @InterfaceC0711Ka
    public static String OooO(@InterfaceC1485da Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0o.OooO0O0(notification);
        }
        return null;
    }

    @InterfaceC0711Ka
    public static OooO0O0 OooO00o(@InterfaceC1485da Notification notification, int i) {
        return OooO0O0(notification.actions[i]);
    }

    @InterfaceC1300am(20)
    @InterfaceC1485da
    public static OooO0O0 OooO0O0(@InterfaceC1485da Notification.Action action) {
        C5561yl[] c5561ylArr;
        int i;
        RemoteInput[] remoteInputArrOooO0oO = OooO0OO.OooO0oO(action);
        if (remoteInputArrOooO0oO == null) {
            c5561ylArr = null;
        } else {
            C5561yl[] c5561ylArr2 = new C5561yl[remoteInputArrOooO0oO.length];
            for (int i2 = 0; i2 < remoteInputArrOooO0oO.length; i2++) {
                RemoteInput remoteInput = remoteInputArrOooO0oO[i2];
                c5561ylArr2[i2] = new C5561yl(OooO0OO.OooO0oo(remoteInput), OooO0OO.OooO0o(remoteInput), OooO0OO.OooO0O0(remoteInput), OooO0OO.OooO00o(remoteInput), Build.VERSION.SDK_INT >= 29 ? C5096OooO0oo.OooO0OO(remoteInput) : 0, OooO0OO.OooO0Oo(remoteInput), null);
            }
            c5561ylArr = c5561ylArr2;
        }
        int i3 = Build.VERSION.SDK_INT;
        boolean z = i3 >= 24 ? OooO0OO.OooO0OO(action).getBoolean(C0441Aa.OooO0OO) || C5094OooO0o0.OooO00o(action) : OooO0OO.OooO0OO(action).getBoolean(C0441Aa.OooO0OO);
        boolean z2 = OooO0OO.OooO0OO(action).getBoolean(OooO0O0.OooOo, true);
        int iOooO00o = i3 >= 28 ? C5095OooO0oO.OooO00o(action) : OooO0OO.OooO0OO(action).getInt(OooO0O0.OooOoO0, 0);
        boolean zOooO0o0 = i3 >= 29 ? C5096OooO0oo.OooO0o0(action) : false;
        boolean zOooO00o = i3 >= 31 ? OooO.OooO00o(action) : false;
        if (i3 < 23) {
            return new OooO0O0(action.icon, action.title, action.actionIntent, OooO0OO.OooO0OO(action), c5561ylArr, (C5561yl[]) null, z, iOooO00o, z2, zOooO0o0, zOooO00o);
        }
        if (C5093OooO0Oo.OooO00o(action) != null || (i = action.icon) == 0) {
            return new OooO0O0(C5093OooO0Oo.OooO00o(action) != null ? IconCompat.OooO0oo(C5093OooO0Oo.OooO00o(action)) : null, action.title, action.actionIntent, OooO0OO.OooO0OO(action), c5561ylArr, (C5561yl[]) null, z, iOooO00o, z2, zOooO0o0, zOooO00o);
        }
        return new OooO0O0(i, action.title, action.actionIntent, OooO0OO.OooO0OO(action), c5561ylArr, (C5561yl[]) null, z, iOooO00o, z2, zOooO0o0, zOooO00o);
    }

    public static int OooO0OO(@InterfaceC1485da Notification notification) {
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            return actionArr.length;
        }
        return 0;
    }

    public static boolean OooO0Oo(@InterfaceC1485da Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return C5096OooO0oo.OooO00o(notification);
        }
        return false;
    }

    public static int OooO0o(@InterfaceC1485da Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0o.OooO00o(notification);
        }
        return 0;
    }

    public static boolean OooO0o0(@InterfaceC1485da Notification notification) {
        return (notification.flags & 16) != 0;
    }

    @InterfaceC0711Ka
    public static OooOOO0 OooO0oO(@InterfaceC1485da Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return OooOOO0.OooO00o(C5096OooO0oo.OooO0O0(notification));
        }
        return null;
    }

    @InterfaceC0711Ka
    public static String OooO0oo(@InterfaceC1485da Notification notification) {
        return notification.category;
    }

    public static int OooOO0(@InterfaceC1485da Notification notification) {
        return notification.color;
    }

    @InterfaceC0711Ka
    public static CharSequence OooOO0O(@InterfaceC1485da Notification notification) {
        return notification.extras.getCharSequence(Oooo00O);
    }

    @InterfaceC0711Ka
    public static CharSequence OooOO0o(@InterfaceC1485da Notification notification) {
        return notification.extras.getCharSequence(OooOooO);
    }

    @InterfaceC0698Jl(expression = "notification.extras")
    @InterfaceC0711Ka
    @Deprecated
    public static Bundle OooOOO(@InterfaceC1485da Notification notification) {
        return notification.extras;
    }

    @InterfaceC0711Ka
    public static CharSequence OooOOO0(@InterfaceC1485da Notification notification) {
        return notification.extras.getCharSequence(OooOoo0);
    }

    @InterfaceC0711Ka
    public static String OooOOOO(@InterfaceC1485da Notification notification) {
        return OooO0OO.OooO0o0(notification);
    }

    public static int OooOOOo(@InterfaceC1485da Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0o.OooO0OO(notification);
        }
        return 0;
    }

    @InterfaceC1300am(21)
    @InterfaceC1485da
    public static List<OooO0O0> OooOOo(@InterfaceC1485da Notification notification) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = notification.extras.getBundle(C5101OooOOOo.OooO0Oo);
        if (bundle2 != null && (bundle = bundle2.getBundle(C5101OooOOOo.OooO0oo)) != null) {
            for (int i = 0; i < bundle.size(); i++) {
                arrayList.add(C0441Aa.OooO0oO(bundle.getBundle(Integer.toString(i))));
            }
        }
        return arrayList;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static boolean OooOOo0(@InterfaceC1485da Notification notification) {
        return (notification.flags & 128) != 0;
    }

    public static boolean OooOOoo(@InterfaceC1485da Notification notification) {
        return (notification.flags & 256) != 0;
    }

    @InterfaceC1485da
    public static List<C1167Xf> OooOo(@InterfaceC1485da Notification notification) {
        ArrayList arrayList = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        Bundle bundle = notification.extras;
        if (i >= 28) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(Ooooo00);
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1167Xf.OooO00o(C5029qa.OooO00o(it.next())));
                }
            }
        } else {
            String[] stringArray = bundle.getStringArray(OoooOoo);
            if (stringArray != null && stringArray.length != 0) {
                for (String str : stringArray) {
                    arrayList.add(new C1167Xf.OooO0OO().OooO0oO(str).OooO00o());
                }
            }
        }
        return arrayList;
    }

    @InterfaceC1485da
    public static Notification[] OooOo0(@InterfaceC1485da Bundle bundle, @InterfaceC1485da String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Notification[]) || parcelableArray == null) {
            return (Notification[]) parcelableArray;
        }
        Notification[] notificationArr = new Notification[parcelableArray.length];
        for (int i = 0; i < parcelableArray.length; i++) {
            notificationArr[i] = (Notification) parcelableArray[i];
        }
        bundle.putParcelableArray(str, notificationArr);
        return notificationArr;
    }

    @InterfaceC0711Ka
    public static OOO00O OooOo00(@InterfaceC1485da Notification notification) {
        LocusId locusIdOooO0Oo;
        if (Build.VERSION.SDK_INT < 29 || (locusIdOooO0Oo = C5096OooO0oo.OooO0Oo(notification)) == null) {
            return null;
        }
        return OOO00O.OooO0Oo(locusIdOooO0Oo);
    }

    public static boolean OooOo0O(@InterfaceC1485da Notification notification) {
        return (notification.flags & 2) != 0;
    }

    public static boolean OooOo0o(@InterfaceC1485da Notification notification) {
        return (notification.flags & 8) != 0;
    }

    @InterfaceC0711Ka
    public static CharSequence OooOoO(@InterfaceC1485da Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0o.OooO0Oo(notification);
        }
        return null;
    }

    @InterfaceC0711Ka
    public static Notification OooOoO0(@InterfaceC1485da Notification notification) {
        return notification.publicVersion;
    }

    @InterfaceC0711Ka
    public static String OooOoOO(@InterfaceC1485da Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0o.OooO0o0(notification);
        }
        return null;
    }

    @InterfaceC0711Ka
    public static String OooOoo(@InterfaceC1485da Notification notification) {
        return OooO0OO.OooO(notification);
    }

    public static boolean OooOoo0(@InterfaceC1485da Notification notification) {
        return notification.extras.getBoolean(OoooO0O);
    }

    @InterfaceC0711Ka
    public static CharSequence OooOooO(@InterfaceC1485da Notification notification) {
        return notification.extras.getCharSequence(OooOooo);
    }

    public static long OooOooo(@InterfaceC1485da Notification notification) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0o.OooO0o(notification);
        }
        return 0L;
    }

    @InterfaceC0711Ka
    public static Bitmap Oooo0(@InterfaceC1485da Context context, @InterfaceC0711Ka Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C4024ok.OooO0OO.OooO0oO);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C4024ok.OooO0OO.OooO0o);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    public static boolean Oooo000(@InterfaceC1485da Notification notification) {
        return notification.extras.getBoolean(Oooo);
    }

    public static int Oooo00O(@InterfaceC1485da Notification notification) {
        return notification.visibility;
    }

    public static boolean Oooo00o(@InterfaceC1485da Notification notification) {
        return (notification.flags & 512) != 0;
    }

    /* JADX INFO: renamed from: com.ninja.engine.ra$OooOoO0, reason: case insensitive filesystem */
    public static abstract class AbstractC5110OooOoO0 {

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public OooOOO OooO00o;
        public CharSequence OooO0O0;
        public CharSequence OooO0OO;
        public boolean OooO0Oo = false;

        /* JADX INFO: renamed from: com.ninja.engine.ra$OooOoO0$OooO00o */
        @InterfaceC1300am(24)
        public static class OooO00o {
            private OooO00o() {
            }

            public static void OooO00o(RemoteViews remoteViews, int i, boolean z) {
                remoteViews.setChronometerCountDown(i, z);
            }
        }

        @InterfaceC0711Ka
        public static AbstractC5110OooOoO0 OooO(@InterfaceC0711Ka String str) {
            if (str == null) {
                return null;
            }
            switch (str) {
                case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                    return new C5103OooOOo0();
                case "androidx.core.app.NotificationCompat$BigPictureStyle":
                    return new OooOO0O();
                case "androidx.core.app.NotificationCompat$CallStyle":
                    return new OooOOOO();
                case "androidx.core.app.NotificationCompat$InboxStyle":
                    return new OooOo00();
                case "androidx.core.app.NotificationCompat$BigTextStyle":
                    return new C5097OooOO0o();
                case "androidx.core.app.NotificationCompat$MessagingStyle":
                    return new C5105OooOo0();
                default:
                    return null;
            }
        }

        public static float OooO0oo(float f, float f2, float f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }

        @InterfaceC0711Ka
        public static AbstractC5110OooOoO0 OooOO0(@InterfaceC0711Ka String str) {
            if (str == null) {
                return null;
            }
            if (str.equals(Notification.BigPictureStyle.class.getName())) {
                return new OooOO0O();
            }
            if (str.equals(Notification.BigTextStyle.class.getName())) {
                return new C5097OooOO0o();
            }
            if (str.equals(Notification.InboxStyle.class.getName())) {
                return new OooOo00();
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (str.equals(C5479xa.OooO00o().getName())) {
                    return new C5105OooOo0();
                }
                if (str.equals(C5359va.OooO00o().getName())) {
                    return new C5103OooOOo0();
                }
            }
            return null;
        }

        @InterfaceC0711Ka
        public static AbstractC5110OooOoO0 OooOO0O(@InterfaceC1485da Bundle bundle) {
            AbstractC5110OooOoO0 abstractC5110OooOoO0OooO = OooO(bundle.getString(C5090ra.OoooOoO));
            if (abstractC5110OooOoO0OooO != null) {
                return abstractC5110OooOoO0OooO;
            }
            if (bundle.containsKey(C5090ra.OooooOo) || bundle.containsKey(C5090ra.Oooooo0)) {
                return new C5105OooOo0();
            }
            if (bundle.containsKey(C5090ra.OoooO) || bundle.containsKey(C5090ra.OoooOO0)) {
                return new OooOO0O();
            }
            if (bundle.containsKey(C5090ra.Oooo0)) {
                return new C5097OooOO0o();
            }
            if (bundle.containsKey(C5090ra.OoooOOo)) {
                return new OooOo00();
            }
            return bundle.containsKey(C5090ra.ooOO) ? new OooOOOO() : OooOO0(bundle.getString(C5090ra.OoooOo0));
        }

        @InterfaceC0711Ka
        public static AbstractC5110OooOoO0 OooOO0o(@InterfaceC1485da Bundle bundle) {
            AbstractC5110OooOoO0 abstractC5110OooOoO0OooOO0O = OooOO0O(bundle);
            if (abstractC5110OooOoO0OooOO0O == null) {
                return null;
            }
            try {
                abstractC5110OooOoO0OooOO0O.OooOoO0(bundle);
                return abstractC5110OooOoO0OooOO0O;
            } catch (ClassCastException unused) {
                return null;
            }
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC0711Ka
        public static AbstractC5110OooOoO0 OooOOoo(@InterfaceC1485da Notification notification) {
            Bundle bundleOooOOO = C5090ra.OooOOO(notification);
            if (bundleOooOOO == null) {
                return null;
            }
            return OooOO0o(bundleOooOOO);
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO00o(@InterfaceC1485da Bundle bundle) {
            if (this.OooO0Oo) {
                bundle.putCharSequence(C5090ra.Oooo00o, this.OooO0OO);
            }
            CharSequence charSequence = this.OooO0O0;
            if (charSequence != null) {
                bundle.putCharSequence(C5090ra.OooOoo, charSequence);
            }
            String strOooOo00 = OooOo00();
            if (strOooOo00 != null) {
                bundle.putString(C5090ra.OoooOoO, strOooOo00);
            }
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0105  */
        /* JADX WARN: Code duplicated, block: B:35:0x0110  */
        /* JADX WARN: Code duplicated, block: B:37:0x011c  */
        /* JADX WARN: Code duplicated, block: B:39:0x0133  */
        /* JADX WARN: Code duplicated, block: B:42:0x0144  */
        /* JADX WARN: Code duplicated, block: B:44:0x014a  */
        /* JADX WARN: Code duplicated, block: B:49:0x017d  */
        /* JADX WARN: Code duplicated, block: B:50:0x0190  */
        /* JADX WARN: Code duplicated, block: B:53:0x0195  */
        /* JADX WARN: Code duplicated, block: B:54:0x0197  */
        /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1485da
        public RemoteViews OooO0OO(boolean z, int i, boolean z2) {
            boolean z3;
            boolean z4;
            CharSequence charSequence;
            int i2;
            boolean z5;
            CharSequence charSequence2;
            Resources resources = this.OooO00o.OooO00o.getResources();
            RemoteViews remoteViews = new RemoteViews(this.OooO00o.OooO00o.getPackageName(), i);
            this.OooO00o.OooOoO0();
            int i3 = Build.VERSION.SDK_INT;
            OooOOO oooOOO = this.OooO00o;
            if (oooOOO.OooOO0 != null) {
                remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.OoooO, 0);
                remoteViews.setImageViewBitmap(C4024ok.C4026OooO0o0.OoooO, OooOOOO(this.OooO00o.OooOO0, 0));
                if (z && this.OooO00o.OoooOO0.icon != 0) {
                    int dimensionPixelSize = resources.getDimensionPixelSize(C4024ok.OooO0OO.OooOOOo);
                    int dimensionPixelSize2 = dimensionPixelSize - (resources.getDimensionPixelSize(C4024ok.OooO0OO.OooOOo) * 2);
                    OooOOO oooOOO2 = this.OooO00o;
                    remoteViews.setImageViewBitmap(C4024ok.C4026OooO0o0.OooooO0, OooOOo0(oooOOO2.OoooOO0.icon, dimensionPixelSize, dimensionPixelSize2, oooOOO2.OooOOo()));
                    remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.OooooO0, 0);
                }
            } else if (z && oooOOO.OoooOO0.icon != 0) {
                remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.OoooO, 0);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(C4024ok.OooO0OO.OooOOO0) - resources.getDimensionPixelSize(C4024ok.OooO0OO.OooOO0);
                int dimensionPixelSize4 = resources.getDimensionPixelSize(C4024ok.OooO0OO.OooOOoo);
                OooOOO oooOOO3 = this.OooO00o;
                remoteViews.setImageViewBitmap(C4024ok.C4026OooO0o0.OoooO, OooOOo0(oooOOO3.OoooOO0.icon, dimensionPixelSize3, dimensionPixelSize4, oooOOO3.OooOOo()));
            }
            CharSequence charSequence3 = this.OooO00o.OooO0o0;
            if (charSequence3 != null) {
                remoteViews.setTextViewText(C4024ok.C4026OooO0o0.o0ooOOo, charSequence3);
            }
            CharSequence charSequence4 = this.OooO00o.OooO0o;
            boolean z6 = true;
            if (charSequence4 != null) {
                remoteViews.setTextViewText(C4024ok.C4026OooO0o0.o00oO0o, charSequence4);
                z3 = true;
            } else {
                z3 = false;
            }
            OooOOO oooOOO4 = this.OooO00o;
            CharSequence charSequence5 = oooOOO4.OooOO0O;
            if (charSequence5 == null) {
                if (oooOOO4.OooOO0o > 0) {
                    if (this.OooO00o.OooOO0o > resources.getInteger(C4024ok.OooO0o.OooO00o)) {
                        remoteViews.setTextViewText(C4024ok.C4026OooO0o0.o000oOoO, resources.getString(C4024ok.C4028OooO0oo.OooO0oo));
                    } else {
                        remoteViews.setTextViewText(C4024ok.C4026OooO0o0.o000oOoO, NumberFormat.getIntegerInstance().format(this.OooO00o.OooOO0o));
                    }
                } else {
                    remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o000oOoO, 8);
                    z4 = false;
                }
                charSequence = this.OooO00o.OooOOo;
                if (charSequence != null) {
                    remoteViews.setTextViewText(C4024ok.C4026OooO0o0.o00oO0o, charSequence);
                    charSequence2 = this.OooO00o.OooO0o;
                    if (charSequence2 != null) {
                        remoteViews.setTextViewText(C4024ok.C4026OooO0o0.o00oO0O, charSequence2);
                        remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o00oO0O, 0);
                        if (z2) {
                            remoteViews.setTextViewTextSize(C4024ok.C4026OooO0o0.o00oO0o, 0, resources.getDimensionPixelSize(C4024ok.OooO0OO.OooOo00));
                        }
                        remoteViews.setViewPadding(C4024ok.C4026OooO0o0.OoooOOo, 0, 0, 0, 0);
                    } else {
                        remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o00oO0O, 8);
                    }
                }
                if (this.OooO00o.OooOoO() != 0) {
                    z6 = z4;
                } else if (this.OooO00o.OooOOOO) {
                    remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.Oooo0oo, 0);
                    remoteViews.setLong(C4024ok.C4026OooO0o0.Oooo0oo, "setBase", this.OooO00o.OooOoO() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
                    remoteViews.setBoolean(C4024ok.C4026OooO0o0.Oooo0oo, "setStarted", true);
                    z5 = this.OooO00o.OooOOOo;
                    if (z5 && i3 >= 24) {
                        OooO00o.OooO00o(remoteViews, C4024ok.C4026OooO0o0.Oooo0oo, z5);
                    }
                } else {
                    remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o0ooOO0, 0);
                    remoteViews.setLong(C4024ok.C4026OooO0o0.o0ooOO0, "setTime", this.OooO00o.OooOoO());
                }
                int i4 = C4024ok.C4026OooO0o0.OooooOO;
                if (z6) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                remoteViews.setViewVisibility(i4, i2);
                remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.OoooOo0, z3 ? 0 : 8);
                return remoteViews;
            }
            remoteViews.setTextViewText(C4024ok.C4026OooO0o0.o000oOoO, charSequence5);
            remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o000oOoO, 0);
            z3 = true;
            z4 = true;
            charSequence = this.OooO00o.OooOOo;
            if (charSequence != null) {
                remoteViews.setTextViewText(C4024ok.C4026OooO0o0.o00oO0o, charSequence);
                charSequence2 = this.OooO00o.OooO0o;
                if (charSequence2 != null) {
                    remoteViews.setTextViewText(C4024ok.C4026OooO0o0.o00oO0O, charSequence2);
                    remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o00oO0O, 0);
                    if (z2) {
                        remoteViews.setTextViewTextSize(C4024ok.C4026OooO0o0.o00oO0o, 0, resources.getDimensionPixelSize(C4024ok.OooO0OO.OooOo00));
                    }
                    remoteViews.setViewPadding(C4024ok.C4026OooO0o0.OoooOOo, 0, 0, 0, 0);
                } else {
                    remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o00oO0O, 8);
                }
            }
            if (this.OooO00o.OooOoO() != 0) {
                z6 = z4;
            } else if (this.OooO00o.OooOOOO) {
                remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.Oooo0oo, 0);
                remoteViews.setLong(C4024ok.C4026OooO0o0.Oooo0oo, "setBase", this.OooO00o.OooOoO() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
                remoteViews.setBoolean(C4024ok.C4026OooO0o0.Oooo0oo, "setStarted", true);
                z5 = this.OooO00o.OooOOOo;
                if (z5) {
                    OooO00o.OooO00o(remoteViews, C4024ok.C4026OooO0o0.Oooo0oo, z5);
                }
            } else {
                remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o0ooOO0, 0);
                remoteViews.setLong(C4024ok.C4026OooO0o0.o0ooOO0, "setTime", this.OooO00o.OooOoO());
            }
            int i5 = C4024ok.C4026OooO0o0.OooooOO;
            if (z6) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            remoteViews.setViewVisibility(i5, i2);
            remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.OoooOo0, z3 ? 0 : 8);
            return remoteViews;
        }

        @InterfaceC0711Ka
        public Notification OooO0Oo() {
            OooOOO oooOOO = this.OooO00o;
            if (oooOOO != null) {
                return oooOOO.OooO0oo();
            }
            return null;
        }

        public final int OooO0o() {
            Resources resources = this.OooO00o.OooO00o.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C4024ok.OooO0OO.OooOo0);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C4024ok.OooO0OO.OooOo0O);
            float fOooO0oo = (OooO0oo(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - fOooO0oo) * dimensionPixelSize) + (fOooO0oo * dimensionPixelSize2));
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0o0(RemoteViews remoteViews, RemoteViews remoteViews2) {
            OooOo0(remoteViews);
            remoteViews.removeAllViews(C4024ok.C4026OooO0o0.Ooooo00);
            remoteViews.addView(C4024ok.C4026OooO0o0.Ooooo00, remoteViews2.clone());
            remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.Ooooo00, 0);
            remoteViews.setViewPadding(C4024ok.C4026OooO0o0.Ooooo0o, 0, OooO0o(), 0, 0);
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0oO(@InterfaceC1485da Bundle bundle) {
            bundle.remove(C5090ra.Oooo00o);
            bundle.remove(C5090ra.OooOoo);
            bundle.remove(C5090ra.OoooOoO);
        }

        public final Bitmap OooOOO(int i, int i2, int i3) {
            return OooOOOo(IconCompat.OooOOo0(this.OooO00o.OooO00o, i), i2, i3);
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public Bitmap OooOOO0(int i, int i2) {
            return OooOOO(i, i2, 0);
        }

        public Bitmap OooOOOO(@InterfaceC1485da IconCompat iconCompat, int i) {
            return OooOOOo(iconCompat, i, 0);
        }

        public final Bitmap OooOOOo(@InterfaceC1485da IconCompat iconCompat, int i, int i2) {
            Drawable drawableOooOoO = iconCompat.OooOoO(this.OooO00o.OooO00o);
            int intrinsicWidth = i2 == 0 ? drawableOooOoO.getIntrinsicWidth() : i2;
            if (i2 == 0) {
                i2 = drawableOooOoO.getIntrinsicHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
            drawableOooOoO.setBounds(0, 0, intrinsicWidth, i2);
            if (i != 0) {
                drawableOooOoO.mutate().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            drawableOooOoO.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public boolean OooOOo() {
            return false;
        }

        public final Bitmap OooOOo0(int i, int i2, int i3, int i4) {
            int i5 = C4024ok.C4025OooO0Oo.OooOOO;
            if (i4 == 0) {
                i4 = 0;
            }
            Bitmap bitmapOooOOO = OooOOO(i5, i4, i2);
            Canvas canvas = new Canvas(bitmapOooOOO);
            Drawable drawableMutate = this.OooO00o.OooO00o.getResources().getDrawable(i).mutate();
            drawableMutate.setFilterBitmap(true);
            int i6 = (i2 - i3) / 2;
            int i7 = i3 + i6;
            drawableMutate.setBounds(i6, i6, i7, i7);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapOooOOO;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public RemoteViews OooOo(InterfaceC2126ma interfaceC2126ma) {
            return null;
        }

        public final void OooOo0(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o0ooOOo, 8);
            remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o00oO0O, 8);
            remoteViews.setViewVisibility(C4024ok.C4026OooO0o0.o00oO0o, 8);
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC0711Ka
        public String OooOo00() {
            return null;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public RemoteViews OooOo0O(InterfaceC2126ma interfaceC2126ma) {
            return null;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public RemoteViews OooOo0o(InterfaceC2126ma interfaceC2126ma) {
            return null;
        }

        public void OooOoO(@InterfaceC0711Ka OooOOO oooOOO) {
            if (this.OooO00o != oooOOO) {
                this.OooO00o = oooOOO;
                if (oooOOO != null) {
                    oooOOO.o0OO00O(this);
                }
            }
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooOoO0(@InterfaceC1485da Bundle bundle) {
            if (bundle.containsKey(C5090ra.Oooo00o)) {
                this.OooO0OO = bundle.getCharSequence(C5090ra.Oooo00o);
                this.OooO0Oo = true;
            }
            this.OooO0O0 = bundle.getCharSequence(C5090ra.OooOoo);
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public void OooO0O0(InterfaceC2126ma interfaceC2126ma) {
        }
    }
}
