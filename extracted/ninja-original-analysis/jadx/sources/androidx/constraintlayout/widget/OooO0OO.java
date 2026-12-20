package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ninja.engine.C3242oO00oOO;
import com.ninja.engine.C3243oO00oOO0;
import com.ninja.engine.C4447ooO0OOO0;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC4444ooO0OO0O;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class OooO0OO extends View {
    public static final String OooOoo0 = "CONSTRAINT_LAYOUT_HELPER_CHILD";
    public int[] OooOOoo;
    public String OooOo;
    public Context OooOo0;
    public int OooOo00;
    public InterfaceC4444ooO0OO0O OooOo0O;
    public boolean OooOo0o;
    public View[] OooOoO;
    public String OooOoO0;
    public HashMap<Integer, String> OooOoOO;

    public OooO0OO(Context context) {
        super(context);
        this.OooOOoo = new int[32];
        this.OooOo0o = false;
        this.OooOoO = null;
        this.OooOoOO = new HashMap<>();
        this.OooOo0 = context;
        OooOoO(null);
    }

    public static boolean OooOoOO(View view) {
        return OooOoo0 == view.getTag();
    }

    public final void OooOO0o(String str) {
        if (str == null || str.length() == 0 || this.OooOo0 == null) {
            return;
        }
        String strTrim = str.trim();
        int iOooOo0o = OooOo0o(strTrim);
        if (iOooOo0o != 0) {
            this.OooOoOO.put(Integer.valueOf(iOooOo0o), strTrim);
            OooOOO0(iOooOo0o);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Could not find id of \"");
            sb.append(strTrim);
            sb.append("\"");
        }
    }

    public final void OooOOO(String str) {
        if (str == null || str.length() == 0 || this.OooOo0 == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.OooO0O0) && strTrim.equals(((ConstraintLayout.OooO0O0) layoutParams).Ooooo0o)) {
                if (childAt.getId() == -1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("to use ConstraintTag view ");
                    sb.append(childAt.getClass().getSimpleName());
                    sb.append(" must have an ID");
                } else {
                    OooOOO0(childAt.getId());
                }
            }
        }
    }

    public final void OooOOO0(int i) {
        if (i == getId()) {
            return;
        }
        int i2 = this.OooOo00 + 1;
        int[] iArr = this.OooOOoo;
        if (i2 > iArr.length) {
            this.OooOOoo = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.OooOOoo;
        int i3 = this.OooOo00;
        iArr2[i3] = i;
        this.OooOo00 = i3 + 1;
    }

    public void OooOOOO(View view) {
        if (view == this || view.getId() == -1 || view.getParent() == null) {
            return;
        }
        this.OooOo = null;
        OooOOO0(view.getId());
        requestLayout();
    }

    public void OooOOOo() {
    }

    public void OooOOo(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i = 0; i < this.OooOo00; i++) {
            View viewOooOo0o = constraintLayout.OooOo0o(this.OooOOoo[i]);
            if (viewOooOo0o != null) {
                viewOooOo0o.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewOooOo0o.setTranslationZ(viewOooOo0o.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void OooOOo0() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        OooOOo((ConstraintLayout) parent);
    }

    public void OooOOoo(ConstraintLayout constraintLayout) {
    }

    public View[] OooOo(ConstraintLayout constraintLayout) {
        View[] viewArr = this.OooOoO;
        if (viewArr == null || viewArr.length != this.OooOo00) {
            this.OooOoO = new View[this.OooOo00];
        }
        for (int i = 0; i < this.OooOo00; i++) {
            this.OooOoO[i] = constraintLayout.OooOo0o(this.OooOOoo[i]);
        }
        return this.OooOoO;
    }

    public final int[] OooOo0(String str) {
        String[] strArrSplit = str.split(",");
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        for (String str2 : strArrSplit) {
            int iOooOo0o = OooOo0o(str2.trim());
            if (iOooOo0o != 0) {
                iArr[i] = iOooOo0o;
                i++;
            }
        }
        return i != strArrSplit.length ? Arrays.copyOf(iArr, i) : iArr;
    }

    public boolean OooOo00(int i) {
        for (int i2 : this.OooOOoo) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final int OooOo0O(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.OooOo0.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public final int OooOo0o(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iOooOo0O = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objOooOOOo = constraintLayout.OooOOOo(0, str);
            if (objOooOOOo instanceof Integer) {
                iOooOo0O = ((Integer) objOooOOOo).intValue();
            }
        }
        if (iOooOo0O == 0 && constraintLayout != null) {
            iOooOo0O = OooOo0O(constraintLayout, str);
        }
        if (iOooOo0O == 0) {
            try {
                iOooOo0O = OooOO0O.OooO0O0.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iOooOo0O == 0 ? this.OooOo0.getResources().getIdentifier(str, "id", this.OooOo0.getPackageName()) : iOooOo0O;
    }

    public void OooOoO(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o000OOO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.o000oooO) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.OooOo = string;
                    setIds(string);
                } else if (index == OooOO0O.OooO0OO.o000oooo) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.OooOoO0 = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int OooOoO0(int i) {
        int i2 = -1;
        for (int i3 : this.OooOOoo) {
            i2++;
            if (i3 == i) {
                return i2;
            }
        }
        return i2;
    }

    public int OooOoo(View view) {
        int i;
        int id = view.getId();
        int i2 = -1;
        if (id == -1) {
            return -1;
        }
        this.OooOo = null;
        for (int i3 = 0; i3 < this.OooOo00; i3++) {
            if (this.OooOOoo[i3] == id) {
                int i4 = i3;
                while (true) {
                    i = this.OooOo00;
                    if (i4 >= i - 1) {
                        break;
                    }
                    int[] iArr = this.OooOOoo;
                    int i5 = i4 + 1;
                    iArr[i4] = iArr[i5];
                    i4 = i5;
                }
                this.OooOOoo[i - 1] = 0;
                this.OooOo00 = i - 1;
                i2 = i3;
                break;
            }
        }
        requestLayout();
        return i2;
    }

    public void OooOoo0(OooO0o.OooO00o oooO00o, C4447ooO0OOO0 c4447ooO0OOO0, ConstraintLayout.OooO0O0 oooO0O0, SparseArray<C3243oO00oOO0> sparseArray) {
        OooO0o.OooO0O0 oooO0O1 = oooO00o.OooO0o0;
        int[] iArr = oooO0O1.o0OoOo0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = oooO0O1.ooOO;
            if (str != null) {
                if (str.length() > 0) {
                    OooO0o.OooO0O0 oooO0O2 = oooO00o.OooO0o0;
                    oooO0O2.o0OoOo0 = OooOo0(oooO0O2.ooOO);
                } else {
                    oooO00o.OooO0o0.o0OoOo0 = null;
                }
            }
        }
        if (c4447ooO0OOO0 == null) {
            return;
        }
        c4447ooO0OOO0.OooO0O0();
        if (oooO00o.OooO0o0.o0OoOo0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr2 = oooO00o.OooO0o0.o0OoOo0;
            if (i >= iArr2.length) {
                return;
            }
            C3243oO00oOO0 c3243oO00oOO0 = sparseArray.get(iArr2[i]);
            if (c3243oO00oOO0 != null) {
                c4447ooO0OOO0.OooO0OO(c3243oO00oOO0);
            }
            i++;
        }
    }

    public void OooOooo(ConstraintLayout constraintLayout) {
    }

    public void Oooo0(ConstraintLayout constraintLayout) {
        String str;
        int iOooOo0O;
        if (isInEditMode()) {
            setIds(this.OooOo);
        }
        InterfaceC4444ooO0OO0O interfaceC4444ooO0OO0O = this.OooOo0O;
        if (interfaceC4444ooO0OO0O == null) {
            return;
        }
        interfaceC4444ooO0OO0O.OooO0O0();
        for (int i = 0; i < this.OooOo00; i++) {
            int i2 = this.OooOOoo[i];
            View viewOooOo0o = constraintLayout.OooOo0o(i2);
            if (viewOooOo0o == null && (iOooOo0O = OooOo0O(constraintLayout, (str = this.OooOoOO.get(Integer.valueOf(i2))))) != 0) {
                this.OooOOoo[i] = iOooOo0O;
                this.OooOoOO.put(Integer.valueOf(iOooOo0O), str);
                viewOooOo0o = constraintLayout.OooOo0o(iOooOo0O);
            }
            if (viewOooOo0o != null) {
                this.OooOo0O.OooO0OO(constraintLayout.OooOo(viewOooOo0o));
            }
        }
        this.OooOo0O.OooO00o(constraintLayout.OooOo0);
    }

    public void Oooo000(ConstraintLayout constraintLayout) {
    }

    public void Oooo00O(ConstraintLayout constraintLayout) {
    }

    public void Oooo00o(ConstraintLayout constraintLayout) {
    }

    public void Oooo0O0(C3242oO00oOO c3242oO00oOO, InterfaceC4444ooO0OO0O interfaceC4444ooO0OO0O, SparseArray<C3243oO00oOO0> sparseArray) {
        interfaceC4444ooO0OO0O.OooO0O0();
        for (int i = 0; i < this.OooOo00; i++) {
            interfaceC4444ooO0OO0O.OooO0OO(sparseArray.get(this.OooOOoo[i]));
        }
    }

    public void Oooo0OO() {
        if (this.OooOo0O == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.OooO0O0) {
            ((ConstraintLayout.OooO0O0) layoutParams).o0ooOOo = (C3243oO00oOO0) this.OooOo0O;
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.OooOOoo, this.OooOo00);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.OooOo;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.OooOoO0;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.OooOo0o) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setIds(String str) {
        this.OooOo = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.OooOo00 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                OooOO0o(str.substring(i));
                return;
            } else {
                OooOO0o(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.OooOoO0 = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.OooOo00 = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                OooOOO(str.substring(i));
                return;
            } else {
                OooOOO(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.OooOo = null;
        this.OooOo00 = 0;
        for (int i : iArr) {
            OooOOO0(i);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.OooOo == null) {
            OooOOO0(i);
        }
    }

    public OooO0OO(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = new int[32];
        this.OooOo0o = false;
        this.OooOoO = null;
        this.OooOoOO = new HashMap<>();
        this.OooOo0 = context;
        OooOoO(attributeSet);
    }

    public OooO0OO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = new int[32];
        this.OooOo0o = false;
        this.OooOoO = null;
        this.OooOoOO = new HashMap<>();
        this.OooOo0 = context;
        OooOoO(attributeSet);
    }

    public void OooOooO(C3243oO00oOO0 c3243oO00oOO0, boolean z) {
    }
}
