package com.ninja.engine;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ninja.engine.oOOooO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3746oOOooO0o {
    public final OooO0O0 OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oOOooO0o$OooO00o */
    @InterfaceC1300am(19)
    public static class OooO00o extends OooO0O0 {
        public final TextView OooO00o;
        public final C3744oOOooO00 OooO0O0;
        public boolean OooO0OO = true;

        public OooO00o(TextView textView) {
            this.OooO00o = textView;
            this.OooO0O0 = new C3744oOOooO00(textView);
        }

        @InterfaceC1485da
        public final InputFilter[] OooO(@InterfaceC1485da InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArrayOooO0oo = OooO0oo(inputFilterArr);
            if (sparseArrayOooO0oo.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayOooO0oo.size()];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (sparseArrayOooO0oo.indexOfKey(i2) < 0) {
                    inputFilterArr2[i] = inputFilterArr[i2];
                    i++;
                }
            }
            return inputFilterArr2;
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        @InterfaceC1485da
        public InputFilter[] OooO00o(@InterfaceC1485da InputFilter[] inputFilterArr) {
            return !this.OooO0OO ? OooO(inputFilterArr) : OooO0oO(inputFilterArr);
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        public boolean OooO0O0() {
            return this.OooO0OO;
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        public void OooO0OO(boolean z) {
            if (z) {
                OooO0o0();
            }
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        public void OooO0Oo(boolean z) {
            this.OooO0OO = z;
            OooO0o0();
            OooOO0o();
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        @InterfaceC0711Ka
        public TransformationMethod OooO0o(@InterfaceC0711Ka TransformationMethod transformationMethod) {
            return this.OooO0OO ? OooOOO0(transformationMethod) : OooOO0O(transformationMethod);
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        public void OooO0o0() {
            this.OooO00o.setTransformationMethod(OooO0o(this.OooO00o.getTransformationMethod()));
        }

        @InterfaceC1485da
        public final InputFilter[] OooO0oO(@InterfaceC1485da InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.OooO0O0) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.OooO0O0;
            return inputFilterArr2;
        }

        public final SparseArray<InputFilter> OooO0oo(@InterfaceC1485da InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof C3744oOOooO00) {
                    sparseArray.put(i, inputFilter);
                }
            }
            return sparseArray;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        public void OooOO0(boolean z) {
            this.OooO0OO = z;
        }

        @InterfaceC0711Ka
        public final TransformationMethod OooOO0O(@InterfaceC0711Ka TransformationMethod transformationMethod) {
            return transformationMethod instanceof C3747oOOooOO ? ((C3747oOOooOO) transformationMethod).OooO00o() : transformationMethod;
        }

        public final void OooOO0o() {
            this.OooO00o.setFilters(OooO00o(this.OooO00o.getFilters()));
        }

        @InterfaceC1485da
        public final TransformationMethod OooOOO0(@InterfaceC0711Ka TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof C3747oOOooOO) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C3747oOOooOO(transformationMethod);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOooO0o$OooO0OO */
    @InterfaceC1300am(19)
    public static class OooO0OO extends OooO0O0 {
        public final OooO00o OooO00o;

        public OooO0OO(TextView textView) {
            this.OooO00o = new OooO00o(textView);
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        @InterfaceC1485da
        public InputFilter[] OooO00o(@InterfaceC1485da InputFilter[] inputFilterArr) {
            return OooO0oO() ? inputFilterArr : this.OooO00o.OooO00o(inputFilterArr);
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        public boolean OooO0O0() {
            return this.OooO00o.OooO0O0();
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        public void OooO0OO(boolean z) {
            if (OooO0oO()) {
                return;
            }
            this.OooO00o.OooO0OO(z);
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        public void OooO0Oo(boolean z) {
            if (OooO0oO()) {
                this.OooO00o.OooOO0(z);
            } else {
                this.OooO00o.OooO0Oo(z);
            }
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        @InterfaceC0711Ka
        public TransformationMethod OooO0o(@InterfaceC0711Ka TransformationMethod transformationMethod) {
            return OooO0oO() ? transformationMethod : this.OooO00o.OooO0o(transformationMethod);
        }

        @Override // com.ninja.engine.C3746oOOooO0o.OooO0O0
        public void OooO0o0() {
            if (OooO0oO()) {
                return;
            }
            this.OooO00o.OooO0o0();
        }

        public final boolean OooO0oO() {
            return !androidx.emoji2.text.OooO0OO.OooOOo0();
        }
    }

    public C3746oOOooO0o(@InterfaceC1485da TextView textView) {
        this(textView, true);
    }

    @InterfaceC1485da
    public InputFilter[] OooO00o(@InterfaceC1485da InputFilter[] inputFilterArr) {
        return this.OooO00o.OooO00o(inputFilterArr);
    }

    public boolean OooO0O0() {
        return this.OooO00o.OooO0O0();
    }

    public void OooO0OO(boolean z) {
        this.OooO00o.OooO0OO(z);
    }

    public void OooO0Oo(boolean z) {
        this.OooO00o.OooO0Oo(z);
    }

    @InterfaceC0711Ka
    public TransformationMethod OooO0o(@InterfaceC0711Ka TransformationMethod transformationMethod) {
        return this.OooO00o.OooO0o(transformationMethod);
    }

    public void OooO0o0() {
        this.OooO00o.OooO0o0();
    }

    public C3746oOOooO0o(@InterfaceC1485da TextView textView, boolean z) {
        C1827ih.OooOOO0(textView, "textView cannot be null");
        this.OooO00o = !z ? new OooO0OO(textView) : new OooO00o(textView);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOooO0o$OooO0O0 */
    public static class OooO0O0 {
        public boolean OooO0O0() {
            return false;
        }

        public void OooO0o0() {
        }

        @InterfaceC1485da
        public InputFilter[] OooO00o(@InterfaceC1485da InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        public void OooO0OO(boolean z) {
        }

        public void OooO0Oo(boolean z) {
        }

        @InterfaceC0711Ka
        public TransformationMethod OooO0o(@InterfaceC0711Ka TransformationMethod transformationMethod) {
            return transformationMethod;
        }
    }
}
