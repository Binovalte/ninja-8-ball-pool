package com.ninja.engine;

import android.annotation.SuppressLint;
import android.view.View;
import com.app.framework.utils.ShellUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DB {

    @SuppressLint({"UnknownNullness"})
    public View OooO0O0;
    public final Map<String, Object> OooO00o = new HashMap();
    public final ArrayList<VA> OooO0OO = new ArrayList<>();

    @Deprecated
    public DB() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DB)) {
            return false;
        }
        DB db = (DB) obj;
        return this.OooO0O0 == db.OooO0O0 && this.OooO00o.equals(db.OooO00o);
    }

    public int hashCode() {
        return (this.OooO0O0.hashCode() * 31) + this.OooO00o.hashCode();
    }

    @InterfaceC1485da
    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.OooO0O0 + ShellUtils.COMMAND_LINE_END) + "    values:";
        for (String str2 : this.OooO00o.keySet()) {
            str = str + "    " + str2 + ": " + this.OooO00o.get(str2) + ShellUtils.COMMAND_LINE_END;
        }
        return str;
    }

    public DB(@InterfaceC1485da View view) {
        this.OooO0O0 = view;
    }
}
