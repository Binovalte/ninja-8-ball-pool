package com.ninja.engine;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ay, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1312ay implements Iterable<Intent> {
    public static final String OooOo0 = "TaskStackBuilder";
    public final ArrayList<Intent> OooOOoo = new ArrayList<>();
    public final Context OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.ay$OooO00o */
    public interface OooO00o {
        @InterfaceC0711Ka
        Intent OooOOoo();
    }

    public C1312ay(Context context) {
        this.OooOo00 = context;
    }

    @InterfaceC1485da
    public static C1312ay OooO0o(@InterfaceC1485da Context context) {
        return new C1312ay(context);
    }

    @Deprecated
    public static C1312ay OooO0oo(Context context) {
        return OooO0o(context);
    }

    @Deprecated
    public Intent OooO(int i) {
        return OooO0oO(i);
    }

    @InterfaceC1485da
    public C1312ay OooO00o(@InterfaceC1485da Intent intent) {
        this.OooOOoo.add(intent);
        return this;
    }

    @InterfaceC1485da
    public C1312ay OooO0O0(@InterfaceC1485da Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.OooOo00.getPackageManager());
        }
        if (component != null) {
            OooO0Oo(component);
        }
        OooO00o(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1485da
    public C1312ay OooO0OO(@InterfaceC1485da Activity activity) {
        Intent intentOooOOoo = activity instanceof OooO00o ? ((OooO00o) activity).OooOOoo() : null;
        if (intentOooOOoo == null) {
            intentOooOOoo = W8.OooO00o(activity);
        }
        if (intentOooOOoo != null) {
            ComponentName component = intentOooOOoo.getComponent();
            if (component == null) {
                component = intentOooOOoo.resolveActivity(this.OooOo00.getPackageManager());
            }
            OooO0Oo(component);
            OooO00o(intentOooOOoo);
        }
        return this;
    }

    @InterfaceC1485da
    public C1312ay OooO0Oo(@InterfaceC1485da ComponentName componentName) {
        int size = this.OooOOoo.size();
        try {
            Context context = this.OooOo00;
            while (true) {
                Intent intentOooO0O0 = W8.OooO0O0(context, componentName);
                if (intentOooO0O0 == null) {
                    return this;
                }
                this.OooOOoo.add(size, intentOooO0O0);
                context = this.OooOo00;
                componentName = intentOooO0O0.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @InterfaceC1485da
    public C1312ay OooO0o0(@InterfaceC1485da Class<?> cls) {
        return OooO0Oo(new ComponentName(this.OooOo00, cls));
    }

    @InterfaceC0711Ka
    public Intent OooO0oO(int i) {
        return this.OooOOoo.get(i);
    }

    public int OooOO0() {
        return this.OooOOoo.size();
    }

    @InterfaceC1485da
    public Intent[] OooOO0O() {
        int size = this.OooOOoo.size();
        Intent[] intentArr = new Intent[size];
        if (size == 0) {
            return intentArr;
        }
        intentArr[0] = new Intent(this.OooOOoo.get(0)).addFlags(268484608);
        for (int i = 1; i < size; i++) {
            intentArr[i] = new Intent(this.OooOOoo.get(i));
        }
        return intentArr;
    }

    @InterfaceC0711Ka
    public PendingIntent OooOO0o(int i, int i2) {
        return OooOOO0(i, i2, null);
    }

    public void OooOOO() {
        OooOOOO(null);
    }

    @InterfaceC0711Ka
    public PendingIntent OooOOO0(int i, int i2, @InterfaceC0711Ka Bundle bundle) {
        if (this.OooOOoo.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
        }
        Intent[] intentArr = (Intent[]) this.OooOOoo.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        return PendingIntent.getActivities(this.OooOo00, i, intentArr, i2, bundle);
    }

    public void OooOOOO(@InterfaceC0711Ka Bundle bundle) {
        if (this.OooOOoo.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.OooOOoo.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (C3284oO0O0oO.OooOoO(this.OooOo00, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.OooOo00.startActivity(intent);
    }

    @Override // java.lang.Iterable
    @InterfaceC1485da
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.OooOOoo.iterator();
    }
}
