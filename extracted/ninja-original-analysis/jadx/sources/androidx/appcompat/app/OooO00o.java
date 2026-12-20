package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.ninja.engine.C5554yj;
import com.ninja.engine.DialogC2474o00OoooO;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC2575o00oooo;
import com.ninja.engine.InterfaceC2615o0O00Ooo;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC5439ww;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o extends DialogC2474o00OoooO implements DialogInterface {
    public static final int OooOoO = 1;
    public static final int OooOoO0 = 0;
    public final AlertController OooOo;

    /* JADX INFO: renamed from: androidx.appcompat.app.OooO00o$OooO00o, reason: collision with other inner class name */
    public static class C0001OooO00o {
        public final AlertController.OooO0o OooO00o;
        public final int OooO0O0;

        public C0001OooO00o(@InterfaceC1485da Context context) {
            this(context, OooO00o.OooOOo(context, 0));
        }

        public C0001OooO00o OooO(@InterfaceC2615o0O00Ooo int i) {
            TypedValue typedValue = new TypedValue();
            this.OooO00o.OooO00o.getTheme().resolveAttribute(i, typedValue, true);
            this.OooO00o.OooO0OO = typedValue.resourceId;
            return this;
        }

        @InterfaceC1485da
        public OooO00o OooO00o() {
            OooO00o oooO00o = new OooO00o(this.OooO00o.OooO00o, this.OooO0O0);
            this.OooO00o.OooO00o(oooO00o.OooOo);
            oooO00o.setCancelable(this.OooO00o.OooOOo);
            if (this.OooO00o.OooOOo) {
                oooO00o.setCanceledOnTouchOutside(true);
            }
            oooO00o.setOnCancelListener(this.OooO00o.OooOOoo);
            oooO00o.setOnDismissListener(this.OooO00o.OooOo00);
            DialogInterface.OnKeyListener onKeyListener = this.OooO00o.OooOo0;
            if (onKeyListener != null) {
                oooO00o.setOnKeyListener(onKeyListener);
            }
            return oooO00o;
        }

        @InterfaceC1485da
        public Context OooO0O0() {
            return this.OooO00o.OooO00o;
        }

        public C0001OooO00o OooO0OO(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOo0o = listAdapter;
            oooO0o.OooOo = onClickListener;
            return this;
        }

        public C0001OooO00o OooO0Oo(boolean z) {
            this.OooO00o.OooOOo = z;
            return this;
        }

        public C0001OooO00o OooO0o(@InterfaceC0711Ka View view) {
            this.OooO00o.OooO0oO = view;
            return this;
        }

        public C0001OooO00o OooO0o0(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.Oooo0OO = cursor;
            oooO0o.Oooo0o0 = str;
            oooO0o.OooOo = onClickListener;
            return this;
        }

        public C0001OooO00o OooO0oO(@InterfaceC3612oOOOo00 int i) {
            this.OooO00o.OooO0OO = i;
            return this;
        }

        public C0001OooO00o OooO0oo(@InterfaceC0711Ka Drawable drawable) {
            this.OooO00o.OooO0Oo = drawable;
            return this;
        }

        @Deprecated
        public C0001OooO00o OooOO0(boolean z) {
            this.OooO00o.Oooo0oO = z;
            return this;
        }

        public C0001OooO00o OooOO0O(@InterfaceC2575o00oooo int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOo0O = oooO0o.OooO00o.getResources().getTextArray(i);
            this.OooO00o.OooOo = onClickListener;
            return this;
        }

        public C0001OooO00o OooOO0o(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOo0O = charSequenceArr;
            oooO0o.OooOo = onClickListener;
            return this;
        }

        public C0001OooO00o OooOOO(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO00o.OooO0oo = charSequence;
            return this;
        }

        public C0001OooO00o OooOOO0(@InterfaceC1513dw int i) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooO0oo = oooO0o.OooO00o.getText(i);
            return this;
        }

        public C0001OooO00o OooOOOO(@InterfaceC2575o00oooo int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOo0O = oooO0o.OooO00o.getResources().getTextArray(i);
            AlertController.OooO0o oooO0o2 = this.OooO00o;
            oooO0o2.Oooo0O0 = onMultiChoiceClickListener;
            oooO0o2.Oooo000 = zArr;
            oooO0o2.Oooo00O = true;
            return this;
        }

        public C0001OooO00o OooOOOo(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.Oooo0OO = cursor;
            oooO0o.Oooo0O0 = onMultiChoiceClickListener;
            oooO0o.Oooo0o = str;
            oooO0o.Oooo0o0 = str2;
            oooO0o.Oooo00O = true;
            return this;
        }

        public C0001OooO00o OooOOo(@InterfaceC1513dw int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOO0o = oooO0o.OooO00o.getText(i);
            this.OooO00o.OooOOO = onClickListener;
            return this;
        }

        public C0001OooO00o OooOOo0(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOo0O = charSequenceArr;
            oooO0o.Oooo0O0 = onMultiChoiceClickListener;
            oooO0o.Oooo000 = zArr;
            oooO0o.Oooo00O = true;
            return this;
        }

        public C0001OooO00o OooOOoo(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOO0o = charSequence;
            oooO0o.OooOOO = onClickListener;
            return this;
        }

        public C0001OooO00o OooOo(DialogInterface.OnCancelListener onCancelListener) {
            this.OooO00o.OooOOoo = onCancelListener;
            return this;
        }

        public C0001OooO00o OooOo0(@InterfaceC1513dw int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOOOO = oooO0o.OooO00o.getText(i);
            this.OooO00o.OooOOo0 = onClickListener;
            return this;
        }

        public C0001OooO00o OooOo00(Drawable drawable) {
            this.OooO00o.OooOOO0 = drawable;
            return this;
        }

        public C0001OooO00o OooOo0O(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOOOO = charSequence;
            oooO0o.OooOOo0 = onClickListener;
            return this;
        }

        public C0001OooO00o OooOo0o(Drawable drawable) {
            this.OooO00o.OooOOOo = drawable;
            return this;
        }

        public C0001OooO00o OooOoO(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.OooO00o.Oooo0oo = onItemSelectedListener;
            return this;
        }

        public C0001OooO00o OooOoO0(DialogInterface.OnDismissListener onDismissListener) {
            this.OooO00o.OooOo00 = onDismissListener;
            return this;
        }

        public C0001OooO00o OooOoOO(DialogInterface.OnKeyListener onKeyListener) {
            this.OooO00o.OooOo0 = onKeyListener;
            return this;
        }

        public C0001OooO00o OooOoo(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooO = charSequence;
            oooO0o.OooOO0O = onClickListener;
            return this;
        }

        public C0001OooO00o OooOoo0(@InterfaceC1513dw int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooO = oooO0o.OooO00o.getText(i);
            this.OooO00o.OooOO0O = onClickListener;
            return this;
        }

        public C0001OooO00o OooOooO(Drawable drawable) {
            this.OooO00o.OooOO0 = drawable;
            return this;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public C0001OooO00o OooOooo(boolean z) {
            this.OooO00o.OoooO00 = z;
            return this;
        }

        public C0001OooO00o Oooo0(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOo0O = charSequenceArr;
            oooO0o.OooOo = onClickListener;
            oooO0o.Oooo0 = i;
            oooO0o.Oooo00o = true;
            return this;
        }

        public C0001OooO00o Oooo000(@InterfaceC2575o00oooo int i, int i2, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOo0O = oooO0o.OooO00o.getResources().getTextArray(i);
            AlertController.OooO0o oooO0o2 = this.OooO00o;
            oooO0o2.OooOo = onClickListener;
            oooO0o2.Oooo0 = i2;
            oooO0o2.Oooo00o = true;
            return this;
        }

        public C0001OooO00o Oooo00O(Cursor cursor, int i, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.Oooo0OO = cursor;
            oooO0o.OooOo = onClickListener;
            oooO0o.Oooo0 = i;
            oooO0o.Oooo0o0 = str;
            oooO0o.Oooo00o = true;
            return this;
        }

        public C0001OooO00o Oooo00o(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOo0o = listAdapter;
            oooO0o.OooOo = onClickListener;
            oooO0o.Oooo0 = i;
            oooO0o.Oooo00o = true;
            return this;
        }

        public C0001OooO00o Oooo0O0(@InterfaceC1513dw int i) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooO0o = oooO0o.OooO00o.getText(i);
            return this;
        }

        public C0001OooO00o Oooo0OO(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO00o.OooO0o = charSequence;
            return this;
        }

        public C0001OooO00o Oooo0o(View view) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOoO = view;
            oooO0o.OooOoO0 = 0;
            oooO0o.OooOooo = false;
            return this;
        }

        public C0001OooO00o Oooo0o0(int i) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOoO = null;
            oooO0o.OooOoO0 = i;
            oooO0o.OooOooo = false;
            return this;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public C0001OooO00o Oooo0oO(View view, int i, int i2, int i3, int i4) {
            AlertController.OooO0o oooO0o = this.OooO00o;
            oooO0o.OooOoO = view;
            oooO0o.OooOoO0 = 0;
            oooO0o.OooOooo = true;
            oooO0o.OooOoOO = i;
            oooO0o.OooOoo0 = i2;
            oooO0o.OooOoo = i3;
            oooO0o.OooOooO = i4;
            return this;
        }

        public OooO00o Oooo0oo() {
            OooO00o OooO00o = OooO00o();
            OooO00o.show();
            return OooO00o;
        }

        public C0001OooO00o(@InterfaceC1485da Context context, @InterfaceC5439ww int i) {
            this.OooO00o = new AlertController.OooO0o(new ContextThemeWrapper(context, OooO00o.OooOOo(context, i)));
            this.OooO0O0 = i;
        }
    }

    public OooO00o(@InterfaceC1485da Context context) {
        this(context, 0);
    }

    public static int OooOOo(@InterfaceC1485da Context context, @InterfaceC5439ww int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C5554yj.OooO0O0.Oooo0oO, typedValue, true);
        return typedValue.resourceId;
    }

    public Button OooOOOO(int i) {
        return this.OooOo.OooO0OO(i);
    }

    public ListView OooOOo0() {
        return this.OooOo.OooO0o0();
    }

    public void OooOOoo(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.OooOo.OooOO0o(i, charSequence, onClickListener, null, null);
    }

    public void OooOo0(int i, CharSequence charSequence, Message message) {
        this.OooOo.OooOO0o(i, charSequence, null, message, null);
    }

    public void OooOo00(int i, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.OooOo.OooOO0o(i, charSequence, onClickListener, null, drawable);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOo0O(int i) {
        this.OooOo.OooOOO0(i);
    }

    public void OooOo0o(View view) {
        this.OooOo.OooOOO(view);
    }

    public void OooOoO(Drawable drawable) {
        this.OooOo.OooOOOo(drawable);
    }

    public void OooOoO0(int i) {
        this.OooOo.OooOOOO(i);
    }

    public void OooOoOO(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        this.OooOo.OooOOOO(typedValue.resourceId);
    }

    public void OooOoo(View view) {
        this.OooOo.OooOo0(view);
    }

    public void OooOoo0(CharSequence charSequence) {
        this.OooOo.OooOOo0(charSequence);
    }

    public void OooOooO(View view, int i, int i2, int i3, int i4) {
        this.OooOo.OooOo0O(view, i, i2, i3, i4);
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.OooOo.OooO0o();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.OooOo.OooO0oo(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.OooOo.OooO(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.OooOo.OooOOoo(charSequence);
    }

    public OooO00o(@InterfaceC1485da Context context, @InterfaceC5439ww int i) {
        super(context, OooOOo(context, i));
        this.OooOo = new AlertController(getContext(), this, getWindow());
    }

    public OooO00o(@InterfaceC1485da Context context, boolean z, @InterfaceC0711Ka DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }
}
