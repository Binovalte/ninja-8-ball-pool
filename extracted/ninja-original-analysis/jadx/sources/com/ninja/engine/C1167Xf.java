package com.ninja.engine;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.Xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1167Xf {
    public static final String OooO = "uri";
    public static final String OooO0oO = "name";
    public static final String OooO0oo = "icon";
    public static final String OooOO0 = "key";
    public static final String OooOO0O = "isBot";
    public static final String OooOO0o = "isImportant";

    @InterfaceC0711Ka
    public CharSequence OooO00o;

    @InterfaceC0711Ka
    public IconCompat OooO0O0;

    @InterfaceC0711Ka
    public String OooO0OO;

    @InterfaceC0711Ka
    public String OooO0Oo;
    public boolean OooO0o;
    public boolean OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.Xf$OooO00o */
    @InterfaceC1300am(22)
    public static class OooO00o {
        public static C1167Xf OooO00o(PersistableBundle persistableBundle) {
            return new OooO0OO().OooO0o(persistableBundle.getString("name")).OooO0oO(persistableBundle.getString("uri")).OooO0o0(persistableBundle.getString(C1167Xf.OooOO0)).OooO0O0(persistableBundle.getBoolean(C1167Xf.OooOO0O)).OooO0Oo(persistableBundle.getBoolean(C1167Xf.OooOO0o)).OooO00o();
        }

        public static PersistableBundle OooO0O0(C1167Xf c1167Xf) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = c1167Xf.OooO00o;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", c1167Xf.OooO0OO);
            persistableBundle.putString(C1167Xf.OooOO0, c1167Xf.OooO0Oo);
            persistableBundle.putBoolean(C1167Xf.OooOO0O, c1167Xf.OooO0o0);
            persistableBundle.putBoolean(C1167Xf.OooOO0o, c1167Xf.OooO0o);
            return persistableBundle;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Xf$OooO0O0 */
    @InterfaceC1300am(28)
    public static class OooO0O0 {
        public static C1167Xf OooO00o(Person person) {
            return new OooO0OO().OooO0o(person.getName()).OooO0OO(person.getIcon() != null ? IconCompat.OooO0oO(person.getIcon()) : null).OooO0oO(person.getUri()).OooO0o0(person.getKey()).OooO0O0(person.isBot()).OooO0Oo(person.isImportant()).OooO00o();
        }

        public static Person OooO0O0(C1167Xf c1167Xf) {
            return new Person.Builder().setName(c1167Xf.OooO0o()).setIcon(c1167Xf.OooO0Oo() != null ? c1167Xf.OooO0Oo().Oooo000() : null).setUri(c1167Xf.OooO0oO()).setKey(c1167Xf.OooO0o0()).setBot(c1167Xf.OooO0oo()).setImportant(c1167Xf.OooO()).build();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Xf$OooO0OO */
    public static class OooO0OO {

        @InterfaceC0711Ka
        public CharSequence OooO00o;

        @InterfaceC0711Ka
        public IconCompat OooO0O0;

        @InterfaceC0711Ka
        public String OooO0OO;

        @InterfaceC0711Ka
        public String OooO0Oo;
        public boolean OooO0o;
        public boolean OooO0o0;

        public OooO0OO() {
        }

        @InterfaceC1485da
        public C1167Xf OooO00o() {
            return new C1167Xf(this);
        }

        @InterfaceC1485da
        public OooO0OO OooO0O0(boolean z) {
            this.OooO0o0 = z;
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0OO(@InterfaceC0711Ka IconCompat iconCompat) {
            this.OooO0O0 = iconCompat;
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0Oo(boolean z) {
            this.OooO0o = z;
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0o(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO00o = charSequence;
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0o0(@InterfaceC0711Ka String str) {
            this.OooO0Oo = str;
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0oO(@InterfaceC0711Ka String str) {
            this.OooO0OO = str;
            return this;
        }

        public OooO0OO(C1167Xf c1167Xf) {
            this.OooO00o = c1167Xf.OooO00o;
            this.OooO0O0 = c1167Xf.OooO0O0;
            this.OooO0OO = c1167Xf.OooO0OO;
            this.OooO0Oo = c1167Xf.OooO0Oo;
            this.OooO0o0 = c1167Xf.OooO0o0;
            this.OooO0o = c1167Xf.OooO0o;
        }
    }

    public C1167Xf(OooO0OO oooO0OO) {
        this.OooO00o = oooO0OO.OooO00o;
        this.OooO0O0 = oooO0OO.OooO0O0;
        this.OooO0OO = oooO0OO.OooO0OO;
        this.OooO0Oo = oooO0OO.OooO0Oo;
        this.OooO0o0 = oooO0OO.OooO0o0;
        this.OooO0o = oooO0OO.OooO0o;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(28)
    @InterfaceC1485da
    public static C1167Xf OooO00o(@InterfaceC1485da Person person) {
        return OooO0O0.OooO00o(person);
    }

    @InterfaceC1485da
    public static C1167Xf OooO0O0(@InterfaceC1485da Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        return new OooO0OO().OooO0o(bundle.getCharSequence("name")).OooO0OO(bundle2 != null ? IconCompat.OooO0o0(bundle2) : null).OooO0oO(bundle.getString("uri")).OooO0o0(bundle.getString(OooOO0)).OooO0O0(bundle.getBoolean(OooOO0O)).OooO0Oo(bundle.getBoolean(OooOO0o)).OooO00o();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(22)
    @InterfaceC1485da
    public static C1167Xf OooO0OO(@InterfaceC1485da PersistableBundle persistableBundle) {
        return OooO00o.OooO00o(persistableBundle);
    }

    public boolean OooO() {
        return this.OooO0o;
    }

    @InterfaceC0711Ka
    public IconCompat OooO0Oo() {
        return this.OooO0O0;
    }

    @InterfaceC0711Ka
    public CharSequence OooO0o() {
        return this.OooO00o;
    }

    @InterfaceC0711Ka
    public String OooO0o0() {
        return this.OooO0Oo;
    }

    @InterfaceC0711Ka
    public String OooO0oO() {
        return this.OooO0OO;
    }

    public boolean OooO0oo() {
        return this.OooO0o0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1485da
    public String OooOO0() {
        String str = this.OooO0OO;
        if (str != null) {
            return str;
        }
        if (this.OooO00o == null) {
            return "";
        }
        return "name:" + ((Object) this.OooO00o);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(28)
    @InterfaceC1485da
    public Person OooOO0O() {
        return OooO0O0.OooO0O0(this);
    }

    @InterfaceC1485da
    public OooO0OO OooOO0o() {
        return new OooO0OO(this);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(22)
    @InterfaceC1485da
    public PersistableBundle OooOOO() {
        return OooO00o.OooO0O0(this);
    }

    @InterfaceC1485da
    public Bundle OooOOO0() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.OooO00o);
        IconCompat iconCompat = this.OooO0O0;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.OooOooo() : null);
        bundle.putString("uri", this.OooO0OO);
        bundle.putString(OooOO0, this.OooO0Oo);
        bundle.putBoolean(OooOO0O, this.OooO0o0);
        bundle.putBoolean(OooOO0o, this.OooO0o);
        return bundle;
    }

    public boolean equals(@InterfaceC0711Ka Object obj) {
        if (obj == null || !(obj instanceof C1167Xf)) {
            return false;
        }
        C1167Xf c1167Xf = (C1167Xf) obj;
        String strOooO0o0 = OooO0o0();
        String strOooO0o1 = c1167Xf.OooO0o0();
        if (strOooO0o0 == null && strOooO0o1 == null) {
            return Objects.equals(Objects.toString(OooO0o()), Objects.toString(c1167Xf.OooO0o())) && Objects.equals(OooO0oO(), c1167Xf.OooO0oO()) && Boolean.valueOf(OooO0oo()).equals(Boolean.valueOf(c1167Xf.OooO0oo())) && Boolean.valueOf(OooO()).equals(Boolean.valueOf(c1167Xf.OooO()));
        }
        return Objects.equals(strOooO0o0, strOooO0o1);
    }

    public int hashCode() {
        String strOooO0o0 = OooO0o0();
        return strOooO0o0 != null ? strOooO0o0.hashCode() : Objects.hash(OooO0o(), OooO0oO(), Boolean.valueOf(OooO0oo()), Boolean.valueOf(OooO()));
    }
}
