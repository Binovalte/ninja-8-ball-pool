package com.ninja.engine;

import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.content.pm.ParceledListSlice")
public interface SN {
    @InterfaceC2664o0O0oO0O
    Parcelable.Creator CREATOR();

    @InterfaceC4258oo0OOoo
    Object _new();

    @InterfaceC4258oo0OOoo
    Object _new(List<?> list);

    @InterfaceC2653o0O0o00O
    Boolean append(Object obj);

    @InterfaceC2653o0O0o00O
    List<?> getList();

    @InterfaceC2653o0O0o00O
    Boolean isLastSlice();

    @InterfaceC2653o0O0o00O
    Parcelable populateList();

    @InterfaceC2653o0O0o00O
    void setLastSlice(boolean z);
}
