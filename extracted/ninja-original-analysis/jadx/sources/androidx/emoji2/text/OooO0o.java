package androidx.emoji2.text;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.util.SparseArray;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C5266u6;
import com.ninja.engine.C5331v6;
import com.ninja.engine.C5590zA;
import com.ninja.engine.DC;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2410o00OO0OO;
import com.ninja.engine.PH;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(19)
@InterfaceC2410o00OO0OO
public final class OooO0o {
    public static final String OooO0o = "EmojiCompat.MetadataRepo.create";
    public static final int OooO0o0 = 1024;

    @InterfaceC1485da
    public final C5266u6 OooO00o;

    @InterfaceC1485da
    public final char[] OooO0O0;

    @InterfaceC1485da
    public final OooO00o OooO0OO = new OooO00o(1024);

    @InterfaceC1485da
    public final Typeface OooO0Oo;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static class OooO00o {
        public final SparseArray<OooO00o> OooO00o;
        public DC OooO0O0;

        public OooO00o() {
            this(1);
        }

        public OooO00o OooO00o(int i) {
            SparseArray<OooO00o> sparseArray = this.OooO00o;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i);
        }

        public final DC OooO0O0() {
            return this.OooO0O0;
        }

        public void OooO0OO(@InterfaceC1485da DC dc, int i, int i2) {
            OooO00o OooO00o = OooO00o(dc.OooO0O0(i));
            if (OooO00o == null) {
                OooO00o = new OooO00o();
                this.OooO00o.put(dc.OooO0O0(i), OooO00o);
            }
            if (i2 > i) {
                OooO00o.OooO0OO(dc, i + 1, i2);
            } else {
                OooO00o.OooO0O0 = dc;
            }
        }

        public OooO00o(int i) {
            this.OooO00o = new SparseArray<>(i);
        }
    }

    public OooO0o(@InterfaceC1485da Typeface typeface, @InterfaceC1485da C5266u6 c5266u6) {
        this.OooO0Oo = typeface;
        this.OooO00o = c5266u6;
        this.OooO0O0 = new char[c5266u6.Oooo0OO() * 2];
        OooO00o(c5266u6);
    }

    @InterfaceC1485da
    public static OooO0o OooO0O0(@InterfaceC1485da AssetManager assetManager, @InterfaceC1485da String str) throws IOException {
        try {
            C5590zA.OooO0O0(OooO0o);
            return new OooO0o(Typeface.createFromAsset(assetManager, str), C5331v6.OooO0O0(assetManager, str));
        } finally {
            C5590zA.OooO0Oo();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.TESTS})
    @InterfaceC1485da
    public static OooO0o OooO0OO(@InterfaceC1485da Typeface typeface) {
        try {
            C5590zA.OooO0O0(OooO0o);
            return new OooO0o(typeface, new C5266u6());
        } finally {
            C5590zA.OooO0Oo();
        }
    }

    @InterfaceC1485da
    public static OooO0o OooO0Oo(@InterfaceC1485da Typeface typeface, @InterfaceC1485da InputStream inputStream) throws IOException {
        try {
            C5590zA.OooO0O0(OooO0o);
            return new OooO0o(typeface, C5331v6.OooO0OO(inputStream));
        } finally {
            C5590zA.OooO0Oo();
        }
    }

    @InterfaceC1485da
    public static OooO0o OooO0o0(@InterfaceC1485da Typeface typeface, @InterfaceC1485da ByteBuffer byteBuffer) throws IOException {
        try {
            C5590zA.OooO0O0(OooO0o);
            return new OooO0o(typeface, C5331v6.OooO0Oo(byteBuffer));
        } finally {
            C5590zA.OooO0Oo();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public OooO00o OooO() {
        return this.OooO0OO;
    }

    public final void OooO00o(C5266u6 c5266u6) {
        int iOooo0OO = c5266u6.Oooo0OO();
        for (int i = 0; i < iOooo0OO; i++) {
            DC dc = new DC(this, i);
            Character.toChars(dc.OooO0oO(), this.OooO0O0, i * 2);
            OooOO0O(dc);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public char[] OooO0o() {
        return this.OooO0O0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public C5266u6 OooO0oO() {
        return this.OooO00o;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public int OooO0oo() {
        return this.OooO00o.OoooO0O();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public Typeface OooOO0() {
        return this.OooO0Oo;
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OooOO0O(@InterfaceC1485da DC dc) {
        C1827ih.OooOOO0(dc, "emoji metadata cannot be null");
        C1827ih.OooO0O0(dc.OooO0OO() > 0, "invalid metadata codepoint length");
        this.OooO0OO.OooO0OO(dc, 0, dc.OooO0OO() - 1);
    }
}
