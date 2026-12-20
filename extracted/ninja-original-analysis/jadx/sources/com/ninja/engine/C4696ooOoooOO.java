package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.ooOoooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C4696ooOoooOO implements Parcelable {

    @InterfaceC1993ka
    public final IntentSender OooOOoo;
    public final int OooOo0;

    @InterfaceC0687Ja
    public final Intent OooOo00;
    public final int OooOo0O;

    @InterfaceC1993ka
    public static final OooO0OO OooOo0o = new OooO0OO(null);

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final Parcelable.Creator<C4696ooOoooOO> CREATOR = new OooO0O0();

    /* JADX INFO: renamed from: com.ninja.engine.ooOoooOO$OooO00o */
    public static final class OooO00o {

        @InterfaceC1993ka
        public final IntentSender OooO00o;

        @InterfaceC0687Ja
        public Intent OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;

        /* JADX INFO: renamed from: com.ninja.engine.ooOoooOO$OooO00o$OooO00o, reason: collision with other inner class name */
        @Retention(RetentionPolicy.SOURCE)
        @InterfaceC1708gn(EnumC2404o00OO0.SOURCE)
        public @interface InterfaceC0138OooO00o {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public OooO00o(@InterfaceC1993ka PendingIntent pendingIntent) {
            C4897ooooo0.OooOOOo(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            C4897ooooo0.OooOOOO(intentSender, "pendingIntent.intentSender");
            this(intentSender);
        }

        @InterfaceC1993ka
        public final C4696ooOoooOO OooO00o() {
            return new C4696ooOoooOO(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
        }

        @InterfaceC1993ka
        public final OooO00o OooO0O0(@InterfaceC0687Ja Intent intent) {
            this.OooO0O0 = intent;
            return this;
        }

        @InterfaceC1993ka
        public final OooO00o OooO0OO(int i, int i2) {
            this.OooO0Oo = i;
            this.OooO0OO = i2;
            return this;
        }

        public OooO00o(@InterfaceC1993ka IntentSender intentSender) {
            C4897ooooo0.OooOOOo(intentSender, "intentSender");
            this.OooO00o = intentSender;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoooOO$OooO0O0 */
    public static final class OooO0O0 implements Parcelable.Creator<C4696ooOoooOO> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C4696ooOoooOO createFromParcel(@InterfaceC1993ka Parcel parcel) {
            C4897ooooo0.OooOOOo(parcel, "inParcel");
            return new C4696ooOoooOO(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C4696ooOoooOO[] newArray(int i) {
            return new C4696ooOoooOO[i];
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoooOO$OooO0OO */
    public static final class OooO0OO {
        public OooO0OO() {
        }

        public /* synthetic */ OooO0OO(C3469oOO000oo c3469oOO000oo) {
            this();
        }

        public static /* synthetic */ void OooO00o() {
        }
    }

    public C4696ooOoooOO(@InterfaceC1993ka IntentSender intentSender, @InterfaceC0687Ja Intent intent, int i, int i2) {
        C4897ooooo0.OooOOOo(intentSender, "intentSender");
        this.OooOOoo = intentSender;
        this.OooOo00 = intent;
        this.OooOo0 = i;
        this.OooOo0O = i2;
    }

    @InterfaceC0687Ja
    public final Intent OooO00o() {
        return this.OooOo00;
    }

    public final int OooO0O0() {
        return this.OooOo0;
    }

    public final int OooO0oO() {
        return this.OooOo0O;
    }

    @InterfaceC1993ka
    public final IntentSender OooO0oo() {
        return this.OooOOoo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1993ka Parcel parcel, int i) {
        C4897ooooo0.OooOOOo(parcel, "dest");
        parcel.writeParcelable(this.OooOOoo, i);
        parcel.writeParcelable(this.OooOo00, i);
        parcel.writeInt(this.OooOo0);
        parcel.writeInt(this.OooOo0O);
    }

    public /* synthetic */ C4696ooOoooOO(IntentSender intentSender, Intent intent, int i, int i2, int i3, C3469oOO000oo c3469oOO000oo) {
        this(intentSender, (i3 & 2) != 0 ? null : intent, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4696ooOoooOO(@InterfaceC1993ka Parcel parcel) {
        C4897ooooo0.OooOOOo(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        C4897ooooo0.OooOOO0(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
