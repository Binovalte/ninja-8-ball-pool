package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.AbstractC3383oO0o0oO0;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2421o00OOOOo;
import com.ninja.engine.C4945pA;
import com.ninja.engine.C5076rH;
import com.ninja.engine.C5554yj;
import com.ninja.engine.Hw;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3098o0ooo0O;
import com.ninja.engine.InterfaceC3578oOOO0o0;
import com.ninja.engine.Sz;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends C0197OooO0Oo implements InterfaceC3098o0ooo0O {
    public static final String o0000O0 = "nm";
    public static final OooOOOO o0000O0O;
    public static final String o0000oO = "SearchView";
    public static final boolean o0000oo = false;
    public final SearchAutoComplete OoooO;
    public final View OoooOO0;
    public final View OoooOOO;
    public final ImageView OoooOOo;
    public final ImageView OoooOo0;
    public final ImageView OoooOoO;
    public final ImageView OoooOoo;
    public final View Ooooo00;
    public C0207OooOOo0 Ooooo0o;
    public Rect OooooO0;
    public Rect OooooOO;
    public int[] OooooOo;
    public final ImageView Oooooo;
    public int[] Oooooo0;
    public final Drawable OoooooO;
    public final int Ooooooo;
    public final AdapterView.OnItemSelectedListener o0000;
    public SearchableInfo o00000;
    public CharSequence o000000;
    public boolean o000000O;
    public int o000000o;
    public final Runnable o00000O;
    public Bundle o00000O0;
    public Runnable o00000OO;
    public final WeakHashMap<String, Drawable.ConstantState> o00000Oo;
    public final View.OnClickListener o00000o0;
    public final TextView.OnEditorActionListener o00000oO;
    public final AdapterView.OnItemClickListener o00000oo;
    public TextWatcher o0000O00;
    public View.OnKeyListener o0000Ooo;
    public CharSequence o000OOo;
    public final View o000oOoO;
    public final Intent o00O0O;
    public final CharSequence o00Oo0;
    public OooOOO0 o00Ooo;
    public InterfaceC0205OooOO0o o00o0O;
    public boolean o00oO0O;
    public View.OnClickListener o00oO0o;
    public View.OnFocusChangeListener o00ooo;
    public boolean o0O0O00;
    public boolean o0OO00O;
    public CharSequence o0OOO0o;
    public boolean o0Oo0oo;
    public final int o0OoOo0;
    public boolean o0ooOO0;
    public AbstractC3383oO0o0oO0 o0ooOOo;
    public boolean o0ooOoO;
    public OooOOO oo000o;
    public int oo0o0Oo;
    public final Intent ooOO;

    public class OooO implements AdapterView.OnItemClickListener {
        public OooO() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.OoooOoO(i, 0, null);
        }
    }

    public class OooO00o implements TextWatcher {
        public OooO00o() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView.this.OooooOo(charSequence);
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.o00O0O();
        }
    }

    public class OooO0OO implements Runnable {
        public OooO0OO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3383oO0o0oO0 abstractC3383oO0o0oO0 = SearchView.this.o0ooOOo;
            if (abstractC3383oO0o0oO0 instanceof Hw) {
                abstractC3383oO0o0oO0.OooO0O0(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$OooO0Oo, reason: case insensitive filesystem */
    public class ViewOnFocusChangeListenerC0201OooO0Oo implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC0201OooO0Oo() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.o00ooo;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z);
            }
        }
    }

    public class OooO0o implements View.OnClickListener {
        public OooO0o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.OoooOOo) {
                searchView.Ooooo0o();
                return;
            }
            if (view == searchView.OoooOoO) {
                searchView.OoooOo0();
                return;
            }
            if (view == searchView.OoooOo0) {
                searchView.OooooO0();
            } else if (view == searchView.OoooOoo) {
                searchView.Oooooo();
            } else if (view == searchView.OoooO) {
                searchView.Oooo0o0();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$OooO0o0, reason: case insensitive filesystem */
    public class ViewOnLayoutChangeListenerC0202OooO0o0 implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC0202OooO0o0() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            SearchView.this.Oooo000();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$OooO0oO, reason: case insensitive filesystem */
    public class ViewOnKeyListenerC0203OooO0oO implements View.OnKeyListener {
        public ViewOnKeyListenerC0203OooO0oO() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.o00000 == null) {
                return false;
            }
            if (searchView.OoooO.isPopupShowing() && SearchView.this.OoooO.getListSelection() != -1) {
                return SearchView.this.OooooOO(view, i, keyEvent);
            }
            if (SearchView.this.OoooO.OooO0OO() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.OoooOOO(0, null, searchView2.OoooO.getText().toString());
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$OooO0oo, reason: case insensitive filesystem */
    public class C0204OooO0oo implements TextView.OnEditorActionListener {
        public C0204OooO0oo() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            SearchView.this.OooooO0();
            return true;
        }
    }

    public class OooOO0 implements AdapterView.OnItemSelectedListener {
        public OooOO0() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SearchView.this.OoooOoo(i);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @InterfaceC1300am(29)
    public static class OooOO0O {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(SearchAutoComplete searchAutoComplete, int i) {
            searchAutoComplete.setInputMethodMode(i);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$OooOO0o, reason: case insensitive filesystem */
    public interface InterfaceC0205OooOO0o {
        boolean OooO00o();
    }

    public interface OooOOO {
        boolean OooO00o(int i);

        boolean OooO0O0(int i);
    }

    public interface OooOOO0 {
        boolean OooO00o(String str);

        boolean OooO0O0(String str);
    }

    public static class OooOOOO {
        public Method OooO00o;
        public Method OooO0O0;
        public Method OooO0OO;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public OooOOOO() {
            this.OooO00o = null;
            this.OooO0O0 = null;
            this.OooO0OO = null;
            OooO0Oo();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.OooO00o = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.OooO0O0 = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.OooO0OO = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        public static void OooO0Oo() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        public void OooO00o(AutoCompleteTextView autoCompleteTextView) {
            OooO0Oo();
            Method method = this.OooO0O0;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        public void OooO0O0(AutoCompleteTextView autoCompleteTextView) {
            OooO0Oo();
            Method method = this.OooO00o;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        public void OooO0OO(AutoCompleteTextView autoCompleteTextView) {
            OooO0Oo();
            Method method = this.OooO0OO;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$OooOOOo, reason: case insensitive filesystem */
    public static class C0206OooOOOo extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<C0206OooOOOo> CREATOR = new OooO00o();
        public boolean OooOo0;

        /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$OooOOOo$OooO00o */
        public class OooO00o implements Parcelable.ClassLoaderCreator<C0206OooOOOo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C0206OooOOOo createFromParcel(Parcel parcel) {
                return new C0206OooOOOo(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C0206OooOOOo createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0206OooOOOo(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public C0206OooOOOo[] newArray(int i) {
                return new C0206OooOOOo[i];
            }
        }

        public C0206OooOOOo(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.OooOo0 + "}";
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Boolean.valueOf(this.OooOo0));
        }

        public C0206OooOOOo(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$OooOOo0, reason: case insensitive filesystem */
    public static class C0207OooOOo0 extends TouchDelegate {
        public final View OooO00o;
        public final Rect OooO0O0;
        public final Rect OooO0OO;
        public final Rect OooO0Oo;
        public boolean OooO0o;
        public final int OooO0o0;

        public C0207OooOOo0(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.OooO0o0 = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.OooO0O0 = new Rect();
            this.OooO0Oo = new Rect();
            this.OooO0OO = new Rect();
            OooO00o(rect, rect2);
            this.OooO00o = view;
        }

        public void OooO00o(Rect rect, Rect rect2) {
            this.OooO0O0.set(rect);
            this.OooO0Oo.set(rect);
            Rect rect3 = this.OooO0Oo;
            int i = this.OooO0o0;
            rect3.inset(-i, -i);
            this.OooO0OO.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x003c  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z;
            float width;
            int height;
            boolean z2;
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z3 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z2 = this.OooO0o;
                    if (z2 && !this.OooO0Oo.contains(x, y)) {
                        z3 = z2;
                        z = false;
                    }
                } else if (action != 3) {
                    z = true;
                    z3 = false;
                } else {
                    z2 = this.OooO0o;
                    this.OooO0o = false;
                }
                z3 = z2;
                z = true;
            } else if (this.OooO0O0.contains(x, y)) {
                this.OooO0o = true;
                z = true;
            } else {
                z = true;
                z3 = false;
            }
            if (!z3) {
                return false;
            }
            if (!z || this.OooO0OO.contains(x, y)) {
                Rect rect = this.OooO0OO;
                width = x - rect.left;
                height = y - rect.top;
            } else {
                width = this.OooO00o.getWidth() / 2;
                height = this.OooO00o.getHeight() / 2;
            }
            motionEvent.setLocation(width, height);
            return this.OooO00o.dispatchTouchEvent(motionEvent);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static class SearchAutoComplete extends C2421o00OOOOo {
        public SearchView OooOo;
        public int OooOo0o;
        public final Runnable OooOoO;
        public boolean OooOoO0;

        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.OooO0Oo();
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i < 600) {
                return (i < 640 || i2 < 480) ? 160 : 192;
            }
            return 192;
        }

        public void OooO0O0() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.o0000O0O.OooO0OO(this);
                return;
            }
            OooOO0O.OooO0O0(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        public boolean OooO0OO() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        public void OooO0Oo() {
            if (this.OooOoO0) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.OooOoO0 = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.OooOo0o <= 0 || super.enoughToFilter();
        }

        @Override // com.ninja.engine.C2421o00OOOOo, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.OooOoO0) {
                removeCallbacks(this.OooOoO);
                post(this.OooOoO);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            this.OooOo.Oooooo0();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.OooOo.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.OooOo.hasFocus() && getVisibility() == 0) {
                this.OooOoO0 = true;
                if (SearchView.OoooO0(getContext())) {
                    OooO0O0();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z) {
                this.OooOoO0 = false;
                removeCallbacks(this.OooOoO);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.OooOoO0 = true;
                    return;
                }
                this.OooOoO0 = false;
                removeCallbacks(this.OooOoO);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.OooOo = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.OooOo0o = i;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C5554yj.OooO0O0.OoooO0O);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.OooOoO = new OooO00o();
            this.OooOo0o = getThreshold();
        }
    }

    static {
        o0000O0O = Build.VERSION.SDK_INT < 29 ? new OooOOOO() : null;
    }

    public SearchView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static boolean OoooO0(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(C5554yj.C5556OooO0o0.Ooooo0o);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(C5554yj.C5556OooO0o0.OooooO0);
    }

    private void setQuery(CharSequence charSequence) {
        this.OoooO.setText(charSequence);
        this.OoooO.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // com.ninja.engine.InterfaceC3098o0ooo0O
    public void OooO0OO() {
        if (this.o000000O) {
            return;
        }
        this.o000000O = true;
        int imeOptions = this.OoooO.getImeOptions();
        this.o000000o = imeOptions;
        this.OoooO.setImeOptions(imeOptions | 33554432);
        this.OoooO.setText("");
        setIconified(false);
    }

    @Override // com.ninja.engine.InterfaceC3098o0ooo0O
    public void OooO0oo() {
        o0OoOo0("", false);
        clearFocus();
        oo000o(true);
        this.OoooO.setImeOptions(this.o000000o);
        this.o000000O = false;
    }

    public boolean Oooo() {
        return this.o00oO0O;
    }

    public final Intent Oooo0(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.o00000O0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public void Oooo000() {
        if (this.Ooooo00.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.o000oOoO.getPaddingLeft();
            Rect rect = new Rect();
            boolean zOooO0O0 = C5076rH.OooO0O0(this);
            int dimensionPixelSize = this.o00oO0O ? resources.getDimensionPixelSize(C5554yj.C5556OooO0o0.Oooo) + resources.getDimensionPixelSize(C5554yj.C5556OooO0o0.OoooO00) : 0;
            this.OoooO.getDropDownBackground().getPadding(rect);
            int i = rect.left;
            this.OoooO.setDropDownHorizontalOffset(zOooO0O0 ? -i : paddingLeft - (i + dimensionPixelSize));
            this.OoooO.setDropDownWidth((((this.Ooooo00.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    public final Intent Oooo00O(String str, Uri uri, String str2, String str3, int i, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.o000000);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.o00000O0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i != 0) {
            intent.putExtra("action_key", i);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.o00000.getSearchActivity());
        return intent;
    }

    public final Intent Oooo00o(Cursor cursor, int i, String str) {
        int position;
        String strOooOo0;
        try {
            try {
                String strOooOo1 = Hw.OooOo0(cursor, "suggest_intent_action");
                if (strOooOo1 == null) {
                    strOooOo1 = this.o00000.getSuggestIntentAction();
                }
                if (strOooOo1 == null) {
                    strOooOo1 = "android.intent.action.SEARCH";
                }
                String str2 = strOooOo1;
                String strOooOo2 = Hw.OooOo0(cursor, "suggest_intent_data");
                if (strOooOo2 == null) {
                    strOooOo2 = this.o00000.getSuggestIntentData();
                }
                if (strOooOo2 != null && (strOooOo0 = Hw.OooOo0(cursor, "suggest_intent_data_id")) != null) {
                    strOooOo2 = strOooOo2 + "/" + Uri.encode(strOooOo0);
                }
                return Oooo00O(str2, strOooOo2 == null ? null : Uri.parse(strOooOo2), Hw.OooOo0(cursor, "suggest_intent_extra_data"), Hw.OooOo0(cursor, "suggest_intent_query"), i, str);
            } catch (RuntimeException unused) {
                position = -1;
                StringBuilder sb = new StringBuilder();
                sb.append("Search suggestions cursor at row ");
                sb.append(position);
                sb.append(" returned exception.");
                return null;
            }
        } catch (RuntimeException unused2) {
            position = cursor.getPosition();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Search suggestions cursor at row ");
            sb2.append(position);
            sb2.append(" returned exception.");
            return null;
        }
    }

    public final Intent Oooo0O0(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    public final void Oooo0OO() {
        this.OoooO.dismissDropDown();
    }

    public final void Oooo0o(View view, Rect rect) {
        view.getLocationInWindow(this.OooooOo);
        getLocationInWindow(this.Oooooo0);
        int[] iArr = this.OooooOo;
        int i = iArr[1];
        int[] iArr2 = this.Oooooo0;
        int i2 = i - iArr2[1];
        int i3 = iArr[0] - iArr2[0];
        rect.set(i3, i2, view.getWidth() + i3, view.getHeight() + i2);
    }

    public void Oooo0o0() {
        if (Build.VERSION.SDK_INT >= 29) {
            OooOO0O.OooO00o(this.OoooO);
            return;
        }
        OooOOOO oooOOOO = o0000O0O;
        oooOOOO.OooO0O0(this.OoooO);
        oooOOOO.OooO00o(this.OoooO);
    }

    public final CharSequence Oooo0oO(CharSequence charSequence) {
        if (!this.o00oO0O || this.OoooooO == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.OoooO.getTextSize()) * 1.25d);
        this.OoooooO.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.OoooooO), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public final boolean Oooo0oo() {
        Intent intent;
        SearchableInfo searchableInfo = this.o00000;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        if (this.o00000.getVoiceSearchLaunchWebSearch()) {
            intent = this.ooOO;
        } else {
            intent = this.o00000.getVoiceSearchLaunchRecognizer() ? this.o00O0O : null;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    public final boolean OoooO() {
        return (this.o0ooOoO || this.o0O0O00) && !OoooO00();
    }

    public boolean OoooO00() {
        return this.o0ooOO0;
    }

    public boolean OoooO0O() {
        return this.o0Oo0oo;
    }

    public boolean OoooOO0() {
        return this.o0ooOoO;
    }

    public void OoooOOO(int i, String str, String str2) {
        getContext().startActivity(Oooo00O("android.intent.action.SEARCH", null, null, str2, i, str));
    }

    public final boolean OoooOOo(int i, int i2, String str) {
        Cursor cursorOooO0OO = this.o0ooOOo.OooO0OO();
        if (cursorOooO0OO == null || !cursorOooO0OO.moveToPosition(i)) {
            return false;
        }
        o000oOoO(Oooo00o(cursorOooO0OO, i2, str));
        return true;
    }

    public void OoooOo0() {
        if (!TextUtils.isEmpty(this.OoooO.getText())) {
            this.OoooO.setText("");
            this.OoooO.requestFocus();
            this.OoooO.setImeVisibility(true);
        } else if (this.o00oO0O) {
            InterfaceC0205OooOO0o interfaceC0205OooOO0o = this.o00o0O;
            if (interfaceC0205OooOO0o == null || !interfaceC0205OooOO0o.OooO00o()) {
                clearFocus();
                oo000o(true);
            }
        }
    }

    public boolean OoooOoO(int i, int i2, String str) {
        OooOOO oooOOO = this.oo000o;
        if (oooOOO != null && oooOOO.OooO0O0(i)) {
            return false;
        }
        OoooOOo(i, 0, null);
        this.OoooO.setImeVisibility(false);
        Oooo0OO();
        return true;
    }

    public boolean OoooOoo(int i) {
        OooOOO oooOOO = this.oo000o;
        if (oooOOO != null && oooOOO.OooO00o(i)) {
            return false;
        }
        Ooooooo(i);
        return true;
    }

    public void Ooooo00(@InterfaceC0711Ka CharSequence charSequence) {
        setQuery(charSequence);
    }

    public void Ooooo0o() {
        oo000o(false);
        this.OoooO.requestFocus();
        this.OoooO.setImeVisibility(true);
        View.OnClickListener onClickListener = this.o00oO0o;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void OooooO0() {
        Editable text = this.OoooO.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        OooOOO0 oooOOO0 = this.o00Ooo;
        if (oooOOO0 == null || !oooOOO0.OooO0O0(text.toString())) {
            if (this.o00000 != null) {
                OoooOOO(0, null, text.toString());
            }
            this.OoooO.setImeVisibility(false);
            Oooo0OO();
        }
    }

    public boolean OooooOO(View view, int i, KeyEvent keyEvent) {
        if (this.o00000 != null && this.o0ooOOo != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i == 66 || i == 84 || i == 61) {
                return OoooOoO(this.OoooO.getListSelection(), 0, null);
            }
            if (i == 21 || i == 22) {
                this.OoooO.setSelection(i == 21 ? 0 : this.OoooO.length());
                this.OoooO.setListSelection(0);
                this.OoooO.clearListSelection();
                this.OoooO.OooO0O0();
                return true;
            }
            if (i == 19) {
                this.OoooO.getListSelection();
                return false;
            }
        }
        return false;
    }

    public void OooooOo(CharSequence charSequence) {
        Editable text = this.OoooO.getText();
        this.o000000 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        o00ooo(!zIsEmpty);
        o00oO0o(zIsEmpty);
        ooOO();
        o00o0O();
        if (this.o00Ooo != null && !TextUtils.equals(charSequence, this.o000OOo)) {
            this.o00Ooo.OooO00o(charSequence.toString());
        }
        this.o000OOo = charSequence.toString();
    }

    public void Oooooo() {
        Intent intentOooo0;
        SearchableInfo searchableInfo = this.o00000;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                intentOooo0 = Oooo0O0(this.ooOO, searchableInfo);
            } else if (!searchableInfo.getVoiceSearchLaunchRecognizer()) {
                return;
            } else {
                intentOooo0 = Oooo0(this.o00O0O, searchableInfo);
            }
            getContext().startActivity(intentOooo0);
        } catch (ActivityNotFoundException unused) {
        }
    }

    public void Oooooo0() {
        oo000o(OoooO00());
        OoooooO();
        if (this.OoooO.hasFocus()) {
            Oooo0o0();
        }
    }

    public final void OoooooO() {
        post(this.o00000O);
    }

    public final void Ooooooo(int i) {
        CharSequence charSequenceOooO00o;
        Editable text = this.OoooO.getText();
        Cursor cursorOooO0OO = this.o0ooOOo.OooO0OO();
        if (cursorOooO0OO == null) {
            return;
        }
        if (!cursorOooO0OO.moveToPosition(i) || (charSequenceOooO00o = this.o0ooOOo.OooO00o(cursorOooO0OO)) == null) {
            setQuery(text);
        } else {
            setQuery(charSequenceOooO00o);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.o0OO00O = true;
        super.clearFocus();
        this.OoooO.clearFocus();
        this.OoooO.setImeVisibility(false);
        this.o0OO00O = false;
    }

    public int getImeOptions() {
        return this.OoooO.getImeOptions();
    }

    public int getInputType() {
        return this.OoooO.getInputType();
    }

    public int getMaxWidth() {
        return this.oo0o0Oo;
    }

    public CharSequence getQuery() {
        return this.OoooO.getText();
    }

    @InterfaceC0711Ka
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.o0OOO0o;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.o00000;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.o00Oo0 : getContext().getText(this.o00000.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.o0OoOo0;
    }

    public int getSuggestionRowLayout() {
        return this.Ooooooo;
    }

    public AbstractC3383oO0o0oO0 getSuggestionsAdapter() {
        return this.o0ooOOo;
    }

    public final void o000oOoO(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed launch activity: ");
            sb.append(intent);
        }
    }

    public void o00O0O() {
        int[] iArr = this.OoooO.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.o000oOoO.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.OoooOOO.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void o00Oo0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.OoooO;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(Oooo0oO(queryHint));
    }

    public final void o00Ooo() {
        this.OoooO.setThreshold(this.o00000.getSuggestThreshold());
        this.OoooO.setImeOptions(this.o00000.getImeOptions());
        int inputType = this.o00000.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.o00000.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.OoooO.setInputType(inputType);
        AbstractC3383oO0o0oO0 abstractC3383oO0o0oO0 = this.o0ooOOo;
        if (abstractC3383oO0o0oO0 != null) {
            abstractC3383oO0o0oO0.OooO0O0(null);
        }
        if (this.o00000.getSuggestAuthority() != null) {
            Hw hw = new Hw(getContext(), this, this.o00000, this.o00000Oo);
            this.o0ooOOo = hw;
            this.OoooO.setAdapter(hw);
            ((Hw) this.o0ooOOo).OooOooo(this.o0Oo0oo ? 2 : 1);
        }
    }

    public final void o00o0O() {
        this.OoooOOO.setVisibility((OoooO() && (this.OoooOo0.getVisibility() == 0 || this.OoooOoo.getVisibility() == 0)) ? 0 : 8);
    }

    public final void o00oO0o(boolean z) {
        int i = 8;
        if (this.o0O0O00 && !OoooO00() && z) {
            this.OoooOo0.setVisibility(8);
            i = 0;
        }
        this.OoooOoo.setVisibility(i);
    }

    public final void o00ooo(boolean z) {
        this.OoooOo0.setVisibility((this.o0ooOoO && OoooO() && hasFocus() && (z || !this.o0O0O00)) ? 0 : 8);
    }

    public void o0OoOo0(CharSequence charSequence, boolean z) {
        this.OoooO.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.OoooO;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.o000000 = charSequence;
        }
        if (!z || TextUtils.isEmpty(charSequence)) {
            return;
        }
        OooooO0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.o00000O);
        post(this.o00000OO);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            Oooo0o(this.OoooO, this.OooooO0);
            Rect rect = this.OooooOO;
            Rect rect2 = this.OooooO0;
            rect.set(rect2.left, 0, rect2.right, i4 - i2);
            C0207OooOOo0 c0207OooOOo0 = this.Ooooo0o;
            if (c0207OooOOo0 != null) {
                c0207OooOOo0.OooO00o(this.OooooOO, this.OooooO0);
                return;
            }
            C0207OooOOo0 c0207OooOOo1 = new C0207OooOOo0(this.OooooOO, this.OooooO0, this.OoooO);
            this.Ooooo0o = c0207OooOOo1;
            setTouchDelegate(c0207OooOOo1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    @Override // androidx.appcompat.widget.C0197OooO0Oo, android.view.View
    public void onMeasure(int i, int i2) {
        int preferredWidth;
        int mode;
        int size;
        if (OoooO00()) {
            super.onMeasure(i, i2);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size2 = this.oo0o0Oo;
                if (size2 <= 0) {
                    size2 = getPreferredWidth();
                }
            } else if (mode2 == 1073741824 && (preferredWidth = this.oo0o0Oo) > 0) {
            }
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != Integer.MIN_VALUE) {
                size = Math.min(getPreferredHeight(), size);
            } else if (mode == 0) {
                size = getPreferredHeight();
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        }
        preferredWidth = this.oo0o0Oo;
        if (preferredWidth <= 0) {
            preferredWidth = getPreferredWidth();
        }
        size2 = Math.min(preferredWidth, size2);
        mode = View.MeasureSpec.getMode(i2);
        size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            size = Math.min(getPreferredHeight(), size);
        } else if (mode == 0) {
            size = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0206OooOOOo)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0206OooOOOo c0206OooOOOo = (C0206OooOOOo) parcelable;
        super.onRestoreInstanceState(c0206OooOOOo.OooO00o());
        oo000o(c0206OooOOOo.OooOo0);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0206OooOOOo c0206OooOOOo = new C0206OooOOOo(super.onSaveInstanceState());
        c0206OooOOOo.OooOo0 = OoooO00();
        return c0206OooOOOo;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        OoooooO();
    }

    public final void oo000o(boolean z) {
        this.o0ooOO0 = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.OoooO.getText());
        this.OoooOOo.setVisibility(i2);
        o00ooo(!zIsEmpty);
        this.OoooOO0.setVisibility(z ? 8 : 0);
        if (this.Oooooo.getDrawable() != null && !this.o00oO0O) {
            i = 0;
        }
        this.Oooooo.setVisibility(i);
        ooOO();
        o00oO0o(zIsEmpty);
        o00o0O();
    }

    public final void ooOO() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.OoooO.getText());
        if (!z2 && (!this.o00oO0O || this.o000000O)) {
            z = false;
        }
        this.OoooOoO.setVisibility(z ? 0 : 8);
        Drawable drawable = this.OoooOoO.getDrawable();
        if (drawable != null) {
            drawable.setState(z2 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        if (this.o0OO00O || !isFocusable()) {
            return false;
        }
        if (OoooO00()) {
            return super.requestFocus(i, rect);
        }
        boolean zRequestFocus = this.OoooO.requestFocus(i, rect);
        if (zRequestFocus) {
            oo000o(false);
        }
        return zRequestFocus;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setAppSearchData(Bundle bundle) {
        this.o00000O0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            OoooOo0();
        } else {
            Ooooo0o();
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.o00oO0O == z) {
            return;
        }
        this.o00oO0O = z;
        oo000o(z);
        o00Oo0();
    }

    public void setImeOptions(int i) {
        this.OoooO.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.OoooO.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.oo0o0Oo = i;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC0205OooOO0o interfaceC0205OooOO0o) {
        this.o00o0O = interfaceC0205OooOO0o;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.o00ooo = onFocusChangeListener;
    }

    public void setOnQueryTextListener(OooOOO0 oooOOO0) {
        this.o00Ooo = oooOOO0;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.o00oO0o = onClickListener;
    }

    public void setOnSuggestionListener(OooOOO oooOOO) {
        this.oo000o = oooOOO;
    }

    public void setQueryHint(@InterfaceC0711Ka CharSequence charSequence) {
        this.o0OOO0o = charSequence;
        o00Oo0();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.o0Oo0oo = z;
        AbstractC3383oO0o0oO0 abstractC3383oO0o0oO0 = this.o0ooOOo;
        if (abstractC3383oO0o0oO0 instanceof Hw) {
            ((Hw) abstractC3383oO0o0oO0).OooOooo(z ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.o00000 = searchableInfo;
        if (searchableInfo != null) {
            o00Ooo();
            o00Oo0();
        }
        boolean zOooo0oo = Oooo0oo();
        this.o0O0O00 = zOooo0oo;
        if (zOooo0oo) {
            this.OoooO.setPrivateImeOptions(o0000O0);
        }
        oo000o(OoooO00());
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.o0ooOoO = z;
        oo000o(OoooO00());
    }

    public void setSuggestionsAdapter(AbstractC3383oO0o0oO0 abstractC3383oO0o0oO0) {
        this.o0ooOOo = abstractC3383oO0o0oO0;
        this.OoooO.setAdapter(abstractC3383oO0o0oO0);
    }

    public SearchView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o00O0OO0);
    }

    public SearchView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooooO0 = new Rect();
        this.OooooOO = new Rect();
        this.OooooOo = new int[2];
        this.Oooooo0 = new int[2];
        this.o00000O = new OooO0O0();
        this.o00000OO = new OooO0OO();
        this.o00000Oo = new WeakHashMap<>();
        OooO0o oooO0o = new OooO0o();
        this.o00000o0 = oooO0o;
        this.o0000Ooo = new ViewOnKeyListenerC0203OooO0oO();
        C0204OooO0oo c0204OooO0oo = new C0204OooO0oo();
        this.o00000oO = c0204OooO0oo;
        OooO oooO = new OooO();
        this.o00000oo = oooO;
        OooOO0 oooOO0 = new OooOO0();
        this.o0000 = oooOO0;
        this.o0000O00 = new OooO00o();
        Sz szOooo00O = Sz.Oooo00O(context, attributeSet, C5554yj.OooOOO0.o00o0oo0, i, 0);
        C1864jG.o0OoO0o(this, context, C5554yj.OooOOO0.o00o0oo0, attributeSet, szOooo00O.OooOoo0(), i, 0);
        LayoutInflater.from(context).inflate(szOooo00O.OooOo0(C5554yj.OooOOO0.o00oOooO, C5554yj.OooOO0.OooOoO), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(C5554yj.C5557OooO0oO.OooooOO);
        this.OoooO = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.OoooOO0 = findViewById(C5554yj.C5557OooO0oO.OoooOoo);
        View viewFindViewById = findViewById(C5554yj.C5557OooO0oO.OooooO0);
        this.o000oOoO = viewFindViewById;
        View viewFindViewById2 = findViewById(C5554yj.C5557OooO0oO.o00Ooo);
        this.OoooOOO = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(C5554yj.C5557OooO0oO.OoooOo0);
        this.OoooOOo = imageView;
        ImageView imageView2 = (ImageView) findViewById(C5554yj.C5557OooO0oO.Ooooo00);
        this.OoooOo0 = imageView2;
        ImageView imageView3 = (ImageView) findViewById(C5554yj.C5557OooO0oO.OoooOoO);
        this.OoooOoO = imageView3;
        ImageView imageView4 = (ImageView) findViewById(C5554yj.C5557OooO0oO.OooooOo);
        this.OoooOoo = imageView4;
        ImageView imageView5 = (ImageView) findViewById(C5554yj.C5557OooO0oO.Ooooo0o);
        this.Oooooo = imageView5;
        C1864jG.o000OoOo(viewFindViewById, szOooo00O.OooO0oo(C5554yj.OooOOO0.o00oOo0O));
        C1864jG.o000OoOo(viewFindViewById2, szOooo00O.OooO0oo(C5554yj.OooOOO0.o00oOoOo));
        imageView.setImageDrawable(szOooo00O.OooO0oo(C5554yj.OooOOO0.o00oOoO));
        imageView2.setImageDrawable(szOooo00O.OooO0oo(C5554yj.OooOOO0.o00oOOOo));
        imageView3.setImageDrawable(szOooo00O.OooO0oo(C5554yj.OooOOO0.o00oOO));
        imageView4.setImageDrawable(szOooo00O.OooO0oo(C5554yj.OooOOO0.o00oo00O));
        imageView5.setImageDrawable(szOooo00O.OooO0oo(C5554yj.OooOOO0.o00oOoO));
        this.OoooooO = szOooo00O.OooO0oo(C5554yj.OooOOO0.o00oOoO0);
        C4945pA.OooO00o(imageView, getResources().getString(C5554yj.OooOO0O.OooOo0O));
        this.Ooooooo = szOooo00O.OooOo0(C5554yj.OooOOO0.o00oOoo0, C5554yj.OooOO0.OooOoO0);
        this.o0OoOo0 = szOooo00O.OooOo0(C5554yj.OooOOO0.o00oOOO0, 0);
        imageView.setOnClickListener(oooO0o);
        imageView3.setOnClickListener(oooO0o);
        imageView2.setOnClickListener(oooO0o);
        imageView4.setOnClickListener(oooO0o);
        searchAutoComplete.setOnClickListener(oooO0o);
        searchAutoComplete.addTextChangedListener(this.o0000O00);
        searchAutoComplete.setOnEditorActionListener(c0204OooO0oo);
        searchAutoComplete.setOnItemClickListener(oooO);
        searchAutoComplete.setOnItemSelectedListener(oooOO0);
        searchAutoComplete.setOnKeyListener(this.o0000Ooo);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0201OooO0Oo());
        setIconifiedByDefault(szOooo00O.OooO00o(C5554yj.OooOOO0.o00oOo00, true));
        int iOooO0oO = szOooo00O.OooO0oO(C5554yj.OooOOO0.o00o, -1);
        if (iOooO0oO != -1) {
            setMaxWidth(iOooO0oO);
        }
        this.o00Oo0 = szOooo00O.OooOo(C5554yj.OooOOO0.o00oOOOO);
        this.o0OOO0o = szOooo00O.OooOo(C5554yj.OooOOO0.o00oOo0o);
        int iOooOOOO = szOooo00O.OooOOOO(C5554yj.OooOOO0.o00oO00o, -1);
        if (iOooOOOO != -1) {
            setImeOptions(iOooOOOO);
        }
        int iOooOOOO2 = szOooo00O.OooOOOO(C5554yj.OooOOO0.o00oO00O, -1);
        if (iOooOOOO2 != -1) {
            setInputType(iOooOOOO2);
        }
        setFocusable(szOooo00O.OooO00o(C5554yj.OooOOO0.o00o0ooo, true));
        szOooo00O.Oooo0();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.ooOO = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.o00O0O = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.Ooooo00 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0202OooO0o0());
        }
        oo000o(this.o00oO0O);
        o00Oo0();
    }
}
