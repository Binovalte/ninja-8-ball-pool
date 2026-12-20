package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.ninja.engine.C5360vb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2888o0o00O0o;
import com.ninja.engine.T6;
import com.ninja.engine.WE;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class OooO00o implements Parcelable {
    public static final Parcelable.Creator<OooO00o> CREATOR = new C0051OooO00o();

    @InterfaceC1485da
    public final T6 OooOOoo;
    public final int OooOo;

    @InterfaceC1485da
    public final OooO0OO OooOo0;

    @InterfaceC1485da
    public final T6 OooOo00;

    @InterfaceC0711Ka
    public T6 OooOo0O;
    public final int OooOo0o;
    public final int OooOoO0;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0051OooO00o implements Parcelable.Creator<OooO00o> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public OooO00o createFromParcel(@InterfaceC1485da Parcel parcel) {
            return new OooO00o((T6) parcel.readParcelable(T6.class.getClassLoader()), (T6) parcel.readParcelable(T6.class.getClassLoader()), (OooO0OO) parcel.readParcelable(OooO0OO.class.getClassLoader()), (T6) parcel.readParcelable(T6.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public OooO00o[] newArray(int i) {
            return new OooO00o[i];
        }
    }

    public static final class OooO0O0 {
        public static final long OooO0o = WE.OooO00o(T6.OooOO0O(1900, 0).OooOo);
        public static final long OooO0oO = WE.OooO00o(T6.OooOO0O(2100, 11).OooOo);
        public static final String OooO0oo = "DEEP_COPY_VALIDATOR_KEY";
        public long OooO00o;
        public long OooO0O0;
        public Long OooO0OO;
        public int OooO0Oo;
        public OooO0OO OooO0o0;

        public OooO0O0() {
            this.OooO00o = OooO0o;
            this.OooO0O0 = OooO0oO;
            this.OooO0o0 = C0389OooO0o0.OooO00o(Long.MIN_VALUE);
        }

        @InterfaceC1485da
        public OooO00o OooO00o() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(OooO0oo, this.OooO0o0);
            T6 t6OooOO0o = T6.OooOO0o(this.OooO00o);
            T6 t6OooOO0o2 = T6.OooOO0o(this.OooO0O0);
            OooO0OO oooO0OO = (OooO0OO) bundle.getParcelable(OooO0oo);
            Long l = this.OooO0OO;
            return new OooO00o(t6OooOO0o, t6OooOO0o2, oooO0OO, l == null ? null : T6.OooOO0o(l.longValue()), this.OooO0Oo, null);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooO0O0(long j) {
            this.OooO0O0 = j;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooO0OO(int i) {
            this.OooO0Oo = i;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooO0Oo(long j) {
            this.OooO0OO = Long.valueOf(j);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooO0o(@InterfaceC1485da OooO0OO oooO0OO) {
            Objects.requireNonNull(oooO0OO, "validator cannot be null");
            this.OooO0o0 = oooO0OO;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooO0o0(long j) {
            this.OooO00o = j;
            return this;
        }

        public OooO0O0(@InterfaceC1485da OooO00o oooO00o) {
            this.OooO00o = OooO0o;
            this.OooO0O0 = OooO0oO;
            this.OooO0o0 = C0389OooO0o0.OooO00o(Long.MIN_VALUE);
            this.OooO00o = oooO00o.OooOOoo.OooOo;
            this.OooO0O0 = oooO00o.OooOo00.OooOo;
            this.OooO0OO = Long.valueOf(oooO00o.OooOo0O.OooOo);
            this.OooO0Oo = oooO00o.OooOo0o;
            this.OooO0o0 = oooO00o.OooOo0;
        }
    }

    public interface OooO0OO extends Parcelable {
        boolean OooOOo0(long j);
    }

    public OooO00o(@InterfaceC1485da T6 t6, @InterfaceC1485da T6 t7, @InterfaceC1485da OooO0OO oooO0OO, @InterfaceC0711Ka T6 t8, int i) {
        Objects.requireNonNull(t6, "start cannot be null");
        Objects.requireNonNull(t7, "end cannot be null");
        Objects.requireNonNull(oooO0OO, "validator cannot be null");
        this.OooOOoo = t6;
        this.OooOo00 = t7;
        this.OooOo0O = t8;
        this.OooOo0o = i;
        this.OooOo0 = oooO0OO;
        if (t8 != null && t6.compareTo(t8) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (t8 != null && t8.compareTo(t7) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > WE.OooOo().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.OooOoO0 = t6.OooOoo(t7) + 1;
        this.OooOo = (t7.OooOo0 - t6.OooOo0) + 1;
    }

    public T6 OooOO0O(T6 t6) {
        if (t6.compareTo(this.OooOOoo) < 0) {
            return this.OooOOoo;
        }
        return t6.compareTo(this.OooOo00) > 0 ? this.OooOo00 : t6;
    }

    public OooO0OO OooOO0o() {
        return this.OooOo0;
    }

    @InterfaceC1485da
    public T6 OooOOO0() {
        return this.OooOo00;
    }

    public long OooOOo() {
        return this.OooOo00.OooOo;
    }

    public int OooOo() {
        return this.OooOo0o;
    }

    @InterfaceC0711Ka
    public T6 OooOoO() {
        return this.OooOo0O;
    }

    public int OooOoO0() {
        return this.OooOoO0;
    }

    @InterfaceC0711Ka
    public Long OooOoOO() {
        T6 t6 = this.OooOo0O;
        if (t6 == null) {
            return null;
        }
        return Long.valueOf(t6.OooOo);
    }

    public long OooOoo() {
        return this.OooOOoo.OooOo;
    }

    @InterfaceC1485da
    public T6 OooOoo0() {
        return this.OooOOoo;
    }

    public int OooOooO() {
        return this.OooOo;
    }

    public boolean OooOooo(long j) {
        if (this.OooOOoo.OooOo(1) <= j) {
            T6 t6 = this.OooOo00;
            if (j <= t6.OooOo(t6.OooOo0o)) {
                return true;
            }
        }
        return false;
    }

    public void Oooo000(@InterfaceC0711Ka T6 t6) {
        this.OooOo0O = t6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        return this.OooOOoo.equals(oooO00o.OooOOoo) && this.OooOo00.equals(oooO00o.OooOo00) && C5360vb.OooO00o(this.OooOo0O, oooO00o.OooOo0O) && this.OooOo0o == oooO00o.OooOo0o && this.OooOo0.equals(oooO00o.OooOo0);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.OooOOoo, this.OooOo00, this.OooOo0O, Integer.valueOf(this.OooOo0o), this.OooOo0});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.OooOOoo, 0);
        parcel.writeParcelable(this.OooOo00, 0);
        parcel.writeParcelable(this.OooOo0O, 0);
        parcel.writeParcelable(this.OooOo0, 0);
        parcel.writeInt(this.OooOo0o);
    }

    public /* synthetic */ OooO00o(T6 t6, T6 t7, OooO0OO oooO0OO, T6 t8, int i, C0051OooO00o c0051OooO00o) {
        this(t6, t7, oooO0OO, t8, i);
    }
}
