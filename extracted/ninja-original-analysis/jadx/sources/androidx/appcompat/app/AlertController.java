package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.C0197OooO0Oo;
import androidx.core.widget.NestedScrollView;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C5554yj;
import com.ninja.engine.DialogC2474o00OoooO;
import com.ninja.engine.InterfaceC0711Ka;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class AlertController {
    public int OooO;
    public final Context OooO00o;
    public final DialogC2474o00OoooO OooO0O0;
    public final Window OooO0OO;
    public final int OooO0Oo;
    public CharSequence OooO0o;
    public CharSequence OooO0o0;
    public ListView OooO0oO;
    public View OooO0oo;
    public int OooOO0;
    public int OooOO0O;
    public int OooOO0o;
    public int OooOOO0;
    public Button OooOOOO;
    public CharSequence OooOOOo;
    public Drawable OooOOo;
    public Message OooOOo0;
    public Button OooOOoo;
    public CharSequence OooOo;
    public Message OooOo0;
    public CharSequence OooOo00;
    public Drawable OooOo0O;
    public Button OooOo0o;
    public Drawable OooOoO;
    public Message OooOoO0;
    public NestedScrollView OooOoOO;
    public Drawable OooOoo;
    public ImageView OooOooO;
    public TextView OooOooo;
    public boolean Oooo;
    public TextView Oooo000;
    public View Oooo00O;
    public ListAdapter Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;
    public int Oooo0o;
    public int Oooo0o0;
    public int Oooo0oO;
    public int Oooo0oo;
    public Handler OoooO0;
    public boolean OooOOO = false;
    public int OooOoo0 = 0;
    public int Oooo0 = -1;
    public int OoooO00 = 0;
    public final View.OnClickListener OoooO0O = new OooO00o();

    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            if ((view != alertController.OooOOOO || (message2 = alertController.OooOOo0) == null) && (view != alertController.OooOOoo || (message2 = alertController.OooOo0) == null)) {
                messageObtain = (view != alertController.OooOo0o || (message = alertController.OooOoO0) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.OoooO0.obtainMessage(1, alertController2.OooO0O0).sendToTarget();
        }
    }

    public class OooO0O0 implements NestedScrollView.InterfaceC0228OooO0o0 {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ View OooO0O0;

        public OooO0O0(View view, View view2) {
            this.OooO00o = view;
            this.OooO0O0 = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC0228OooO0o0
        public void OooO00o(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            AlertController.OooO0oO(nestedScrollView, this.OooO00o, this.OooO0O0);
        }
    }

    public class OooO0OO implements Runnable {
        public final /* synthetic */ View OooOOoo;
        public final /* synthetic */ View OooOo00;

        public OooO0OO(View view, View view2) {
            this.OooOOoo = view;
            this.OooOo00 = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.OooO0oO(AlertController.this.OooOoOO, this.OooOOoo, this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$OooO0Oo, reason: case insensitive filesystem */
    public class C0169OooO0Oo implements AbsListView.OnScrollListener {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ View OooO0O0;

        public C0169OooO0Oo(View view, View view2) {
            this.OooO00o = view;
            this.OooO0O0 = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            AlertController.OooO0oO(absListView, this.OooO00o, this.OooO0O0);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
        }
    }

    public static class OooO0o {
        public CharSequence OooO;
        public final Context OooO00o;
        public final LayoutInflater OooO0O0;
        public Drawable OooO0Oo;
        public CharSequence OooO0o;
        public View OooO0oO;
        public CharSequence OooO0oo;
        public Drawable OooOO0;
        public DialogInterface.OnClickListener OooOO0O;
        public CharSequence OooOO0o;
        public DialogInterface.OnClickListener OooOOO;
        public Drawable OooOOO0;
        public CharSequence OooOOOO;
        public Drawable OooOOOo;
        public DialogInterface.OnClickListener OooOOo0;
        public DialogInterface.OnCancelListener OooOOoo;
        public DialogInterface.OnClickListener OooOo;
        public DialogInterface.OnKeyListener OooOo0;
        public DialogInterface.OnDismissListener OooOo00;
        public CharSequence[] OooOo0O;
        public ListAdapter OooOo0o;
        public View OooOoO;
        public int OooOoO0;
        public int OooOoOO;
        public int OooOoo;
        public int OooOoo0;
        public int OooOooO;
        public InterfaceC0171OooO0o0 Oooo;
        public boolean[] Oooo000;
        public boolean Oooo00O;
        public boolean Oooo00o;
        public DialogInterface.OnMultiChoiceClickListener Oooo0O0;
        public Cursor Oooo0OO;
        public String Oooo0o;
        public String Oooo0o0;
        public boolean Oooo0oO;
        public AdapterView.OnItemSelectedListener Oooo0oo;
        public int OooO0OO = 0;
        public int OooO0o0 = 0;
        public boolean OooOooo = false;
        public int Oooo0 = -1;
        public boolean OoooO00 = true;
        public boolean OooOOo = true;

        public class OooO00o extends ArrayAdapter<CharSequence> {
            public final /* synthetic */ RecycleListView OooOOoo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(Context context, int i, int i2, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i, i2, charSequenceArr);
                this.OooOOoo = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i, view, viewGroup);
                boolean[] zArr = OooO0o.this.Oooo000;
                if (zArr != null && zArr[i]) {
                    this.OooOOoo.setItemChecked(i, true);
                }
                return view2;
            }
        }

        public class OooO0O0 extends CursorAdapter {
            public final int OooOOoo;
            public final /* synthetic */ RecycleListView OooOo0;
            public final int OooOo00;
            public final /* synthetic */ AlertController OooOo0O;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO0O0(Context context, Cursor cursor, boolean z, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z);
                this.OooOo0 = recycleListView;
                this.OooOo0O = alertController;
                Cursor cursor2 = getCursor();
                this.OooOOoo = cursor2.getColumnIndexOrThrow(OooO0o.this.Oooo0o0);
                this.OooOo00 = cursor2.getColumnIndexOrThrow(OooO0o.this.Oooo0o);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.OooOOoo));
                this.OooOo0.setItemChecked(cursor.getPosition(), cursor.getInt(this.OooOo00) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return OooO0o.this.OooO0O0.inflate(this.OooOo0O.Oooo0o, viewGroup, false);
            }
        }

        public class OooO0OO implements AdapterView.OnItemClickListener {
            public final /* synthetic */ AlertController OooOOoo;

            public OooO0OO(AlertController alertController) {
                this.OooOOoo = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                OooO0o.this.OooOo.onClick(this.OooOOoo.OooO0O0, i);
                if (OooO0o.this.Oooo00o) {
                    return;
                }
                this.OooOOoo.OooO0O0.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$OooO0o$OooO0Oo, reason: case insensitive filesystem */
        public class C0170OooO0Oo implements AdapterView.OnItemClickListener {
            public final /* synthetic */ RecycleListView OooOOoo;
            public final /* synthetic */ AlertController OooOo00;

            public C0170OooO0Oo(RecycleListView recycleListView, AlertController alertController) {
                this.OooOOoo = recycleListView;
                this.OooOo00 = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                boolean[] zArr = OooO0o.this.Oooo000;
                if (zArr != null) {
                    zArr[i] = this.OooOOoo.isItemChecked(i);
                }
                OooO0o.this.Oooo0O0.onClick(this.OooOo00.OooO0O0, i, this.OooOOoo.isItemChecked(i));
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$OooO0o$OooO0o0, reason: case insensitive filesystem */
        public interface InterfaceC0171OooO0o0 {
            void OooO00o(ListView listView);
        }

        public OooO0o(Context context) {
            this.OooO00o = context;
            this.OooO0O0 = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public void OooO00o(AlertController alertController) {
            View view = this.OooO0oO;
            if (view != null) {
                alertController.OooOOO(view);
            } else {
                CharSequence charSequence = this.OooO0o;
                if (charSequence != null) {
                    alertController.OooOOoo(charSequence);
                }
                Drawable drawable = this.OooO0Oo;
                if (drawable != null) {
                    alertController.OooOOOo(drawable);
                }
                int i = this.OooO0OO;
                if (i != 0) {
                    alertController.OooOOOO(i);
                }
                int i2 = this.OooO0o0;
                if (i2 != 0) {
                    alertController.OooOOOO(alertController.OooO0Oo(i2));
                }
            }
            CharSequence charSequence2 = this.OooO0oo;
            if (charSequence2 != null) {
                alertController.OooOOo0(charSequence2);
            }
            CharSequence charSequence3 = this.OooO;
            if (charSequence3 != null || this.OooOO0 != null) {
                alertController.OooOO0o(-1, charSequence3, this.OooOO0O, null, this.OooOO0);
            }
            CharSequence charSequence4 = this.OooOO0o;
            if (charSequence4 != null || this.OooOOO0 != null) {
                alertController.OooOO0o(-2, charSequence4, this.OooOOO, null, this.OooOOO0);
            }
            CharSequence charSequence5 = this.OooOOOO;
            if (charSequence5 != null || this.OooOOOo != null) {
                alertController.OooOO0o(-3, charSequence5, this.OooOOo0, null, this.OooOOOo);
            }
            if (this.OooOo0O != null || this.Oooo0OO != null || this.OooOo0o != null) {
                OooO0O0(alertController);
            }
            View view2 = this.OooOoO;
            if (view2 != null) {
                if (this.OooOooo) {
                    alertController.OooOo0O(view2, this.OooOoOO, this.OooOoo0, this.OooOoo, this.OooOooO);
                    return;
                } else {
                    alertController.OooOo0(view2);
                    return;
                }
            }
            int i3 = this.OooOoO0;
            if (i3 != 0) {
                alertController.OooOo00(i3);
            }
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0091  */
        /* JADX WARN: Code duplicated, block: B:35:0x0098  */
        /* JADX WARN: Code duplicated, block: B:37:0x009d  */
        /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
        /* JADX WARN: Instruction removed from duplicated block: B:35:0x0098, please report this as an issue */
        public final void OooO0O0(AlertController alertController) {
            ListAdapter c0174OooO0oo;
            AdapterView.OnItemClickListener c0170OooO0Oo;
            AdapterView.OnItemSelectedListener onItemSelectedListener;
            int i;
            RecycleListView recycleListView = (RecycleListView) this.OooO0O0.inflate(alertController.Oooo0o0, (ViewGroup) null);
            if (this.Oooo00O) {
                c0174OooO0oo = this.Oooo0OO == null ? new OooO00o(this.OooO00o, alertController.Oooo0o, R.id.text1, this.OooOo0O, recycleListView) : new OooO0O0(this.OooO00o, this.Oooo0OO, false, recycleListView, alertController);
            } else {
                int i2 = this.Oooo00o ? alertController.Oooo0oO : alertController.Oooo0oo;
                if (this.Oooo0OO != null) {
                    c0174OooO0oo = new SimpleCursorAdapter(this.OooO00o, i2, this.Oooo0OO, new String[]{this.Oooo0o0}, new int[]{R.id.text1});
                } else {
                    c0174OooO0oo = this.OooOo0o;
                    if (c0174OooO0oo == null) {
                        c0174OooO0oo = new C0174OooO0oo(this.OooO00o, i2, R.id.text1, this.OooOo0O);
                    }
                }
            }
            InterfaceC0171OooO0o0 interfaceC0171OooO0o0 = this.Oooo;
            if (interfaceC0171OooO0o0 != null) {
                interfaceC0171OooO0o0.OooO00o(recycleListView);
            }
            alertController.Oooo00o = c0174OooO0oo;
            alertController.Oooo0 = this.Oooo0;
            if (this.OooOo == null) {
                if (this.Oooo0O0 != null) {
                    c0170OooO0Oo = new C0170OooO0Oo(recycleListView, alertController);
                }
                onItemSelectedListener = this.Oooo0oo;
                if (onItemSelectedListener != null) {
                    recycleListView.setOnItemSelectedListener(onItemSelectedListener);
                }
                if (this.Oooo00o) {
                    i = this.Oooo00O ? 2 : 1;
                    alertController.OooO0oO = recycleListView;
                }
                recycleListView.setChoiceMode(i);
                alertController.OooO0oO = recycleListView;
            }
            c0170OooO0Oo = new OooO0OO(alertController);
            recycleListView.setOnItemClickListener(c0170OooO0Oo);
            onItemSelectedListener = this.Oooo0oo;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (this.Oooo00o) {
                if (this.Oooo00O) {
                }
                alertController.OooO0oO = recycleListView;
            }
            recycleListView.setChoiceMode(i);
            alertController.OooO0oO = recycleListView;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$OooO0o0, reason: case insensitive filesystem */
    public class RunnableC0172OooO0o0 implements Runnable {
        public final /* synthetic */ View OooOOoo;
        public final /* synthetic */ View OooOo00;

        public RunnableC0172OooO0o0(View view, View view2) {
            this.OooOOoo = view;
            this.OooOo00 = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.OooO0oO(AlertController.this.OooO0oO, this.OooOOoo, this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$OooO0oO, reason: case insensitive filesystem */
    public static final class HandlerC0173OooO0oO extends Handler {
        public static final int OooO0O0 = 1;
        public WeakReference<DialogInterface> OooO00o;

        public HandlerC0173OooO0oO(DialogInterface dialogInterface) {
            this.OooO00o = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == -3 || i == -2 || i == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.OooO00o.get(), message.what);
            } else {
                if (i != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$OooO0oo, reason: case insensitive filesystem */
    public static class C0174OooO0oo extends ArrayAdapter<CharSequence> {
        public C0174OooO0oo(Context context, int i, int i2, CharSequence[] charSequenceArr) {
            super(context, i, i2, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public static class RecycleListView extends ListView {
        public final int OooOOoo;
        public final int OooOo00;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public void OooO00o(boolean z, boolean z2) {
            if (z2 && z) {
                return;
            }
            setPadding(getPaddingLeft(), z ? getPaddingTop() : this.OooOOoo, getPaddingRight(), z2 ? getPaddingBottom() : this.OooOo00);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.o00o0oO);
            this.OooOo00 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C5554yj.OooOOO0.o00o0oOO, -1);
            this.OooOOoo = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C5554yj.OooOOO0.o00o0oOo, -1);
        }
    }

    public AlertController(Context context, DialogC2474o00OoooO dialogC2474o00OoooO, Window window) {
        this.OooO00o = context;
        this.OooO0O0 = dialogC2474o00OoooO;
        this.OooO0OO = window;
        this.OoooO0 = new HandlerC0173OooO0oO(dialogC2474o00OoooO);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C5554yj.OooOOO0.OoooO, C5554yj.OooO0O0.Oooo0o, 0);
        this.Oooo0O0 = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.OoooOO0, 0);
        this.Oooo0OO = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.OoooOOO, 0);
        this.Oooo0o0 = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.OoooOo0, 0);
        this.Oooo0o = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.OoooOoO, 0);
        this.Oooo0oO = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.Ooooo00, 0);
        this.Oooo0oo = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.OoooOOo, 0);
        this.Oooo = typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.OoooOoo, true);
        this.OooO0Oo = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5554yj.OooOOO0.o000oOoO, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogC2474o00OoooO.OooOOO(1);
    }

    public static boolean OooO00o(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (OooO00o(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void OooO0oO(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    public static boolean OooOoo0(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C5554yj.OooO0O0.Oooo0o0, typedValue, true);
        return typedValue.data != 0;
    }

    public boolean OooO(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.OooOoOO;
        return nestedScrollView != null && nestedScrollView.OooOo(keyEvent);
    }

    public final void OooO0O0(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    public Button OooO0OO(int i) {
        if (i == -3) {
            return this.OooOo0o;
        }
        if (i == -2) {
            return this.OooOOoo;
        }
        if (i != -1) {
            return null;
        }
        return this.OooOOOO;
    }

    public int OooO0Oo(int i) {
        TypedValue typedValue = new TypedValue();
        this.OooO00o.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId;
    }

    public void OooO0o() {
        this.OooO0O0.setContentView(OooOO0O());
        OooOoOO();
    }

    public ListView OooO0o0() {
        return this.OooO0oO;
    }

    public boolean OooO0oo(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.OooOoOO;
        return nestedScrollView != null && nestedScrollView.OooOo(keyEvent);
    }

    @InterfaceC0711Ka
    public final ViewGroup OooOO0(@InterfaceC0711Ka View view, @InterfaceC0711Ka View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final int OooOO0O() {
        int i = this.Oooo0OO;
        return (i != 0 && this.OoooO00 == 1) ? i : this.Oooo0O0;
    }

    public void OooOO0o(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.OoooO0.obtainMessage(i, onClickListener);
        }
        if (i == -3) {
            this.OooOo = charSequence;
            this.OooOoO0 = message;
            this.OooOoO = drawable;
        } else if (i == -2) {
            this.OooOo00 = charSequence;
            this.OooOo0 = message;
            this.OooOo0O = drawable;
        } else {
            if (i != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.OooOOOo = charSequence;
            this.OooOOo0 = message;
            this.OooOOo = drawable;
        }
    }

    public void OooOOO(View view) {
        this.Oooo00O = view;
    }

    public void OooOOO0(int i) {
        this.OoooO00 = i;
    }

    public void OooOOOO(int i) {
        this.OooOoo = null;
        this.OooOoo0 = i;
        ImageView imageView = this.OooOooO;
        if (imageView != null) {
            if (i == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.OooOooO.setImageResource(this.OooOoo0);
            }
        }
    }

    public void OooOOOo(Drawable drawable) {
        this.OooOoo = drawable;
        this.OooOoo0 = 0;
        ImageView imageView = this.OooOooO;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.OooOooO.setImageDrawable(drawable);
            }
        }
    }

    public final void OooOOo(ViewGroup viewGroup, View view, int i, int i2) {
        View view2;
        Runnable runnableC0172OooO0o0;
        View viewFindViewById = this.OooO0OO.findViewById(C5554yj.C5557OooO0oO.OoooOO0);
        View viewFindViewById2 = this.OooO0OO.findViewById(C5554yj.C5557OooO0oO.OoooO);
        if (Build.VERSION.SDK_INT < 23) {
            if (viewFindViewById != null && (i & 1) == 0) {
                viewGroup.removeView(viewFindViewById);
                viewFindViewById = null;
            }
            if (viewFindViewById2 != null && (i & 2) == 0) {
                viewGroup.removeView(viewFindViewById2);
                viewFindViewById2 = null;
            }
            if (viewFindViewById == null && viewFindViewById2 == null) {
                return;
            }
            if (this.OooO0o != null) {
                this.OooOoOO.setOnScrollChangeListener(new OooO0O0(viewFindViewById, viewFindViewById2));
                view2 = this.OooOoOO;
                runnableC0172OooO0o0 = new OooO0OO(viewFindViewById, viewFindViewById2);
            } else {
                ListView listView = this.OooO0oO;
                if (listView != null) {
                    listView.setOnScrollListener(new C0169OooO0Oo(viewFindViewById, viewFindViewById2));
                    view2 = this.OooO0oO;
                    runnableC0172OooO0o0 = new RunnableC0172OooO0o0(viewFindViewById, viewFindViewById2);
                } else {
                    if (viewFindViewById != null) {
                        viewGroup.removeView(viewFindViewById);
                    }
                    if (viewFindViewById2 == null) {
                        return;
                    }
                }
            }
            view2.post(runnableC0172OooO0o0);
            return;
        }
        C1864jG.o00O00(view, i, i2);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 == null) {
            return;
        }
        viewGroup.removeView(viewFindViewById2);
    }

    public void OooOOo0(CharSequence charSequence) {
        this.OooO0o = charSequence;
        TextView textView = this.Oooo000;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void OooOOoo(CharSequence charSequence) {
        this.OooO0o0 = charSequence;
        TextView textView = this.OooOooo;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void OooOo(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.OooO0OO.findViewById(C5554yj.C5557OooO0oO.o000oOoO);
        this.OooOoOO = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.OooOoOO.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.Oooo000 = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.OooO0o;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.OooOoOO.removeView(this.Oooo000);
        if (this.OooO0oO == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.OooOoOO.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.OooOoOO);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.OooO0oO, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    public void OooOo0(View view) {
        this.OooO0oo = view;
        this.OooO = 0;
        this.OooOOO = false;
    }

    public void OooOo00(int i) {
        this.OooO0oo = null;
        this.OooO = i;
        this.OooOOO = false;
    }

    public void OooOo0O(View view, int i, int i2, int i3, int i4) {
        this.OooO0oo = view;
        this.OooO = 0;
        this.OooOOO = true;
        this.OooOO0 = i;
        this.OooOO0O = i2;
        this.OooOO0o = i3;
        this.OooOOO0 = i4;
    }

    public final void OooOo0o(ViewGroup viewGroup) {
        int i;
        Button button;
        Button button2 = (Button) viewGroup.findViewById(R.id.button1);
        this.OooOOOO = button2;
        button2.setOnClickListener(this.OoooO0O);
        if (TextUtils.isEmpty(this.OooOOOo) && this.OooOOo == null) {
            this.OooOOOO.setVisibility(8);
            i = 0;
        } else {
            this.OooOOOO.setText(this.OooOOOo);
            Drawable drawable = this.OooOOo;
            if (drawable != null) {
                int i2 = this.OooO0Oo;
                drawable.setBounds(0, 0, i2, i2);
                this.OooOOOO.setCompoundDrawables(this.OooOOo, null, null, null);
            }
            this.OooOOOO.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button2);
        this.OooOOoo = button3;
        button3.setOnClickListener(this.OoooO0O);
        if (TextUtils.isEmpty(this.OooOo00) && this.OooOo0O == null) {
            this.OooOOoo.setVisibility(8);
        } else {
            this.OooOOoo.setText(this.OooOo00);
            Drawable drawable2 = this.OooOo0O;
            if (drawable2 != null) {
                int i3 = this.OooO0Oo;
                drawable2.setBounds(0, 0, i3, i3);
                this.OooOOoo.setCompoundDrawables(this.OooOo0O, null, null, null);
            }
            this.OooOOoo.setVisibility(0);
            i |= 2;
        }
        Button button4 = (Button) viewGroup.findViewById(R.id.button3);
        this.OooOo0o = button4;
        button4.setOnClickListener(this.OoooO0O);
        if (TextUtils.isEmpty(this.OooOo) && this.OooOoO == null) {
            this.OooOo0o.setVisibility(8);
        } else {
            this.OooOo0o.setText(this.OooOo);
            Drawable drawable3 = this.OooOoO;
            if (drawable3 != null) {
                int i4 = this.OooO0Oo;
                drawable3.setBounds(0, 0, i4, i4);
                this.OooOo0o.setCompoundDrawables(this.OooOoO, null, null, null);
            }
            this.OooOo0o.setVisibility(0);
            i |= 4;
        }
        if (OooOoo0(this.OooO00o)) {
            if (i == 1) {
                button = this.OooOOOO;
            } else if (i == 2) {
                button = this.OooOOoo;
            } else if (i == 4) {
                button = this.OooOo0o;
            }
            OooO0O0(button);
        }
        if (i != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    public final void OooOoO(ViewGroup viewGroup) {
        View viewFindViewById;
        if (this.Oooo00O != null) {
            viewGroup.addView(this.Oooo00O, 0, new ViewGroup.LayoutParams(-1, -2));
            viewFindViewById = this.OooO0OO.findViewById(C5554yj.C5557OooO0oO.o0ooOO0);
        } else {
            this.OooOooO = (ImageView) this.OooO0OO.findViewById(R.id.icon);
            if ((!TextUtils.isEmpty(this.OooO0o0)) && this.Oooo) {
                TextView textView = (TextView) this.OooO0OO.findViewById(C5554yj.C5557OooO0oO.OooOOOo);
                this.OooOooo = textView;
                textView.setText(this.OooO0o0);
                int i = this.OooOoo0;
                if (i != 0) {
                    this.OooOooO.setImageResource(i);
                    return;
                }
                Drawable drawable = this.OooOoo;
                if (drawable != null) {
                    this.OooOooO.setImageDrawable(drawable);
                    return;
                } else {
                    this.OooOooo.setPadding(this.OooOooO.getPaddingLeft(), this.OooOooO.getPaddingTop(), this.OooOooO.getPaddingRight(), this.OooOooO.getPaddingBottom());
                    this.OooOooO.setVisibility(8);
                    return;
                }
            }
            this.OooO0OO.findViewById(C5554yj.C5557OooO0oO.o0ooOO0).setVisibility(8);
            this.OooOooO.setVisibility(8);
            viewFindViewById = viewGroup;
        }
        viewFindViewById.setVisibility(8);
    }

    public final void OooOoO0(ViewGroup viewGroup) {
        View viewInflate = this.OooO0oo;
        if (viewInflate == null) {
            viewInflate = this.OooO != 0 ? LayoutInflater.from(this.OooO00o).inflate(this.OooO, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !OooO00o(viewInflate)) {
            this.OooO0OO.setFlags(131072, 131072);
        }
        if (!z) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.OooO0OO.findViewById(C5554yj.C5557OooO0oO.OooOo0O);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.OooOOO) {
            frameLayout.setPadding(this.OooOO0, this.OooOO0O, this.OooOO0o, this.OooOOO0);
        }
        if (this.OooO0oO != null) {
            ((LinearLayout.LayoutParams) ((C0197OooO0Oo.OooO0O0) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a5 A[PHI: r1
      0x00a5: PHI (r1v6 android.view.View) = (r1v5 android.view.View), (r1v13 android.view.View) binds: [B:36:0x00a3, B:32:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void OooOoOO() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.OooO0OO.findViewById(C5554yj.C5557OooO0oO.Oooo0oo);
        View viewFindViewById4 = viewFindViewById3.findViewById(C5554yj.C5557OooO0oO.o0ooOOo);
        View viewFindViewById5 = viewFindViewById3.findViewById(C5554yj.C5557OooO0oO.OooOo0);
        View viewFindViewById6 = viewFindViewById3.findViewById(C5554yj.C5557OooO0oO.OooOOo0);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(C5554yj.C5557OooO0oO.OooOo0o);
        OooOoO0(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(C5554yj.C5557OooO0oO.o0ooOOo);
        View viewFindViewById8 = viewGroup.findViewById(C5554yj.C5557OooO0oO.OooOo0);
        View viewFindViewById9 = viewGroup.findViewById(C5554yj.C5557OooO0oO.OooOOo0);
        ViewGroup viewGroupOooOO0 = OooOO0(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupOooOO1 = OooOO0(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupOooOO2 = OooOO0(viewFindViewById9, viewFindViewById6);
        OooOo(viewGroupOooOO1);
        OooOo0o(viewGroupOooOO2);
        OooOoO(viewGroupOooOO0);
        boolean z = viewGroup.getVisibility() != 8;
        boolean z2 = (viewGroupOooOO0 == null || viewGroupOooOO0.getVisibility() == 8) ? 0 : 1;
        boolean z3 = (viewGroupOooOO2 == null || viewGroupOooOO2.getVisibility() == 8) ? false : true;
        if (!z3 && viewGroupOooOO1 != null && (viewFindViewById2 = viewGroupOooOO1.findViewById(C5554yj.C5557OooO0oO.o00ooo)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z2 != 0) {
            NestedScrollView nestedScrollView = this.OooOoOO;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            viewFindViewById = (this.OooO0o == null && this.OooO0oO == null) ? null : viewGroupOooOO0.findViewById(C5554yj.C5557OooO0oO.o00oO0O);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else if (viewGroupOooOO1 != null && (viewFindViewById = viewGroupOooOO1.findViewById(C5554yj.C5557OooO0oO.oo000o)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.OooO0oO;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).OooO00o(z2, z3);
        }
        if (!z) {
            View view = this.OooO0oO;
            if (view == null) {
                view = this.OooOoOO;
            }
            if (view != null) {
                OooOOo(viewGroupOooOO1, view, z2 | (z3 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.OooO0oO;
        if (listView2 == null || (listAdapter = this.Oooo00o) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i = this.Oooo0;
        if (i > -1) {
            listView2.setItemChecked(i, true);
            listView2.setSelection(i);
        }
    }
}
