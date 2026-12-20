package android.support.v4.app;

import androidx.core.app.RemoteActionCompat;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.TF;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(TF tf) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(tf);
    }

    public static void write(RemoteActionCompat remoteActionCompat, TF tf) {
        androidx.core.app.RemoteActionCompatParcelizer.write(remoteActionCompat, tf);
    }
}
