package com.ninja.engine;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3004o0oOoO {
    UNDEFINED(-1),
    LEFT_TO_RIGHT(0),
    RIGHT_TO_LEFT(1),
    RIGHT_TO_LEFT_ARABIC(2),
    EUROPEAN_NUMBER(3),
    EUROPEAN_NUMBER_SEPARATOR(4),
    EUROPEAN_NUMBER_TERMINATOR(5),
    ARABIC_NUMBER(6),
    COMMON_NUMBER_SEPARATOR(7),
    NONSPACING_MARK(8),
    BOUNDARY_NEUTRAL(9),
    PARAGRAPH_SEPARATOR(10),
    SEGMENT_SEPARATOR(11),
    WHITESPACE(12),
    OTHER_NEUTRALS(13),
    LEFT_TO_RIGHT_EMBEDDING(14),
    LEFT_TO_RIGHT_OVERRIDE(15),
    RIGHT_TO_LEFT_EMBEDDING(16),
    RIGHT_TO_LEFT_OVERRIDE(17),
    POP_DIRECTIONAL_FORMAT(18);

    public final int OooOOoo;
    public static final /* synthetic */ InterfaceC3804oOo0O000 OoooO00 = C3805oOo0O00O.OooO0OO(OooO0OO());

    @InterfaceC1993ka
    public static final OooO0O0 OooOo00 = new OooO0O0(null);

    @InterfaceC1993ka
    public static final O00O0O0<Map<Integer, EnumC3004o0oOoO>> OooOo0 = O00Oo000.OooO00o(OooO00o.OooOo00);

    /* JADX INFO: renamed from: com.ninja.engine.o0oOoO$OooO00o */
    @InterfaceC1585eu({"SMAP\nCharDirectionality.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CharDirectionality.kt\nkotlin/text/CharDirectionality$Companion$directionalityMap$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1194#2,2:125\n1222#2,4:127\n*S KotlinDebug\n*F\n+ 1 CharDirectionality.kt\nkotlin/text/CharDirectionality$Companion$directionalityMap$2\n*L\n118#1:125,2\n118#1:127,4\n*E\n"})
    public static final class OooO00o extends O000OO0O implements InterfaceC4236oo0OO00o<Map<Integer, ? extends EnumC3004o0oOoO>> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(0);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, EnumC3004o0oOoO> OooOO0O() {
            InterfaceC3804oOo0O000<EnumC3004o0oOoO> interfaceC3804oOo0O000OooO0o0 = EnumC3004o0oOoO.OooO0o0();
            LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C3117o0oooo00.Ooooo00(interfaceC3804oOo0O000OooO0o0, 10)), 16));
            for (EnumC3004o0oOoO enumC3004o0oOoO : interfaceC3804oOo0O000OooO0o0) {
                linkedHashMap.put(Integer.valueOf(enumC3004o0oOoO.OooO0o()), enumC3004o0oOoO);
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOoO$OooO0O0 */
    public static final class OooO0O0 {
        public OooO0O0() {
        }

        public final Map<Integer, EnumC3004o0oOoO> OooO00o() {
            return (Map) EnumC3004o0oOoO.OooOo0.getValue();
        }

        @InterfaceC1993ka
        public final EnumC3004o0oOoO OooO0O0(int i) {
            EnumC3004o0oOoO enumC3004o0oOoO = OooO00o().get(Integer.valueOf(i));
            if (enumC3004o0oOoO != null) {
                return enumC3004o0oOoO;
            }
            throw new IllegalArgumentException("Directionality #" + i + " is not defined.");
        }

        public /* synthetic */ OooO0O0(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    EnumC3004o0oOoO(int i) {
        this.OooOOoo = i;
    }

    @InterfaceC1993ka
    public static InterfaceC3804oOo0O000<EnumC3004o0oOoO> OooO0o0() {
        return OoooO00;
    }

    public final int OooO0o() {
        return this.OooOOoo;
    }
}
