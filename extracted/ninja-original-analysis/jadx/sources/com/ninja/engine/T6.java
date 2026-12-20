package com.ninja.engine;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
public final class T6 implements Comparable<T6>, Parcelable {
    public static final Parcelable.Creator<T6> CREATOR = new OooO00o();

    @InterfaceC1485da
    public final Calendar OooOOoo;
    public final long OooOo;
    public final int OooOo0;
    public final int OooOo00;
    public final int OooOo0O;
    public final int OooOo0o;

    @InterfaceC0711Ka
    public String OooOoO0;

    public class OooO00o implements Parcelable.Creator<T6> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public T6 createFromParcel(@InterfaceC1485da Parcel parcel) {
            return T6.OooOO0O(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public T6[] newArray(int i) {
            return new T6[i];
        }
    }

    public T6(@InterfaceC1485da Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarOooO0o = WE.OooO0o(calendar);
        this.OooOOoo = calendarOooO0o;
        this.OooOo00 = calendarOooO0o.get(2);
        this.OooOo0 = calendarOooO0o.get(1);
        this.OooOo0O = calendarOooO0o.getMaximum(7);
        this.OooOo0o = calendarOooO0o.getActualMaximum(5);
        this.OooOo = calendarOooO0o.getTimeInMillis();
    }

    @InterfaceC1485da
    public static T6 OooOO0O(int i, int i2) {
        Calendar calendarOooOo = WE.OooOo();
        calendarOooOo.set(1, i);
        calendarOooOo.set(2, i2);
        return new T6(calendarOooOo);
    }

    @InterfaceC1485da
    public static T6 OooOO0o(long j) {
        Calendar calendarOooOo = WE.OooOo();
        calendarOooOo.setTimeInMillis(j);
        return new T6(calendarOooOo);
    }

    @InterfaceC1485da
    public static T6 OooOOO0() {
        return new T6(WE.OooOo0O());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
    public int compareTo(@InterfaceC1485da T6 t6) {
        return this.OooOOoo.compareTo(t6.OooOOoo);
    }

    public int OooOOo(int i) {
        int i2 = this.OooOOoo.get(7);
        if (i <= 0) {
            i = this.OooOOoo.getFirstDayOfWeek();
        }
        int i3 = i2 - i;
        return i3 < 0 ? i3 + this.OooOo0O : i3;
    }

    public long OooOo(int i) {
        Calendar calendarOooO0o = WE.OooO0o(this.OooOOoo);
        calendarOooO0o.set(5, i);
        return calendarOooO0o.getTimeInMillis();
    }

    @InterfaceC1485da
    public String OooOoO() {
        if (this.OooOoO0 == null) {
            this.OooOoO0 = C3430oO0oo0O.OooOO0o(this.OooOOoo.getTimeInMillis());
        }
        return this.OooOoO0;
    }

    public int OooOoO0(long j) {
        Calendar calendarOooO0o = WE.OooO0o(this.OooOOoo);
        calendarOooO0o.setTimeInMillis(j);
        return calendarOooO0o.get(5);
    }

    public long OooOoOO() {
        return this.OooOOoo.getTimeInMillis();
    }

    public int OooOoo(@InterfaceC1485da T6 t6) {
        if (this.OooOOoo instanceof GregorianCalendar) {
            return ((t6.OooOo0 - this.OooOo0) * 12) + (t6.OooOo00 - this.OooOo00);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @InterfaceC1485da
    public T6 OooOoo0(int i) {
        Calendar calendarOooO0o = WE.OooO0o(this.OooOOoo);
        calendarOooO0o.add(2, i);
        return new T6(calendarOooO0o);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T6)) {
            return false;
        }
        T6 t6 = (T6) obj;
        return this.OooOo00 == t6.OooOo00 && this.OooOo0 == t6.OooOo0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.OooOo00), Integer.valueOf(this.OooOo0)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        parcel.writeInt(this.OooOo0);
        parcel.writeInt(this.OooOo00);
    }
}
