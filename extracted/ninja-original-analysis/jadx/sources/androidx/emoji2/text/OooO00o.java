package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C4153oo00Ooo;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.PH;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OooO00o {

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO00o$OooO00o, reason: collision with other inner class name */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static class C0010OooO00o {

        @InterfaceC1485da
        public static final String OooO0O0 = "emoji2.text.DefaultEmojiConfig";

        @InterfaceC1485da
        public static final String OooO0OO = "androidx.content.action.LOAD_EMOJI_FONT";

        @InterfaceC1485da
        public static final String OooO0Oo = "emojicompat-emoji-font";
        public final OooO0O0 OooO00o;

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        public C0010OooO00o(@InterfaceC0711Ka OooO0O0 oooO0O0) {
            this.OooO00o = oooO0O0 == null ? OooO0o0() : oooO0O0;
        }

        @InterfaceC1485da
        public static OooO0O0 OooO0o0() {
            return Build.VERSION.SDK_INT >= 28 ? new C0229OooO0Oo() : new OooO0OO();
        }

        @InterfaceC0711Ka
        public final androidx.emoji2.text.OooO0OO.OooO0Oo OooO00o(@InterfaceC1485da Context context, @InterfaceC0711Ka C4153oo00Ooo c4153oo00Ooo) {
            if (c4153oo00Ooo == null) {
                return null;
            }
            return new C0236OooO0o0(context, c4153oo00Ooo);
        }

        @InterfaceC1485da
        public final List<List<byte[]>> OooO0O0(@InterfaceC1485da Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @InterfaceC0711Ka
        public androidx.emoji2.text.OooO0OO.OooO0Oo OooO0OO(@InterfaceC1485da Context context) {
            return OooO00o(context, OooO0oo(context));
        }

        @InterfaceC1485da
        public final C4153oo00Ooo OooO0Oo(@InterfaceC1485da ProviderInfo providerInfo, @InterfaceC1485da PackageManager packageManager) throws PackageManager.NameNotFoundException {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new C4153oo00Ooo(str, str2, OooO0Oo, OooO0O0(this.OooO00o.OooO0O0(packageManager, str2)));
        }

        public final boolean OooO0o(@InterfaceC0711Ka ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        @InterfaceC0711Ka
        public final ProviderInfo OooO0oO(@InterfaceC1485da PackageManager packageManager) {
            Iterator<ResolveInfo> it = this.OooO00o.OooO0OO(packageManager, new Intent(OooO0OO), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfoOooO00o = this.OooO00o.OooO00o(it.next());
                if (OooO0o(providerInfoOooO00o)) {
                    return providerInfoOooO00o;
                }
            }
            return null;
        }

        @PH
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @InterfaceC0711Ka
        public C4153oo00Ooo OooO0oo(@InterfaceC1485da Context context) {
            PackageManager packageManager = context.getPackageManager();
            C1827ih.OooOOO0(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoOooO0oO = OooO0oO(packageManager);
            if (providerInfoOooO0oO == null) {
                return null;
            }
            try {
                return OooO0Oo(providerInfoOooO0oO, packageManager);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static class OooO0O0 {
        @InterfaceC0711Ka
        public ProviderInfo OooO00o(@InterfaceC1485da ResolveInfo resolveInfo) {
            throw new IllegalStateException("Unable to get provider info prior to API 19");
        }

        @InterfaceC1485da
        public Signature[] OooO0O0(@InterfaceC1485da PackageManager packageManager, @InterfaceC1485da String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        @InterfaceC1485da
        public List<ResolveInfo> OooO0OO(@InterfaceC1485da PackageManager packageManager, @InterfaceC1485da Intent intent, int i) {
            return Collections.emptyList();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1300am(19)
    public static class OooO0OO extends OooO0O0 {
        @Override // androidx.emoji2.text.OooO00o.OooO0O0
        @InterfaceC0711Ka
        public ProviderInfo OooO00o(@InterfaceC1485da ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.OooO00o.OooO0O0
        @InterfaceC1485da
        public List<ResolveInfo> OooO0OO(@InterfaceC1485da PackageManager packageManager, @InterfaceC1485da Intent intent, int i) {
            return packageManager.queryIntentContentProviders(intent, i);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1300am(28)
    public static class C0229OooO0Oo extends OooO0OO {
        @Override // androidx.emoji2.text.OooO00o.OooO0O0
        @InterfaceC1485da
        public Signature[] OooO0O0(@InterfaceC1485da PackageManager packageManager, @InterfaceC1485da String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    @InterfaceC0711Ka
    public static C0236OooO0o0 OooO00o(@InterfaceC1485da Context context) {
        return (C0236OooO0o0) new C0010OooO00o(null).OooO0OO(context);
    }
}
