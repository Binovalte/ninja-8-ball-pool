package androidx.lifecycle;

import android.app.Application;
import com.ninja.engine.AbstractC3378oO0o0o0;
import com.ninja.engine.AbstractC5596zG;
import com.ninja.engine.BG;
import com.ninja.engine.C1167Xf;
import com.ninja.engine.C2354o000oooO;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4626ooOo0oo0;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.DG;
import com.ninja.engine.EG;
import com.ninja.engine.FG;
import com.ninja.engine.GG;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4816oooOoo0;
import com.ninja.engine.InterfaceC4823oooOooOo;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.O7;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.lifecycle.OooOo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nViewModelProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProvider.kt\nandroidx/lifecycle/ViewModelProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
public class C0274OooOo0O {

    @InterfaceC1993ka
    public final FG OooO00o;

    @InterfaceC1993ka
    public final OooO0O0 OooO0O0;

    @InterfaceC1993ka
    public final AbstractC3378oO0o0o0 OooO0OO;

    /* JADX INFO: renamed from: androidx.lifecycle.OooOo0O$OooO00o */
    public static class OooO00o extends OooO0OO {

        @InterfaceC1993ka
        public static final String OooO0oO = "androidx.lifecycle.ViewModelProvider.DefaultKey";

        @InterfaceC0687Ja
        public static OooO00o OooO0oo;

        @InterfaceC0687Ja
        public final Application OooO0o0;

        @InterfaceC1993ka
        public static final C0020OooO00o OooO0o = new C0020OooO00o(null);

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public static final AbstractC3378oO0o0o0.OooO0O0<Application> OooO = C0020OooO00o.C0021OooO00o.OooO00o;

