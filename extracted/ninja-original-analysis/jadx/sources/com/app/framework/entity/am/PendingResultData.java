package com.app.framework.entity.am;

import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.app.framework.utils.compat.BuildCompat;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC0618Hc;
import com.ninja.engine.InterfaceC1040Sa;
import com.ninja.engine.InterfaceC1232Zi;
import com.ninja.engine.InterfaceC5619zi;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class PendingResultData implements Parcelable {
    public static final Parcelable.Creator<PendingResultData> CREATOR = new Parcelable.Creator<PendingResultData>() { // from class: com.app.framework.entity.am.PendingResultData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendingResultData createFromParcel(Parcel parcel) {
            return new PendingResultData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendingResultData[] newArray(int i) {
            return new PendingResultData[i];
        }
    };
    public boolean mAbortBroadcast;
    public String mBToken;
    public boolean mFinished;
    public int mFlags;
    public boolean mInitialStickyHint;
    public boolean mOrderedHint;
    public int mResultCode;
    public String mResultData;
    public Bundle mResultExtras;
    public int mSendingUser;
    public IBinder mToken;
    public int mType;

    public PendingResultData(BroadcastReceiver.PendingResult pendingResult) {
        Boolean boolMFinished;
        this.mBToken = UUID.randomUUID().toString();
        if (BuildCompat.isM()) {
            InterfaceC0618Hc interfaceC0618Hc = (InterfaceC0618Hc) C2762o0OOoOO.create(InterfaceC0618Hc.class, pendingResult, false);
            this.mType = interfaceC0618Hc.mType().intValue();
            this.mOrderedHint = interfaceC0618Hc.mOrderedHint().booleanValue();
            this.mInitialStickyHint = interfaceC0618Hc.mInitialStickyHint().booleanValue();
            this.mToken = interfaceC0618Hc.mToken();
            this.mSendingUser = interfaceC0618Hc.mSendingUser().intValue();
            this.mFlags = interfaceC0618Hc.mFlags().intValue();
            this.mResultData = interfaceC0618Hc.mResultData();
            this.mResultExtras = interfaceC0618Hc.mResultExtras();
            this.mAbortBroadcast = interfaceC0618Hc.mAbortBroadcast().booleanValue();
            boolMFinished = interfaceC0618Hc.mFinished();
        } else {
            InterfaceC1040Sa interfaceC1040Sa = (InterfaceC1040Sa) C2762o0OOoOO.create(InterfaceC1040Sa.class, pendingResult, false);
            this.mType = interfaceC1040Sa.mType().intValue();
            this.mOrderedHint = interfaceC1040Sa.mOrderedHint().booleanValue();
            this.mInitialStickyHint = interfaceC1040Sa.mInitialStickyHint().booleanValue();
            this.mToken = interfaceC1040Sa.mToken();
            this.mSendingUser = interfaceC1040Sa.mSendingUser().intValue();
            this.mResultData = interfaceC1040Sa.mResultData();
            this.mResultExtras = interfaceC1040Sa.mResultExtras();
            this.mAbortBroadcast = interfaceC1040Sa.mAbortBroadcast().booleanValue();
            boolMFinished = interfaceC1040Sa.mFinished();
        }
        this.mFinished = boolMFinished.booleanValue();
    }

    public BroadcastReceiver.PendingResult build() {
        return BuildCompat.isM() ? ((InterfaceC5619zi) C2762o0OOoOO.create(InterfaceC5619zi.class, null, false))._new(this.mResultCode, this.mResultData, this.mResultExtras, this.mType, this.mOrderedHint, this.mInitialStickyHint, this.mToken, this.mSendingUser, this.mFlags) : ((InterfaceC1232Zi) C2762o0OOoOO.create(InterfaceC1232Zi.class, null, false))._new(this.mResultCode, this.mResultData, this.mResultExtras, this.mType, this.mOrderedHint, this.mInitialStickyHint, this.mToken, this.mSendingUser);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void readFromParcel(Parcel parcel) {
        this.mType = parcel.readInt();
        this.mOrderedHint = parcel.readByte() != 0;
        this.mInitialStickyHint = parcel.readByte() != 0;
        this.mToken = parcel.readStrongBinder();
        this.mSendingUser = parcel.readInt();
        this.mFlags = parcel.readInt();
        this.mResultCode = parcel.readInt();
        this.mResultData = parcel.readString();
        this.mResultExtras = parcel.readBundle();
        this.mAbortBroadcast = parcel.readByte() != 0;
        this.mFinished = parcel.readByte() != 0;
        this.mBToken = parcel.readString();
    }

    public String toString() {
        return "PendingResultData{mType=" + this.mType + ", mOrderedHint=" + this.mOrderedHint + ", mInitialStickyHint=" + this.mInitialStickyHint + ", mToken=" + this.mToken + ", mSendingUser=" + this.mSendingUser + ", mFlags=" + this.mFlags + ", mResultCode=" + this.mResultCode + ", mResultData='" + this.mResultData + "', mResultExtras=" + this.mResultExtras + ", mAbortBroadcast=" + this.mAbortBroadcast + ", mFinished=" + this.mFinished + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mType);
        parcel.writeByte(this.mOrderedHint ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mInitialStickyHint ? (byte) 1 : (byte) 0);
        parcel.writeStrongBinder(this.mToken);
        parcel.writeInt(this.mSendingUser);
        parcel.writeInt(this.mFlags);
        parcel.writeInt(this.mResultCode);
        parcel.writeString(this.mResultData);
        parcel.writeBundle(this.mResultExtras);
        parcel.writeByte(this.mAbortBroadcast ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.mFinished ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mBToken);
    }

    public PendingResultData(Parcel parcel) {
        this.mType = parcel.readInt();
        this.mOrderedHint = parcel.readByte() != 0;
        this.mInitialStickyHint = parcel.readByte() != 0;
        this.mToken = parcel.readStrongBinder();
        this.mSendingUser = parcel.readInt();
        this.mFlags = parcel.readInt();
        this.mResultCode = parcel.readInt();
        this.mResultData = parcel.readString();
        this.mResultExtras = parcel.readBundle();
        this.mAbortBroadcast = parcel.readByte() != 0;
        this.mFinished = parcel.readByte() != 0;
        this.mBToken = parcel.readString();
    }
}
