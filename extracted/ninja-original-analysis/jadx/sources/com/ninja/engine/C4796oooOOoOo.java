package com.ninja.engine;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: com.ninja.engine.oooOOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4796oooOOoOo extends AbstractC4789oooOOOoo {
    public static final Class<?>[] OooOo00 = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};
    public Object OooOOoo;

    public C4796oooOOoOo(Boolean bool) {
        OooOoo(bool);
    }

    public static boolean OooOoO0(C4796oooOOoOo c4796oooOOoOo) {
        Object obj = c4796oooOOoOo.OooOOoo;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public static boolean OooOoOO(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : OooOo00) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public float OooO() {
        return OooOoO() ? OooOOOo().floatValue() : Float.parseFloat(OooOOo());
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public BigDecimal OooO0O0() {
        Object obj = this.OooOOoo;
        return obj instanceof BigDecimal ? (BigDecimal) obj : new BigDecimal(this.OooOOoo.toString());
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public BigInteger OooO0OO() {
        Object obj = this.OooOOoo;
        return obj instanceof BigInteger ? (BigInteger) obj : new BigInteger(this.OooOOoo.toString());
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public boolean OooO0Oo() {
        return OooOo() ? OooO0o0().booleanValue() : Boolean.parseBoolean(OooOOo());
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public byte OooO0o() {
        return OooOoO() ? OooOOOo().byteValue() : Byte.parseByte(OooOOo());
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public Boolean OooO0o0() {
        return (Boolean) this.OooOOoo;
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public char OooO0oO() {
        return OooOOo().charAt(0);
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public double OooO0oo() {
        return OooOoO() ? OooOOOo().doubleValue() : Double.parseDouble(OooOOo());
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public int OooOO0() {
        return OooOoO() ? OooOOOo().intValue() : Integer.parseInt(OooOOo());
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public long OooOOOO() {
        return OooOoO() ? OooOOOo().longValue() : Long.parseLong(OooOOo());
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public Number OooOOOo() {
        Object obj = this.OooOOoo;
        return obj instanceof String ? new O00O0O((String) obj) : (Number) obj;
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public String OooOOo() {
        if (OooOoO()) {
            return OooOOOo().toString();
        }
        return OooOo() ? OooO0o0().toString() : (String) this.OooOOoo;
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public short OooOOo0() {
        return OooOoO() ? OooOOOo().shortValue() : Short.parseShort(OooOOo());
    }

    public boolean OooOo() {
        return this.OooOOoo instanceof Boolean;
    }

    public boolean OooOoO() {
        return this.OooOOoo instanceof Number;
    }

    public void OooOoo(Object obj) {
        if (obj instanceof Character) {
            obj = String.valueOf(((Character) obj).charValue());
        } else {
            OooO00o.OooO00o((obj instanceof Number) || OooOoOO(obj));
        }
        this.OooOOoo = obj;
    }

    public boolean OooOoo0() {
        return this.OooOOoo instanceof String;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4796oooOOoOo.class != obj.getClass()) {
            return false;
        }
        C4796oooOOoOo c4796oooOOoOo = (C4796oooOOoOo) obj;
        if (this.OooOOoo == null) {
            return c4796oooOOoOo.OooOOoo == null;
        }
        if (OooOoO0(this) && OooOoO0(c4796oooOOoOo)) {
            return OooOOOo().longValue() == c4796oooOOoOo.OooOOOo().longValue();
        }
        Object obj2 = this.OooOOoo;
        if (!(obj2 instanceof Number) || !(c4796oooOOoOo.OooOOoo instanceof Number)) {
            return obj2.equals(c4796oooOOoOo.OooOOoo);
        }
        double dDoubleValue = OooOOOo().doubleValue();
        double dDoubleValue2 = c4796oooOOoOo.OooOOOo().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.OooOOoo == null) {
            return 31;
        }
        if (OooOoO0(this)) {
            jDoubleToLongBits = OooOOOo().longValue();
        } else {
            Object obj = this.OooOOoo;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(OooOOOo().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public C4796oooOOoOo(Character ch) {
        OooOoo(ch);
    }

    public C4796oooOOoOo(Number number) {
        OooOoo(number);
    }

    public C4796oooOOoOo(Object obj) {
        OooOoo(obj);
    }

    public C4796oooOOoOo(String str) {
        OooOoo(str);
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    /* JADX INFO: renamed from: OooOo0o, reason: merged with bridge method [inline-methods] */
    public C4796oooOOoOo OooO00o() {
        return this;
    }
}
