package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.TF;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class IconCompatParcelizer {
    public static IconCompat read(TF tf) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.OooO00o = tf.Oooo0o(iconCompat.OooO00o, 1);
        iconCompat.OooO0OO = tf.OooOo00(iconCompat.OooO0OO, 2);
        iconCompat.OooO0Oo = tf.OoooOOO(iconCompat.OooO0Oo, 3);
        iconCompat.OooO0o0 = tf.Oooo0o(iconCompat.OooO0o0, 4);
        iconCompat.OooO0o = tf.Oooo0o(iconCompat.OooO0o, 5);
        iconCompat.OooO0oO = (ColorStateList) tf.OoooOOO(iconCompat.OooO0oO, 6);
        iconCompat.OooO = tf.OooooO0(iconCompat.OooO, 7);
        iconCompat.OooOO0 = tf.OooooO0(iconCompat.OooOO0, 8);
        iconCompat.OooO00o();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, TF tf) {
        tf.Ooooooo(true, true);
        iconCompat.OooO0O0(tf.OooO());
        int i = iconCompat.OooO00o;
        if (-1 != i) {
            tf.o0000Ooo(i, 1);
        }
        byte[] bArr = iconCompat.OooO0OO;
        if (bArr != null) {
            tf.o0ooOO0(bArr, 2);
        }
        Parcelable parcelable = iconCompat.OooO0Oo;
        if (parcelable != null) {
            tf.o0000OO0(parcelable, 3);
        }
        int i2 = iconCompat.OooO0o0;
        if (i2 != 0) {
            tf.o0000Ooo(i2, 4);
        }
        int i3 = iconCompat.OooO0o;
        if (i3 != 0) {
            tf.o0000Ooo(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.OooO0oO;
        if (colorStateList != null) {
            tf.o0000OO0(colorStateList, 6);
        }
        String str = iconCompat.OooO;
        if (str != null) {
            tf.o0000o0O(str, 7);
        }
        String str2 = iconCompat.OooOO0;
        if (str2 != null) {
            tf.o0000o0O(str2, 8);
        }
    }
}
