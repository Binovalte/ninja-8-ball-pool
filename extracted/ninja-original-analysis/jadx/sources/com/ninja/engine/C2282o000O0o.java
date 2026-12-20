package com.ninja.engine;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.app.framework.BlackBoxCore;
import com.app.framework.core.env.BEnvironment;
import com.google.android.material.button.MaterialButton;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ninja.engine.o000O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2282o000O0o extends RecyclerView.AbstractC0314OooO0oo<OooO00o> {
    public OooO0O0 OooO0oO;
    public final List<C2281o000O0Oo> OooO0Oo = new ArrayList();
    public int OooO0o0 = -1;
    public int OooO0o = -1;

    /* JADX INFO: renamed from: com.ninja.engine.o000O0o$OooO00o */
    public class OooO00o extends RecyclerView.AbstractC0333Oooo00o {
        public final TextView Oooo;
        public final CardView Oooo0;
        public final View Oooo0O0;
        public final View Oooo0OO;
        public final TextView Oooo0o;
        public final View Oooo0o0;
        public final TextView Oooo0oO;
        public final TextView Oooo0oo;
        public final MaterialButton OoooO;
        public final ImageView OoooO0;
        public final ImageView OoooO00;
        public final MaterialButton OoooO0O;
        public final MaterialButton OoooOO0;
        public final MaterialButton OoooOOO;
        public final MaterialButton o000oOoO;

        public OooO00o(View view) {
            super(view);
            this.Oooo0 = (CardView) view.findViewById(C1201Yi.OooO0o.OooOo00);
            this.Oooo0O0 = view.findViewById(C1201Yi.OooO0o.OoooOOo);
            this.Oooo0OO = view.findViewById(C1201Yi.OooO0o.OoooOoO);
            this.Oooo0o0 = view.findViewById(C1201Yi.OooO0o.OoooOo0);
            this.Oooo0o = (TextView) view.findViewById(C1201Yi.OooO0o.OooO00o);
            this.Oooo0oO = (TextView) view.findViewById(C1201Yi.OooO0o.o000O0);
            this.Oooo0oo = (TextView) view.findViewById(C1201Yi.OooO0o.o000O0Oo);
            this.Oooo = (TextView) view.findViewById(C1201Yi.OooO0o.OooOoO0);
            this.OoooO00 = (ImageView) view.findViewById(C1201Yi.OooO0o.OoooO0);
            this.OoooO0 = (ImageView) view.findViewById(C1201Yi.OooO0o.OooO0oo);
            this.OoooO0O = (MaterialButton) view.findViewById(C1201Yi.OooO0o.OooOOo);
            this.OoooO = (MaterialButton) view.findViewById(C1201Yi.OooO0o.OooOOOO);
            this.OoooOO0 = (MaterialButton) view.findViewById(C1201Yi.OooO0o.OooOO0O);
            this.o000oOoO = (MaterialButton) view.findViewById(C1201Yi.OooO0o.OooO);
            this.OoooOOO = (MaterialButton) view.findViewById(C1201Yi.OooO0o.OooOO0o);
        }

        public final void OoooOOo(MaterialButton materialButton, Context context, boolean z) {
            if (!z) {
                materialButton.setIcon(null);
            } else {
                materialButton.setIcon(C3284oO0O0oO.OooOO0o(context, C1201Yi.C1203OooO0o0.Oooooo0));
                materialButton.setIconTint(null);
            }
        }

        public void OoooOo0(C2281o000O0Oo c2281o000O0Oo, int i, boolean z) {
            MaterialButton materialButton;
            int i2;
            this.Oooo0oO.setText(c2281o000O0Oo.OooO0O0());
            String strTrim = c2281o000O0Oo.OooO0O0() == null ? "" : c2281o000O0Oo.OooO0O0().trim();
            this.Oooo0o.setText(strTrim.isEmpty() ? "?" : strTrim.substring(0, 1).toUpperCase());
            boolean z2 = i == C2282o000O0o.this.OooO0o;
            this.Oooo0o0.setVisibility(z2 ? 0 : 8);
            this.OoooO00.setRotation(z2 ? 90.0f : 0.0f);
            Context context = this.OooO00o.getContext();
            boolean zOoooOO0 = C2282o000O0o.OoooOO0(context, c2281o000O0Oo.OooO0Oo());
            boolean zOoooO = C2282o000O0o.OoooO(c2281o000O0Oo.OooO0Oo());
            boolean zO000oOoO = C2282o000O0o.o000oOoO(c2281o000O0Oo.OooO0Oo());
            OoooOOo(this.OoooOO0, context, zOoooOO0);
            OoooOOo(this.o000oOoO, context, zOoooO);
            OoooOOo(this.OoooOOO, context, zO000oOoO);
            View view = this.Oooo0O0;
            if (z) {
                view.setBackgroundResource(C1201Yi.C1203OooO0o0.OooO0O0);
                this.Oooo0o.setBackgroundResource(C1201Yi.C1203OooO0o0.OooO0o0);
                this.Oooo0oo.setText(C1201Yi.OooOO0.OooO0o);
                this.Oooo.setVisibility(0);
                this.OoooO0O.setText(C1201Yi.OooOO0.OooO0oo);
                this.OoooO0O.setEnabled(false);
                materialButton = this.OoooO0O;
                i2 = -12963994;
            } else {
                view.setBackgroundResource(C1201Yi.C1203OooO0o0.OooO0OO);
                this.Oooo0o.setBackgroundResource(C1201Yi.C1203OooO0o0.OooO0o);
                this.Oooo0oo.setText(C1201Yi.OooOO0.OooO0oO);
                this.Oooo.setVisibility(8);
                this.OoooO0O.setText(C1201Yi.OooOO0.o000OOoO);
                this.OoooO0O.setEnabled(true);
                materialButton = this.OoooO0O;
                i2 = -7709441;
            }
            materialButton.setBackgroundColor(i2);
            this.Oooo0OO.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.o0000oOo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.OooOOoo.OoooOoO(view2);
                }
            });
            this.OoooO0.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.o0000oo0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.OooOOoo.OoooOoo(view2);
                }
            });
            this.OoooO0O.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.o0000ooO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.OooOOoo.Ooooo00(view2);
                }
            });
            this.OoooO.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.o000
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.OooOOoo.Ooooo0o(view2);
                }
            });
            this.OoooOO0.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.o000O000
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.OooOOoo.OooooO0(view2);
                }
            });
            this.o000oOoO.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.o000OoO
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.OooOOoo.OooooOO(view2);
                }
            });
        }

        public final /* synthetic */ void OoooOoO(View view) {
            int iOooOO0O = OooOO0O();
            if (iOooOO0O < 0 || iOooOO0O >= C2282o000O0o.this.OooO0Oo.size()) {
                return;
            }
            C2282o000O0o.this.OooooO0(iOooOO0O);
        }

        public final /* synthetic */ void OoooOoo(View view) {
            int iOooOO0O;
            if (C2282o000O0o.this.OooO0oO == null || (iOooOO0O = OooOO0O()) < 0 || iOooOO0O >= C2282o000O0o.this.OooO0Oo.size()) {
                return;
            }
            C2282o000O0o.this.OooO0oO.OooO0Oo((C2281o000O0Oo) C2282o000O0o.this.OooO0Oo.get(iOooOO0O), iOooOO0O);
        }

        public final /* synthetic */ void Ooooo00(View view) {
            int iOooOO0O;
            if (C2282o000O0o.this.OooO0oO == null || (iOooOO0O = OooOO0O()) < 0 || iOooOO0O >= C2282o000O0o.this.OooO0Oo.size()) {
                return;
            }
            C2282o000O0o.this.OooO0oO.OooO0OO((C2281o000O0Oo) C2282o000O0o.this.OooO0Oo.get(iOooOO0O), iOooOO0O);
        }

        public final /* synthetic */ void Ooooo0o(View view) {
            int iOooOO0O;
            if (C2282o000O0o.this.OooO0oO == null || (iOooOO0O = OooOO0O()) < 0 || iOooOO0O >= C2282o000O0o.this.OooO0Oo.size()) {
                return;
            }
            C2282o000O0o.this.OooO0oO.OooO00o((C2281o000O0Oo) C2282o000O0o.this.OooO0Oo.get(iOooOO0O), iOooOO0O);
        }

        public final /* synthetic */ void OooooO0(View view) {
            int iOooOO0O;
            if (C2282o000O0o.this.OooO0oO == null || (iOooOO0O = OooOO0O()) < 0 || iOooOO0O >= C2282o000O0o.this.OooO0Oo.size()) {
                return;
            }
            C2282o000O0o.this.OooO0oO.OooO0O0((C2281o000O0Oo) C2282o000O0o.this.OooO0Oo.get(iOooOO0O), iOooOO0O);
        }

        public final /* synthetic */ void OooooOO(View view) {
            int iOooOO0O;
            if (C2282o000O0o.this.OooO0oO == null || (iOooOO0O = OooOO0O()) < 0 || iOooOO0O >= C2282o000O0o.this.OooO0Oo.size()) {
                return;
            }
            C2282o000O0o.this.OooO0oO.OooO0o0((C2281o000O0Oo) C2282o000O0o.this.OooO0Oo.get(iOooOO0O), iOooOO0O);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000O0o$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o(C2281o000O0Oo c2281o000O0Oo, int i);

        void OooO0O0(C2281o000O0Oo c2281o000O0Oo, int i);

        void OooO0OO(C2281o000O0Oo c2281o000O0Oo, int i);

        void OooO0Oo(C2281o000O0Oo c2281o000O0Oo, int i);

        void OooO0o0(C2281o000O0Oo c2281o000O0Oo, int i);
    }

    public static boolean OoooO(int i) {
        try {
            return new File(BEnvironment.getDataDir(C4493ooO0oo0o.o000Ooo, i), "shared_prefs/com.facebook.AccessTokenManager.SharedPreferences.xml").exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean OoooOO0(Context context, int i) {
        try {
            String hostPkg = BlackBoxCore.getHostPkg();
            if (hostPkg == null || hostPkg.isEmpty()) {
                hostPkg = context.getPackageName();
            }
            return new File(context.createPackageContext(hostPkg, 2).getFilesDir(), "gsi_cached_token_u" + i).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public static byte[] OoooOo0(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return bArr;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean o000oOoO(int i) {
        try {
            File file = new File(new File(BEnvironment.getDataDir(C4493ooO0oo0o.o000Ooo, i), "files"), "Contents/Documents/__user_defaults__");
            File file2 = new File(file, "__default__.plist");
            File file3 = new File(file, "56.22.0.plist");
            StringBuilder sb = new StringBuilder();
            sb.append("hasGuestAccount userId=");
            sb.append(i);
            sb.append(" defaultPlist=");
            sb.append(file2.getAbsolutePath());
            sb.append(" exists=");
            sb.append(file2.exists());
            sb.append(" size=");
            sb.append(file2.exists() ? file2.length() : 0L);
            if (!file2.exists() && !file3.exists()) {
                return false;
            }
            if (!file2.exists()) {
                file2 = file3;
            }
            long length = file2.length();
            if (length < 180) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("hasGuestAccount: size=");
                sb2.append(length);
                sb2.append(" < 180 threshold -> false");
                return false;
            }
            byte[] bArrOoooOo0 = OoooOo0(file2);
            if (bArrOoooOo0 == null) {
                return false;
            }
            Matcher matcher = Pattern.compile("(\\d{8,12})").matcher(new String(bArrOoooOo0, StandardCharsets.UTF_8));
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                if (!strGroup.startsWith("20") && !strGroup.startsWith("19") && !strGroup.startsWith("56")) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("hasGuestAccount: found playerId-like=");
                    sb3.append(strGroup);
                    sb3.append(" -> true");
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO0oO() {
        return this.OooO0Oo.size();
    }

    public void Oooo(C2281o000O0Oo c2281o000O0Oo) {
        this.OooO0Oo.add(c2281o000O0Oo);
        OooOOOo(this.OooO0Oo.size() - 1);
    }

    public int OoooO0() {
        return this.OooO0o0;
    }

    public List<C2281o000O0Oo> OoooO00() {
        return new ArrayList(this.OooO0Oo);
    }

    public int OoooO0O() {
        return this.OooO0o;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    /* JADX INFO: renamed from: OoooOOO, reason: merged with bridge method [inline-methods] */
    public void OooOo(@InterfaceC1485da OooO00o oooO00o, int i) {
        oooO00o.OoooOo0(this.OooO0Oo.get(i), i, i == this.OooO0o0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooOOo, reason: merged with bridge method [inline-methods] */
    public OooO00o OooOoO(@InterfaceC1485da ViewGroup viewGroup, int i) {
        return new OooO00o(LayoutInflater.from(viewGroup.getContext()).inflate(C1201Yi.C1204OooO0oO.OooOo00, viewGroup, false));
    }

    public void OoooOoO(int i) {
        int i2;
        if (i < 0 || i >= this.OooO0Oo.size()) {
            return;
        }
        int i3 = this.OooO0o0;
        if (i != i3) {
            i2 = i < i3 ? i3 - 1 : -1;
            this.OooO0Oo.remove(i);
            OooOo0O(i);
        }
        this.OooO0o0 = i2;
        this.OooO0Oo.remove(i);
        OooOo0O(i);
    }

    public void OoooOoo(int i, String str) {
        if (i < 0 || i >= this.OooO0Oo.size()) {
            return;
        }
        this.OooO0Oo.get(i).OooO0oO(str);
        OooOOO(i);
    }

    public void Ooooo00(int i) {
        int i2 = this.OooO0o0;
        if (i2 >= 0 && i2 < this.OooO0Oo.size()) {
            this.OooO0Oo.get(this.OooO0o0).OooO0o(false);
            OooOOO(this.OooO0o0);
        }
        this.OooO0o0 = i;
        if (i < 0 || i >= this.OooO0Oo.size()) {
            return;
        }
        this.OooO0Oo.get(i).OooO0o(true);
        OooOOO(i);
    }

    public void Ooooo0o(List<C2281o000O0Oo> list) {
        this.OooO0Oo.clear();
        this.OooO0Oo.addAll(list);
        this.OooO0o0 = -1;
        this.OooO0o = -1;
        for (int i = 0; i < this.OooO0Oo.size(); i++) {
            if (this.OooO0Oo.get(i).OooO0o0()) {
                this.OooO0o0 = i;
                break;
            }
        }
        OooOOO0();
    }

    public void OooooO0(int i) {
        int i2 = this.OooO0o;
        if (i2 == i) {
            this.OooO0o = -1;
        } else {
            this.OooO0o = i;
            if (i2 >= 0 && i2 < this.OooO0Oo.size()) {
                OooOOO(i2);
            }
            if (i < 0 || i >= this.OooO0Oo.size()) {
                return;
            }
        }
        OooOOO(i);
    }

    public void OooooOO(OooO0O0 oooO0O0) {
        this.OooO0oO = oooO0O0;
    }
}
