package com.ninja.engine;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.ninja.engine.o0OO000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nBaseDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDialogFragment.kt\ncom/roger/catloadinglibrary/BaseDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/ninja/engine/o0OO000;", "Lcom/ninja/engine/oOO0o0OO;", "Landroid/view/View$OnTouchListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/ninja/engine/hE;", "o0O0O00", "(Landroid/os/Bundle;)V", "", "mCancelable", "o00O0OOo", "(Z)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", C5090ra.o00000O, "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "o0000o0", "Z", "cancelable", "catloading_release"}, k = 1, mv = {2, 0, 0})
public class ViewOnTouchListenerC2688o0OO000 extends DialogInterfaceOnCancelListenerC3515oOO0o0OO implements View.OnTouchListener {

    /* JADX INFO: renamed from: o0000o0, reason: from kotlin metadata */
    public boolean cancelable = true;

    public static final boolean o00O0o0(ViewOnTouchListenerC2688o0OO000 viewOnTouchListenerC2688o0OO000, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4 && i != 111) {
            return false;
        }
        viewOnTouchListenerC2688o0OO000.o00O00o0();
        return true;
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    public void o00O0OOo(boolean mCancelable) {
        this.cancelable = mCancelable;
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, androidx.fragment.app.Fragment
    public void o0O0O00(@InterfaceC0687Ja Bundle savedInstanceState) {
        Bundle bundle;
        Window window;
        View decorView;
        Dialog dialogO00O0;
        super.o0O0O00(savedInstanceState);
        boolean zO00O0O00 = o00O0O00();
        o00O0Oo0(false);
        o00O0Oo0(zO00O0O00);
        View viewOooooo = Oooooo();
        if (viewOooooo != null) {
            if (viewOooooo.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view".toString());
            }
            Dialog dialogO00O1 = o00O0();
            if (dialogO00O1 != null) {
                dialogO00O1.setContentView(viewOooooo);
            }
        }
        ActivityC4194oo0O0000 activityC4194oo0O0000OooOO0O = OooOO0O();
        if (activityC4194oo0O0000OooOO0O != null && (dialogO00O0 = o00O0()) != null) {
            dialogO00O0.setOwnerActivity(activityC4194oo0O0000OooOO0O);
        }
        Dialog dialogO00O2 = o00O0();
        if (dialogO00O2 != null) {
            dialogO00O2.setOnCancelListener(null);
        }
        Dialog dialogO00O3 = o00O0();
        if (dialogO00O3 != null) {
            dialogO00O3.setOnDismissListener(null);
        }
        Dialog dialogO00O4 = o00O0();
        if (dialogO00O4 != null) {
            dialogO00O4.setCancelable(false);
        }
        Dialog dialogO00O5 = o00O0();
        if (dialogO00O5 != null && (window = dialogO00O5.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setOnTouchListener(this);
        }
        Dialog dialogO00O6 = o00O0();
        if (dialogO00O6 != null) {
            dialogO00O6.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ninja.engine.o0O
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return ViewOnTouchListenerC2688o0OO000.o00O0o0(this.OooOOoo, dialogInterface, i, keyEvent);
                }
            });
        }
        if (savedInstanceState == null || (bundle = savedInstanceState.getBundle(DialogInterfaceOnCancelListenerC3515oOO0o0OO.o0000OO0)) == null) {
            return;
        }
        Dialog dialogO00O7 = o00O0();
        C4897ooooo0.OooOOO0(dialogO00O7);
        dialogO00O7.onRestoreInstanceState(bundle);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@InterfaceC0687Ja View v, @InterfaceC0687Ja MotionEvent event) {
        if (!this.cancelable) {
            return false;
        }
        Dialog dialogO00O0 = o00O0();
        C4897ooooo0.OooOOO0(dialogO00O0);
        if (!dialogO00O0.isShowing()) {
            return false;
        }
        o00O00o0();
        return true;
    }
}
