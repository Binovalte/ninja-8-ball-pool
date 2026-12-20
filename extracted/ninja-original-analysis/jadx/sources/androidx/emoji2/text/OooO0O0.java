package androidx.emoji2.text;

import android.os.Build;
import android.text.TextPaint;
import com.ninja.engine.C1824id;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2410o00OO0OO;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC2410o00OO0OO
public class OooO0O0 implements OooO0OO.OooO0o {
    public static final int OooO0O0 = 10;
    public static final ThreadLocal<StringBuilder> OooO0OO = new ThreadLocal<>();
    public final TextPaint OooO00o;

    public OooO0O0() {
        TextPaint textPaint = new TextPaint();
        this.OooO00o = textPaint;
        textPaint.setTextSize(10.0f);
    }

    public static StringBuilder OooO0O0() {
        ThreadLocal<StringBuilder> threadLocal = OooO0OO;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.OooO0OO.OooO0o
    public boolean OooO00o(@InterfaceC1485da CharSequence charSequence, int i, int i2, int i3) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 23 && i3 > i4) {
            return false;
        }
        StringBuilder sbOooO0O0 = OooO0O0();
        sbOooO0O0.setLength(0);
        while (i < i2) {
            sbOooO0O0.append(charSequence.charAt(i));
            i++;
        }
        return C1824id.OooO00o(this.OooO00o, sbOooO0O0.toString());
    }
}
