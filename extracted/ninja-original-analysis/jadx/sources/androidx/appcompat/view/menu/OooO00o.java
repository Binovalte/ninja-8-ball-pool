package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ninja.engine.InterfaceC1105Um;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public abstract class OooO00o implements OooOO0 {
    public Context OooOOoo;
    public OooOO0.OooO00o OooOo;
    public C0177OooO0o0 OooOo0;
    public Context OooOo00;
    public LayoutInflater OooOo0O;
    public LayoutInflater OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public OooOO0O OooOoOO;
    public int OooOoo0;

    public OooO00o(Context context, int i, int i2) {
        this.OooOOoo = context;
        this.OooOo0O = LayoutInflater.from(context);
        this.OooOoO0 = i;
        this.OooOoO = i2;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO(Context context, C0177OooO0o0 c0177OooO0o0) {
        this.OooOo00 = context;
        this.OooOo0o = LayoutInflater.from(context);
        this.OooOo0 = c0177OooO0o0;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0O0(C0177OooO0o0 c0177OooO0o0, boolean z) {
        OooOO0.OooO00o oooO00o = this.OooOo;
        if (oooO00o != null) {
            oooO00o.OooO0O0(c0177OooO0o0, z);
        }
    }

    public void OooO0OO(View view, int i) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.OooOoOO).addView(view, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0Oo(boolean z) {
        ViewGroup viewGroup = (ViewGroup) this.OooOoOO;
        if (viewGroup == null) {
            return;
        }
        C0177OooO0o0 c0177OooO0o0 = this.OooOo0;
        int i = 0;
        if (c0177OooO0o0 != null) {
            c0177OooO0o0.OooOo0();
            ArrayList<C0179OooO0oo> arrayListOooo00o = this.OooOo0.Oooo00o();
            int size = arrayListOooo00o.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0179OooO0oo c0179OooO0oo = arrayListOooo00o.get(i3);
                if (OooOo00(i2, c0179OooO0oo)) {
                    View childAt = viewGroup.getChildAt(i2);
                    C0179OooO0oo itemData = childAt instanceof OooOO0O.OooO00o ? ((OooOO0O.OooO00o) childAt).getItemData() : null;
                    View viewOooOOo = OooOOo(c0179OooO0oo, childAt, viewGroup);
                    if (c0179OooO0oo != itemData) {
                        viewOooOOo.setPressed(false);
                        viewOooOOo.jumpDrawablesToCurrentState();
                    }
                    if (viewOooOOo != childAt) {
                        OooO0OO(viewOooOOo, i2);
                    }
                    i2++;
                }
            }
            i = i2;
        }
        while (i < viewGroup.getChildCount()) {
            if (!OooOOOo(viewGroup, i)) {
                i++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o(C0177OooO0o0 c0177OooO0o0, C0179OooO0oo c0179OooO0oo) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o0() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0oO(C0177OooO0o0 c0177OooO0o0, C0179OooO0oo c0179OooO0oo) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0oo(OooOO0.OooO00o oooO00o) {
        this.OooOo = oooO00o;
    }

    public abstract void OooOO0O(C0179OooO0oo c0179OooO0oo, OooOO0O.OooO00o oooO00o);

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooOO0o(OooOOO0 oooOOO0) {
        OooOO0.OooO00o oooO00o = this.OooOo;
        C0177OooO0o0 c0177OooO0o0 = oooOOO0;
        if (oooO00o == null) {
            return false;
        }
        if (oooOOO0 == null) {
            c0177OooO0o0 = this.OooOo0;
        }
        return oooO00o.OooO0OO(c0177OooO0o0);
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public OooOO0O OooOOO0(ViewGroup viewGroup) {
        if (this.OooOoOO == null) {
            OooOO0O oooOO0O = (OooOO0O) this.OooOo0O.inflate(this.OooOoO0, viewGroup, false);
            this.OooOoOO = oooOO0O;
            oooOO0O.OooO0o0(this.OooOo0);
            OooO0Oo(true);
        }
        return this.OooOoOO;
    }

    public OooOO0O.OooO00o OooOOOO(ViewGroup viewGroup) {
        return (OooOO0O.OooO00o) this.OooOo0O.inflate(this.OooOoO, viewGroup, false);
    }

    public boolean OooOOOo(ViewGroup viewGroup, int i) {
        viewGroup.removeViewAt(i);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View OooOOo(C0179OooO0oo c0179OooO0oo, View view, ViewGroup viewGroup) {
        OooOO0O.OooO00o oooO00oOooOOOO = view instanceof OooOO0O.OooO00o ? (OooOO0O.OooO00o) view : OooOOOO(viewGroup);
        OooOO0O(c0179OooO0oo, oooO00oOooOOOO);
        return (View) oooO00oOooOOOO;
    }

    public OooOO0.OooO00o OooOOo0() {
        return this.OooOo;
    }

    public void OooOOoo(int i) {
        this.OooOoo0 = i;
    }

    public boolean OooOo00(int i, C0179OooO0oo c0179OooO0oo) {
        return true;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public int getId() {
        return this.OooOoo0;
    }
}
