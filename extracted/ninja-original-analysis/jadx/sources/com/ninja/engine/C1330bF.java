package com.ninja.engine;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.ninja.engine.bF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1330bF extends XE {
    public static final ThreadLocal<OooO00o> OooO0O0 = ThreadLocal.withInitial(new Supplier() { // from class: com.ninja.engine.aF
        @Override // java.util.function.Supplier
        public final Object get() {
            return C1330bF.OooO0oO();
        }
    });

    /* JADX INFO: renamed from: com.ninja.engine.bF$OooO00o */
    public static class OooO00o {
        public final CharsetEncoder OooO00o;
        public final CharsetDecoder OooO0O0;
        public CharSequence OooO0OO = null;
        public ByteBuffer OooO0Oo = null;

        public OooO00o() {
            Charset charset = StandardCharsets.UTF_8;
            this.OooO00o = charset.newEncoder();
            this.OooO0O0 = charset.newDecoder();
        }
    }

    public static /* synthetic */ OooO00o OooO0oO() {
        return new OooO00o();
    }

    @Override // com.ninja.engine.XE
    public String OooO00o(ByteBuffer byteBuffer, int i, int i2) {
        CharsetDecoder charsetDecoder = OooO0O0.get().OooO0O0;
        charsetDecoder.reset();
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.limit(i + i2);
        try {
            return charsetDecoder.decode(byteBufferDuplicate).toString();
        } catch (CharacterCodingException e) {
            throw new IllegalArgumentException("Bad encoding", e);
        }
    }

    @Override // com.ninja.engine.XE
    public void OooO0O0(CharSequence charSequence, ByteBuffer byteBuffer) {
        OooO00o oooO00o = OooO0O0.get();
        if (oooO00o.OooO0OO != charSequence) {
            OooO0OO(charSequence);
        }
        byteBuffer.put(oooO00o.OooO0Oo);
    }

    @Override // com.ninja.engine.XE
    public int OooO0OO(CharSequence charSequence) {
        OooO00o oooO00o = OooO0O0.get();
        int length = (int) (charSequence.length() * oooO00o.OooO00o.maxBytesPerChar());
        ByteBuffer byteBuffer = oooO00o.OooO0Oo;
        if (byteBuffer == null || byteBuffer.capacity() < length) {
            oooO00o.OooO0Oo = ByteBuffer.allocate(Math.max(128, length));
        }
        oooO00o.OooO0Oo.clear();
        oooO00o.OooO0OO = charSequence;
        CoderResult coderResultEncode = oooO00o.OooO00o.encode(charSequence instanceof CharBuffer ? (CharBuffer) charSequence : CharBuffer.wrap(charSequence), oooO00o.OooO0Oo, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e) {
                throw new IllegalArgumentException("bad character encoding", e);
            }
        }
        oooO00o.OooO0Oo.flip();
        return oooO00o.OooO0Oo.remaining();
    }
}
