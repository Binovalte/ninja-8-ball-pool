package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.yworks.util.annotation.Obfuscation;

/* JADX INFO: loaded from: classes2.dex */
@Obfuscation(applyToMembers = false)
public class YT extends TextView {
    public Thread OooOOoo;
    public final int[] OooOo;
    public final int OooOo0;
    public boolean OooOo00;
    public final int OooOo0O;
    public final int OooOo0o;

    public YT(Context context) {
        super(context);
        this.OooOo00 = false;
        this.OooOo0 = 60000;
        this.OooOo0O = 3600000;
        this.OooOo0o = 86400000;
        this.OooOo = new int[]{60, Gz.OooO0OO, Gz.OooO0Oo};
    }

    @Obfuscation
    public void OooO0OO(final long j) {
        if (this.OooOo00) {
            return;
        }
        if (this.OooOOoo == null) {
            this.OooOOoo = new Thread(new Runnable() { // from class: com.ninja.engine.WT
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0o0(j);
                }
            });
        }
        this.OooOOoo.start();
        this.OooOo00 = true;
    }

    @Obfuscation
    public void OooO0Oo() {
        Thread thread = this.OooOOoo;
        if (thread != null && thread.isAlive()) {
            this.OooOOoo.interrupt();
        }
        this.OooOOoo = null;
        this.OooOo00 = false;
    }

    public final /* synthetic */ void OooO0o(String str) {
        setText(str);
    }

    public final /* synthetic */ void OooO0o0(long j) {
        while (this.OooOo00) {
            long j2 = 500;
            j -= j2;
            try {
                final String strOooO0oO = OooO0oO(j);
                if (this.OooOo00) {
                    post(new Runnable() { // from class: com.ninja.engine.XT
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.OooO0o(strOooO0oO);
                        }
                    });
                }
                Thread.sleep(j2);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    @InterfaceC1485da
    public final String OooO0oO(long j) {
        return String.format("%d:%02d:%02d:%02d", Integer.valueOf(Math.round(j / 86400000)), Integer.valueOf(Math.round((j / 3600000) % 24)), Integer.valueOf(Math.round((j / 60000) % 60)), Integer.valueOf(Math.round((j / 1000) % 60)));
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OooO0Oo();
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            return;
        }
        OooO0Oo();
    }

    public YT(Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo00 = false;
        this.OooOo0 = 60000;
        this.OooOo0O = 3600000;
        this.OooOo0o = 86400000;
        this.OooOo = new int[]{60, Gz.OooO0OO, Gz.OooO0Oo};
    }

    public YT(Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo00 = false;
        this.OooOo0 = 60000;
        this.OooOo0O = 3600000;
        this.OooOo0o = 86400000;
        this.OooOo = new int[]{60, Gz.OooO0OO, Gz.OooO0Oo};
    }

    public YT(Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.OooOo00 = false;
        this.OooOo0 = 60000;
        this.OooOo0O = 3600000;
        this.OooOo0o = 86400000;
        this.OooOo = new int[]{60, Gz.OooO0OO, Gz.OooO0Oo};
    }
}
