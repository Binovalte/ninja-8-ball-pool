package androidx.emoji2.text;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.ninja.engine.AbstractC3745oOOooO0O;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C2578o00ooooo;
import com.ninja.engine.C3741oOOoo0oo;
import com.ninja.engine.DC;
import com.ninja.engine.EC;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2410o00OO0OO;
import com.ninja.engine.InterfaceC3024o0oOooo0;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC4385oo0ooo;
import com.ninja.engine.InterfaceC4663ooOoOooO;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2410o00OO0OO
public class OooO0OO {
    public static final String OooOOOO = "android.support.text.emoji.emojiCompat_metadataVersion";
    public static final String OooOOOo = "android.support.text.emoji.emojiCompat_replaceAll";
    public static final int OooOOo = 0;
    public static final int OooOOo0 = 3;
    public static final int OooOOoo = 1;
    public static final int OooOo = 0;
    public static final int OooOo0 = 0;
    public static final int OooOo00 = 2;
    public static final int OooOo0O = 1;
    public static final int OooOo0o = 2;
    public static final int OooOoO = 0;
    public static final int OooOoO0 = 1;
    public static final int OooOoOO = 1;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static final int OooOoo = Integer.MAX_VALUE;
    public static final int OooOoo0 = 2;
    public static final Object OooOooO = new Object();
    public static final Object OooOooo = new Object();

    @InterfaceC4385oo0ooo("INSTANCE_LOCK")
    @InterfaceC0711Ka
    public static volatile OooO0OO Oooo000 = null;

    @InterfaceC4385oo0ooo("CONFIG_LOCK")
    public static volatile boolean Oooo00O = false;
    public static final String Oooo00o = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.";
    public final boolean OooO;

    @InterfaceC4385oo0ooo("mInitLock")
    @InterfaceC1485da
    public final Set<AbstractC0231OooO0oO> OooO0O0;

    @InterfaceC1485da
    public final OooOO0 OooO0o;

    @InterfaceC1485da
    public final C0011OooO0OO OooO0o0;

    @InterfaceC1485da
    public final OooOOO0 OooO0oO;
    public final boolean OooO0oo;

    @InterfaceC0711Ka
    public final int[] OooOO0;
    public final boolean OooOO0O;
    public final int OooOO0o;
    public final OooO0o OooOOO;
    public final int OooOOO0;

    @InterfaceC1485da
    public final ReadWriteLock OooO00o = new ReentrantReadWriteLock();

    @InterfaceC4385oo0ooo("mInitLock")
    public volatile int OooO0OO = 3;

    @InterfaceC1485da
    public final Handler OooO0Oo = new Handler(Looper.getMainLooper());

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    @InterfaceC1300am(19)
    public static final class OooO0O0 extends C0011OooO0OO {
        public volatile C0234OooO0Oo OooO0O0;
        public volatile androidx.emoji2.text.OooO0o OooO0OO;

        public class OooO00o extends OooOO0O {
            public OooO00o() {
            }

            @Override // androidx.emoji2.text.OooO0OO.OooOO0O
            public void OooO00o(@InterfaceC0711Ka Throwable th) {
                OooO0O0.this.OooO00o.OooOo0O(th);
            }

            @Override // androidx.emoji2.text.OooO0OO.OooOO0O
            public void OooO0O0(@InterfaceC1485da androidx.emoji2.text.OooO0o oooO0o) {
                OooO0O0.this.OooOO0(oooO0o);
            }
        }

        public OooO0O0(OooO0OO oooO0OO) {
            super(oooO0OO);
        }

        @Override // androidx.emoji2.text.OooO0OO.C0011OooO0OO
        public void OooO(@InterfaceC1485da EditorInfo editorInfo) {
            editorInfo.extras.putInt(OooO0OO.OooOOOO, this.OooO0OO.OooO0oo());
            editorInfo.extras.putBoolean(OooO0OO.OooOOOo, this.OooO00o.OooO0oo);
        }

        @Override // androidx.emoji2.text.OooO0OO.C0011OooO0OO
        public String OooO00o() {
            String strOooo0oO = this.OooO0OO.OooO0oO().Oooo0oO();
            return strOooo0oO == null ? "" : strOooo0oO;
        }