        /* JADX INFO: renamed from: androidx.lifecycle.OooOo0O$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0020OooO00o {

            /* JADX INFO: renamed from: androidx.lifecycle.OooOo0O$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            public static final class C0021OooO00o implements AbstractC3378oO0o0o0.OooO0O0<Application> {

                @InterfaceC1993ka
                public static final C0021OooO00o OooO00o = new C0021OooO00o();
            }

            public C0020OooO00o() {
            }

            @InterfaceC1993ka
            public final OooO0O0 OooO00o(@InterfaceC1993ka GG gg) {
                C4897ooooo0.OooOOOo(gg, "owner");
                return gg instanceof InterfaceC0264OooO0oO ? ((InterfaceC0264OooO0oO) gg).OooOOO0() : OooO0OO.OooO0O0.OooO00o();
            }

            @InterfaceC4832oooo000O
            @InterfaceC1993ka
            public final OooO00o OooO0O0(@InterfaceC1993ka Application application) {
                C4897ooooo0.OooOOOo(application, "application");
                if (OooO00o.OooO0oo == null) {
                    OooO00o.OooO0oo = new OooO00o(application);
                }
                OooO00o oooO00o = OooO00o.OooO0oo;
                C4897ooooo0.OooOOO0(oooO00o);
                return oooO00o;
            }

            public /* synthetic */ C0020OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        public OooO00o() {
            this(null, 0);
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public static final OooO00o OooO(@InterfaceC1993ka Application application) {
            return OooO0o.OooO0O0(application);
        }

        @Override // androidx.lifecycle.C0274OooOo0O.OooO0OO, androidx.lifecycle.C0274OooOo0O.OooO0O0
        @InterfaceC1993ka
        public <T extends AbstractC5596zG> T OooO00o(@InterfaceC1993ka Class<T> cls) {
            C4897ooooo0.OooOOOo(cls, "modelClass");
            Application application = this.OooO0o0;
            if (application != null) {
                return (T) OooO0oo(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.C0274OooOo0O.OooO0OO, androidx.lifecycle.C0274OooOo0O.OooO0O0
        @InterfaceC1993ka
        public <T extends AbstractC5596zG> T OooO0O0(@InterfaceC1993ka Class<T> cls, @InterfaceC1993ka AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
            C4897ooooo0.OooOOOo(cls, "modelClass");
            C4897ooooo0.OooOOOo(abstractC3378oO0o0o0, "extras");
            if (this.OooO0o0 != null) {
                return (T) OooO00o(cls);
            }
            Application application = (Application) abstractC3378oO0o0o0.OooO00o(OooO);
            if (application != null) {
                return (T) OooO0oo(cls, application);
            }
            if (C2354o000oooO.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.OooO00o(cls);
        }

        public final <T extends AbstractC5596zG> T OooO0oo(Class<T> cls, Application application) {
            if (!C2354o000oooO.class.isAssignableFrom(cls)) {
                return (T) super.OooO00o(cls);
            }
            try {
                T tNewInstance = cls.getConstructor(Application.class).newInstance(application);
                C4897ooooo0.OooOOOO(tNewInstance, "{\n                try {\n…          }\n            }");
                return tNewInstance;
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public OooO00o(@InterfaceC1993ka Application application) {
            this(application, 0);
            C4897ooooo0.OooOOOo(application, "application");
        }

        public OooO00o(Application application, int i) {
            this.OooO0o0 = application;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOo0O$OooO0O0 */
    public interface OooO0O0 {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = OooO00o.OooO00o;

        /* JADX INFO: renamed from: androidx.lifecycle.OooOo0O$OooO0O0$OooO00o */
        public static final class OooO00o {
            public static final /* synthetic */ OooO00o OooO00o = new OooO00o();

            @InterfaceC4832oooo000O
            @InterfaceC1993ka
            public final OooO0O0 OooO00o(@InterfaceC1993ka BG<?>... bgArr) {
                C4897ooooo0.OooOOOo(bgArr, "initializers");
                return new C4626ooOo0oo0((BG[]) Arrays.copyOf(bgArr, bgArr.length));
            }
        }

        @InterfaceC1993ka
        <T extends AbstractC5596zG> T OooO00o(@InterfaceC1993ka Class<T> cls);

        @InterfaceC1993ka
        <T extends AbstractC5596zG> T OooO0O0(@InterfaceC1993ka Class<T> cls, @InterfaceC1993ka AbstractC3378oO0o0o0 abstractC3378oO0o0o0);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOo0O$OooO0OO */
    public static class OooO0OO implements OooO0O0 {

        @InterfaceC0687Ja
        public static OooO0OO OooO0OO;

        @InterfaceC1993ka
        public static final OooO00o OooO0O0 = new OooO00o(null);

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public static final AbstractC3378oO0o0o0.OooO0O0<String> OooO0Oo = OooO00o.C0022OooO00o.OooO00o;

        /* JADX INFO: renamed from: androidx.lifecycle.OooOo0O$OooO0OO$OooO00o */
        public static final class OooO00o {

            /* JADX INFO: renamed from: androidx.lifecycle.OooOo0O$OooO0OO$OooO00o$OooO00o, reason: collision with other inner class name */
            public static final class C0022OooO00o implements AbstractC3378oO0o0o0.OooO0O0<String> {

                @InterfaceC1993ka
                public static final C0022OooO00o OooO00o = new C0022OooO00o();
            }

            public OooO00o() {
            }

            @InterfaceC4832oooo000O
            public static /* synthetic */ void OooO0O0() {
            }

            @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
            @InterfaceC1993ka
            public final OooO0OO OooO00o() {
                if (OooO0OO.OooO0OO == null) {
                    OooO0OO.OooO0OO = new OooO0OO();
                }
                OooO0OO oooO0OO = OooO0OO.OooO0OO;
                C4897ooooo0.OooOOO0(oooO0OO);
                return oooO0OO;
            }

            public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        @InterfaceC1993ka
        public static final OooO0OO OooO0o0() {
            return OooO0O0.OooO00o();
        }

        @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
        @InterfaceC1993ka
        public <T extends AbstractC5596zG> T OooO00o(@InterfaceC1993ka Class<T> cls) throws InvocationTargetException {
            C4897ooooo0.OooOOOo(cls, "modelClass");
            try {
                T tNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                C4897ooooo0.OooOOOO(tNewInstance, "{\n                modelC…wInstance()\n            }");
                return tNewInstance;
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            }
        }

        @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
        public /* synthetic */ AbstractC5596zG OooO0O0(Class cls, AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
            return DG.OooO0O0(this, cls, abstractC3378oO0o0o0);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOo0O$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public static class C0275OooO0Oo {
        public void OooO0OO(@InterfaceC1993ka AbstractC5596zG abstractC5596zG) {
            C4897ooooo0.OooOOOo(abstractC5596zG, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC4823oooOooOo
    public C0274OooOo0O(@InterfaceC1993ka FG fg, @InterfaceC1993ka OooO0O0 oooO0O0) {
        this(fg, oooO0O0, null, 4, null);
        C4897ooooo0.OooOOOo(fg, "store");
        C4897ooooo0.OooOOOo(oooO0O0, "factory");
    }

    @InterfaceC1993ka
    @InterfaceC5202t0
    public <T extends AbstractC5596zG> T OooO00o(@InterfaceC1993ka Class<T> cls) {
        C4897ooooo0.OooOOOo(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return (T) OooO0O0("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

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
    @InterfaceC1993ka
    @InterfaceC5202t0
    public <T extends AbstractC5596zG> T OooO0O0(@InterfaceC1993ka String str, @InterfaceC1993ka Class<T> cls) {
        T t;
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(cls, "modelClass");
        T t2 = (T) this.OooO00o.OooO0O0(str);
        if (!cls.isInstance(t2)) {
            O7 o7 = new O7(this.OooO0OO);
            o7.OooO0OO(OooO0OO.OooO0Oo, str);
            try {
                t = (T) this.OooO0O0.OooO0O0(cls, o7);
            } catch (AbstractMethodError unused) {
                t = (T) this.OooO0O0.OooO00o(cls);
            }
            this.OooO00o.OooO0Oo(str, t);
            return t;
        }
        Object obj = this.OooO0O0;
        C0275OooO0Oo c0275OooO0Oo = obj instanceof C0275OooO0Oo ? (C0275OooO0Oo) obj : null;
        if (c0275OooO0Oo != null) {
            C4897ooooo0.OooOOO0(t2);
            c0275OooO0Oo.OooO0OO(t2);
        }
        C4897ooooo0.OooOOO(t2, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return t2;
    }

    @InterfaceC4823oooOooOo
    public C0274OooOo0O(@InterfaceC1993ka FG fg, @InterfaceC1993ka OooO0O0 oooO0O0, @InterfaceC1993ka AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
        C4897ooooo0.OooOOOo(fg, "store");
        C4897ooooo0.OooOOOo(oooO0O0, "factory");
        C4897ooooo0.OooOOOo(abstractC3378oO0o0o0, "defaultCreationExtras");
        this.OooO00o = fg;
        this.OooO0O0 = oooO0O0;
        this.OooO0OO = abstractC3378oO0o0o0;
    }

    public /* synthetic */ C0274OooOo0O(FG fg, OooO0O0 oooO0O0, AbstractC3378oO0o0o0 abstractC3378oO0o0o0, int i, C3469oOO000oo c3469oOO000oo) {
        this(fg, oooO0O0, (i & 4) != 0 ? AbstractC3378oO0o0o0.OooO00o.OooO0O0 : abstractC3378oO0o0o0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0274OooOo0O(@InterfaceC1993ka GG gg) {
        this(gg.OooOo00(), OooO00o.OooO0o.OooO00o(gg), EG.OooO00o(gg));
        C4897ooooo0.OooOOOo(gg, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0274OooOo0O(@InterfaceC1993ka GG gg, @InterfaceC1993ka OooO0O0 oooO0O0) {
        this(gg.OooOo00(), oooO0O0, EG.OooO00o(gg));
        C4897ooooo0.OooOOOo(gg, "owner");
        C4897ooooo0.OooOOOo(oooO0O0, "factory");
    }
}
