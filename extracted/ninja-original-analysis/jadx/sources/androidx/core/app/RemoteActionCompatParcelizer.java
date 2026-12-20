package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.TF;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(TF tf) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.OooO00o = (IconCompat) tf.Oooooo(remoteActionCompat.OooO00o, 1);
        remoteActionCompat.OooO0O0 = tf.OooOo0o(remoteActionCompat.OooO0O0, 2);
        remoteActionCompat.OooO0OO = tf.OooOo0o(remoteActionCompat.OooO0OO, 3);
        remoteActionCompat.OooO0Oo = (PendingIntent) tf.OoooOOO(remoteActionCompat.OooO0Oo, 4);
        remoteActionCompat.OooO0o0 = tf.OooOOO0(remoteActionCompat.OooO0o0, 5);
        remoteActionCompat.OooO0o = tf.OooOOO0(remoteActionCompat.OooO0o, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, TF tf) {
        tf.Ooooooo(false, false);
        tf.o0000ooO(remoteActionCompat.OooO00o, 1);
        tf.o0OO00O(remoteActionCompat.OooO0O0, 2);
        tf.o0OO00O(remoteActionCompat.OooO0OO, 3);
        tf.o0000OO0(remoteActionCompat.OooO0Oo, 4);
        tf.o00Oo0(remoteActionCompat.OooO0o0, 5);
        tf.o00Oo0(remoteActionCompat.OooO0o, 6);
    }
}
