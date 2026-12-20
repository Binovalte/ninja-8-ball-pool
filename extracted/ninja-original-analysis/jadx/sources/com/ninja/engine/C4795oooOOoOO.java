package com.ninja.engine;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: renamed from: com.ninja.engine.oooOOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4795oooOOoOO {
    public AbstractC4789oooOOOoo OooO00o(C4797oooOOoo c4797oooOOoo) throws C4791oooOOo0, C4804oooOoO0 {
        boolean zOooOOo = c4797oooOOoo.OooOOo();
        c4797oooOOoo.oo000o(true);
        try {
            try {
                AbstractC4789oooOOOoo abstractC4789oooOOOooOooO00o = Jv.OooO00o(c4797oooOOoo);
                c4797oooOOoo.oo000o(zOooOOo);
                return abstractC4789oooOOOooOooO00o;
            } catch (OutOfMemoryError e) {
                throw new C4794oooOOoO("Failed parsing JSON source: " + c4797oooOOoo + " to Json", e);
            } catch (StackOverflowError e2) {
                throw new C4794oooOOoO("Failed parsing JSON source: " + c4797oooOOoo + " to Json", e2);
            }
        } catch (Throwable th) {
            c4797oooOOoo.oo000o(zOooOOo);
            throw th;
        }
    }

    public AbstractC4789oooOOOoo OooO0O0(Reader reader) throws C4791oooOOo0, C4804oooOoO0 {
        try {
            C4797oooOOoo c4797oooOOoo = new C4797oooOOoo(reader);
            AbstractC4789oooOOOoo abstractC4789oooOOOooOooO00o = OooO00o(c4797oooOOoo);
            if (!abstractC4789oooOOOooOooO00o.OooOo00() && c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.END_DOCUMENT) {
                throw new C4804oooOoO0("Did not consume the entire document.");
            }
            return abstractC4789oooOOOooOooO00o;
        } catch (C5325v0 e) {
            throw new C4804oooOoO0(e);
        } catch (IOException e2) {
            throw new C4791oooOOo0(e2);
        } catch (NumberFormatException e3) {
            throw new C4804oooOoO0(e3);
        }
    }

    public AbstractC4789oooOOOoo OooO0OO(String str) throws C4804oooOoO0 {
        return OooO0O0(new StringReader(str));
    }
}
