package com.ninja.engine;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class OO {
    public static final Object OooO = new Object();
    public static final String OooO0o = "LocalBroadcastManager";
    public static final boolean OooO0oO = false;
    public static final int OooO0oo = 1;
    public static OO OooOO0;
    public final Context OooO00o;
    public final HashMap<BroadcastReceiver, ArrayList<OooO0OO>> OooO0O0 = new HashMap<>();
    public final HashMap<String, ArrayList<OooO0OO>> OooO0OO = new HashMap<>();
    public final ArrayList<OooO0O0> OooO0Oo = new ArrayList<>();
    public final Handler OooO0o0;

    public class OooO00o extends Handler {
        public OooO00o(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                OO.this.OooO00o();
            }
        }
    }

    public static final class OooO0O0 {
        public final Intent OooO00o;
        public final ArrayList<OooO0OO> OooO0O0;

        public OooO0O0(Intent intent, ArrayList<OooO0OO> arrayList) {
            this.OooO00o = intent;
            this.OooO0O0 = arrayList;
        }
    }

    public static final class OooO0OO {
        public final IntentFilter OooO00o;
        public final BroadcastReceiver OooO0O0;
        public boolean OooO0OO;
        public boolean OooO0Oo;

        public OooO0OO(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.OooO00o = intentFilter;
            this.OooO0O0 = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.OooO0O0);
            sb.append(" filter=");
            sb.append(this.OooO00o);
            if (this.OooO0Oo) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    public OO(Context context) {
        this.OooO00o = context;
        this.OooO0o0 = new OooO00o(context.getMainLooper());
    }

    @InterfaceC1485da
    public static OO OooO0O0(@InterfaceC1485da Context context) {
        OO oo;
        synchronized (OooO) {
            try {
                if (OooOO0 == null) {
                    OooOO0 = new OO(context.getApplicationContext());
                }
                oo = OooOO0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oo;
    }

    public void OooO00o() {
        int size;
        OooO0O0[] oooO0O0Arr;
        while (true) {
            synchronized (this.OooO0O0) {
                try {
                    size = this.OooO0Oo.size();
                    if (size <= 0) {
                        return;
                    }
                    oooO0O0Arr = new OooO0O0[size];
                    this.OooO0Oo.toArray(oooO0O0Arr);
                    this.OooO0Oo.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                OooO0O0 oooO0O0 = oooO0O0Arr[i];
                int size2 = oooO0O0.OooO0O0.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    OooO0OO oooO0OO = oooO0O0.OooO0O0.get(i2);
                    if (!oooO0OO.OooO0Oo) {
                        oooO0OO.OooO0O0.onReceive(this.OooO00o, oooO0O0.OooO00o);
                    }
                }
            }
        }
    }

    public void OooO0OO(@InterfaceC1485da BroadcastReceiver broadcastReceiver, @InterfaceC1485da IntentFilter intentFilter) {
        synchronized (this.OooO0O0) {
            try {
                OooO0OO oooO0OO = new OooO0OO(intentFilter, broadcastReceiver);
                ArrayList<OooO0OO> arrayList = this.OooO0O0.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.OooO0O0.put(broadcastReceiver, arrayList);
                }
                arrayList.add(oooO0OO);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList<OooO0OO> arrayList2 = this.OooO0OO.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.OooO0OO.put(action, arrayList2);
                    }
                    arrayList2.add(oooO0OO);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean OooO0Oo(@InterfaceC1485da Intent intent) {
        int i;
        String str;
        ArrayList arrayList;
        ArrayList<OooO0OO> arrayList2;
        String str2;
        String str3;
        synchronized (this.OooO0O0) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.OooO00o.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Resolving type ");
                    sb.append(strResolveTypeIfNeeded);
                    sb.append(" scheme ");
                    sb.append(scheme);
                    sb.append(" of intent ");
                    sb.append(intent);
                }
                ArrayList<OooO0OO> arrayList3 = this.OooO0OO.get(intent.getAction());
                if (arrayList3 != null) {
                    if (z) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Action list: ");
                        sb2.append(arrayList3);
                    }
                    ArrayList arrayList4 = null;
                    int i2 = 0;
                    while (i2 < arrayList3.size()) {
                        OooO0OO oooO0OO = arrayList3.get(i2);
                        if (z) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Matching against filter ");
                            sb3.append(oooO0OO.OooO00o);
                        }
                        if (oooO0OO.OooO0OO) {
                            i = i2;
                            arrayList2 = arrayList3;
                            str = action;
                            str2 = strResolveTypeIfNeeded;
                            arrayList = arrayList4;
                        } else {
                            i = i2;
                            str = action;
                            arrayList = arrayList4;
                            arrayList2 = arrayList3;
                            str2 = strResolveTypeIfNeeded;
                            int iMatch = oooO0OO.OooO00o.match(action, strResolveTypeIfNeeded, scheme, data, categories, OooO0o);
                            if (iMatch >= 0) {
                                if (z) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("  Filter matched!  match=0x");
                                    sb4.append(Integer.toHexString(iMatch));
                                }
                                arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                                arrayList4.add(oooO0OO);
                                oooO0OO.OooO0OO = true;
                            } else if (z) {
                                if (iMatch == -4) {
                                    str3 = "category";
                                } else if (iMatch == -3) {
                                    str3 = "action";
                                } else if (iMatch != -2) {
                                    str3 = iMatch != -1 ? "unknown reason" : "type";
                                } else {
                                    str3 = "data";
                                }
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("  Filter did not match: ");
                                sb5.append(str3);
                            }
                            i2 = i + 1;
                            action = str;
                            arrayList3 = arrayList2;
                            strResolveTypeIfNeeded = str2;
                        }
                        arrayList4 = arrayList;
                        i2 = i + 1;
                        action = str;
                        arrayList3 = arrayList2;
                        strResolveTypeIfNeeded = str2;
                    }
                    ArrayList arrayList5 = arrayList4;
                    if (arrayList5 != null) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            ((OooO0OO) arrayList5.get(i3)).OooO0OO = false;
                        }
                        this.OooO0Oo.add(new OooO0O0(intent, arrayList5));
                        if (!this.OooO0o0.hasMessages(1)) {
                            this.OooO0o0.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooO0o(@InterfaceC1485da BroadcastReceiver broadcastReceiver) {
        synchronized (this.OooO0O0) {
            try {
                ArrayList<OooO0OO> arrayListRemove = this.OooO0O0.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                    OooO0OO oooO0OO = arrayListRemove.get(size);
                    oooO0OO.OooO0Oo = true;
                    for (int i = 0; i < oooO0OO.OooO00o.countActions(); i++) {
                        String action = oooO0OO.OooO00o.getAction(i);
                        ArrayList<OooO0OO> arrayList = this.OooO0OO.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                OooO0OO oooO0OO2 = arrayList.get(size2);
                                if (oooO0OO2.OooO0O0 == broadcastReceiver) {
                                    oooO0OO2.OooO0Oo = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.OooO0OO.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooO0o0(@InterfaceC1485da Intent intent) {
        if (OooO0Oo(intent)) {
            OooO00o();
        }
    }
}