        @Override // androidx.emoji2.text.OooO0OO.C0011OooO0OO
        public int OooO0O0(@InterfaceC1485da CharSequence charSequence, int i) {
            return this.OooO0O0.OooO0O0(charSequence, i);
        }

        @Override // androidx.emoji2.text.OooO0OO.C0011OooO0OO
        public int OooO0OO(CharSequence charSequence, int i) {
            return this.OooO0O0.OooO0Oo(charSequence, i);
        }

        @Override // androidx.emoji2.text.OooO0OO.C0011OooO0OO
        public int OooO0Oo(@InterfaceC1485da CharSequence charSequence, int i) {
            return this.OooO0O0.OooO0o0(charSequence, i);
        }

        @Override // androidx.emoji2.text.OooO0OO.C0011OooO0OO
        public boolean OooO0o(@InterfaceC1485da CharSequence charSequence, int i) {
            return this.OooO0O0.OooO0Oo(charSequence, i) == 1;
        }

        @Override // androidx.emoji2.text.OooO0OO.C0011OooO0OO
        public boolean OooO0o0(@InterfaceC1485da CharSequence charSequence) {
            return this.OooO0O0.OooO0OO(charSequence) == 1;
        }

        @Override // androidx.emoji2.text.OooO0OO.C0011OooO0OO
        public void OooO0oO() {
            try {
                this.OooO00o.OooO0o.OooO00o(new OooO00o());
            } catch (Throwable th) {
                this.OooO00o.OooOo0O(th);
            }
        }

        @Override // androidx.emoji2.text.OooO0OO.C0011OooO0OO
        public CharSequence OooO0oo(@InterfaceC1485da CharSequence charSequence, int i, int i2, int i3, boolean z) {
            return this.OooO0O0.OooOO0o(charSequence, i, i2, i3, z);
        }

