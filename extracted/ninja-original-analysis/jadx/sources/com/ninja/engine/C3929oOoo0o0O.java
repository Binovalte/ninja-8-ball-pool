package com.ninja.engine;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;

/* JADX INFO: renamed from: com.ninja.engine.oOoo0o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3929oOoo0o0O {

    @InterfaceC1993ka
    public static final C3929oOoo0o0O OooO00o = new C3929oOoo0o0O();

    @InterfaceC1993ka
    public static final String OooO0O0 = "META-INF/services/";

    public final InterfaceC4935p0 OooO00o(Class<InterfaceC4935p0> cls, String str) {
        try {
            return cls.cast(Class.forName(str, true, cls.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public final <S> S OooO0O0(String str, ClassLoader classLoader, Class<S> cls) throws ClassNotFoundException {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(null).newInstance(null));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    public final <S> List<S> OooO0OO(Class<S> cls, ClassLoader classLoader) {
        try {
            return OooO0o0(cls, classLoader);
        } catch (Throwable unused) {
            return C3124o0ooooo0.o00ooOO(ServiceLoader.load(cls, classLoader));
        }
    }

    @InterfaceC1993ka
    public final List<InterfaceC4935p0> OooO0Oo() {
        InterfaceC4935p0 interfaceC4935p0;
        if (!C3930oOoo0o0o.OooO00o()) {
            return OooO0OO(InterfaceC4935p0.class, InterfaceC4935p0.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            InterfaceC4935p0 interfaceC4935p1 = null;
            try {
                interfaceC4935p0 = (InterfaceC4935p0) InterfaceC4935p0.class.cast(Class.forName("com.ninja.engine.o000ooO", true, InterfaceC4935p0.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
            } catch (ClassNotFoundException unused) {
                interfaceC4935p0 = null;
            }
            if (interfaceC4935p0 != null) {
                arrayList.add(interfaceC4935p0);
            }
            try {
                interfaceC4935p1 = (InterfaceC4935p0) InterfaceC4935p0.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, InterfaceC4935p0.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
            } catch (ClassNotFoundException unused2) {
            }
            if (interfaceC4935p1 == null) {
                return arrayList;
            }
            arrayList.add(interfaceC4935p1);
            return arrayList;
        } catch (Throwable unused3) {
            return OooO0OO(InterfaceC4935p0.class, InterfaceC4935p0.class.getClassLoader());
        }
    }

    public final List<String> OooO0o(URL url) throws IOException {
        String string = url.toString();
        if (!C4989pw.o000oooo(string, "jar", false, 2, null)) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
            try {
                List<String> listOooO0oO = OooO00o.OooO0oO(bufferedReader);
                C3078o0ooO0oo.OooO00o(bufferedReader, null);
                return listOooO0oO;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C3078o0ooO0oo.OooO00o(bufferedReader, th);
                    throw th2;
                }
            }
        }
        String strO00oOo00 = C5051qw.o00oOo00(C5051qw.o0ooOO(string, "jar:file:", null, 2, null), '!', null, 2, null);
        String strO0ooOO = C5051qw.o0ooOO(string, "!/", null, 2, null);
        JarFile jarFile = new JarFile(strO00oOo00, false);
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(strO0ooOO)), InterfaceC4889ooooOoO.OooO00o));
            try {
                List<String> listOooO0oO2 = OooO00o.OooO0oO(bufferedReader2);
                C3078o0ooO0oo.OooO00o(bufferedReader2, null);
                jarFile.close();
                return listOooO0oO2;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    C3078o0ooO0oo.OooO00o(bufferedReader2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                try {
                    jarFile.close();
                    throw th6;
                } catch (Throwable th7) {
                    C3844oOoOOOO0.OooO00o(th5, th7);
                    throw th5;
                }
            }
        }
    }

    @InterfaceC1993ka
    public final <S> List<S> OooO0o0(@InterfaceC1993ka Class<S> cls, @InterfaceC1993ka ClassLoader classLoader) {
        ArrayList list = Collections.list(classLoader.getResources(OooO0O0 + cls.getName()));
        C4897ooooo0.OooOOOO(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3115o0oooo.oo000o(arrayList, OooO00o.OooO0o((URL) it.next()));
        }
        Set setO00ooOoo = C3124o0ooooo0.o00ooOoo(arrayList);
        if (!(!setO00ooOoo.isEmpty())) {
            throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
        }
        ArrayList arrayList2 = new ArrayList(C3117o0oooo00.Ooooo00(setO00ooOoo, 10));
        Iterator it2 = setO00ooOoo.iterator();
        while (it2.hasNext()) {
            arrayList2.add(OooO00o.OooO0O0((String) it2.next(), classLoader, cls));
        }
        return arrayList2;
    }

    public final List<String> OooO0oO(BufferedReader bufferedReader) throws IOException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return C3124o0ooooo0.o00ooOO(linkedHashSet);
            }
            String string = C5051qw.o00oOoo0(C5051qw.o00oOooO(line, "#", null, 2, null)).toString();
            for (int i = 0; i < string.length(); i++) {
                char cCharAt = string.charAt(i);
                if (cCharAt != '.' && !Character.isJavaIdentifierPart(cCharAt)) {
                    throw new IllegalArgumentException(("Illegal service provider class name: " + string).toString());
                }
            }
            if (string.length() > 0) {
                linkedHashSet.add(string);
            }
        }
    }

    public final <R> R OooO0oo(JarFile jarFile, InterfaceC4234oo0OO00<? super JarFile, ? extends R> interfaceC4234oo0OO00) throws IOException {
        try {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(jarFile);
            C4631ooOoO000.OooO0Oo(1);
            jarFile.close();
            C4631ooOoO000.OooO0OO(1);
            return rOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                try {
                    jarFile.close();
                    C4631ooOoO000.OooO0OO(1);
                    throw th2;
                } catch (Throwable th3) {
                    C3844oOoOOOO0.OooO00o(th, th3);
                    throw th;
                }
            }
        }
    }
}
