package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Xml;
import com.ninja.engine.InterfaceC4889ooooOoO;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
public class OooO0O0 extends DataSetObservable {
    public static final boolean OooOOO = false;
    public static final String OooOOOO = "OooO0O0";
    public static final String OooOOOo = "historical-records";
    public static final String OooOOo = "activity";
    public static final String OooOOo0 = "historical-record";
    public static final String OooOOoo = "time";
    public static final float OooOo = 1.0f;
    public static final String OooOo0 = "activity_choser_model_history.xml";
    public static final String OooOo00 = "weight";
    public static final int OooOo0O = 50;
    public static final int OooOo0o = 5;
    public static final int OooOoO = -1;
    public static final String OooOoO0 = ".xml";
    public static final Object OooOoOO = new Object();
    public static final Map<String, OooO0O0> OooOoo0 = new HashMap();
    public final Context OooO0Oo;
    public Intent OooO0o;
    public final String OooO0o0;
    public OooO0o OooOOO0;
    public final Object OooO00o = new Object();
    public final List<C0006OooO0O0> OooO0O0 = new ArrayList();
    public final List<OooO0o0> OooO0OO = new ArrayList();
    public OooO0OO OooO0oO = new C0195OooO0Oo();
    public int OooO0oo = 50;
    public boolean OooO = true;
    public boolean OooOO0 = false;
    public boolean OooOO0O = true;
    public boolean OooOO0o = false;

    public interface OooO00o {
        void setActivityChooserModel(OooO0O0 oooO0O0);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public static final class C0006OooO0O0 implements Comparable<C0006OooO0O0> {
        public final ResolveInfo OooOOoo;
        public float OooOo00;

        public C0006OooO0O0(ResolveInfo resolveInfo) {
            this.OooOOoo = resolveInfo;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0006OooO0O0 c0006OooO0O0) {
            return Float.floatToIntBits(c0006OooO0O0.OooOo00) - Float.floatToIntBits(this.OooOo00);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && C0006OooO0O0.class == obj.getClass() && Float.floatToIntBits(this.OooOo00) == Float.floatToIntBits(((C0006OooO0O0) obj).OooOo00);
        }

        public int hashCode() {
            return Float.floatToIntBits(this.OooOo00) + 31;
        }

        public String toString() {
            return "[resolveInfo:" + this.OooOOoo.toString() + "; weight:" + new BigDecimal(this.OooOo00) + "]";
        }
    }

    public interface OooO0OO {
        void OooO00o(Intent intent, List<C0006OooO0O0> list, List<OooO0o0> list2);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0O0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0195OooO0Oo implements OooO0OO {
        public static final float OooO0O0 = 0.95f;
        public final Map<ComponentName, C0006OooO0O0> OooO00o = new HashMap();

        @Override // androidx.appcompat.widget.OooO0O0.OooO0OO
        public void OooO00o(Intent intent, List<C0006OooO0O0> list, List<OooO0o0> list2) {
            Map<ComponentName, C0006OooO0O0> map = this.OooO00o;
            map.clear();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C0006OooO0O0 c0006OooO0O0 = list.get(i);
                c0006OooO0O0.OooOo00 = 0.0f;
                ActivityInfo activityInfo = c0006OooO0O0.OooOOoo.activityInfo;
                map.put(new ComponentName(activityInfo.packageName, activityInfo.name), c0006OooO0O0);
            }
            float f = 1.0f;
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                OooO0o0 oooO0o0 = list2.get(size2);
                C0006OooO0O0 c0006OooO0O1 = map.get(oooO0o0.OooO00o);
                if (c0006OooO0O1 != null) {
                    c0006OooO0O1.OooOo00 += oooO0o0.OooO0OO * f;
                    f *= 0.95f;
                }
            }
            Collections.sort(list);
        }
    }

    public interface OooO0o {
        boolean OooO00o(OooO0O0 oooO0O0, Intent intent);
    }

