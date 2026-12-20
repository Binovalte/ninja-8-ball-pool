package com.ninja.engine;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("java.lang.ThreadGroup")
public interface K5 {
    @InterfaceC2646o0O0Ooo0
    Field _check_groups();

    @InterfaceC2646o0O0Ooo0
    Field _check_ngroups();

    @InterfaceC2646o0O0Ooo0
    Field _check_parent();

    @InterfaceC2647o0O0OooO
    void _set_groups(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_ngroups(Object obj);

    @InterfaceC2647o0O0OooO
    void _set_parent(Object obj);

    @InterfaceC2645o0O0Ooo
    ThreadGroup[] groups();

    @InterfaceC2645o0O0Ooo
    Integer ngroups();

    @InterfaceC2645o0O0Ooo
    ThreadGroup parent();
}
