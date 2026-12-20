package com.ninja.engine;

import android.os.Parcelable;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.jO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("android.content.pm.ParceledListSlice")
public interface InterfaceC1884jO {
    @InterfaceC2654o0O0o00o
    Method _check_append(Object obj);

    @InterfaceC2654o0O0o00o
    Method _check_getList();

    @InterfaceC2654o0O0o00o
    Method _check_isLastSlice();

    @InterfaceC2654o0O0o00o
    Method _check_populateList();

    @InterfaceC2654o0O0o00o
    Method _check_setLastSlice(boolean z);

    Boolean append(Object obj);

    List<?> getList();

    Boolean isLastSlice();

    Parcelable populateList();

    Void setLastSlice(boolean z);
}