        public void OooOO0(@InterfaceC1485da androidx.emoji2.text.OooO0o oooO0o) {
            if (oooO0o == null) {
                this.OooO00o.OooOo0O(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.OooO0OO = oooO0o;
            androidx.emoji2.text.OooO0o oooO0o2 = this.OooO0OO;
            OooOOO0 oooOOO0 = this.OooO00o.OooO0oO;
            OooO0o oooO0o3 = this.OooO00o.OooOOO;
            OooO0OO oooO0OO = this.OooO00o;
            this.OooO0O0 = new C0234OooO0Oo(oooO0o2, oooOOO0, oooO0o3, oooO0OO.OooO, oooO0OO.OooOO0, C3741oOOoo0oo.OooO00o());
            this.OooO00o.OooOo0o();
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0OO$OooO0OO, reason: collision with other inner class name */
    public static class C0011OooO0OO {
        public final OooO0OO OooO00o;

        public C0011OooO0OO(OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO;
        }

        public void OooO(@InterfaceC1485da EditorInfo editorInfo) {
        }

        public String OooO00o() {
            return "";
        }

        public int OooO0O0(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i) {
            return -1;
        }

        public int OooO0OO(CharSequence charSequence, int i) {
            return 0;
        }

        public int OooO0Oo(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i) {
            return -1;
        }

        public boolean OooO0o(@InterfaceC1485da CharSequence charSequence, int i) {
            return false;
        }

        public boolean OooO0o0(@InterfaceC1485da CharSequence charSequence) {
            return false;
        }

        public void OooO0oO() {
            this.OooO00o.OooOo0o();
        }

        public CharSequence OooO0oo(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, @InterfaceC4663ooOoOooO(from = 0) int i3, boolean z) {
            return charSequence;
        }
    }

    public static abstract class OooO0Oo {

        @InterfaceC1485da
        public final OooOO0 OooO00o;
        public OooOOO0 OooO0O0;
        public boolean OooO0OO;
        public boolean OooO0Oo;

        @InterfaceC0711Ka
        public Set<AbstractC0231OooO0oO> OooO0o;

        @InterfaceC0711Ka
        public int[] OooO0o0;
        public boolean OooO0oO;
        public int OooO0oo = -16711936;
        public int OooO = 0;

        @InterfaceC1485da
        public OooO0o OooOO0 = new androidx.emoji2.text.OooO0O0();

        public OooO0Oo(@InterfaceC1485da OooOO0 oooOO0) {
            C1827ih.OooOOO0(oooOO0, "metadataLoader cannot be null.");
            this.OooO00o = oooOO0;
        }

        @InterfaceC1485da
        public OooO0Oo OooO(boolean z) {
            return OooOO0(z, null);
        }

        @InterfaceC1485da
        public final OooOO0 OooO00o() {
            return this.OooO00o;
        }

        @InterfaceC1485da
        public OooO0Oo OooO0O0(@InterfaceC1485da AbstractC0231OooO0oO abstractC0231OooO0oO) {
            C1827ih.OooOOO0(abstractC0231OooO0oO, "initCallback cannot be null");
            if (this.OooO0o == null) {
                this.OooO0o = new C2578o00ooooo();
            }
            this.OooO0o.add(abstractC0231OooO0oO);
            return this;
        }

        @InterfaceC1485da
        public OooO0Oo OooO0OO(@InterfaceC3158oO0000O int i) {
            this.OooO0oo = i;
            return this;
        }

        @InterfaceC1485da
        public OooO0Oo OooO0Oo(boolean z) {
            this.OooO0oO = z;
            return this;
        }

        @InterfaceC1485da
        public OooO0Oo OooO0o(int i) {
            this.OooO = i;
            return this;
        }

        @InterfaceC1485da
        public OooO0Oo OooO0o0(@InterfaceC1485da OooO0o oooO0o) {
            C1827ih.OooOOO0(oooO0o, "GlyphChecker cannot be null");
            this.OooOO0 = oooO0o;
            return this;
        }

        @InterfaceC1485da
        public OooO0Oo OooO0oO(boolean z) {
            this.OooO0OO = z;
            return this;
        }

        @InterfaceC1485da
        public OooO0Oo OooO0oo(@InterfaceC1485da OooOOO0 oooOOO0) {
            this.OooO0O0 = oooOOO0;
            return this;
        }

        @InterfaceC1485da
        public OooO0Oo OooOO0(boolean z, @InterfaceC0711Ka List<Integer> list) {
            this.OooO0Oo = z;
            if (!z || list == null) {
                this.OooO0o0 = null;
            } else {
                this.OooO0o0 = new int[list.size()];
                Iterator<Integer> it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    this.OooO0o0[i] = it.next().intValue();
                    i++;
                }
                Arrays.sort(this.OooO0o0);
            }
            return this;
        }

        @InterfaceC1485da
        public OooO0Oo OooOO0O(@InterfaceC1485da AbstractC0231OooO0oO abstractC0231OooO0oO) {
            C1827ih.OooOOO0(abstractC0231OooO0oO, "initCallback cannot be null");
            Set<AbstractC0231OooO0oO> set = this.OooO0o;
            if (set != null) {
                set.remove(abstractC0231OooO0oO);
            }
            return this;
        }
    }

    public interface OooO0o {
        boolean OooO00o(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, @InterfaceC4663ooOoOooO(from = 0) int i3);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0OO$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static class C0230OooO0o0 implements OooOOO0 {
        @Override // androidx.emoji2.text.OooO0OO.OooOOO0
        @InterfaceC1300am(19)
        @InterfaceC1485da
        public AbstractC3745oOOooO0O OooO00o(@InterfaceC1485da DC dc) {
            return new EC(dc);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0OO$OooO0oO, reason: case insensitive filesystem */
    public static abstract class AbstractC0231OooO0oO {
        public void OooO00o(@InterfaceC0711Ka Throwable th) {
        }

        public void OooO0O0() {
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0OO$OooO0oo, reason: case insensitive filesystem */
    public static class RunnableC0232OooO0oo implements Runnable {
        public final List<AbstractC0231OooO0oO> OooOOoo;
        public final int OooOo0;
        public final Throwable OooOo00;

        public RunnableC0232OooO0oo(@InterfaceC1485da AbstractC0231OooO0oO abstractC0231OooO0oO, int i) {
            this(Arrays.asList((AbstractC0231OooO0oO) C1827ih.OooOOO0(abstractC0231OooO0oO, "initCallback cannot be null")), i, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.OooOOoo.size();
            int i = 0;
            if (this.OooOo0 != 1) {
                while (i < size) {
                    this.OooOOoo.get(i).OooO00o(this.OooOo00);
                    i++;
                }
            } else {
                while (i < size) {
                    this.OooOOoo.get(i).OooO0O0();
                    i++;
                }
            }
        }

        public RunnableC0232OooO0oo(@InterfaceC1485da Collection<AbstractC0231OooO0oO> collection, int i) {
            this(collection, i, null);
        }

        public RunnableC0232OooO0oo(@InterfaceC1485da Collection<AbstractC0231OooO0oO> collection, int i, @InterfaceC0711Ka Throwable th) {
            C1827ih.OooOOO0(collection, "initCallbacks cannot be null");
            this.OooOOoo = new ArrayList(collection);
            this.OooOo0 = i;
            this.OooOo00 = th;
        }
    }

    public interface OooOO0 {
        void OooO00o(@InterfaceC1485da OooOO0O oooOO0O);
    }

    public static abstract class OooOO0O {
        public abstract void OooO00o(@InterfaceC0711Ka Throwable th);

        public abstract void OooO0O0(@InterfaceC1485da androidx.emoji2.text.OooO0o oooO0o);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0OO$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0233OooOO0o {
    }

    public interface OooOOO0 {
        @InterfaceC1300am(19)
        @InterfaceC1485da
        AbstractC3745oOOooO0O OooO00o(@InterfaceC1485da DC dc);
    }

    public OooO0OO(@InterfaceC1485da OooO0Oo oooO0Oo) {
        this.OooO0oo = oooO0Oo.OooO0OO;
        this.OooO = oooO0Oo.OooO0Oo;
        this.OooOO0 = oooO0Oo.OooO0o0;
        this.OooOO0O = oooO0Oo.OooO0oO;
        this.OooOO0o = oooO0Oo.OooO0oo;
        this.OooO0o = oooO0Oo.OooO00o;
        this.OooOOO0 = oooO0Oo.OooO;
        this.OooOOO = oooO0Oo.OooOO0;
        C2578o00ooooo c2578o00ooooo = new C2578o00ooooo();
        this.OooO0O0 = c2578o00ooooo;
        OooOOO0 oooOOO0 = oooO0Oo.OooO0O0;
        this.OooO0oO = oooOOO0 == null ? new C0230OooO0o0() : oooOOO0;
        Set<AbstractC0231OooO0oO> set = oooO0Oo.OooO0o;
        if (set != null && !set.isEmpty()) {
            c2578o00ooooo.addAll(oooO0Oo.OooO0o);
        }
        this.OooO0o0 = new OooO0O0(this);
        OooOo0();
    }

    @InterfaceC1485da
    public static OooO0OO OooO0OO() {
        OooO0OO oooO0OO;
        synchronized (OooOooO) {
            oooO0OO = Oooo000;
            C1827ih.OooOOOO(oooO0OO != null, Oooo00o);
        }
        return oooO0OO;
    }

    public static boolean OooOO0(@InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da Editable editable, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, boolean z) {
        return C0234OooO0Oo.OooO0o(inputConnection, editable, i, i2, z);
    }

    public static boolean OooOO0O(@InterfaceC1485da Editable editable, int i, @InterfaceC1485da KeyEvent keyEvent) {
        return C0234OooO0Oo.OooO0oO(editable, i, keyEvent);
    }

    @InterfaceC0711Ka
    public static OooO0OO OooOOO(@InterfaceC1485da Context context) {
        return OooOOOO(context, null);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public static OooO0OO OooOOOO(@InterfaceC1485da Context context, @InterfaceC0711Ka androidx.emoji2.text.OooO00o.C0010OooO00o c0010OooO00o) {
        OooO0OO oooO0OO;
        if (Oooo00O) {
            return Oooo000;
        }
        if (c0010OooO00o == null) {
            c0010OooO00o = new androidx.emoji2.text.OooO00o.C0010OooO00o(null);
        }
        OooO0Oo OooO0OO = c0010OooO00o.OooO0OO(context);
        synchronized (OooOooo) {
            try {
                if (!Oooo00O) {
                    if (OooO0OO != null) {
                        OooOOOo(OooO0OO);
                    }
                    Oooo00O = true;
                }
                oooO0OO = Oooo000;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0OO;
    }

    @InterfaceC1485da
    public static OooO0OO OooOOOo(@InterfaceC1485da OooO0Oo oooO0Oo) {
        OooO0OO oooO0OO = Oooo000;
        if (oooO0OO == null) {
            synchronized (OooOooO) {
                try {
                    oooO0OO = Oooo000;
                    if (oooO0OO == null) {
                        oooO0OO = new OooO0OO(oooO0Oo);
                        Oooo000 = oooO0OO;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oooO0OO;
    }

    public static boolean OooOOo0() {
        return Oooo000 != null;
    }

    @InterfaceC1485da
    public static OooO0OO OooOoo(@InterfaceC1485da OooO0Oo oooO0Oo) {
        OooO0OO oooO0OO;
        synchronized (OooOooO) {
            oooO0OO = new OooO0OO(oooO0Oo);
            Oooo000 = oooO0OO;
        }
        return oooO0OO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.TESTS})
    @InterfaceC0711Ka
    public static OooO0OO OooOooO(@InterfaceC0711Ka OooO0OO oooO0OO) {
        OooO0OO oooO0OO2;
        synchronized (OooOooO) {
            Oooo000 = oooO0OO;
            oooO0OO2 = Oooo000;
        }
        return oooO0OO2;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.TESTS})
    public static void OooOooo(boolean z) {
        synchronized (OooOooo) {
            Oooo00O = z;
        }
    }

    public int OooO() {
        this.OooO00o.readLock().lock();
        try {
            return this.OooO0OO;
        } finally {
            this.OooO00o.readLock().unlock();
        }
    }

    @InterfaceC1485da
    public String OooO0Oo() {
        C1827ih.OooOOOO(OooOOoo(), "Not initialized yet");
        return this.OooO0o0.OooO00o();
    }

    public int OooO0o(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i) {
        C1827ih.OooOOOO(OooOOoo(), "Not initialized yet");
        C1827ih.OooOOO0(charSequence, "sequence cannot be null");
        return this.OooO0o0.OooO0OO(charSequence, i);
    }

    public int OooO0o0(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i) {
        return this.OooO0o0.OooO0O0(charSequence, i);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC3158oO0000O
    public int OooO0oO() {
        return this.OooOO0o;
    }

    public int OooO0oo(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i) {
        return this.OooO0o0.OooO0Oo(charSequence, i);
    }

    @Deprecated
    public boolean OooOO0o(@InterfaceC1485da CharSequence charSequence) {
        C1827ih.OooOOOO(OooOOoo(), "Not initialized yet");
        C1827ih.OooOOO0(charSequence, "sequence cannot be null");
        return this.OooO0o0.OooO0o0(charSequence);
    }

    @Deprecated
    public boolean OooOOO0(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i) {
        C1827ih.OooOOOO(OooOOoo(), "Not initialized yet");
        C1827ih.OooOOO0(charSequence, "sequence cannot be null");
        return this.OooO0o0.OooO0o(charSequence, i);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooOOo() {
        return this.OooOO0O;
    }

    public final boolean OooOOoo() {
        return OooO() == 1;
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC0711Ka
    public CharSequence OooOo(@InterfaceC0711Ka CharSequence charSequence) {
        return OooOoO0(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public final void OooOo0() {
        this.OooO00o.writeLock().lock();
        try {
            if (this.OooOOO0 == 0) {
                this.OooO0OO = 0;
            }
            this.OooO00o.writeLock().unlock();
            if (OooO() == 0) {
                this.OooO0o0.OooO0oO();
            }
        } catch (Throwable th) {
            this.OooO00o.writeLock().unlock();
            throw th;
        }
    }

    public void OooOo00() {
        C1827ih.OooOOOO(this.OooOOO0 == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (OooOOoo()) {
            return;
        }
        this.OooO00o.writeLock().lock();
        try {
            if (this.OooO0OO == 0) {
                this.OooO00o.writeLock().unlock();
                return;
            }
            this.OooO0OO = 0;
            this.OooO00o.writeLock().unlock();
            this.OooO0o0.OooO0oO();
        } catch (Throwable th) {
            this.OooO00o.writeLock().unlock();
            throw th;
        }
    }

    public void OooOo0O(@InterfaceC0711Ka Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.OooO00o.writeLock().lock();
        try {
            this.OooO0OO = 2;
            arrayList.addAll(this.OooO0O0);
            this.OooO0O0.clear();
            this.OooO00o.writeLock().unlock();
            this.OooO0Oo.post(new RunnableC0232OooO0oo(arrayList, this.OooO0OO, th));
        } catch (Throwable th2) {
            this.OooO00o.writeLock().unlock();
            throw th2;
        }
    }

    public void OooOo0o() {
        ArrayList arrayList = new ArrayList();
        this.OooO00o.writeLock().lock();
        try {
            this.OooO0OO = 1;
            arrayList.addAll(this.OooO0O0);
            this.OooO0O0.clear();
            this.OooO00o.writeLock().unlock();
            this.OooO0Oo.post(new RunnableC0232OooO0oo(arrayList, this.OooO0OO));
        } catch (Throwable th) {
            this.OooO00o.writeLock().unlock();
            throw th;
        }
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC0711Ka
    public CharSequence OooOoO(@InterfaceC0711Ka CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, @InterfaceC4663ooOoOooO(from = 0) int i3) {
        return OooOoOO(charSequence, i, i2, i3, 0);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC0711Ka
    public CharSequence OooOoO0(@InterfaceC0711Ka CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2) {
        return OooOoO(charSequence, i, i2, Integer.MAX_VALUE);
    }

    @InterfaceC3024o0oOooo0
    @InterfaceC0711Ka
    public CharSequence OooOoOO(@InterfaceC0711Ka CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, @InterfaceC4663ooOoOooO(from = 0) int i3, int i4) {
        boolean z;
        C1827ih.OooOOOO(OooOOoo(), "Not initialized yet");
        C1827ih.OooOO0(i, "start cannot be negative");
        C1827ih.OooOO0(i2, "end cannot be negative");
        C1827ih.OooOO0(i3, "maxEmojiCount cannot be negative");
        C1827ih.OooO0O0(i <= i2, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        C1827ih.OooO0O0(i <= charSequence.length(), "start should be < than charSequence length");
        C1827ih.OooO0O0(i2 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        if (i4 != 1) {
            z = i4 != 2 ? this.OooO0oo : false;
        } else {
            z = true;
        }
        return this.OooO0o0.OooO0oo(charSequence, i, i2, i3, z);
    }

    public void OooOoo0(@InterfaceC1485da AbstractC0231OooO0oO abstractC0231OooO0oO) {
        C1827ih.OooOOO0(abstractC0231OooO0oO, "initCallback cannot be null");
        this.OooO00o.writeLock().lock();
        try {
            if (this.OooO0OO == 1 || this.OooO0OO == 2) {
                this.OooO0Oo.post(new RunnableC0232OooO0oo(abstractC0231OooO0oO, this.OooO0OO));
            } else {
                this.OooO0O0.add(abstractC0231OooO0oO);
            }
        } finally {
            this.OooO00o.writeLock().unlock();
        }
    }

    public void Oooo000(@InterfaceC1485da AbstractC0231OooO0oO abstractC0231OooO0oO) {
        C1827ih.OooOOO0(abstractC0231OooO0oO, "initCallback cannot be null");
        this.OooO00o.writeLock().lock();
        try {
            this.OooO0O0.remove(abstractC0231OooO0oO);
        } finally {
            this.OooO00o.writeLock().unlock();
        }
    }

    public void Oooo00O(@InterfaceC1485da EditorInfo editorInfo) {
        if (!OooOOoo() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.OooO0o0.OooO(editorInfo);
    }
}
