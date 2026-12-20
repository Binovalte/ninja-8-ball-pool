package com.ninja.engine;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.view.ActionProvider;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ShareActionProvider;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.ir, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1837ir {
    public static final String OooO00o = "androidx.core.app.EXTRA_CALLING_PACKAGE";
    public static final String OooO0O0 = "android.support.v4.app.EXTRA_CALLING_PACKAGE";
    public static final String OooO0OO = "androidx.core.app.EXTRA_CALLING_ACTIVITY";
    public static final String OooO0Oo = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";
    public static final String OooO0o0 = ".sharecompat_";

    /* JADX INFO: renamed from: com.ninja.engine.ir$OooO00o */
    public static class OooO00o {

        @InterfaceC1485da
        public final Context OooO00o;

        @InterfaceC1485da
        public final Intent OooO0O0;

        @InterfaceC0711Ka
        public CharSequence OooO0OO;

        @InterfaceC0711Ka
        public ArrayList<String> OooO0Oo;

        @InterfaceC0711Ka
        public ArrayList<String> OooO0o;

        @InterfaceC0711Ka
        public ArrayList<String> OooO0o0;

        @InterfaceC0711Ka
        public ArrayList<Uri> OooO0oO;

        public OooO00o(@InterfaceC1485da Context context) {
            Activity activity;
            this.OooO00o = (Context) C1827ih.OooOO0o(context);
            Intent action = new Intent().setAction("android.intent.action.SEND");
            this.OooO0O0 = action;
            action.putExtra(C1837ir.OooO00o, context.getPackageName());
            action.putExtra(C1837ir.OooO0O0, context.getPackageName());
            action.addFlags(524288);
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity != null) {
                ComponentName componentName = activity.getComponentName();
                this.OooO0O0.putExtra(C1837ir.OooO0OO, componentName);
                this.OooO0O0.putExtra(C1837ir.OooO0Oo, componentName);
            }
        }

        @InterfaceC1485da
        @Deprecated
        public static OooO00o OooOO0O(@InterfaceC1485da Activity activity) {
            return new OooO00o(activity);
        }

        public final void OooO(@InterfaceC0711Ka String str, @InterfaceC1485da String[] strArr) {
            Intent intentOooOOO0 = OooOOO0();
            String[] stringArrayExtra = intentOooOOO0.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr2 = new String[strArr.length + length];
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr2, 0, length);
            }
            System.arraycopy(strArr, 0, strArr2, length, strArr.length);
            intentOooOOO0.putExtra(str, strArr2);
        }

        @InterfaceC1485da
        public OooO00o OooO00o(@InterfaceC1485da String str) {
            if (this.OooO0o == null) {
                this.OooO0o = new ArrayList<>();
            }
            this.OooO0o.add(str);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooO0O0(@InterfaceC1485da String[] strArr) {
            OooO("android.intent.extra.BCC", strArr);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooO0OO(@InterfaceC1485da String str) {
            if (this.OooO0o0 == null) {
                this.OooO0o0 = new ArrayList<>();
            }
            this.OooO0o0.add(str);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooO0Oo(@InterfaceC1485da String[] strArr) {
            OooO("android.intent.extra.CC", strArr);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooO0o(@InterfaceC1485da String[] strArr) {
            OooO("android.intent.extra.EMAIL", strArr);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooO0o0(@InterfaceC1485da String str) {
            if (this.OooO0Oo == null) {
                this.OooO0Oo = new ArrayList<>();
            }
            this.OooO0Oo.add(str);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooO0oO(@InterfaceC1485da Uri uri) {
            if (this.OooO0oO == null) {
                this.OooO0oO = new ArrayList<>();
            }
            this.OooO0oO.add(uri);
            return this;
        }

        public final void OooO0oo(String str, ArrayList<String> arrayList) {
            String[] stringArrayExtra = this.OooO0O0.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr = new String[arrayList.size() + length];
            arrayList.toArray(strArr);
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
            }
            this.OooO0O0.putExtra(str, strArr);
        }

        @InterfaceC1485da
        public Intent OooOO0() {
            return Intent.createChooser(OooOOO0(), this.OooO0OO);
        }

        @InterfaceC1485da
        public Context OooOO0o() {
            return this.OooO00o;
        }

        @InterfaceC1485da
        public OooO00o OooOOO(@InterfaceC1513dw int i) {
            return OooOOOO(this.OooO00o.getText(i));
        }

        @InterfaceC1485da
        public Intent OooOOO0() {
            ArrayList<String> arrayList = this.OooO0Oo;
            if (arrayList != null) {
                OooO0oo("android.intent.extra.EMAIL", arrayList);
                this.OooO0Oo = null;
            }
            ArrayList<String> arrayList2 = this.OooO0o0;
            if (arrayList2 != null) {
                OooO0oo("android.intent.extra.CC", arrayList2);
                this.OooO0o0 = null;
            }
            ArrayList<String> arrayList3 = this.OooO0o;
            if (arrayList3 != null) {
                OooO0oo("android.intent.extra.BCC", arrayList3);
                this.OooO0o = null;
            }
            ArrayList<Uri> arrayList4 = this.OooO0oO;
            if (arrayList4 == null || arrayList4.size() <= 1) {
                this.OooO0O0.setAction("android.intent.action.SEND");
                ArrayList<Uri> arrayList5 = this.OooO0oO;
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    this.OooO0O0.removeExtra("android.intent.extra.STREAM");
                    this.OooO0O0.setClipData(null);
                    Intent intent = this.OooO0O0;
                    intent.setFlags(intent.getFlags() & (-2));
                } else {
                    this.OooO0O0.putExtra("android.intent.extra.STREAM", this.OooO0oO.get(0));
                }
                return this.OooO0O0;
            }
            this.OooO0O0.setAction("android.intent.action.SEND_MULTIPLE");
            this.OooO0O0.putParcelableArrayListExtra("android.intent.extra.STREAM", this.OooO0oO);
            C1837ir.OooO0oO(this.OooO0O0, this.OooO0oO);
            return this.OooO0O0;
        }

        @InterfaceC1485da
        public OooO00o OooOOOO(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0OO = charSequence;
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooOOOo(@InterfaceC0711Ka String[] strArr) {
            this.OooO0O0.putExtra("android.intent.extra.BCC", strArr);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooOOo(@InterfaceC0711Ka String[] strArr) {
            if (this.OooO0Oo != null) {
                this.OooO0Oo = null;
            }
            this.OooO0O0.putExtra("android.intent.extra.EMAIL", strArr);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooOOo0(@InterfaceC0711Ka String[] strArr) {
            this.OooO0O0.putExtra("android.intent.extra.CC", strArr);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooOOoo(@InterfaceC0711Ka String str) {
            this.OooO0O0.putExtra(C4672ooOoo0OO.OooO0O0, str);
            if (!this.OooO0O0.hasExtra("android.intent.extra.TEXT")) {
                OooOo0O(Html.fromHtml(str));
            }
            return this;
        }

        public void OooOo() {
            this.OooO00o.startActivity(OooOO0());
        }

        @InterfaceC1485da
        public OooO00o OooOo0(@InterfaceC0711Ka String str) {
            this.OooO0O0.putExtra("android.intent.extra.SUBJECT", str);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooOo00(@InterfaceC0711Ka Uri uri) {
            this.OooO0oO = null;
            if (uri != null) {
                OooO0oO(uri);
            }
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooOo0O(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0O0.putExtra("android.intent.extra.TEXT", charSequence);
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooOo0o(@InterfaceC0711Ka String str) {
            this.OooO0O0.setType(str);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ir$OooO0O0 */
    public static class OooO0O0 {
        public static final String OooO0o = "IntentReader";

        @InterfaceC1485da
        public final Context OooO00o;

        @InterfaceC1485da
        public final Intent OooO0O0;

        @InterfaceC0711Ka
        public final String OooO0OO;

        @InterfaceC0711Ka
        public final ComponentName OooO0Oo;

        @InterfaceC0711Ka
        public ArrayList<Uri> OooO0o0;

        public OooO0O0(@InterfaceC1485da Activity activity) {
            this((Context) C1827ih.OooOO0o(activity), activity.getIntent());
        }

        @InterfaceC1485da
        @Deprecated
        public static OooO0O0 OooO00o(@InterfaceC1485da Activity activity) {
            return new OooO0O0(activity);
        }

        @InterfaceC0711Ka
        public String[] OooO() {
            return this.OooO0O0.getStringArrayExtra("android.intent.extra.EMAIL");
        }

        @InterfaceC0711Ka
        public ComponentName OooO0O0() {
            return this.OooO0Oo;
        }

        @InterfaceC0711Ka
        public Drawable OooO0OO() {
            if (this.OooO0Oo == null) {
                return null;
            }
            try {
                return this.OooO00o.getPackageManager().getActivityIcon(this.OooO0Oo);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        @InterfaceC0711Ka
        public Drawable OooO0Oo() {
            if (this.OooO0OO == null) {
                return null;
            }
            try {
                return this.OooO00o.getPackageManager().getApplicationIcon(this.OooO0OO);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        @InterfaceC0711Ka
        public String OooO0o() {
            return this.OooO0OO;
        }

        @InterfaceC0711Ka
        public CharSequence OooO0o0() {
            if (this.OooO0OO == null) {
                return null;
            }
            PackageManager packageManager = this.OooO00o.getPackageManager();
            try {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.OooO0OO, 0));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        @InterfaceC0711Ka
        public String[] OooO0oO() {
            return this.OooO0O0.getStringArrayExtra("android.intent.extra.BCC");
        }

        @InterfaceC0711Ka
        public String[] OooO0oo() {
            return this.OooO0O0.getStringArrayExtra("android.intent.extra.CC");
        }

        @InterfaceC0711Ka
        public String OooOO0() {
            String stringExtra = this.OooO0O0.getStringExtra(C4672ooOoo0OO.OooO0O0);
            if (stringExtra != null) {
                return stringExtra;
            }
            CharSequence charSequenceOooOOOO = OooOOOO();
            if (charSequenceOooOOOO instanceof Spanned) {
                return Html.toHtml((Spanned) charSequenceOooOOOO);
            }
            return charSequenceOooOOOO != null ? Html.escapeHtml(charSequenceOooOOOO) : stringExtra;
        }

        @InterfaceC0711Ka
        public Uri OooOO0O() {
            return (Uri) this.OooO0O0.getParcelableExtra("android.intent.extra.STREAM");
        }

        @InterfaceC0711Ka
        public Uri OooOO0o(int i) {
            Object parcelableExtra;
            if (this.OooO0o0 == null && OooOOo0()) {
                this.OooO0o0 = this.OooO0O0.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.OooO0o0;
            if (arrayList != null) {
                parcelableExtra = arrayList.get(i);
            } else {
                if (i != 0) {
                    throw new IndexOutOfBoundsException("Stream items available: " + OooOOO0() + " index requested: " + i);
                }
                parcelableExtra = this.OooO0O0.getParcelableExtra("android.intent.extra.STREAM");
            }
            return (Uri) parcelableExtra;
        }

        @InterfaceC0711Ka
        public String OooOOO() {
            return this.OooO0O0.getStringExtra("android.intent.extra.SUBJECT");
        }

        public int OooOOO0() {
            if (this.OooO0o0 == null && OooOOo0()) {
                this.OooO0o0 = this.OooO0O0.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.OooO0o0;
            return arrayList != null ? arrayList.size() : this.OooO0O0.hasExtra("android.intent.extra.STREAM") ? 1 : 0;
        }

        @InterfaceC0711Ka
        public CharSequence OooOOOO() {
            return this.OooO0O0.getCharSequenceExtra("android.intent.extra.TEXT");
        }

        @InterfaceC0711Ka
        public String OooOOOo() {
            return this.OooO0O0.getType();
        }

        public boolean OooOOo() {
            String action = this.OooO0O0.getAction();
            return "android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action);
        }

        public boolean OooOOo0() {
            return "android.intent.action.SEND_MULTIPLE".equals(this.OooO0O0.getAction());
        }

        public boolean OooOOoo() {
            return "android.intent.action.SEND".equals(this.OooO0O0.getAction());
        }

        public OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da Intent intent) {
            this.OooO00o = (Context) C1827ih.OooOO0o(context);
            this.OooO0O0 = (Intent) C1827ih.OooOO0o(intent);
            this.OooO0OO = C1837ir.OooO0o(intent);
            this.OooO0Oo = C1837ir.OooO0Oo(intent);
        }
    }

    @Deprecated
    public static void OooO00o(@InterfaceC1485da Menu menu, @InterfaceC4558ooOOOoO int i, @InterfaceC1485da OooO00o oooO00o) {
        MenuItem menuItemFindItem = menu.findItem(i);
        if (menuItemFindItem != null) {
            OooO0O0(menuItemFindItem, oooO00o);
            return;
        }
        throw new IllegalArgumentException("Could not find menu item with id " + i + " in the supplied menu");
    }

    @Deprecated
    public static void OooO0O0(@InterfaceC1485da MenuItem menuItem, @InterfaceC1485da OooO00o oooO00o) {
        ActionProvider actionProvider = menuItem.getActionProvider();
        ShareActionProvider shareActionProvider = !(actionProvider instanceof ShareActionProvider) ? new ShareActionProvider(oooO00o.OooOO0o()) : (ShareActionProvider) actionProvider;
        shareActionProvider.setShareHistoryFileName(OooO0o0 + oooO00o.OooOO0o().getClass().getName());
        shareActionProvider.setShareIntent(oooO00o.OooOOO0());
        menuItem.setActionProvider(shareActionProvider);
    }

    @InterfaceC0711Ka
    public static ComponentName OooO0OO(@InterfaceC1485da Activity activity) {
        Intent intent = activity.getIntent();
        ComponentName callingActivity = activity.getCallingActivity();
        return callingActivity == null ? OooO0Oo(intent) : callingActivity;
    }

    @InterfaceC0711Ka
    public static ComponentName OooO0Oo(@InterfaceC1485da Intent intent) {
        ComponentName componentName = (ComponentName) intent.getParcelableExtra(OooO0OO);
        return componentName == null ? (ComponentName) intent.getParcelableExtra(OooO0Oo) : componentName;
    }

    @InterfaceC0711Ka
    public static String OooO0o(@InterfaceC1485da Intent intent) {
        String stringExtra = intent.getStringExtra(OooO00o);
        return stringExtra == null ? intent.getStringExtra(OooO0O0) : stringExtra;
    }

    @InterfaceC0711Ka
    public static String OooO0o0(@InterfaceC1485da Activity activity) {
        Intent intent = activity.getIntent();
        String callingPackage = activity.getCallingPackage();
        return (callingPackage != null || intent == null) ? callingPackage : OooO0o(intent);
    }

    public static void OooO0oO(@InterfaceC1485da Intent intent, @InterfaceC1485da ArrayList<Uri> arrayList) {
        ClipData clipData = new ClipData(null, new String[]{intent.getType()}, new ClipData.Item(intent.getCharSequenceExtra("android.intent.extra.TEXT"), intent.getStringExtra(C4672ooOoo0OO.OooO0O0), null, arrayList.get(0)));
        int size = arrayList.size();
        for (int i = 1; i < size; i++) {
            clipData.addItem(new ClipData.Item(arrayList.get(i)));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
    }
}
