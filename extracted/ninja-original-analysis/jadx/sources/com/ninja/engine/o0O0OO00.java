package com.ninja.engine;

import android.view.inspector.InspectionCompanion;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import androidx.appcompat.widget.C0197OooO0Oo;
import java.util.HashSet;
import java.util.Set;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(29)
public final class o0O0OO00 implements InspectionCompanion<C0197OooO0Oo> {
    public int OooO;
    public boolean OooO00o = false;
    public int OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public int OooO0oo;
    public int OooOO0;

    public class OooO00o implements IntFunction<String> {
        public OooO00o() {
        }

        @Override // java.util.function.IntFunction
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public String apply(int i) {
            if (i != 0) {
                return i != 1 ? String.valueOf(i) : "vertical";
            }
            return "horizontal";
        }
    }

    public class OooO0O0 implements IntFunction<Set<String>> {
        public OooO0O0() {
        }

        @Override // java.util.function.IntFunction
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Set<String> apply(int i) {
            HashSet hashSet = new HashSet();
            if (i == 0) {
                hashSet.add("none");
            }
            if (i == 1) {
                hashSet.add("beginning");
            }
            if (i == 2) {
                hashSet.add("middle");
            }
            if (i == 4) {
                hashSet.add("end");
            }
            return hashSet;
        }
    }

    @Override // android.view.inspector.InspectionCompanion
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void readProperties(@InterfaceC1485da C0197OooO0Oo c0197OooO0Oo, @InterfaceC1485da PropertyReader propertyReader) {
        if (!this.OooO00o) {
            throw C2420o00OOOO0.OooO00o();
        }
        propertyReader.readBoolean(this.OooO0O0, c0197OooO0Oo.OooOo0o());
        propertyReader.readInt(this.OooO0OO, c0197OooO0Oo.getBaselineAlignedChildIndex());
        propertyReader.readGravity(this.OooO0Oo, c0197OooO0Oo.getGravity());
        propertyReader.readIntEnum(this.OooO0o0, c0197OooO0Oo.getOrientation());
        propertyReader.readFloat(this.OooO0o, c0197OooO0Oo.getWeightSum());
        propertyReader.readObject(this.OooO0oO, c0197OooO0Oo.getDividerDrawable());
        propertyReader.readInt(this.OooO0oo, c0197OooO0Oo.getDividerPadding());
        propertyReader.readBoolean(this.OooO, c0197OooO0Oo.OooOo());
        propertyReader.readIntFlag(this.OooOO0, c0197OooO0Oo.getShowDividers());
    }

    @Override // android.view.inspector.InspectionCompanion
    public void mapProperties(@InterfaceC1485da PropertyMapper propertyMapper) {
        this.OooO0O0 = propertyMapper.mapBoolean("baselineAligned", android.R.attr.baselineAligned);
        this.OooO0OO = propertyMapper.mapInt("baselineAlignedChildIndex", android.R.attr.baselineAlignedChildIndex);
        this.OooO0Oo = propertyMapper.mapGravity(C5090ra.C5111OooOoOO.Oooo0, android.R.attr.gravity);
        this.OooO0o0 = propertyMapper.mapIntEnum("orientation", android.R.attr.orientation, new OooO00o());
        this.OooO0o = propertyMapper.mapFloat("weightSum", android.R.attr.weightSum);
        this.OooO0oO = propertyMapper.mapObject("divider", C5554yj.OooO0O0.o0000Oo0);
        this.OooO0oo = propertyMapper.mapInt("dividerPadding", C5554yj.OooO0O0.o0000OoO);
        this.OooO = propertyMapper.mapBoolean("measureWithLargestChild", C5554yj.OooO0O0.o000oo0o);
        this.OooOO0 = propertyMapper.mapIntFlag("showDividers", C5554yj.OooO0O0.o00O0Oo0, new OooO0O0());
        this.OooO00o = true;
    }
}
