package com.app.framework.core.system.pm;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.ArrayMap;
import android.util.MutableInt;
import android.util.PrintWriterPrinter;
import com.app.framework.core.system.pm.BPackage.IntentInfo;
import com.ninja.engine.C4316oo0o0OO0;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class IntentResolver<F extends BPackage.IntentInfo, R> {
    private static final boolean DEBUG = false;
    private static final String TAG = "IntentResolver";
    private static final boolean localLOGV = false;
    private static final boolean localVerificationLOGV = false;
    private static final Comparator mResolvePrioritySorter = new Comparator() { // from class: com.app.framework.core.system.pm.IntentResolver.1
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            int priority = ((IntentFilter) obj).getPriority();
            int priority2 = ((IntentFilter) obj2).getPriority();
            if (priority > priority2) {
                return -1;
            }
            return priority < priority2 ? 1 : 0;
        }
    };
    private final HashSet<F> mFilters = new HashSet<>();
    private final ArrayMap<String, F[]> mTypeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mBaseTypeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mWildTypeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mSchemeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mActionToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mTypedActionToFilter = new ArrayMap<>();

    public class IteratorWrapper implements Iterator<F> {
        private F mCur;
        private final Iterator<F> mI;

        public IteratorWrapper(Iterator<F> it) {
            this.mI = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.mI.hasNext();
        }

        @Override // java.util.Iterator
        public F next() {
            F next = this.mI.next();
            this.mCur = next;
            return next;
        }

        @Override // java.util.Iterator
        public void remove() {
            F f = this.mCur;
            if (f != null) {
                IntentResolver.this.removeFilterInternal(f);
            }
            this.mI.remove();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void addFilter(ArrayMap<String, F[]> arrayMap, String str, F f) {
        BPackage.IntentInfo[] intentInfoArr = (BPackage.IntentInfo[]) arrayMap.get(str);
        if (intentInfoArr == null) {
            BPackage.IntentInfo[] intentInfoArrNewArray = newArray(2);
            arrayMap.put(str, intentInfoArrNewArray);
            intentInfoArrNewArray[0] = f;
            return;
        }
        int length = intentInfoArr.length;
        int i = length;
        while (i > 0 && intentInfoArr[i - 1] == null) {
            i--;
        }
        if (i < length) {
            intentInfoArr[i] = f;
            return;
        }
        BPackage.IntentInfo[] intentInfoArrNewArray2 = newArray((length * 3) / 2);
        System.arraycopy(intentInfoArr, 0, intentInfoArrNewArray2, 0, length);
        intentInfoArrNewArray2[length] = f;
        arrayMap.put(str, intentInfoArrNewArray2);
    }

    private void buildResolveList(Intent intent, FastImmutableArraySet<String> fastImmutableArraySet, boolean z, boolean z2, String str, String str2, F[] fArr, List<R> list, int i) {
        int iMatch;
        F[] fArr2 = fArr;
        String action = intent.getAction();
        Uri data = intent.getData();
        String str3 = intent.getPackage();
        int length = fArr2 != null ? fArr2.length : 0;
        int i2 = 0;
        boolean z3 = false;
        while (i2 < length) {
            F f = fArr2[i2];
            if (f == null) {
                break;
            }
            if (z) {
                f.toString();
            }
            if ((str3 == null || isPackageForFilter(str3, f)) && allowFilterResult(f, list) && (iMatch = f.intentFilter.match(action, str, str2, data, fastImmutableArraySet, TAG)) >= 0) {
                if (z) {
                    Integer.toHexString(iMatch);
                    f.intentFilter.hasCategory("android.intent.category.DEFAULT");
                }
                if (!z2 || f.intentFilter.hasCategory("android.intent.category.DEFAULT")) {
                    R rNewResult = newResult(f, iMatch, i);
                    if (z) {
                        Objects.toString(rNewResult);
                    }
                    if (rNewResult != null) {
                        list.add(rNewResult);
                    }
                } else {
                    z3 = true;
                }
            }
            i2++;
            fArr2 = fArr;
        }
        if (z && z3 && list.size() != 0) {
            list.size();
        }
    }

    private ArrayList<F> collectFilters(F[] fArr, IntentFilter intentFilter) {
        F f;
        ArrayList<F> arrayList = null;
        if (fArr != null) {
            for (int i = 0; i < fArr.length && (f = fArr[i]) != null; i++) {
                if (filterEquals(f.intentFilter, intentFilter)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(f);
                }
            }
        }
        return arrayList;
    }

    public static boolean filterEquals(IntentFilter intentFilter, IntentFilter intentFilter2) {
        int iCountActions = intentFilter.countActions();
        if (iCountActions != intentFilter2.countActions()) {
            return false;
        }
        for (int i = 0; i < iCountActions; i++) {
            if (!intentFilter2.hasAction(intentFilter.getAction(i))) {
                return false;
            }
        }
        int iCountCategories = intentFilter.countCategories();
        if (iCountCategories != intentFilter2.countCategories()) {
            return false;
        }
        for (int i2 = 0; i2 < iCountCategories; i2++) {
            if (!intentFilter2.hasCategory(intentFilter.getCategory(i2))) {
                return false;
            }
        }
        int iCountDataSchemes = intentFilter.countDataSchemes();
        if (iCountDataSchemes != intentFilter2.countDataSchemes()) {
            return false;
        }
        for (int i3 = 0; i3 < iCountDataSchemes; i3++) {
            if (!intentFilter2.hasDataScheme(intentFilter.getDataScheme(i3))) {
                return false;
            }
        }
        return intentFilter.countDataSchemeSpecificParts() == intentFilter2.countDataSchemeSpecificParts();
    }

    private static FastImmutableArraySet<String> getFastIntentCategories(Intent intent) {
        Set<String> categories = intent.getCategories();
        if (categories == null) {
            return null;
        }
        return new FastImmutableArraySet<>((String[]) categories.toArray(new String[categories.size()]));
    }

    private final int register_intent_filter(F f, Iterator<String> it, ArrayMap<String, F[]> arrayMap, String str) {
        int i = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i++;
            addFilter(arrayMap, it.next(), f);
        }
        return i;
    }

    private final int register_mime_types(F f, String str) {
        String strIntern;
        Iterator<String> itTypesIterator = f.intentFilter.typesIterator();
        if (itTypesIterator == null) {
            return 0;
        }
        int i = 0;
        while (itTypesIterator.hasNext()) {
            String next = itTypesIterator.next();
            i++;
            int iIndexOf = next.indexOf(47);
            if (iIndexOf > 0) {
                strIntern = next.substring(0, iIndexOf).intern();
            } else {
                strIntern = next;
                next = next.concat("/*");
            }
            addFilter(this.mTypeToFilter, next, f);
            addFilter(iIndexOf > 0 ? this.mBaseTypeToFilter : this.mWildTypeToFilter, strIntern, f);
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void remove_all_objects(ArrayMap<String, F[]> arrayMap, String str, Object obj) {
        BPackage.IntentInfo[] intentInfoArr = (BPackage.IntentInfo[]) arrayMap.get(str);
        if (intentInfoArr != null) {
            int length = intentInfoArr.length - 1;
            while (length >= 0 && intentInfoArr[length] == null) {
                length--;
            }
            int i = length;
            while (length >= 0) {
                if (intentInfoArr[length] == obj) {
                    int i2 = i - length;
                    if (i2 > 0) {
                        System.arraycopy(intentInfoArr, length + 1, intentInfoArr, length, i2);
                    }
                    intentInfoArr[i] = null;
                    i--;
                }
                length--;
            }
            if (i < 0) {
                arrayMap.remove(str);
            } else if (i < intentInfoArr.length / 2) {
                BPackage.IntentInfo[] intentInfoArrNewArray = newArray(i + 2);
                System.arraycopy(intentInfoArr, 0, intentInfoArrNewArray, 0, i + 1);
                arrayMap.put(str, intentInfoArrNewArray);
            }
        }
    }

    private final int unregister_intent_filter(F f, Iterator<String> it, ArrayMap<String, F[]> arrayMap, String str) {
        int i = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i++;
            remove_all_objects(arrayMap, it.next(), f);
        }
        return i;
    }

    private final int unregister_mime_types(F f, String str) {
        String strIntern;
        Iterator<String> itTypesIterator = f.intentFilter.typesIterator();
        if (itTypesIterator == null) {
            return 0;
        }
        int i = 0;
        while (itTypesIterator.hasNext()) {
            String next = itTypesIterator.next();
            i++;
            int iIndexOf = next.indexOf(47);
            if (iIndexOf > 0) {
                strIntern = next.substring(0, iIndexOf).intern();
            } else {
                strIntern = next;
                next = next.concat("/*");
            }
            remove_all_objects(this.mTypeToFilter, next, f);
            remove_all_objects(iIndexOf > 0 ? this.mBaseTypeToFilter : this.mWildTypeToFilter, strIntern, f);
        }
        return i;
    }

    public boolean allowFilterResult(F f, List<R> list) {
        return true;
    }

    public void dumpFilter(PrintWriter printWriter, String str, F f) {
        printWriter.print(str);
        printWriter.println(f);
    }

    public void dumpFilterLabel(PrintWriter printWriter, String str, Object obj, int i) {
        printWriter.print(str);
        printWriter.print(obj);
        printWriter.print(": ");
        printWriter.println(i);
    }

    public boolean dumpMap(PrintWriter printWriter, String str, String str2, String str3, ArrayMap<String, F[]> arrayMap, String str4, boolean z, boolean z2) {
        boolean z3;
        String str5;
        F f;
        PrintWriterPrinter printWriterPrinter;
        String str6 = str3 + C4316oo0o0OO0.OooO00o.OooOo0O;
        String str7 = str3 + "    ";
        ArrayMap arrayMap2 = new ArrayMap();
        String str8 = str2;
        boolean z4 = false;
        PrintWriterPrinter printWriterPrinter2 = null;
        for (int i = 0; i < arrayMap.size(); i++) {
            F[] fArrValueAt = arrayMap.valueAt(i);
            int length = fArrValueAt.length;
            if (!z2 || z) {
                z3 = z4;
                str8 = str8;
                printWriterPrinter2 = printWriterPrinter2;
                int i2 = 0;
                boolean z5 = false;
                while (i2 < length) {
                    F f2 = fArrValueAt[i2];
                    if (f2 == null) {
                        break;
                    }
                    if (str4 == null || isPackageForFilter(str4, f2)) {
                        if (str8 != null) {
                            printWriter.print(str);
                            printWriter.println(str8);
                            str8 = null;
                        }
                        if (!z5) {
                            printWriter.print(str6);
                            printWriter.print(arrayMap.keyAt(i));
                            printWriter.println(":");
                            z5 = true;
                        }
                        dumpFilter(printWriter, str7, f2);
                        if (z) {
                            if (printWriterPrinter2 == null) {
                                printWriterPrinter2 = new PrintWriterPrinter(printWriter);
                            }
                            f2.intentFilter.dump(printWriterPrinter2, str7 + C4316oo0o0OO0.OooO00o.OooOo0O);
                        }
                        z3 = true;
                    }
                    i2++;
                    arrayMap = arrayMap;
                }
            } else {
                arrayMap2.clear();
                int i3 = 0;
                while (true) {
                    str5 = str8;
                    if (i3 >= length || (f = fArrValueAt[i3]) == null) {
                        break;
                    }
                    if (str4 == null || isPackageForFilter(str4, f)) {
                        Object objFilterToLabel = filterToLabel(f);
                        printWriterPrinter = printWriterPrinter2;
                        int iIndexOfKey = arrayMap2.indexOfKey(objFilterToLabel);
                        if (iIndexOfKey < 0) {
                            arrayMap2.put(objFilterToLabel, new MutableInt(1));
                        } else {
                            ((MutableInt) arrayMap2.valueAt(iIndexOfKey)).value++;
                        }
                    } else {
                        printWriterPrinter = printWriterPrinter2;
                    }
                    i3++;
                    str8 = str5;
                    printWriterPrinter2 = printWriterPrinter;
                    z4 = z4;
                }
                z3 = z4;
                PrintWriterPrinter printWriterPrinter3 = printWriterPrinter2;
                str8 = str5;
                int i4 = 0;
                boolean z6 = false;
                while (i4 < arrayMap2.size()) {
                    if (str8 != null) {
                        printWriter.print(str);
                        printWriter.println(str8);
                        str8 = null;
                    }
                    if (!z6) {
                        printWriter.print(str6);
                        printWriter.print(arrayMap.keyAt(i));
                        printWriter.println(":");
                        z6 = true;
                    }
                    dumpFilterLabel(printWriter, str7, arrayMap2.keyAt(i4), ((MutableInt) arrayMap2.valueAt(i4)).value);
                    i4++;
                    z3 = true;
                }
                printWriterPrinter2 = printWriterPrinter3;
            }
            z4 = z3;
        }
        return z4;
    }

    public Iterator<F> filterIterator() {
        return new IteratorWrapper(this.mFilters.iterator());
    }

    public void filterResults(List<R> list) {
    }

    public Set<F> filterSet() {
        return Collections.unmodifiableSet(this.mFilters);
    }

    public Object filterToLabel(F f) {
        return "IntentFilter";
    }

    public ArrayList<F> findFilters(IntentFilter intentFilter) {
        if (intentFilter.countDataSchemes() == 1) {
            return collectFilters(this.mSchemeToFilter.get(intentFilter.getDataScheme(0)), intentFilter);
        }
        if (intentFilter.countDataTypes() != 0 && intentFilter.countActions() == 1) {
            return collectFilters(this.mTypedActionToFilter.get(intentFilter.getAction(0)), intentFilter);
        }
        if (intentFilter.countDataTypes() == 0 && intentFilter.countDataSchemes() == 0 && intentFilter.countActions() == 1) {
            return collectFilters(this.mActionToFilter.get(intentFilter.getAction(0)), intentFilter);
        }
        ArrayList<F> arrayList = null;
        for (F f : this.mFilters) {
            if (filterEquals(f.intentFilter, intentFilter)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(f);
            }
        }
        return arrayList;
    }

    public boolean isFilterStopped(F f, int i) {
        return false;
    }

    public abstract boolean isPackageForFilter(String str, F f);

    public abstract F[] newArray(int i);

    /* JADX WARN: Multi-variable type inference failed */
    public R newResult(F f, int i, int i2) {
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    public List<R> queryIntent(Intent intent, String str, boolean z, int i) {
        F[] fArr;
        F[] fArr2;
        F[] fArr3;
        F[] fArr4;
        int iIndexOf;
        F[] fArr5;
        String scheme = intent.getScheme();
        ArrayList arrayList = new ArrayList();
        boolean z2 = (intent.getFlags() & 8) != 0;
        if (z2) {
            intent.toString();
        }
        F[] fArr6 = null;
        if (str == null || (iIndexOf = str.indexOf(47)) <= 0) {
            fArr = null;
            fArr2 = null;
            fArr3 = fArr2;
        } else {
            String strSubstring = str.substring(0, iIndexOf);
            if (strSubstring.equals("*")) {
                if (intent.getAction() != null) {
                    fArr = this.mTypedActionToFilter.get(intent.getAction());
                    if (z2) {
                        Arrays.toString(fArr);
                    }
                    fArr2 = null;
                } else {
                    fArr = null;
                    fArr2 = null;
                }
                fArr3 = fArr2;
            } else {
                if (str.length() == iIndexOf + 2 && str.charAt(iIndexOf + 1) == '*') {
                    fArr = this.mBaseTypeToFilter.get(strSubstring);
                    if (z2) {
                        Arrays.toString(fArr);
                    }
                    fArr5 = this.mWildTypeToFilter.get(strSubstring);
                    if (z2) {
                        Arrays.toString(fArr5);
                    }
                } else {
                    fArr = this.mTypeToFilter.get(str);
                    if (z2) {
                        Arrays.toString(fArr);
                    }
                    fArr5 = this.mWildTypeToFilter.get(strSubstring);
                    if (z2) {
                        Arrays.toString(fArr5);
                    }
                }
                F[] fArr7 = this.mWildTypeToFilter.get("*");
                if (z2) {
                    Arrays.toString(fArr7);
                }
                fArr2 = fArr5;
                fArr3 = fArr7;
            }
        }
        if (scheme != null) {
            fArr6 = this.mSchemeToFilter.get(scheme);
            if (z2) {
                Arrays.toString(fArr6);
            }
        }
        F[] fArr8 = fArr6;
        if (str == null && scheme == null && intent.getAction() != null) {
            F[] fArr9 = this.mActionToFilter.get(intent.getAction());
            if (z2) {
                Arrays.toString(fArr9);
            }
            fArr4 = fArr9;
        } else {
            fArr4 = fArr;
        }
        FastImmutableArraySet<String> fastIntentCategories = getFastIntentCategories(intent);
        if (fArr4 != null) {
            buildResolveList(intent, fastIntentCategories, z2, z, str, scheme, fArr4, arrayList, i);
        }
        if (fArr2 != null) {
            buildResolveList(intent, fastIntentCategories, z2, z, str, scheme, fArr2, arrayList, i);
        }
        if (fArr3 != null) {
            buildResolveList(intent, fastIntentCategories, z2, z, str, scheme, fArr3, arrayList, i);
        }
        if (fArr8 != null) {
            buildResolveList(intent, fastIntentCategories, z2, z, str, scheme, fArr8, arrayList, i);
        }
        filterResults(arrayList);
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Objects.toString(arrayList.get(i2));
            }
        }
        return arrayList;
    }

    public List<R> queryIntentFromList(Intent intent, String str, boolean z, ArrayList<F[]> arrayList, int i) {
        ArrayList arrayList2 = new ArrayList();
        boolean z2 = (intent.getFlags() & 8) != 0;
        FastImmutableArraySet<String> fastIntentCategories = getFastIntentCategories(intent);
        String scheme = intent.getScheme();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            buildResolveList(intent, fastIntentCategories, z2, z, str, scheme, arrayList.get(i2), arrayList2, i);
        }
        filterResults(arrayList2);
        return arrayList2;
    }

    public void removeFilter(F f) {
        removeFilterInternal(f);
        this.mFilters.remove(f);
    }

    public void removeFilterInternal(F f) {
        int iUnregister_intent_filter = unregister_intent_filter(f, f.intentFilter.schemesIterator(), this.mSchemeToFilter, "      Scheme: ");
        int iUnregister_mime_types = unregister_mime_types(f, "      Type: ");
        if (iUnregister_intent_filter == 0 && iUnregister_mime_types == 0) {
            unregister_intent_filter(f, f.intentFilter.actionsIterator(), this.mActionToFilter, "      Action: ");
        }
        if (iUnregister_mime_types != 0) {
            unregister_intent_filter(f, f.intentFilter.actionsIterator(), this.mTypedActionToFilter, "      TypedAction: ");
        }
    }

    public void sortResults(List<R> list) {
        Collections.sort(list, mResolvePrioritySorter);
    }

    public void addFilter(F f) {
        this.mFilters.add(f);
        int iRegister_intent_filter = register_intent_filter(f, f.intentFilter.schemesIterator(), this.mSchemeToFilter, "      Scheme: ");
        int iRegister_mime_types = register_mime_types(f, "      Type: ");
        if (iRegister_intent_filter == 0 && iRegister_mime_types == 0) {
            register_intent_filter(f, f.intentFilter.actionsIterator(), this.mActionToFilter, "      Action: ");
        }
        if (iRegister_mime_types != 0) {
            register_intent_filter(f, f.intentFilter.actionsIterator(), this.mTypedActionToFilter, "      TypedAction: ");
        }
    }
}