    public static final class OooO0o0 {
        public final ComponentName OooO00o;
        public final long OooO0O0;
        public final float OooO0OO;

        public OooO0o0(ComponentName componentName, long j, float f) {
            this.OooO00o = componentName;
            this.OooO0O0 = j;
            this.OooO0OO = f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || OooO0o0.class != obj.getClass()) {
                return false;
            }
            OooO0o0 oooO0o0 = (OooO0o0) obj;
            ComponentName componentName = this.OooO00o;
            if (componentName == null) {
                if (oooO0o0.OooO00o != null) {
                    return false;
                }
            } else if (!componentName.equals(oooO0o0.OooO00o)) {
                return false;
            }
            return this.OooO0O0 == oooO0o0.OooO0O0 && Float.floatToIntBits(this.OooO0OO) == Float.floatToIntBits(oooO0o0.OooO0OO);
        }

        public int hashCode() {
            ComponentName componentName = this.OooO00o;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.OooO0O0;
            return ((((iHashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.OooO0OO);
        }

        public String toString() {
            return "[; activity:" + this.OooO00o + "; time:" + this.OooO0O0 + "; weight:" + new BigDecimal(this.OooO0OO) + "]";
        }

        public OooO0o0(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0O0$OooO0oO, reason: case insensitive filesystem */
    public final class AsyncTaskC0196OooO0oO extends AsyncTask<Object, Void, Void> {
        public AsyncTaskC0196OooO0oO() {
        }

        /* JADX WARN: Code duplicated, block: B:42:0x006f A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Object... objArr) {
            List list = (List) objArr[0];
            String str = (String) objArr[1];
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = OooO0O0.this.OooO0Oo.openFileOutput(str, 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument(InterfaceC4889ooooOoO.OooO00o, Boolean.TRUE);
                    xmlSerializerNewSerializer.startTag(null, OooO0O0.OooOOOo);
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        OooO0o0 oooO0o0 = (OooO0o0) list.remove(0);
                        xmlSerializerNewSerializer.startTag(null, OooO0O0.OooOOo0);
                        xmlSerializerNewSerializer.attribute(null, OooO0O0.OooOOo, oooO0o0.OooO00o.flattenToString());
                        xmlSerializerNewSerializer.attribute(null, "time", String.valueOf(oooO0o0.OooO0O0));
                        xmlSerializerNewSerializer.attribute(null, "weight", String.valueOf(oooO0o0.OooO0OO));
                        xmlSerializerNewSerializer.endTag(null, OooO0O0.OooOOo0);
                    }
                    xmlSerializerNewSerializer.endTag(null, OooO0O0.OooOOOo);
                    xmlSerializerNewSerializer.endDocument();
                } catch (IllegalStateException unused) {
                    String str2 = OooO0O0.OooOOOO;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Error writing historical record file: ");
                    sb.append(OooO0O0.this.OooO0o0);
                } catch (IOException unused2) {
                    String str3 = OooO0O0.OooOOOO;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Error writing historical record file: ");
                    sb2.append(OooO0O0.this.OooO0o0);
                } catch (IllegalArgumentException unused3) {
                    String str4 = OooO0O0.OooOOOO;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Error writing historical record file: ");
                    sb3.append(OooO0O0.this.OooO0o0);
                } finally {
                    OooO0O0.this.OooO = true;
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused4) {
                        }
                    }
                }
                return null;
            } catch (FileNotFoundException unused5) {
                String str5 = OooO0O0.OooOOOO;
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Error writing historical record file: ");
                sb4.append(str);
                return null;
            }
        }
    }

    public OooO0O0(Context context, String str) {
        this.OooO0Oo = context.getApplicationContext();
        if (TextUtils.isEmpty(str) || str.endsWith(OooOoO0)) {
            this.OooO0o0 = str;
            return;
        }
        this.OooO0o0 = str + OooOoO0;
    }

    public static OooO0O0 OooO0Oo(Context context, String str) {
        OooO0O0 oooO0O0;
        synchronized (OooOoOO) {
            try {
                Map<String, OooO0O0> map = OooOoo0;
                oooO0O0 = map.get(str);
                if (oooO0O0 == null) {
                    oooO0O0 = new OooO0O0(context, str);
                    map.put(str, oooO0O0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0O0;
    }

    public int OooO() {
        int i;
        synchronized (this.OooO00o) {
            i = this.OooO0oo;
        }
        return i;
    }

    public final boolean OooO00o(OooO0o0 oooO0o0) {
        boolean zAdd = this.OooO0OO.add(oooO0o0);
        if (zAdd) {
            this.OooOO0O = true;
            OooOOO();
            OooOOO0();
            OooOo0O();
            notifyChanged();
        }
        return zAdd;
    }

    public Intent OooO0O0(int i) {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO0o == null) {
                    return null;
                }
                OooO0OO();
                ActivityInfo activityInfo = this.OooO0O0.get(i).OooOOoo.activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent = new Intent(this.OooO0o);
                intent.setComponent(componentName);
                if (this.OooOOO0 != null) {
                    if (this.OooOOO0.OooO00o(this, new Intent(intent))) {
                        return null;
                    }
                }
                OooO00o(new OooO0o0(componentName, System.currentTimeMillis(), 1.0f));
                return intent;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0OO() {
        boolean zOooOO0o = OooOO0o() | OooOOOO();
        OooOOO();
        if (zOooOO0o) {
            OooOo0O();
            notifyChanged();
        }
    }

    public int OooO0o() {
        int size;
        synchronized (this.OooO00o) {
            OooO0OO();
            size = this.OooO0O0.size();
        }
        return size;
    }

    public ResolveInfo OooO0o0(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.OooO00o) {
            OooO0OO();
            resolveInfo = this.OooO0O0.get(i).OooOOoo;
        }
        return resolveInfo;
    }

    public int OooO0oO(ResolveInfo resolveInfo) {
        synchronized (this.OooO00o) {
            try {
                OooO0OO();
                List<C0006OooO0O0> list = this.OooO0O0;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (list.get(i).OooOOoo == resolveInfo) {
                        return i;
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ResolveInfo OooO0oo() {
        synchronized (this.OooO00o) {
            try {
                OooO0OO();
                if (this.OooO0O0.isEmpty()) {
                    return null;
                }
                return this.OooO0O0.get(0).OooOOoo;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int OooOO0() {
        int size;
        synchronized (this.OooO00o) {
            OooO0OO();
            size = this.OooO0OO.size();
        }
        return size;
    }

    public Intent OooOO0O() {
        Intent intent;
        synchronized (this.OooO00o) {
            intent = this.OooO0o;
        }
        return intent;
    }

    public final boolean OooOO0o() {
        if (!this.OooOO0o || this.OooO0o == null) {
            return false;
        }
        this.OooOO0o = false;
        this.OooO0O0.clear();
        List<ResolveInfo> listQueryIntentActivities = this.OooO0Oo.getPackageManager().queryIntentActivities(this.OooO0o, 0);
        int size = listQueryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.OooO0O0.add(new C0006OooO0O0(listQueryIntentActivities.get(i)));
        }
        return true;
    }

    public final void OooOOO() {
        int size = this.OooO0OO.size() - this.OooO0oo;
        if (size <= 0) {
            return;
        }
        this.OooOO0O = true;
        for (int i = 0; i < size; i++) {
            this.OooO0OO.remove(0);
        }
    }

    public final void OooOOO0() {
        if (!this.OooOO0) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.OooOO0O) {
            this.OooOO0O = false;
            if (TextUtils.isEmpty(this.OooO0o0)) {
                return;
            }
            new AsyncTaskC0196OooO0oO().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.OooO0OO), this.OooO0o0);
        }
    }

    public final boolean OooOOOO() {
        if (!this.OooO || !this.OooOO0O || TextUtils.isEmpty(this.OooO0o0)) {
            return false;
        }
        this.OooO = false;
        this.OooOO0 = true;
        OooOOOo();
        return true;
    }

    public final void OooOOOo() {
        FileInputStream fileInputStreamOpenFileInput;
        try {
            try {
                fileInputStreamOpenFileInput = this.OooO0Oo.openFileInput(this.OooO0o0);
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, InterfaceC4889ooooOoO.OooO00o);
                    for (int next = 0; next != 1 && next != 2; next = xmlPullParserNewPullParser.next()) {
                    }
                    if (!OooOOOo.equals(xmlPullParserNewPullParser.getName())) {
                        throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                    }
                    List<OooO0o0> list = this.OooO0OO;
                    list.clear();
                    while (true) {
                        int next2 = xmlPullParserNewPullParser.next();
                        if (next2 == 1) {
                            if (fileInputStreamOpenFileInput != null) {
                                break;
                            } else {
                                return;
                            }
                        } else if (next2 != 3 && next2 != 4) {
                            if (!OooOOo0.equals(xmlPullParserNewPullParser.getName())) {
                                throw new XmlPullParserException("Share records file not well-formed.");
                            }
                            list.add(new OooO0o0(xmlPullParserNewPullParser.getAttributeValue(null, OooOOo), Long.parseLong(xmlPullParserNewPullParser.getAttributeValue(null, "time")), Float.parseFloat(xmlPullParserNewPullParser.getAttributeValue(null, "weight"))));
                        }
                    }
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Error reading historical recrod file: ");
                    sb.append(this.OooO0o0);
                    if (fileInputStreamOpenFileInput == null) {
                    }
                } catch (XmlPullParserException unused3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Error reading historical recrod file: ");
                    sb2.append(this.OooO0o0);
                    if (fileInputStreamOpenFileInput == null) {
                    }
                }
            } catch (FileNotFoundException unused4) {
            }
        } catch (Throwable th) {
            if (fileInputStreamOpenFileInput != null) {
                try {
                    fileInputStreamOpenFileInput.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    public void OooOOo(int i) {
        synchronized (this.OooO00o) {
            try {
                OooO0OO();
                C0006OooO0O0 c0006OooO0O0 = this.OooO0O0.get(i);
                C0006OooO0O0 c0006OooO0O1 = this.OooO0O0.get(0);
                float f = c0006OooO0O1 != null ? (c0006OooO0O1.OooOo00 - c0006OooO0O0.OooOo00) + 5.0f : 1.0f;
                ActivityInfo activityInfo = c0006OooO0O0.OooOOoo.activityInfo;
                OooO00o(new OooO0o0(new ComponentName(activityInfo.packageName, activityInfo.name), System.currentTimeMillis(), f));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooOOo0(OooO0OO oooO0OO) {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO0oO == oooO0OO) {
                    return;
                }
                this.OooO0oO = oooO0OO;
                if (OooOo0O()) {
                    notifyChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooOOoo(int i) {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO0oo == i) {
                    return;
                }
                this.OooO0oo = i;
                OooOOO();
                if (OooOo0O()) {
                    notifyChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooOo0(OooO0o oooO0o) {
        synchronized (this.OooO00o) {
            this.OooOOO0 = oooO0o;
        }
    }

    public void OooOo00(Intent intent) {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO0o == intent) {
                    return;
                }
                this.OooO0o = intent;
                this.OooOO0o = true;
                OooO0OO();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean OooOo0O() {
        if (this.OooO0oO == null || this.OooO0o == null || this.OooO0O0.isEmpty() || this.OooO0OO.isEmpty()) {
            return false;
        }
        this.OooO0oO.OooO00o(this.OooO0o, this.OooO0O0, Collections.unmodifiableList(this.OooO0OO));
        return true;
    }
}
