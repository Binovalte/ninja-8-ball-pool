package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements com.bumptech.glide.load.data.OooO00o<ParcelFileDescriptor> {
    public final InternalRewinder OooO00o;

    @InterfaceC1300am(21)
    public static final class InternalRewinder {
        public final ParcelFileDescriptor OooO00o;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.OooO00o = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() throws IOException {
            try {
                Os.lseek(this.OooO00o.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.OooO00o;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }

    @InterfaceC1300am(21)
    public static final class OooO00o implements com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o
        @InterfaceC1485da
        public Class<ParcelFileDescriptor> OooO00o() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public com.bumptech.glide.load.data.OooO00o<ParcelFileDescriptor> OooO0O0(@InterfaceC1485da ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    @InterfaceC1300am(21)
    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.OooO00o = new InternalRewinder(parcelFileDescriptor);
    }

    public static boolean OooO00o() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.OooO00o
    public void OooO0O0() {
    }

    @Override // com.bumptech.glide.load.data.OooO00o
    @InterfaceC1300am(21)
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor OooO0OO() throws IOException {
        return this.OooO00o.rewind();
    }
}
