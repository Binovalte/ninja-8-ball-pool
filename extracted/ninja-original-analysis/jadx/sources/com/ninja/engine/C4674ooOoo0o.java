package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.ooOoo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4674ooOoo0o {
    public static final String OooOOOo = "IntentSanitizer";
    public Map<String, InterfaceC5240th<Object>> OooO;
    public int OooO00o;
    public InterfaceC5240th<String> OooO0O0;
    public InterfaceC5240th<Uri> OooO0OO;
    public InterfaceC5240th<String> OooO0Oo;
    public InterfaceC5240th<String> OooO0o;
    public InterfaceC5240th<String> OooO0o0;
    public InterfaceC5240th<ComponentName> OooO0oO;
    public boolean OooO0oo;
    public boolean OooOO0;
    public InterfaceC5240th<Uri> OooOO0O;
    public InterfaceC5240th<ClipData> OooOO0o;
    public boolean OooOOO;
    public boolean OooOOO0;
    public boolean OooOOOO;

    /* JADX INFO: renamed from: com.ninja.engine.ooOoo0o$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        public static String OooO00o(Intent intent) {
            return intent.getIdentifier();
        }

        public static Intent OooO0O0(Intent intent, String str) {
            return intent.setIdentifier(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoo0o$OooO0OO */
    @InterfaceC1300am(31)
    public static class OooO0OO {
        public static void OooO00o(int i, ClipData.Item item, InterfaceC3798oOo00oO0<String> interfaceC3798oOo00oO0) {
            if (item.getHtmlText() == null && item.getIntent() == null && item.getTextLinks() == null) {
                return;
            }
            interfaceC3798oOo00oO0.accept("ClipData item at position " + i + " contains htmlText, textLinks or intent: " + item);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoo0o$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4675OooO0Oo {
        public static final int OooOOo = 2015363072;
        public static final int OooOOo0 = 2112614400;
        public boolean OooO;
        public int OooO00o;
        public boolean OooO0oo;
        public boolean OooOOO;
        public boolean OooOOOO;
        public boolean OooOOOo;
        public InterfaceC5240th<String> OooO0O0 = new InterfaceC5240th() { // from class: com.ninja.engine.ooOooOO
            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO0OO(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO00o(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th negate() {
                return C5178sh.OooO0O0(this);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public final boolean test(Object obj) {
                return C4674ooOoo0o.C4675OooO0Oo.Oooooo0((String) obj);
            }
        };
        public InterfaceC5240th<Uri> OooO0OO = new InterfaceC5240th() { // from class: com.ninja.engine.ooOooOo
            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO0OO(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO00o(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th negate() {
                return C5178sh.OooO0O0(this);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public final boolean test(Object obj) {
                return C4674ooOoo0o.C4675OooO0Oo.Oooooo((Uri) obj);
            }
        };
        public InterfaceC5240th<String> OooO0Oo = new InterfaceC5240th() { // from class: com.ninja.engine.ooOooOoO
            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO0OO(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO00o(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th negate() {
                return C5178sh.OooO0O0(this);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public final boolean test(Object obj) {
                return C4674ooOoo0o.C4675OooO0Oo.OoooooO((String) obj);
            }
        };
        public InterfaceC5240th<String> OooO0o0 = new InterfaceC5240th() { // from class: com.ninja.engine.ooOooOoo
            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO0OO(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO00o(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th negate() {
                return C5178sh.OooO0O0(this);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public final boolean test(Object obj) {
                return C4674ooOoo0o.C4675OooO0Oo.Ooooooo((String) obj);
            }
        };
        public InterfaceC5240th<String> OooO0o = new InterfaceC5240th() { // from class: com.ninja.engine.ooOooo00
            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO0OO(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO00o(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th negate() {
                return C5178sh.OooO0O0(this);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public final boolean test(Object obj) {
                return C4674ooOoo0o.C4675OooO0Oo.o0OoOo0((String) obj);
            }
        };
        public InterfaceC5240th<ComponentName> OooO0oO = new InterfaceC5240th() { // from class: com.ninja.engine.ooOooo0
            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO0OO(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO00o(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th negate() {
                return C5178sh.OooO0O0(this);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public final boolean test(Object obj) {
                return C4674ooOoo0o.C4675OooO0Oo.ooOO((ComponentName) obj);
            }
        };
        public Map<String, InterfaceC5240th<Object>> OooOO0 = new HashMap();
        public boolean OooOO0O = false;
        public InterfaceC5240th<Uri> OooOO0o = new InterfaceC5240th() { // from class: com.ninja.engine.ooOooo0O
            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO0OO(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO00o(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th negate() {
                return C5178sh.OooO0O0(this);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public final boolean test(Object obj) {
                return C4674ooOoo0o.C4675OooO0Oo.o00O0O((Uri) obj);
            }
        };
        public InterfaceC5240th<ClipData> OooOOO0 = new InterfaceC5240th() { // from class: com.ninja.engine.ooOoooO0
            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO0OO(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO00o(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th negate() {
                return C5178sh.OooO0O0(this);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public final boolean test(Object obj) {
                return C4674ooOoo0o.C4675OooO0Oo.o00Oo0((ClipData) obj);
            }
        };

        public static /* synthetic */ boolean OoooOOo(ComponentName componentName) {
            return true;
        }

        public static /* synthetic */ boolean OoooOo0(String str, Uri uri) {
            return str.equals(uri.getAuthority());
        }

        public static /* synthetic */ boolean OoooOoO(String str, ComponentName componentName) {
            return str.equals(componentName.getPackageName());
        }

        public static /* synthetic */ boolean OoooOoo(String str, Uri uri) {
            return str.equals(uri.getAuthority());
        }

        public static /* synthetic */ boolean Ooooo00(Object obj) {
            return true;
        }

        public static /* synthetic */ boolean Ooooo0o(Class cls, InterfaceC5240th interfaceC5240th, Object obj) {
            return cls.isInstance(obj) && interfaceC5240th.test(cls.cast(obj));
        }

        public static /* synthetic */ boolean OooooO0(Object obj) {
            return false;
        }

        public static /* synthetic */ boolean OooooOO(String str, Uri uri) {
            return str.equals(uri.getAuthority());
        }

        public static /* synthetic */ boolean OooooOo(String str, Uri uri) {
            return str.equals(uri.getAuthority());
        }

        public static /* synthetic */ boolean Oooooo(Uri uri) {
            return false;
        }

        public static /* synthetic */ boolean Oooooo0(String str) {
            return false;
        }

        public static /* synthetic */ boolean OoooooO(String str) {
            return false;
        }

        public static /* synthetic */ boolean Ooooooo(String str) {
            return false;
        }

        public static /* synthetic */ boolean o00O0O(Uri uri) {
            return false;
        }

        public static /* synthetic */ boolean o00Oo0(ClipData clipData) {
            return false;
        }

        public static /* synthetic */ boolean o0OoOo0(String str) {
            return false;
        }

        public static /* synthetic */ boolean ooOO(ComponentName componentName) {
            return false;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOOo(@InterfaceC1485da InterfaceC5240th<String> interfaceC5240th) {
            C1827ih.OooOO0o(interfaceC5240th);
            this.OooO0O0 = this.OooO0O0.OooO00o(interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOOoo(@InterfaceC1485da String str) {
            C1827ih.OooOO0o(str);
            Objects.requireNonNull(str);
            OooOOo(new C4677ooOoo0oO(str));
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOo() {
            this.OooOO0O = true;
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOo0(@InterfaceC1485da InterfaceC5240th<String> interfaceC5240th) {
            C1827ih.OooOO0o(interfaceC5240th);
            this.OooO0o0 = this.OooO0o0.OooO00o(interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOo00() {
            this.OooO0oo = true;
            this.OooO0oO = new InterfaceC5240th() { // from class: com.ninja.engine.ooOooO0o
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO0OO(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO00o(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return C4674ooOoo0o.C4675OooO0Oo.OoooOOo((ComponentName) obj);
                }
            };
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOo0O(@InterfaceC1485da String str) {
            C1827ih.OooOO0o(str);
            Objects.requireNonNull(str);
            return OooOo0(new C4677ooOoo0oO(str));
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOo0o(@InterfaceC1485da InterfaceC5240th<ClipData> interfaceC5240th) {
            C1827ih.OooOO0o(interfaceC5240th);
            this.OooOOO0 = this.OooOOO0.OooO00o(interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOoO(@InterfaceC1485da final String str) {
            C1827ih.OooOO0o(str);
            return OooOoO0(new InterfaceC5240th() { // from class: com.ninja.engine.ooOooo
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO0OO(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO00o(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return C4674ooOoo0o.C4675OooO0Oo.OoooOo0(str, (Uri) obj);
                }
            });
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOoO0(@InterfaceC1485da InterfaceC5240th<Uri> interfaceC5240th) {
            C1827ih.OooOO0o(interfaceC5240th);
            this.OooOO0o = this.OooOO0o.OooO00o(interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOoOO(@InterfaceC1485da final ComponentName componentName) {
            C1827ih.OooOO0o(componentName);
            Objects.requireNonNull(componentName);
            return OooOoo0(new InterfaceC5240th() { // from class: com.ninja.engine.ooOooO0O
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO0OO(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO00o(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return componentName.equals((ComponentName) obj);
                }
            });
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOoo(@InterfaceC1485da final String str) {
            C1827ih.OooOO0o(str);
            return OooOoo0(new InterfaceC5240th() { // from class: com.ninja.engine.ooOoo
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO0OO(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO00o(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return C4674ooOoo0o.C4675OooO0Oo.OoooOoO(str, (ComponentName) obj);
                }
            });
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOoo0(@InterfaceC1485da InterfaceC5240th<ComponentName> interfaceC5240th) {
            C1827ih.OooOO0o(interfaceC5240th);
            this.OooO = true;
            this.OooO0oO = this.OooO0oO.OooO00o(interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOooO(@InterfaceC1485da InterfaceC5240th<Uri> interfaceC5240th) {
            C1827ih.OooOO0o(interfaceC5240th);
            this.OooO0OO = this.OooO0OO.OooO00o(interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OooOooo(@InterfaceC1485da final String str) {
            C1827ih.OooOO0o(str);
            OooOooO(new InterfaceC5240th() { // from class: com.ninja.engine.ooOooO00
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO0OO(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO00o(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return C4674ooOoo0o.C4675OooO0Oo.OoooOoo(str, (Uri) obj);
                }
            });
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo(@InterfaceC1485da InterfaceC5240th<String> interfaceC5240th) {
            C1827ih.OooOO0o(interfaceC5240th);
            this.OooO0o = this.OooO0o.OooO00o(interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo0(@InterfaceC1485da InterfaceC5240th<Uri> interfaceC5240th) {
            Oooo00o("output", Uri.class, interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo000(@InterfaceC1485da String str, @InterfaceC1485da InterfaceC5240th<Object> interfaceC5240th) {
            C1827ih.OooOO0o(str);
            C1827ih.OooOO0o(interfaceC5240th);
            InterfaceC5240th<Object> interfaceC5240th2 = this.OooOO0.get(str);
            if (interfaceC5240th2 == null) {
                interfaceC5240th2 = new InterfaceC5240th() { // from class: com.ninja.engine.ooOooO
                    @Override // com.ninja.engine.InterfaceC5240th
                    public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th3) {
                        return C5178sh.OooO0OO(this, interfaceC5240th3);
                    }

                    @Override // com.ninja.engine.InterfaceC5240th
                    public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th3) {
                        return C5178sh.OooO00o(this, interfaceC5240th3);
                    }

                    @Override // com.ninja.engine.InterfaceC5240th
                    public /* synthetic */ InterfaceC5240th negate() {
                        return C5178sh.OooO0O0(this);
                    }

                    @Override // com.ninja.engine.InterfaceC5240th
                    public final boolean test(Object obj) {
                        return C4674ooOoo0o.C4675OooO0Oo.OooooO0(obj);
                    }
                };
            }
            this.OooOO0.put(str, interfaceC5240th2.OooO00o(interfaceC5240th));
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo00O(@InterfaceC1485da String str, @InterfaceC1485da Class<?> cls) {
            return Oooo00o(str, cls, new InterfaceC5240th() { // from class: com.ninja.engine.ooOoooO
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO0OO(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO00o(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return C4674ooOoo0o.C4675OooO0Oo.Ooooo00(obj);
                }
            });
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public <T> C4675OooO0Oo Oooo00o(@InterfaceC1485da String str, @InterfaceC1485da final Class<T> cls, @InterfaceC1485da final InterfaceC5240th<T> interfaceC5240th) {
            C1827ih.OooOO0o(str);
            C1827ih.OooOO0o(cls);
            C1827ih.OooOO0o(interfaceC5240th);
            return Oooo000(str, new InterfaceC5240th() { // from class: com.ninja.engine.ooOooO0
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th2) {
                    return C5178sh.OooO0OO(this, interfaceC5240th2);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th2) {
                    return C5178sh.OooO00o(this, interfaceC5240th2);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return C4674ooOoo0o.C4675OooO0Oo.Ooooo0o(cls, interfaceC5240th, obj);
                }
            });
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo0O0(@InterfaceC1485da final String str) {
            Oooo00o("output", Uri.class, new InterfaceC5240th() { // from class: com.ninja.engine.ooOoo0oo
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO0OO(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO00o(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return C4674ooOoo0o.C4675OooO0Oo.OooooOO(str, (Uri) obj);
                }
            });
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo0OO(@InterfaceC1485da InterfaceC5240th<Uri> interfaceC5240th) {
            Oooo00o("android.intent.extra.STREAM", Uri.class, interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo0o(int i) {
            this.OooO00o = i | this.OooO00o;
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo0o0(@InterfaceC1485da final String str) {
            C1827ih.OooOO0o(str);
            Oooo00o("android.intent.extra.STREAM", Uri.class, new InterfaceC5240th() { // from class: com.ninja.engine.ooOooOO0
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO0OO(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO00o(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return C4674ooOoo0o.C4675OooO0Oo.OooooOo(str, (Uri) obj);
                }
            });
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo0oO() {
            this.OooO00o |= OooOOo0;
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo Oooo0oo() {
            this.OooOOO = true;
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OoooO() {
            this.OooOOOo = true;
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OoooO0() {
            this.OooO00o |= OooOOo;
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OoooO00(@InterfaceC1485da String str) {
            C1827ih.OooOO0o(str);
            Objects.requireNonNull(str);
            return Oooo(new C4677ooOoo0oO(str));
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OoooO0O() {
            this.OooOOOO = true;
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo OoooOO0(@InterfaceC1485da InterfaceC5240th<String> interfaceC5240th) {
            C1827ih.OooOO0o(interfaceC5240th);
            this.OooO0Oo = this.OooO0Oo.OooO00o(interfaceC5240th);
            return this;
        }

        @InterfaceC1485da
        public C4674ooOoo0o OoooOOO() {
            boolean z = this.OooO0oo;
            if ((z && this.OooO) || (!z && !this.OooO)) {
                throw new SecurityException("You must call either allowAnyComponent or one or more of the allowComponent methods; but not both.");
            }
            C4674ooOoo0o c4674ooOoo0o = new C4674ooOoo0o();
            c4674ooOoo0o.OooO00o = this.OooO00o;
            c4674ooOoo0o.OooO0O0 = this.OooO0O0;
            c4674ooOoo0o.OooO0OO = this.OooO0OO;
            c4674ooOoo0o.OooO0Oo = this.OooO0Oo;
            c4674ooOoo0o.OooO0o0 = this.OooO0o0;
            c4674ooOoo0o.OooO0o = this.OooO0o;
            c4674ooOoo0o.OooO0oo = this.OooO0oo;
            c4674ooOoo0o.OooO0oO = this.OooO0oO;
            c4674ooOoo0o.OooO = this.OooOO0;
            c4674ooOoo0o.OooOO0 = this.OooOO0O;
            c4674ooOoo0o.OooOO0O = this.OooOO0o;
            c4674ooOoo0o.OooOO0o = this.OooOOO0;
            c4674ooOoo0o.OooOOO0 = this.OooOOO;
            c4674ooOoo0o.OooOOO = this.OooOOOO;
            c4674ooOoo0o.OooOOOO = this.OooOOOo;
            return c4674ooOoo0o;
        }

        @InterfaceC1485da
        @SuppressLint({"BuilderSetStyle"})
        public C4675OooO0Oo o000oOoO(@InterfaceC1485da String str) {
            C1827ih.OooOO0o(str);
            Objects.requireNonNull(str);
            return OoooOO0(new C4677ooOoo0oO(str));
        }
    }

    public C4674ooOoo0o() {
    }

    public static void OooOOo(int i, ClipData.Item item, InterfaceC3798oOo00oO0<String> interfaceC3798oOo00oO0) {
        if (item.getHtmlText() == null && item.getIntent() == null) {
            return;
        }
        interfaceC3798oOo00oO0.accept("ClipData item at position " + i + " contains htmlText, textLinks or intent: " + item);
    }

    public static /* synthetic */ void OooOo00(String str) {
        throw new SecurityException(str);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    public static void OooOoO0(@InterfaceC1485da Intent intent, Intent intent2, InterfaceC5240th<ClipData> interfaceC5240th, boolean z, InterfaceC5240th<Uri> interfaceC5240th2, InterfaceC3798oOo00oO0<String> interfaceC3798oOo00oO0) {
        Uri uri;
        StringBuilder sb;
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return;
        }
        if (interfaceC5240th != null && interfaceC5240th.test(clipData)) {
            intent2.setClipData(clipData);
            return;
        }
        ClipData clipData2 = null;
        for (int i = 0; i < clipData.getItemCount(); i++) {
            ClipData.Item itemAt = clipData.getItemAt(i);
            if (Build.VERSION.SDK_INT >= 31) {
                OooO0OO.OooO00o(i, itemAt, interfaceC3798oOo00oO0);
            } else {
                OooOOo(i, itemAt, interfaceC3798oOo00oO0);
            }
            CharSequence text = itemAt.getText();
            if (!z) {
                if (text != null) {
                    interfaceC3798oOo00oO0.accept("Item text cannot contain value. Item position: " + i + ". Text: " + ((Object) itemAt.getText()));
                }
                text = null;
            }
            Uri uri2 = itemAt.getUri();
            if (interfaceC5240th2 == null) {
                if (uri2 != null) {
                    sb = new StringBuilder();
                }
                uri = null;
                if (text == null || uri != null) {
                    if (clipData2 == null) {
                        clipData2 = new ClipData(clipData.getDescription(), new ClipData.Item(text, null, uri));
                    } else {
                        clipData2.addItem(new ClipData.Item(text, null, uri));
                    }
                }
            } else {
                if (uri2 == null || interfaceC5240th2.test(itemAt.getUri())) {
                    uri = itemAt.getUri();
                } else {
                    sb = new StringBuilder();
                }
                if (text == null) {
                    if (clipData2 == null) {
                        clipData2 = new ClipData(clipData.getDescription(), new ClipData.Item(text, null, uri));
                    } else {
                        clipData2.addItem(new ClipData.Item(text, null, uri));
                    }
                } else if (clipData2 == null) {
                    clipData2 = new ClipData(clipData.getDescription(), new ClipData.Item(text, null, uri));
                } else {
                    clipData2.addItem(new ClipData.Item(text, null, uri));
                }
            }
            sb.append("Item URI is not allowed. Item position: ");
            sb.append(i);
            sb.append(". URI: ");
            sb.append(itemAt.getUri());
            interfaceC3798oOo00oO0.accept(sb.toString());
            uri = null;
            if (text == null) {
                if (clipData2 == null) {
                    clipData2 = new ClipData(clipData.getDescription(), new ClipData.Item(text, null, uri));
                } else {
                    clipData2.addItem(new ClipData.Item(text, null, uri));
                }
            } else if (clipData2 == null) {
                clipData2 = new ClipData(clipData.getDescription(), new ClipData.Item(text, null, uri));
            } else {
                clipData2.addItem(new ClipData.Item(text, null, uri));
            }
        }
        if (clipData2 != null) {
            intent2.setClipData(clipData2);
        }
    }

    @InterfaceC1485da
    public Intent OooOo(@InterfaceC1485da Intent intent) {
        return OooOo0O(intent, new InterfaceC3798oOo00oO0() { // from class: com.ninja.engine.ooOoo0Oo
            @Override // com.ninja.engine.InterfaceC3798oOo00oO0
            public final void accept(Object obj) {
                C4674ooOoo0o.OooOo00((String) obj);
            }
        });
    }

    public final void OooOo0(Intent intent, String str, Object obj) {
        if (obj == null) {
            intent.getExtras().putString(str, null);
            return;
        }
        if (obj instanceof Parcelable) {
            intent.putExtra(str, (Parcelable) obj);
            return;
        }
        if (obj instanceof Parcelable[]) {
            intent.putExtra(str, (Parcelable[]) obj);
        } else {
            if (obj instanceof Serializable) {
                intent.putExtra(str, (Serializable) obj);
                return;
            }
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
    }

    @InterfaceC1485da
    public Intent OooOo0O(@InterfaceC1485da Intent intent, @InterfaceC1485da InterfaceC3798oOo00oO0<String> interfaceC3798oOo00oO0) {
        String str;
        Intent intent2 = new Intent();
        ComponentName component = intent.getComponent();
        if ((!this.OooO0oo || component != null) && !this.OooO0oO.test(component)) {
            interfaceC3798oOo00oO0.accept("Component is not allowed: " + component);
            component = new ComponentName(C0524Dm.OooO0OO, "java.lang.Void");
        }
        intent2.setComponent(component);
        String str2 = intent.getPackage();
        if (str2 == null || this.OooO0o.test(str2)) {
            intent2.setPackage(str2);
        } else {
            interfaceC3798oOo00oO0.accept("Package is not allowed: " + str2);
        }
        int flags = this.OooO00o | intent.getFlags();
        int i = this.OooO00o;
        if (flags == i) {
            intent2.setFlags(intent.getFlags());
        } else {
            intent2.setFlags(intent.getFlags() & i);
            interfaceC3798oOo00oO0.accept("The intent contains flags that are not allowed: 0x" + Integer.toHexString(intent.getFlags() & (~this.OooO00o)));
        }
        String action = intent.getAction();
        if (action == null || this.OooO0O0.test(action)) {
            intent2.setAction(action);
        } else {
            interfaceC3798oOo00oO0.accept("Action is not allowed: " + action);
        }
        Uri data = intent.getData();
        if (data == null || this.OooO0OO.test(data)) {
            intent2.setData(data);
        } else {
            interfaceC3798oOo00oO0.accept("Data is not allowed: " + data);
        }
        String type = intent.getType();
        if (type == null || this.OooO0Oo.test(type)) {
            intent2.setDataAndType(intent2.getData(), type);
        } else {
            interfaceC3798oOo00oO0.accept("Type is not allowed: " + type);
        }
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            for (String str3 : categories) {
                if (this.OooO0o0.test(str3)) {
                    intent2.addCategory(str3);
                } else {
                    interfaceC3798oOo00oO0.accept("Category is not allowed: " + str3);
                }
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (String str4 : extras.keySet()) {
                if (str4.equals("android.intent.extra.STREAM") && (this.OooO00o & 1) == 0) {
                    str = "Allowing Extra Stream requires also allowing at least  FLAG_GRANT_READ_URI_PERMISSION Flag.";
                } else if (!str4.equals("output") || ((~this.OooO00o) & 3) == 0) {
                    Object obj = extras.get(str4);
                    InterfaceC5240th<Object> interfaceC5240th = this.OooO.get(str4);
                    if (interfaceC5240th == null || !interfaceC5240th.test(obj)) {
                        str = "Extra is not allowed. Key: " + str4 + ". Value: " + obj;
                    } else {
                        OooOo0(intent2, str4, obj);
                    }
                } else {
                    str = "Allowing Extra Output requires also allowing FLAG_GRANT_READ_URI_PERMISSION and FLAG_GRANT_WRITE_URI_PERMISSION Flags.";
                }
                interfaceC3798oOo00oO0.accept(str);
            }
        }
        OooOoO0(intent, intent2, this.OooOO0o, this.OooOO0, this.OooOO0O, interfaceC3798oOo00oO0);
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.OooOOO0) {
                OooO0O0.OooO0O0(intent2, OooO0O0.OooO00o(intent));
            } else if (OooO0O0.OooO00o(intent) != null) {
                interfaceC3798oOo00oO0.accept("Identifier is not allowed: " + OooO0O0.OooO00o(intent));
            }
        }
        if (this.OooOOO) {
            intent2.setSelector(intent.getSelector());
        } else if (intent.getSelector() != null) {
            interfaceC3798oOo00oO0.accept("Selector is not allowed: " + intent.getSelector());
        }
        if (this.OooOOOO) {
            intent2.setSourceBounds(intent.getSourceBounds());
        } else if (intent.getSourceBounds() != null) {
            interfaceC3798oOo00oO0.accept("SourceBounds is not allowed: " + intent.getSourceBounds());
        }
        return intent2;
    }

    @InterfaceC1485da
    public Intent OooOo0o(@InterfaceC1485da Intent intent) {
        return OooOo0O(intent, new InterfaceC3798oOo00oO0() { // from class: com.ninja.engine.ooOoo0o0
            @Override // com.ninja.engine.InterfaceC3798oOo00oO0
            public final void accept(Object obj) {
                C4674ooOoo0o.OooOOoo((String) obj);
            }
        });
    }

    public static /* synthetic */ void OooOOoo(String str) {
    }
}
