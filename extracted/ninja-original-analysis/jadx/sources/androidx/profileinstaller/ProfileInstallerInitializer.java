package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC4624ooOo0oOO;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC4624ooOo0oOO<OooO0O0> {
    public static final int OooO00o = 5000;

    @InterfaceC1300am(28)
    public static class OooO00o {
        public static Handler OooO00o(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    public static class OooO0O0 {
    }

    public static void OooOO0O(@InterfaceC1485da final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: com.ninja.engine.Vh
            @Override // java.lang.Runnable
            public final void run() {
                androidx.profileinstaller.OooO0OO.OooOO0o(context);
            }
        });
    }

    @Override // com.ninja.engine.InterfaceC4624ooOo0oOO
    @InterfaceC1485da
    public List<Class<? extends InterfaceC4624ooOo0oOO<?>>> OooO00o() {
        return Collections.emptyList();
    }

    @Override // com.ninja.engine.InterfaceC4624ooOo0oOO
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public OooO0O0 OooO0O0(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new OooO0O0();
        }
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.ninja.engine.Th
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                this.OooOOoo.OooO0oo(applicationContext, j);
            }
        });
        return new OooO0O0();
    }

    public void OooO0oO(@InterfaceC1485da final Context context) {
        (Build.VERSION.SDK_INT >= 28 ? OooO00o.OooO00o(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new Runnable() { // from class: com.ninja.engine.Uh
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.OooOO0O(context);
            }
        }, new Random().nextInt(Math.max(1000, 1)) + 5000);
    }

    public final /* synthetic */ void OooO0oo(Context context, long j) {
        OooO0oO(context);
    }
}
