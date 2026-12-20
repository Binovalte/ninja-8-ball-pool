package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_UArrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _UArrays.kt\nkotlin/collections/unsigned/UArraysKt___UArraysKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,10733:1\n3775#1:10734\n3783#1:10735\n3791#1:10736\n3799#1:10737\n3775#1:10738\n3783#1:10739\n3791#1:10740\n3799#1:10741\n3775#1:10742\n3783#1:10743\n3791#1:10744\n3799#1:10745\n3775#1:10795\n3783#1:10796\n3791#1:10797\n3799#1:10798\n3775#1:10799\n3783#1:10800\n3791#1:10801\n3799#1:10802\n3775#1:10803\n3783#1:10804\n3791#1:10805\n3799#1:10806\n3775#1:10863\n3783#1:10864\n3791#1:10865\n3799#1:10866\n3775#1:10867\n3783#1:10868\n3791#1:10869\n3799#1:10870\n3775#1:10871\n3783#1:10872\n3791#1:10873\n3799#1:10874\n3775#1:10875\n3783#1:10876\n3791#1:10877\n3799#1:10878\n3775#1:10879\n3783#1:10880\n3791#1:10881\n3799#1:10882\n3775#1:10883\n3783#1:10884\n3791#1:10885\n3799#1:10886\n3775#1:10887\n3783#1:10888\n3791#1:10889\n3799#1:10890\n3775#1:10891\n3783#1:10892\n3791#1:10893\n3799#1:10894\n3775#1:10895\n3783#1:10896\n3791#1:10897\n3799#1:10898\n3775#1:10899\n3783#1:10900\n3791#1:10901\n3799#1:10902\n3775#1:10903\n3783#1:10904\n3791#1:10905\n3799#1:10906\n3775#1:10907\n3783#1:10908\n3791#1:10909\n3799#1:10910\n3775#1:10911\n3783#1:10912\n3791#1:10913\n3799#1:10914\n3775#1:10915\n3783#1:10916\n3791#1:10917\n3799#1:10918\n3775#1:10919\n3783#1:10920\n3791#1:10921\n3799#1:10922\n3775#1:10923\n3783#1:10924\n3791#1:10925\n3799#1:10926\n3775#1:10927\n3783#1:10928\n3791#1:10929\n3799#1:10930\n3775#1:10931\n3783#1:10932\n3791#1:10933\n3799#1:10934\n3775#1:10935\n3783#1:10936\n3791#1:10937\n3799#1:10938\n3775#1:10939\n3783#1:10940\n3791#1:10941\n3799#1:10942\n3775#1:10943\n3783#1:10944\n3791#1:10945\n3799#1:10946\n3775#1:10947\n3783#1:10948\n3791#1:10949\n3799#1:10950\n3775#1:10951\n3783#1:10952\n3791#1:10953\n3799#1:10954\n3775#1:10955\n3783#1:10956\n3791#1:10957\n3799#1:10958\n3775#1:10959\n3783#1:10960\n3791#1:10961\n3799#1:10962\n3775#1:10963\n3783#1:10964\n3791#1:10965\n3799#1:10966\n3775#1:10967\n3783#1:10968\n3791#1:10969\n3799#1:10970\n3775#1:10971\n3783#1:10972\n3791#1:10973\n3799#1:10974\n3775#1:10975\n3783#1:10976\n3791#1:10977\n3799#1:10978\n3775#1:10979\n3783#1:10980\n3791#1:10981\n3799#1:10982\n3775#1:10983\n3783#1:10984\n3791#1:10985\n3799#1:10986\n3775#1:10987\n3783#1:10988\n3791#1:10989\n3799#1:10990\n3775#1:10991\n3783#1:10992\n3791#1:10993\n3799#1:10994\n3775#1:10995\n3783#1:10996\n3791#1:10997\n3799#1:10998\n3775#1:10999\n3783#1:11000\n3791#1:11001\n3799#1:11002\n3775#1:11003\n3783#1:11004\n3791#1:11005\n3799#1:11006\n3775#1:11007\n3783#1:11008\n3791#1:11009\n3799#1:11010\n3775#1:11011\n3783#1:11012\n3791#1:11013\n3799#1:11014\n1663#2,6:10746\n1675#2,6:10752\n1639#2,6:10758\n1651#2,6:10764\n1771#2,6:10770\n1783#2,6:10776\n1747#2,6:10782\n1759#2,6:10788\n1#3:10794\n372#4,7:10807\n372#4,7:10814\n372#4,7:10821\n372#4,7:10828\n372#4,7:10835\n372#4,7:10842\n372#4,7:10849\n372#4,7:10856\n*S KotlinDebug\n*F\n+ 1 _UArrays.kt\nkotlin/collections/unsigned/UArraysKt___UArraysKt\n*L\n326#1:10734\n338#1:10735\n350#1:10736\n362#1:10737\n692#1:10738\n702#1:10739\n712#1:10740\n722#1:10741\n733#1:10742\n744#1:10743\n755#1:10744\n766#1:10745\n1718#1:10795\n1735#1:10796\n1752#1:10797\n1769#1:10798\n2546#1:10799\n2563#1:10800\n2580#1:10801\n2597#1:10802\n2913#1:10803\n2929#1:10804\n2945#1:10805\n2961#1:10806\n5573#1:10863\n5593#1:10864\n5613#1:10865\n5633#1:10866\n5654#1:10867\n5676#1:10868\n5698#1:10869\n5720#1:10870\n5833#1:10871\n5852#1:10872\n5871#1:10873\n5890#1:10874\n5912#1:10875\n5941#1:10876\n5970#1:10877\n5999#1:10878\n6024#1:10879\n6049#1:10880\n6074#1:10881\n6099#1:10882\n6129#1:10883\n6152#1:10884\n6175#1:10885\n6198#1:10886\n6221#1:10887\n6244#1:10888\n6267#1:10889\n6290#1:10890\n6311#1:10891\n6334#1:10892\n6357#1:10893\n6380#1:10894\n6403#1:10895\n6424#1:10896\n6445#1:10897\n6466#1:10898\n6487#1:10899\n6508#1:10900\n6529#1:10901\n6550#1:10902\n6569#1:10903\n6590#1:10904\n6611#1:10905\n6632#1:10906\n6655#1:10907\n6678#1:10908\n6701#1:10909\n6724#1:10910\n6745#1:10911\n6766#1:10912\n6787#1:10913\n6808#1:10914\n6825#1:10915\n6840#1:10916\n6855#1:10917\n6870#1:10918\n6889#1:10919\n6908#1:10920\n6927#1:10921\n6946#1:10922\n6961#1:10923\n6976#1:10924\n6991#1:10925\n7006#1:10926\n7025#1:10927\n7044#1:10928\n7063#1:10929\n7082#1:10930\n7104#1:10931\n7133#1:10932\n7162#1:10933\n7191#1:10934\n7216#1:10935\n7241#1:10936\n7266#1:10937\n7291#1:10938\n7321#1:10939\n7344#1:10940\n7367#1:10941\n7390#1:10942\n7413#1:10943\n7436#1:10944\n7459#1:10945\n7482#1:10946\n7503#1:10947\n7526#1:10948\n7549#1:10949\n7572#1:10950\n7595#1:10951\n7616#1:10952\n7637#1:10953\n7658#1:10954\n7679#1:10955\n7700#1:10956\n7721#1:10957\n7742#1:10958\n7761#1:10959\n7782#1:10960\n7803#1:10961\n7824#1:10962\n7847#1:10963\n7870#1:10964\n7893#1:10965\n7916#1:10966\n7937#1:10967\n7958#1:10968\n7979#1:10969\n8000#1:10970\n8017#1:10971\n8032#1:10972\n8047#1:10973\n8062#1:10974\n8081#1:10975\n8100#1:10976\n8119#1:10977\n8138#1:10978\n8153#1:10979\n8168#1:10980\n8183#1:10981\n8198#1:10982\n8416#1:10983\n8441#1:10984\n8466#1:10985\n8491#1:10986\n8516#1:10987\n8541#1:10988\n8566#1:10989\n8591#1:10990\n8615#1:10991\n8639#1:10992\n8663#1:10993\n8687#1:10994\n8712#1:10995\n8737#1:10996\n8762#1:10997\n8787#1:10998\n8809#1:10999\n8834#1:11000\n8859#1:11001\n8884#1:11002\n8909#1:11003\n8935#1:11004\n8961#1:11005\n8987#1:11006\n9012#1:11007\n9037#1:11008\n9062#1:11009\n9087#1:11010\n9113#1:11011\n9138#1:11012\n9163#1:11013\n9188#1:11014\n816#1:10746,6\n826#1:10752,6\n836#1:10758,6\n846#1:10764,6\n856#1:10770,6\n866#1:10776,6\n876#1:10782,6\n886#1:10788,6\n4791#1:10807,7\n4811#1:10814,7\n4831#1:10821,7\n4851#1:10828,7\n4872#1:10835,7\n4893#1:10842,7\n4914#1:10849,7\n4935#1:10856,7\n*E\n"})
public class ZC extends YC {

    public static final class OooO00o extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends C4948pD>> {
        public final /* synthetic */ int[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(int[] iArr) {
            super(0);
            this.OooOo00 = iArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<C4948pD> OooOO0O() {
            return C5008qD.OooOOo(this.OooOo00);
        }
    }

    public static final class OooO0O0 extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends C5399wD>> {
        public final /* synthetic */ long[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(long[] jArr) {
            super(0);
            this.OooOo00 = jArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<C5399wD> OooOO0O() {
            return C5457xD.OooOOo(this.OooOo00);
        }
    }

    public static final class OooO0OO extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends C1605fD>> {
        public final /* synthetic */ byte[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(byte[] bArr) {
            super(0);
            this.OooOo00 = bArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<C1605fD> OooOO0O() {
            return C1667gD.OooOOo(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ZC$OooO0Oo, reason: case insensitive filesystem */
    public static final class C1223OooO0Oo extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends MD>> {
        public final /* synthetic */ short[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1223OooO0Oo(short[] sArr) {
            super(0);
            this.OooOo00 = sArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<MD> OooOO0O() {
            return ND.OooOOo(this.OooOo00);
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean OoooOOO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$all");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean OoooOOo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$all");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean OoooOo0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$all");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean OoooOoO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$all");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean OoooOoo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$any");
        return C2585o0O000o.o00oO0O0(iArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean Ooooo00(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$any");
        return C2585o0O000o.o00o0ooo(bArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean Ooooo0o(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$any");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean OooooO0(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$any");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean OooooOO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$any");
        return C2585o0O000o.o0ooOO(jArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean OooooOo(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$any");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean Oooooo(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$any");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean Oooooo0(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$any");
        return C2585o0O000o.o00oOOOo(sArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] OoooooO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$asByteArray");
        return bArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] Ooooooo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$asIntArray");
        return iArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0(long[] jArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxOfWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super C5399wD>> C o00(long[] jArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super C5399wD, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$filterIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                c.add(C5399wD.OooO0Oo(jOooOO0o));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o000(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$copyOf");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        return C1667gD.OooO0o0(bArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o0000(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$component5");
        return C1667gD.OooOO0o(bArr, 4);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00000(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$component3");
        return C5008qD.OooOO0o(iArr, 2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o000000(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$component2");
        return C1667gD.OooOO0o(bArr, 1);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o000000O(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$component2");
        return C5457xD.OooOO0o(jArr, 1);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o000000o(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$component2");
        return ND.OooOO0o(sArr, 1);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o00000O(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$component3");
        return C5457xD.OooOO0o(jArr, 2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o00000O0(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$component3");
        return C1667gD.OooOO0o(bArr, 2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o00000OO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$component3");
        return ND.OooOO0o(sArr, 2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00000Oo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$component4");
        return C5008qD.OooOO0o(iArr, 3);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o00000o0(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$component4");
        return C1667gD.OooOO0o(bArr, 3);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o00000oO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$component4");
        return ND.OooOO0o(sArr, 3);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00000oo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$component5");
        return C5008qD.OooOO0o(iArr, 4);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final int o0000O(@InterfaceC0687Ja byte[] bArr) {
        if (bArr == null) {
            bArr = null;
        }
        return Arrays.hashCode(bArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static boolean o0000O0(@InterfaceC0687Ja int[] iArr, @InterfaceC0687Ja int[] iArr2) {
        if (iArr == null) {
            iArr = null;
        }
        if (iArr2 == null) {
            iArr2 = null;
        }
        return Arrays.equals(iArr, iArr2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0000O00(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$component5");
        return C5457xD.OooOO0o(jArr, 4);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static boolean o0000O0O(@InterfaceC0687Ja byte[] bArr, @InterfaceC0687Ja byte[] bArr2) {
        if (bArr == null) {
            bArr = null;
        }
        if (bArr2 == null) {
            bArr2 = null;
        }
        return Arrays.equals(bArr, bArr2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final int o0000OO(@InterfaceC0687Ja short[] sArr) {
        if (sArr == null) {
            sArr = null;
        }
        return Arrays.hashCode(sArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final int o0000OO0(@InterfaceC0687Ja int[] iArr) {
        if (iArr == null) {
            iArr = null;
        }
        return Arrays.hashCode(iArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final int o0000OOO(@InterfaceC0687Ja long[] jArr) {
        if (jArr == null) {
            jArr = null;
        }
        return Arrays.hashCode(jArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static String o0000OOo(@InterfaceC0687Ja byte[] bArr) {
        String strO00OO00o;
        return (bArr == null || (strO00OO00o = C3124o0ooooo0.o00OO00o(C1667gD.OooO0O0(bArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strO00OO00o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static String o0000Oo(@InterfaceC0687Ja short[] sArr) {
        String strO00OO00o;
        return (sArr == null || (strO00OO00o = C3124o0ooooo0.o00OO00o(ND.OooO0O0(sArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strO00OO00o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static String o0000Oo0(@InterfaceC0687Ja int[] iArr) {
        String strO00OO00o;
        return (iArr == null || (strO00OO00o = C3124o0ooooo0.o00OO00o(C5008qD.OooO0O0(iArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strO00OO00o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static String o0000OoO(@InterfaceC0687Ja long[] jArr) {
        String strO00OO00o;
        return (jArr == null || (strO00OO00o = C3124o0ooooo0.o00OO00o(C5457xD.OooO0O0(jArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strO00OO00o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0000Ooo(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$component4");
        return C5457xD.OooOO0o(jArr, 3);
    }

    public static /* synthetic */ short[] o0000o(short[] sArr, short[] sArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = ND.OooOOO(sArr);
        }
        C4897ooooo0.OooOOOo(sArr, "$this$copyInto");
        C4897ooooo0.OooOOOo(sArr2, "destination");
        C2602o0O000o0.o000OOo(sArr, sArr2, i, i2, i3);
        return sArr2;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o0000o0(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(jArr, "$this$copyInto");
        C4897ooooo0.OooOOOo(jArr2, "destination");
        C2602o0O000o0.oo0o0Oo(jArr, jArr2, i, i2, i3);
        return jArr2;
    }

    public static /* synthetic */ long[] o0000o0O(long[] jArr, long[] jArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = C5457xD.OooOOO(jArr);
        }
        C4897ooooo0.OooOOOo(jArr, "$this$copyInto");
        C4897ooooo0.OooOOOo(jArr2, "destination");
        C2602o0O000o0.oo0o0Oo(jArr, jArr2, i, i2, i3);
        return jArr2;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o0000o0o(short[] sArr, short[] sArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(sArr, "$this$copyInto");
        C4897ooooo0.OooOOOo(sArr2, "destination");
        C2602o0O000o0.o000OOo(sArr, sArr2, i, i2, i3);
        return sArr2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static boolean o0000oO(@InterfaceC0687Ja short[] sArr, @InterfaceC0687Ja short[] sArr2) {
        if (sArr == null) {
            sArr = null;
        }
        if (sArr2 == null) {
            sArr2 = null;
        }
        return Arrays.equals(sArr, sArr2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o0000oO0(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(bArr, "$this$copyInto");
        C4897ooooo0.OooOOOo(bArr2, "destination");
        C2602o0O000o0.o0ooOOo(bArr, bArr2, i, i2, i3);
        return bArr2;
    }

    public static /* synthetic */ byte[] o0000oOO(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = C1667gD.OooOOO(bArr);
        }
        C4897ooooo0.OooOOOo(bArr, "$this$copyInto");
        C4897ooooo0.OooOOOo(bArr2, "destination");
        C2602o0O000o0.o0ooOOo(bArr, bArr2, i, i2, i3);
        return bArr2;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o0000oOo(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(iArr, "$this$copyInto");
        C4897ooooo0.OooOOOo(iArr2, "destination");
        C2602o0O000o0.o0OO00O(iArr, iArr2, i, i2, i3);
        return iArr2;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o0000oo(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$component5");
        return ND.OooOO0o(sArr, 4);
    }

    public static /* synthetic */ int[] o0000oo0(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = C5008qD.OooOOO(iArr);
        }
        C4897ooooo0.OooOOOo(iArr, "$this$copyInto");
        C4897ooooo0.OooOOOo(iArr2, "destination");
        C2602o0O000o0.o0OO00O(iArr, iArr2, i, i2, i3);
        return iArr2;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o0000ooO(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$copyOf");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        return C5008qD.OooO0o0(iArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<MD> o000O(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "$this$drop");
        if (i >= 0) {
            return o0o00oO0(sArr, C0555Ek.OooOo0(ND.OooOOO(sArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o000O0(short[] sArr, int i, int i2) {
        short[] sArrCopyOfRange;
        C4897ooooo0.OooOOOo(sArr, "$this$copyOfRange");
        if (C1759hg.OooO00o(1, 3, 0)) {
            sArrCopyOfRange = C2602o0O000o0.o0000ooO(sArr, i, i2);
        } else {
            if (i2 > sArr.length) {
                throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + sArr.length);
            }
            sArrCopyOfRange = Arrays.copyOfRange(sArr, i, i2);
            C4897ooooo0.OooOOO0(sArrCopyOfRange);
        }
        return ND.OooO0o0(sArrCopyOfRange);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o000O00(long[] jArr, int i, int i2) {
        long[] jArrCopyOfRange;
        C4897ooooo0.OooOOOo(jArr, "$this$copyOfRange");
        if (C1759hg.OooO00o(1, 3, 0)) {
            jArrCopyOfRange = C2602o0O000o0.o0000oOo(jArr, i, i2);
        } else {
            if (i2 > jArr.length) {
                throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + jArr.length);
            }
            jArrCopyOfRange = Arrays.copyOfRange(jArr, i, i2);
            C4897ooooo0.OooOOO0(jArrCopyOfRange);
        }
        return C5457xD.OooO0o0(jArrCopyOfRange);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o000O000(byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "$this$copyOf");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        return C1667gD.OooO0o0(bArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o000O00O(byte[] bArr, int i, int i2) {
        byte[] bArrCopyOfRange;
        C4897ooooo0.OooOOOo(bArr, "$this$copyOfRange");
        if (C1759hg.OooO00o(1, 3, 0)) {
            bArrCopyOfRange = C2602o0O000o0.o0000o0O(bArr, i, i2);
        } else {
            if (i2 > bArr.length) {
                throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + bArr.length);
            }
            bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
            C4897ooooo0.OooOOO0(bArrCopyOfRange);
        }
        return C1667gD.OooO0o0(bArrCopyOfRange);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o000O0O(long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "$this$copyOf");
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        return C5457xD.OooO0o0(jArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o000O0O0(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$count");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        for (int i2 = 0; i2 < iOooOOO; i2++) {
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o000O0Oo(int[] iArr, int i, int i2) {
        int[] iArrCopyOfRange;
        C4897ooooo0.OooOOOo(iArr, "$this$copyOfRange");
        if (C1759hg.OooO00o(1, 3, 0)) {
            iArrCopyOfRange = C2602o0O000o0.o0000oOO(iArr, i, i2);
        } else {
            if (i2 > iArr.length) {
                throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + iArr.length);
            }
            iArrCopyOfRange = Arrays.copyOfRange(iArr, i, i2);
            C4897ooooo0.OooOOO0(iArrCopyOfRange);
        }
        return C5008qD.OooO0o0(iArrCopyOfRange);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o000O0o(short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "$this$copyOf");
        short[] sArrCopyOf = Arrays.copyOf(sArr, i);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        return ND.OooO0o0(sArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o000O0o0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$count");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        for (int i2 = 0; i2 < iOooOOO; i2++) {
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o000O0oO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$count");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        for (int i2 = 0; i2 < iOooOOO; i2++) {
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1605fD> o000O0oo(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "$this$drop");
        if (i >= 0) {
            return o0o00o(bArr, C0555Ek.OooOo0(C1667gD.OooOOO(bArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static boolean o000OO(@InterfaceC0687Ja long[] jArr, @InterfaceC0687Ja long[] jArr2) {
        if (jArr == null) {
            jArr = null;
        }
        if (jArr2 == null) {
            jArr2 = null;
        }
        return Arrays.equals(jArr, jArr2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C4948pD> o000OO00(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$drop");
        if (i >= 0) {
            return o0o00oO(iArr, C0555Ek.OooOo0(C5008qD.OooOOO(iArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o000OO0O(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$count");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        for (int i2 = 0; i2 < iOooOOO; i2++) {
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1605fD> o000OO0o(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "$this$dropLast");
        if (i >= 0) {
            return o0o00Ooo(bArr, C0555Ek.OooOo0(C1667gD.OooOOO(bArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<MD> o000OOO(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "$this$dropLast");
        if (i >= 0) {
            return o0o00o00(sArr, C0555Ek.OooOo0(ND.OooOOO(sArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o000OOo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$component2");
        return C5008qD.OooOO0o(iArr, 1);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C4948pD> o000OOo0(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$dropLast");
        if (i >= 0) {
            return o0o00o0(iArr, C0555Ek.OooOo0(C5008qD.OooOOO(iArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C5399wD> o000OOoO(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "$this$dropLast");
        if (i >= 0) {
            return o0o00o0O(jArr, C0555Ek.OooOo0(C5457xD.OooOOO(jArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<MD> o000Oo(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$dropLastWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr); -1 < iO0ooO0Oo; iO0ooO0Oo--) {
            if (!interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, iO0ooO0Oo))).booleanValue()) {
                return o0o00o00(sArr, iO0ooO0Oo + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o000Oo0(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$copyOf");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        return ND.OooO0o0(sArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C1605fD> o000Oo00(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$dropLastWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr); -1 < iO0oo0ooo; iO0oo0ooo--) {
            if (!interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, iO0oo0ooo))).booleanValue()) {
                return o0o00Ooo(bArr, iO0oo0ooo + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C5399wD> o000Oo0O(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$dropLastWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr); -1 < iO0ooO0O; iO0ooO0O--) {
            if (!interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, iO0ooO0O))).booleanValue()) {
                return o0o00o0O(jArr, iO0ooO0O + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C4948pD> o000Oo0o(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$dropLastWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr); -1 < iO0ooO00o; iO0ooO00o--) {
            if (!interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, iO0ooO00o))).booleanValue()) {
                return o0o00o0(iArr, iO0ooO00o + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o000OoO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$copyOf");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        return C5457xD.OooO0o0(jArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C1605fD> o000OoOO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$dropWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C1667gD.OooOOO(bArr);
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (z) {
                arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
            } else if (!interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C5399wD> o000OoOo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$dropWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5457xD.OooOOO(jArr);
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (z) {
                arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
            } else if (!interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o000Ooo(int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$copyOf");
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        return C5008qD.OooO0o0(iArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C4948pD> o000Ooo0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$dropWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5008qD.OooOOO(iArr);
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (z) {
                arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
            } else if (!interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<MD> o000OooO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$dropWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = ND.OooOOO(sArr);
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (z) {
                arrayList.add(MD.OooO0Oo(sOooOO0o));
            } else if (!interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                arrayList.add(MD.OooO0Oo(sOooOO0o));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o000Oooo(short[] sArr, int i, InterfaceC4234oo0OO00<? super Integer, MD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$elementAtOrElse");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C2585o0O000o.o0ooO0Oo(sArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).Ooooooo() : ND.OooOO0o(sArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o000o00(long[] jArr, int i, InterfaceC4234oo0OO00<? super Integer, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$elementAtOrElse");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C2585o0O000o.o0ooO0O(jArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).ooOO() : C5457xD.OooOO0o(jArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o000o000(int[] iArr, int i, InterfaceC4234oo0OO00<? super Integer, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$elementAtOrElse");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C2585o0O000o.o0ooO00o(iArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).ooOO() : C5008qD.OooOO0o(iArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o000o00O(byte[] bArr, int i, InterfaceC4234oo0OO00<? super Integer, C1605fD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$elementAtOrElse");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C2585o0O000o.o0oo0ooo(bArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).Ooooooo() : C1667gD.OooOO0o(bArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o000o00o(byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "$this$elementAtOrNull");
        return o00Ooo0O(bArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o000o0O(long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "$this$elementAtOrNull");
        return o00OooO(jArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o000o0O0(int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$elementAtOrNull");
        return o00OooO0(iArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o000o0OO(@InterfaceC1993ka int[] iArr, int i, int i2, int i3) {
        C4897ooooo0.OooOOOo(iArr, "$this$fill");
        C2602o0O000o0.o000Oo00(iArr, i, i2, i3);
    }

    public static /* synthetic */ void o000o0Oo(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = C5008qD.OooOOO(iArr);
        }
        o000o0OO(iArr, i, i2, i3);
    }

    public static /* synthetic */ void o000o0o(short[] sArr, short s, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ND.OooOOO(sArr);
        }
        o000o0o0(sArr, s, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o000o0o0(@InterfaceC1993ka short[] sArr, short s, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "$this$fill");
        C2602o0O000o0.o000Oo(sArr, s, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o000o0oO(@InterfaceC1993ka long[] jArr, long j, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "$this$fill");
        C2602o0O000o0.o000Oo0O(jArr, j, i, i2);
    }

    public static /* synthetic */ void o000o0oo(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = C5457xD.OooOOO(jArr);
        }
        o000o0oO(jArr, j, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o000oOoo(@InterfaceC1993ka byte[] bArr, byte b, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "$this$fill");
        C2602o0O000o0.o000OO0o(bArr, b, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<MD> o000oo(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$filter");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                arrayList.add(MD.OooO0Oo(sOooOO0o));
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C1605fD> o000oo0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$filter");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void o000oo00(byte[] bArr, byte b, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = C1667gD.OooOOO(bArr);
        }
        o000oOoo(bArr, b, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C5399wD> o000oo0O(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$filter");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C4948pD> o000oo0o(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$filter");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C4948pD> o000ooO(int[] iArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C4948pD, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$filterIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C1605fD> o000ooO0(byte[] bArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C1605fD, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$filterIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C5399wD> o000ooOO(long[] jArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C5399wD, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$filterIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super C4948pD>> C o000ooo(int[] iArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super C4948pD, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$filterIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                c.add(C4948pD.OooO0Oo(iOooOO0o));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<MD> o000ooo0(short[] sArr, InterfaceC4244oo0OO0oo<? super Integer, ? super MD, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$filterIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                arrayList.add(MD.OooO0Oo(sOooOO0o));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super MD>> C o000oooO(short[] sArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super MD, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$filterIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                c.add(MD.OooO0Oo(sOooOO0o));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super C1605fD>> C o000oooo(byte[] bArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super C1605fD, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$filterIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                c.add(C1605fD.OooO0Oo(bOooOO0o));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00O(int[] iArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C4948pD, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$flatMapIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o00O0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$find");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                return C4948pD.OooO0Oo(iOooOO0o);
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super MD>> C o00O00(short[] sArr, C c, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$filterNotTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                c.add(MD.OooO0Oo(sOooOO0o));
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<MD> o00O000(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$filterNot");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                arrayList.add(MD.OooO0Oo(sOooOO0o));
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C1605fD> o00O0000(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$filterNot");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super C5399wD>> C o00O000o(long[] jArr, C c, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$filterNotTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                c.add(C5399wD.OooO0Oo(jOooOO0o));
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super C4948pD>> C o00O00O(int[] iArr, C c, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$filterNotTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                c.add(C4948pD.OooO0Oo(iOooOO0o));
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super C5399wD>> C o00O00OO(long[] jArr, C c, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$filterTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                c.add(C5399wD.OooO0Oo(jOooOO0o));
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super MD>> C o00O00Oo(short[] sArr, C c, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$filterTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                c.add(MD.OooO0Oo(sOooOO0o));
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super C1605fD>> C o00O00o(byte[] bArr, C c, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$filterTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                c.add(C1605fD.OooO0Oo(bOooOO0o));
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super C4948pD>> C o00O00o0(int[] iArr, C c, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$filterTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                c.add(C4948pD.OooO0Oo(iOooOO0o));
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o00O00oO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$find");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                return C1605fD.OooO0Oo(bOooOO0o);
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o00O0O(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return C1667gD.OooO0o0(bArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o00O0O0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$findLast");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr) - 1;
        if (iOooOOO >= 0) {
            while (true) {
                int i = iOooOOO - 1;
                byte bOooOO0o = C1667gD.OooOO0o(bArr, iOooOOO);
                if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                    return C1605fD.OooO0Oo(bOooOO0o);
                }
                if (i >= 0) {
                    iOooOOO = i;
                }
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o00O0O00(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$find");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                return MD.OooO0Oo(sOooOO0o);
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o00O0O0O(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$findLast");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr) - 1;
        if (iOooOOO >= 0) {
            while (true) {
                int i = iOooOOO - 1;
                long jOooOO0o = C5457xD.OooOO0o(jArr, iOooOOO);
                if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                    return C5399wD.OooO0Oo(jOooOO0o);
                }
                if (i >= 0) {
                    iOooOOO = i;
                }
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o00O0O0o(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$findLast");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr) - 1;
        if (iOooOOO >= 0) {
            while (true) {
                int i = iOooOOO - 1;
                int iOooOO0o = C5008qD.OooOO0o(iArr, iOooOOO);
                if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                    return C4948pD.OooO0Oo(iOooOO0o);
                }
                if (i >= 0) {
                    iOooOOO = i;
                }
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o00O0OO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$first");
        return C1605fD.OooOO0o(C2585o0O000o.o0Ooooo(bArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o00O0OO0(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$findLast");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr) - 1;
        if (iOooOOO >= 0) {
            while (true) {
                int i = iOooOOO - 1;
                short sOooOO0o = ND.OooOO0o(sArr, iOooOOO);
                if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                    return MD.OooO0Oo(sOooOO0o);
                }
                if (i >= 0) {
                    iOooOOO = i;
                }
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o00O0OOO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$first");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                return bOooOO0o;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o00O0OOo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$first");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                return jOooOO0o;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o00O0Oo(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$first");
        return MD.OooOO0o(C2585o0O000o.o0o00O00(sArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o00O0Oo0(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$first");
        return C5399wD.OooOO0o(C2585o0O000o.o0o000o0(jArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o00O0OoO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$first");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                return sOooOO0o;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C4948pD o00O0Ooo(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$firstOrNull");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        return C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final MD o00O0o(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$firstOrNull");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        return MD.OooO0Oo(ND.OooOO0o(sArr, 0));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o00O0o0(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$firstOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                return C5399wD.OooO0Oo(jOooOO0o);
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C1605fD o00O0o00(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$firstOrNull");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        return C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C5399wD o00O0o0O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$firstOrNull");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        return C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o00O0o0o(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$firstOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                return C4948pD.OooO0Oo(iOooOO0o);
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o00O0oO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$firstOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                return MD.OooO0Oo(sOooOO0o);
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00O0oOO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$flatMap");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00O0oOo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$flatMap");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00O0oo(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$flatMap");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00O0oo0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$flatMap");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00O0ooo(byte[] bArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C1605fD, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$flatMapIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OO(int[] iArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super C4948pD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$fold");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00OO0(short[] sArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super MD, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$flatMapIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), MD.OooO0Oo(ND.OooOO0o(sArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00OO000(long[] jArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C5399wD, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$flatMapIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00OO00O(short[] sArr, InterfaceC4244oo0OO0oo<? super Integer, ? super MD, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$flatMapIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), MD.OooO0Oo(ND.OooOO0o(sArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00OO00o(int[] iArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super C4948pD, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$flatMapIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00OO0O(long[] jArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super C5399wD, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$flatMapIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00OO0O0(byte[] bArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super C1605fD, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$flatMapIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00OO0OO(long[] jArr, C c, InterfaceC4234oo0OO00<? super C5399wD, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$flatMapTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00OO0o(int[] iArr, C c, InterfaceC4234oo0OO00<? super C4948pD, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$flatMapTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00OO0o0(short[] sArr, C c, InterfaceC4234oo0OO00<? super MD, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$flatMapTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00OO0oO(byte[] bArr, C c, InterfaceC4234oo0OO00<? super C1605fD, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$flatMapTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OO0oo(long[] jArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super C5399wD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$fold");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOO(int[] iArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super C4948pD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$foldIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
            i++;
            i2++;
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOO0(byte[] bArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super C1605fD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$foldIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
            i++;
            i2++;
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOO00(short[] sArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super MD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$fold");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, MD.OooO0Oo(ND.OooOO0o(sArr, i)));
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOO0O(short[] sArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super MD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$foldIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, MD.OooO0Oo(ND.OooOO0o(sArr, i)));
            i++;
            i2++;
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOOO(byte[] bArr, R r, InterfaceC4244oo0OO0oo<? super C1605fD, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$foldRight");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr); iO0oo0ooo >= 0; iO0oo0ooo--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, iO0oo0ooo)), r);
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOOO0(long[] jArr, R r, InterfaceC4244oo0OO0oo<? super C5399wD, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$foldRight");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr); iO0ooO0O >= 0; iO0ooO0O--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, iO0ooO0O)), r);
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOOOo(int[] iArr, R r, InterfaceC4244oo0OO0oo<? super C4948pD, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$foldRight");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr); iO0ooO00o >= 0; iO0ooO00o--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, iO0ooO00o)), r);
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOOo(short[] sArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super MD, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$foldRightIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr); iO0ooO0Oo >= 0; iO0ooO0Oo--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO0Oo), MD.OooO0Oo(ND.OooOO0o(sArr, iO0ooO0Oo)), r);
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOOo0(byte[] bArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super C1605fD, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$foldRightIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr); iO0oo0ooo >= 0; iO0oo0ooo--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0oo0ooo), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, iO0oo0ooo)), r);
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOOoO(long[] jArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super C5399wD, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$foldRightIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr); iO0ooO0O >= 0; iO0ooO0O--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO0O), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, iO0ooO0O)), r);
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00OOoo(int[] iArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super C4948pD, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$foldRightIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr); iO0ooO00o >= 0; iO0ooO00o--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO00o), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, iO0ooO00o)), r);
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o00OOooO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$forEach");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o00OOooo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$forEach");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
        }
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o00Oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$indices");
        return C2585o0O000o.o0oo0oo(sArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o00Oo0(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return C5008qD.OooO0o0(iArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o00Oo00(byte[] bArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C1605fD, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$forEachIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
            i++;
            i2++;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o00Oo000(short[] sArr, InterfaceC4234oo0OO00<? super MD, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$forEach");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i)));
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o00Oo00o(int[] iArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C4948pD, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$forEachIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
            i++;
            i2++;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o00Oo0O(short[] sArr, InterfaceC4244oo0OO0oo<? super Integer, ? super MD, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$forEachIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), MD.OooO0Oo(ND.OooOO0o(sArr, i)));
            i++;
            i2++;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o00Oo0O0(long[] jArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C5399wD, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$forEachIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
            i++;
            i2++;
        }
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o00Oo0Oo(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$indices");
        return C2585o0O000o.o0oo0oO(iArr);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o00Oo0o(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$indices");
        return C2585o0O000o.o0oo0o0(bArr);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o00Oo0oo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$indices");
        return C2585o0O000o.o0oo0oOo(jArr);
    }

    public static final int o00OoO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$lastIndex");
        return C2585o0O000o.o0oo0ooo(bArr);
    }

    public static final int o00OoO0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$lastIndex");
        return C2585o0O000o.o0ooO00o(iArr);
    }

    public static final int o00OoOO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$lastIndex");
        return C2585o0O000o.o0ooO0O(jArr);
    }

    public static final int o00OoOOo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$lastIndex");
        return C2585o0O000o.o0ooO0Oo(sArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o00OoOo(short[] sArr, int i, InterfaceC4234oo0OO00<? super Integer, MD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$getOrElse");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C2585o0O000o.o0ooO0Oo(sArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).Ooooooo() : ND.OooOO0o(sArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o00OoOoO(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$forEach");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00OoOoo(int[] iArr, int i, InterfaceC4234oo0OO00<? super Integer, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$getOrElse");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C2585o0O000o.o0ooO00o(iArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).ooOO() : C5008qD.OooOO0o(iArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o00Ooo(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return C5457xD.OooO0o0(jArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o00Ooo0(byte[] bArr, int i, InterfaceC4234oo0OO00<? super Integer, C1605fD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$getOrElse");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C2585o0O000o.o0oo0ooo(bArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).Ooooooo() : C1667gD.OooOO0o(bArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o00Ooo00(long[] jArr, int i, InterfaceC4234oo0OO00<? super Integer, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$getOrElse");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > C2585o0O000o.o0ooO0O(jArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).ooOO() : C5457xD.OooOO0o(jArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C1605fD o00Ooo0O(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "$this$getOrNull");
        if (i < 0 || i > C2585o0O000o.o0oo0ooo(bArr)) {
            return null;
        }
        return C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final MD o00Ooo0o(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "$this$getOrNull");
        if (i < 0 || i > C2585o0O000o.o0ooO0Oo(sArr)) {
            return null;
        }
        return MD.OooO0Oo(ND.OooOO0o(sArr, i));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C5399wD o00OooO(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "$this$getOrNull");
        if (i < 0 || i > C2585o0O000o.o0ooO0O(jArr)) {
            return null;
        }
        return C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C4948pD o00OooO0(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$getOrNull");
        if (i < 0 || i > C2585o0O000o.o0ooO00o(iArr)) {
            return null;
        }
        return C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, List<V>> o00OooOO(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends K> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super C5399wD, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(jArr, "$this$groupBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(C5399wD.OooO0Oo(jOooOO0o)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, List<V>> o00OooOo(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends K> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super MD, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(sArr, "$this$groupBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(MD.OooO0Oo(sOooOO0o)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, List<V>> o00OoooO(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends K> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super C4948pD, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iArr, "$this$groupBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(C4948pD.OooO0Oo(iOooOO0o)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K> Map<K, List<C5399wD>> o00Ooooo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$groupBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(C5399wD.OooO0Oo(jOooOO0o));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C4948pD o00o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$lastOrNull");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        return C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, C5008qD.OooOOO(iArr) - 1));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0(short[] sArr, short s) {
        C4897ooooo0.OooOOOo(sArr, "$this$indexOf");
        return C2585o0O000o.oO0OoOoO(sArr, s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, V, M extends Map<? super K, List<V>>> M o00o00(int[] iArr, M m, InterfaceC4234oo0OO00<? super C4948pD, ? extends K> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super C4948pD, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iArr, "$this$groupByTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(C4948pD.OooO0Oo(iOooOO0o)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K> Map<K, List<C4948pD>> o00o000(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$groupBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(C4948pD.OooO0Oo(iOooOO0o));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, V> Map<K, List<V>> o00o0000(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends K> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super C1605fD, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(bArr, "$this$groupBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(C1605fD.OooO0Oo(bOooOO0o)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K> Map<K, List<MD>> o00o000O(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$groupBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(MD.OooO0Oo(sOooOO0o));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, M extends Map<? super K, List<C4948pD>>> M o00o000o(int[] iArr, M m, InterfaceC4234oo0OO00<? super C4948pD, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$groupByTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(C4948pD.OooO0Oo(iOooOO0o));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, V, M extends Map<? super K, List<V>>> M o00o00O0(long[] jArr, M m, InterfaceC4234oo0OO00<? super C5399wD, ? extends K> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super C5399wD, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(jArr, "$this$groupByTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(C5399wD.OooO0Oo(jOooOO0o)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, M extends Map<? super K, List<C5399wD>>> M o00o00Oo(long[] jArr, M m, InterfaceC4234oo0OO00<? super C5399wD, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$groupByTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(C5399wD.OooO0Oo(jOooOO0o));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, V, M extends Map<? super K, List<V>>> M o00o00o(short[] sArr, M m, InterfaceC4234oo0OO00<? super MD, ? extends K> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super MD, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(sArr, "$this$groupByTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(MD.OooO0Oo(sOooOO0o)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, M extends Map<? super K, List<MD>>> M o00o00o0(short[] sArr, M m, InterfaceC4234oo0OO00<? super MD, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$groupByTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(MD.OooO0Oo(sOooOO0o));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, V, M extends Map<? super K, List<V>>> M o00o00oO(byte[] bArr, M m, InterfaceC4234oo0OO00<? super C1605fD, ? extends K> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super C1605fD, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(bArr, "$this$groupByTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(C1605fD.OooO0Oo(bOooOO0o)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o00oo(long[] jArr, long j) {
        C4897ooooo0.OooOOOo(jArr, "$this$indexOf");
        return C2585o0O000o.oO0OOooO(jArr, j);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o00o0O(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return ND.OooO0o0(sArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0O0(int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$indexOf");
        return C2585o0O000o.oO0OO0oo(iArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0O00(byte[] bArr, byte b) {
        C4897ooooo0.OooOOOo(bArr, "$this$indexOf");
        return C2585o0O000o.oO0OOooo(bArr, b);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0O0O(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$indexOfFirst");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1605fD.OooOO0o(bArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0OO(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$indexOfFirst");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C4948pD.OooOO0o(iArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0OO0(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$indexOfFirst");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5399wD.OooOO0o(jArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0OOO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$indexOfFirst");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(MD.OooOO0o(sArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0OOo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$indexOfLast");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = bArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i = length - 1;
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1605fD.OooOO0o(bArr[length]))).booleanValue()) {
                return length;
            }
            if (i < 0) {
                return -1;
            }
            length = i;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0Oo(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$indexOfLast");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = iArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i = length - 1;
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C4948pD.OooOO0o(iArr[length]))).booleanValue()) {
                return length;
            }
            if (i < 0) {
                return -1;
            }
            length = i;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0Oo0(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$indexOfLast");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = jArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i = length - 1;
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5399wD.OooOO0o(jArr[length]))).booleanValue()) {
                return length;
            }
            if (i < 0) {
                return -1;
            }
            length = i;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0OoO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$indexOfLast");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = sArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i = length - 1;
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(MD.OooOO0o(sArr[length]))).booleanValue()) {
                return length;
            }
            if (i < 0) {
                return -1;
            }
            length = i;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0Ooo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$last");
        return C4948pD.OooOO0o(C2585o0O000o.oOo00ooO(iArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o00o0o(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$last");
        return C5399wD.OooOO0o(C2585o0O000o.oO0OooOo(jArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o00o0o00(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$last");
        return C1605fD.OooOO0o(C2585o0O000o.oO0OOO0O(bArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o00o0o0O(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$last");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr) - 1;
        if (iOooOOO >= 0) {
            while (true) {
                int i = iOooOOO - 1;
                byte bOooOO0o = C1667gD.OooOO0o(bArr, iOooOOO);
                if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                    return bOooOO0o;
                }
                if (i >= 0) {
                    iOooOOO = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o00o0o0o(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$last");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr) - 1;
        if (iOooOOO >= 0) {
            while (true) {
                int i = iOooOOO - 1;
                long jOooOO0o = C5457xD.OooOO0o(jArr, iOooOOO);
                if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                    return jOooOO0o;
                }
                if (i >= 0) {
                    iOooOOO = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o00o0oO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$last");
        return MD.OooOO0o(C2585o0O000o.oO00oOO(sArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0oO0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$last");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr) - 1;
        if (iOooOOO >= 0) {
            while (true) {
                int i = iOooOOO - 1;
                int iOooOO0o = C5008qD.OooOO0o(iArr, iOooOOO);
                if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                    return iOooOO0o;
                }
                if (i >= 0) {
                    iOooOOO = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o00o0oOO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$last");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr) - 1;
        if (iOooOOO >= 0) {
            while (true) {
                int i = iOooOOO - 1;
                short sOooOO0o = ND.OooOO0o(sArr, iOooOOO);
                if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                    return sOooOO0o;
                }
                if (i >= 0) {
                    iOooOOO = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0oOo(long[] jArr, long j) {
        C4897ooooo0.OooOOOo(jArr, "$this$lastIndexOf");
        return C2585o0O000o.oO00ooO(jArr, j);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0oo(byte[] bArr, byte b) {
        C4897ooooo0.OooOOOo(bArr, "$this$lastIndexOf");
        return C2585o0O000o.oO00oOo0(bArr, b);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0oo0(short[] sArr, short s) {
        C4897ooooo0.OooOOOo(sArr, "$this$lastIndexOf");
        return C2585o0O000o.oO00ooOO(sArr, s);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o00o0ooo(int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$lastIndexOf");
        return C2585o0O000o.oO00ooO0(iArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final MD o00oO0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$lastOrNull");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        return MD.OooO0Oo(ND.OooOO0o(sArr, ND.OooOOO(sArr) - 1));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o00oO000(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$lastOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr) - 1;
        if (iOooOOO < 0) {
            return null;
        }
        while (true) {
            int i = iOooOOO - 1;
            byte bOooOO0o = C1667gD.OooOO0o(bArr, iOooOOO);
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                return C1605fD.OooO0Oo(bOooOO0o);
            }
            if (i < 0) {
                return null;
            }
            iOooOOO = i;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o00oO00O(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$lastOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr) - 1;
        if (iOooOOO < 0) {
            return null;
        }
        while (true) {
            int i = iOooOOO - 1;
            long jOooOO0o = C5457xD.OooOO0o(jArr, iOooOOO);
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                return C5399wD.OooO0Oo(jOooOO0o);
            }
            if (i < 0) {
                return null;
            }
            iOooOOO = i;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C5399wD o00oO00o(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$lastOrNull");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        return C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, C5457xD.OooOOO(jArr) - 1));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V> Map<MD, V> o00oO0O(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$associateWith");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(ND.OooOOO(sArr)), 16));
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            linkedHashMap.put(MD.OooO0Oo(sOooOO0o), interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o00oO0O0(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$lastOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr) - 1;
        if (iOooOOO < 0) {
            return null;
        }
        while (true) {
            int i = iOooOOO - 1;
            short sOooOO0o = ND.OooOO0o(sArr, iOooOOO);
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                return MD.OooO0Oo(sOooOO0o);
            }
            if (i < 0) {
                return null;
            }
            iOooOOO = i;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V> Map<C4948pD, V> o00oO0o(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$associateWith");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C5008qD.OooOOO(iArr)), 16));
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            linkedHashMap.put(C4948pD.OooO0Oo(iOooOO0o), interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00oOO(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$map");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(C5008qD.OooOOO(iArr));
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00oOOO0(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$map");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(ND.OooOOO(sArr));
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00oOOOO(byte[] bArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C1605fD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$mapIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(C1667gD.OooOOO(bArr));
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00oOOOo(int[] iArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C4948pD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$mapIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(C5008qD.OooOOO(iArr));
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o00oOOo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$firstOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                return C1605fD.OooO0Oo(bOooOO0o);
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00oOOo0(long[] jArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C5399wD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$mapIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(C5457xD.OooOOO(jArr));
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o00oOOoO(short[] sArr, InterfaceC4244oo0OO0oo<? super Integer, ? super MD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$mapIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(ND.OooOOO(sArr));
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), MD.OooO0Oo(ND.OooOO0o(sArr, i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o00oOo(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$lastOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr) - 1;
        if (iOooOOO < 0) {
            return null;
        }
        while (true) {
            int i = iOooOOO - 1;
            int iOooOO0o = C5008qD.OooOO0o(iArr, iOooOOO);
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                return C4948pD.OooO0Oo(iOooOO0o);
            }
            if (i < 0) {
                return null;
            }
            iOooOOO = i;
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00oOo00(int[] iArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super C4948pD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$mapIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00oOo0O(byte[] bArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super C1605fD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$mapIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00oOo0o(long[] jArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super C5399wD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$mapIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00oOoO(short[] sArr, C c, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$mapTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            c.add(interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00oOoO0(long[] jArr, C c, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$mapTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            c.add(interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00oOoOO(int[] iArr, C c, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$mapTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            c.add(interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00oOoOo(byte[] bArr, C c, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$mapTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            c.add(interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))));
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C4948pD> o00oOoo(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$filterNot");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> C1605fD o00oOoo0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxByOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo == 0) {
            return C1605fD.OooO0Oo(bOooOO0o);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                bOooOO0o = bOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o00oOooO(short[] sArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super MD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$mapIndexedTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), MD.OooO0Oo(ND.OooOO0o(sArr, i))));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> C5399wD o00oOooo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxByOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O == 0) {
            return C5399wD.OooO0Oo(jOooOO0o);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0O).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                jOooOO0o = jOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final float o00oo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> MD o00oo0(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxByOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo == 0) {
            return MD.OooO0Oo(sOooOO0o);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                sOooOO0o = sOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C1605fD o00oo000(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$lastOrNull");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        return C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, C1667gD.OooOOO(bArr) - 1));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> C4948pD o00oo00O(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxByOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o == 0) {
            return C4948pD.OooO0Oo(iOooOO0o);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00o).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                iOooOO0o = iOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> long o00oo0O(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O == 0) {
            return jOooOO0o;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0O).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                jOooOO0o = jOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> int o00oo0O0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o == 0) {
            return iOooOO0o;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00o).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                iOooOO0o = iOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> byte o00oo0OO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo == 0) {
            return bOooOO0o;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                bOooOO0o = bOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return bOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> short o00oo0Oo(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo == 0) {
            return sOooOO0o;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                sOooOO0o = sOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final float o00oo0o(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o00oo0o0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o00oo0oO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o00ooO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o00ooO0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o00ooO00(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final float o00ooO0O(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o00ooO0o(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o00ooOO(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final float o00ooOO0(short[] sArr, InterfaceC4234oo0OO00<? super MD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o00ooOOo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Float o00ooOo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Double o00ooOo0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o00ooOoO(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Double o00ooOoo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V> Map<C1605fD, V> o00ooo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$associateWith");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C1667gD.OooOOO(bArr)), 16));
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            linkedHashMap.put(C1605fD.OooO0Oo(bOooOO0o), interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o00ooo0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Float o00ooo00(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Double o00ooo0O(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Float o00ooo0o(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o00oooO(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Double o00oooOO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Float o00oooOo(short[] sArr, InterfaceC4234oo0OO00<? super MD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00oooo(byte[] bArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxOfWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00oooo0(long[] jArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxOfWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00ooooO(short[] sArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxOfWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o00ooooo(int[] iArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxOfWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o0O(byte[] bArr, byte b) {
        C4897ooooo0.OooOOOo(bArr, "$this$plus");
        return C1667gD.OooO0o0(C2602o0O000o0.o00O0oOO(bArr, b));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C4948pD o0O00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Comparator<? super C4948pD> comparator) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            if (comparator.compare(C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(iOooOO0o2)) < 0) {
                iOooOO0o = iOooOO0o2;
            }
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C4948pD o0O000(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxOrNull");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            if (Integer.compare(iOooOO0o ^ Integer.MIN_VALUE, iOooOO0o2 ^ Integer.MIN_VALUE) < 0) {
                iOooOO0o = iOooOO0o2;
            }
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O00000(byte[] bArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxOfWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0000O(short[] sArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxOfWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0000o(int[] iArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxOfWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C1605fD o0O000O(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxOrNull");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            if (C4897ooooo0.OooOo00(bOooOO0o & 255, bOooOO0o2 & 255) < 0) {
                bOooOO0o = bOooOO0o2;
            }
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final MD o0O000Oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxOrNull");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            if (C4897ooooo0.OooOo00(sOooOO0o & MD.OooOo0O, 65535 & sOooOO0o2) < 0) {
                sOooOO0o = sOooOO0o2;
            }
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final long o0O000o(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$max");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            if (Long.compare(jOooOO0o ^ Long.MIN_VALUE, jOooOO0o2 ^ Long.MIN_VALUE) < 0) {
                jOooOO0o = jOooOO0o2;
            }
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final int o0O000o0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$max");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            if (Integer.compare(iOooOO0o ^ Integer.MIN_VALUE, iOooOO0o2 ^ Integer.MIN_VALUE) < 0) {
                iOooOO0o = iOooOO0o2;
            }
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C1605fD o0O000oo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Comparator<? super C1605fD> comparator) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            if (comparator.compare(C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(bOooOO0o2)) < 0) {
                bOooOO0o = bOooOO0o2;
            }
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final int o0O00O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Comparator<? super C4948pD> comparator) {
        C4897ooooo0.OooOOOo(iArr, "$this$maxWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            if (comparator.compare(C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(iOooOO0o2)) < 0) {
                iOooOO0o = iOooOO0o2;
            }
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final MD o0O00O0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Comparator<? super MD> comparator) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            if (comparator.compare(MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(sOooOO0o2)) < 0) {
                sOooOO0o = sOooOO0o2;
            }
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final byte o0O00O0o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Comparator<? super C1605fD> comparator) {
        C4897ooooo0.OooOOOo(bArr, "$this$maxWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            if (comparator.compare(C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(bOooOO0o2)) < 0) {
                bOooOO0o = bOooOO0o2;
            }
        }
        return bOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final long o0O00OO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Comparator<? super C5399wD> comparator) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            if (comparator.compare(C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(jOooOO0o2)) < 0) {
                jOooOO0o = jOooOO0o2;
            }
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final short o0O00OOO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Comparator<? super MD> comparator) {
        C4897ooooo0.OooOOOo(sArr, "$this$maxWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            if (comparator.compare(MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(sOooOO0o2)) < 0) {
                sOooOO0o = sOooOO0o2;
            }
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> C1605fD o0O00Oo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minByOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo == 0) {
            return C1605fD.OooO0Oo(bOooOO0o);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                bOooOO0o = bOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> C4948pD o0O00OoO(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minByOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o == 0) {
            return C4948pD.OooO0Oo(iOooOO0o);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00o).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                iOooOO0o = iOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> MD o0O00Ooo(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minByOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo == 0) {
            return MD.OooO0Oo(sOooOO0o);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                sOooOO0o = sOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> short o0O00o(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo == 0) {
            return sOooOO0o;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                sOooOO0o = sOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K> Map<K, List<C1605fD>> o0O00o0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$groupBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(C1605fD.OooO0Oo(bOooOO0o));
        }
        return linkedHashMap;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> byte o0O00o00(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo == 0) {
            return bOooOO0o;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                bOooOO0o = bOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return bOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> int o0O00o0O(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o == 0) {
            return iOooOO0o;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00o).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                iOooOO0o = iOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> long o0O00o0o(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O == 0) {
            return jOooOO0o;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0O).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                jOooOO0o = jOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return jOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0O00oO0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o0O0O00(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$component1");
        return ND.OooOO0o(sArr, 0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final float o0O0O0O(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final float o0O0O0Oo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0O0O0o(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0O0o0(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final float o0O0O0oO(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0O0oo(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0OO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final float o0O0OO0(short[] sArr, InterfaceC4234oo0OO00<? super MD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0OO0O(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Float o0O0OOO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Double o0O0OOO0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0OOOo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Double o0O0OOo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Float o0O0OOoO(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0OOoo(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Float o0O0Oo(short[] sArr, InterfaceC4234oo0OO00<? super MD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Float o0O0Oo0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0))).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0O0Oo0O(short[] sArr, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Double o0O0Oo0o(short[] sArr, InterfaceC4234oo0OO00<? super MD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0OoO(int[] iArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minOfWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0OoO0(byte[] bArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minOfWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0OoOo(long[] jArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minOfWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0Ooo(short[] sArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minOfWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0Ooo0(byte[] bArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minOfWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0OooO(int[] iArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C4948pD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minOfWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0O0Oooo(long[] jArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minOfWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0O0o(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final byte o0O0o0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$min");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            if (C4897ooooo0.OooOo00(bOooOO0o & 255, bOooOO0o2 & 255) > 0) {
                bOooOO0o = bOooOO0o2;
            }
        }
        return bOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C1605fD o0O0o00(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$minOrNull");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            if (C4897ooooo0.OooOo00(bOooOO0o & 255, bOooOO0o2 & 255) > 0) {
                bOooOO0o = bOooOO0o2;
            }
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C4948pD o0O0o000(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$minOrNull");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            if (Integer.compare(iOooOO0o ^ Integer.MIN_VALUE, iOooOO0o2 ^ Integer.MIN_VALUE) > 0) {
                iOooOO0o = iOooOO0o2;
            }
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C5399wD o0O0o00O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$minOrNull");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            if (Long.compare(jOooOO0o ^ Long.MIN_VALUE, jOooOO0o2 ^ Long.MIN_VALUE) > 0) {
                jOooOO0o = jOooOO0o2;
            }
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final MD o0O0o00o(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$minOrNull");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            if (C4897ooooo0.OooOo00(sOooOO0o & MD.OooOo0O, 65535 & sOooOO0o2) > 0) {
                sOooOO0o = sOooOO0o2;
            }
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final int o0O0o0O(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$min");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            if (Integer.compare(iOooOO0o ^ Integer.MIN_VALUE, iOooOO0o2 ^ Integer.MIN_VALUE) > 0) {
                iOooOO0o = iOooOO0o2;
            }
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final long o0O0o0OO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$min");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            if (Long.compare(jOooOO0o ^ Long.MIN_VALUE, jOooOO0o2 ^ Long.MIN_VALUE) > 0) {
                jOooOO0o = jOooOO0o2;
            }
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final short o0O0o0Oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$min");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            if (C4897ooooo0.OooOo00(sOooOO0o & MD.OooOo0O, 65535 & sOooOO0o2) > 0) {
                sOooOO0o = sOooOO0o2;
            }
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C4948pD o0O0o0o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Comparator<? super C4948pD> comparator) {
        C4897ooooo0.OooOOOo(iArr, "$this$minWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            if (comparator.compare(C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(iOooOO0o2)) > 0) {
                iOooOO0o = iOooOO0o2;
            }
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C1605fD o0O0o0o0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Comparator<? super C1605fD> comparator) {
        C4897ooooo0.OooOOOo(bArr, "$this$minWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            if (comparator.compare(C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(bOooOO0o2)) > 0) {
                bOooOO0o = bOooOO0o2;
            }
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C5399wD o0O0o0oO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Comparator<? super C5399wD> comparator) {
        C4897ooooo0.OooOOOo(jArr, "$this$minWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            if (comparator.compare(C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(jOooOO0o2)) > 0) {
                jOooOO0o = jOooOO0o2;
            }
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final byte o0O0o0oo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Comparator<? super C1605fD> comparator) {
        C4897ooooo0.OooOOOo(bArr, "$this$minWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            if (comparator.compare(C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(bOooOO0o2)) > 0) {
                bOooOO0o = bOooOO0o2;
            }
        }
        return bOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean o0O0oO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$none");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final short o0O0oO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Comparator<? super MD> comparator) {
        C4897ooooo0.OooOOOo(sArr, "$this$minWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            if (comparator.compare(MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(sOooOO0o2)) > 0) {
                sOooOO0o = sOooOO0o2;
            }
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean o0O0oO0O(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$none");
        return C5008qD.OooOOo0(iArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean o0O0oO0o(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$none");
        return C1667gD.OooOOo0(bArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean o0O0oOO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$none");
        return C5457xD.OooOOo0(jArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean o0O0oOO0(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$none");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean o0O0oOOO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$none");
        return ND.OooOOo0(sArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o0O0oOo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$onEach");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
        }
        return jArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean o0O0oOo0(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$none");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o0O0oOoO(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$onEach");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
        }
        return iArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o0O0oOoo(short[] sArr, InterfaceC4234oo0OO00<? super MD, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$onEach");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i)));
        }
        return sArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o0O0oo(int[] iArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C4948pD, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$onEachIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
            i++;
            i2++;
        }
        return iArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o0O0oo0(byte[] bArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C1605fD, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$onEachIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
            i++;
            i2++;
        }
        return bArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final boolean o0O0oo00(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$none");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final int o0O0oo0O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Comparator<? super C4948pD> comparator) {
        C4897ooooo0.OooOOOo(iArr, "$this$minWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException();
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooOO0o2 = C5008qD.OooOO0o(iArr, it.OooO0O0());
            if (comparator.compare(C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(iOooOO0o2)) > 0) {
                iOooOO0o = iOooOO0o2;
            }
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0O0oo0o(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C5399wD> o0O0ooO(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$filterNot");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o0O0ooO0(long[] jArr, InterfaceC4244oo0OO0oo<? super Integer, ? super C5399wD, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$onEachIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
            i++;
            i2++;
        }
        return jArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o0O0ooOO(short[] sArr, InterfaceC4244oo0OO0oo<? super Integer, ? super MD, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$onEachIndexed");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooOOO = ND.OooOOO(sArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), MD.OooO0Oo(ND.OooOO0o(sArr, i)));
            i++;
            i2++;
        }
        return sArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final int[] o0O0ooo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Collection<C4948pD> collection) {
        C4897ooooo0.OooOOOo(iArr, "$this$plus");
        C4897ooooo0.OooOOOo(collection, "elements");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int[] iArrCopyOf = Arrays.copyOf(iArr, C5008qD.OooOOO(iArr) + collection.size());
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        Iterator<C4948pD> it = collection.iterator();
        while (it.hasNext()) {
            iArrCopyOf[iOooOOO] = it.next().ooOO();
            iOooOOO++;
        }
        return C5008qD.OooO0o0(iArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o0O0ooo0(long[] jArr, long j) {
        C4897ooooo0.OooOOOo(jArr, "$this$plus");
        return C5457xD.OooO0o0(C2602o0O000o0.o00OO0oO(jArr, j));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o0O0oooO(short[] sArr, short s) {
        C4897ooooo0.OooOOOo(sArr, "$this$plus");
        return ND.OooO0o0(C2602o0O000o0.o0o0Oo(sArr, s));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o0O0oooo(int[] iArr, int[] iArr2) {
        C4897ooooo0.OooOOOo(iArr, "$this$plus");
        C4897ooooo0.OooOOOo(iArr2, "elements");
        return C5008qD.OooO0o0(C2602o0O000o0.o00OO0o(iArr, iArr2));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o0OO(short[] sArr, InterfaceC4245oo0OOO00<? super Integer, ? super MD, ? super MD, MD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$reduceIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (ND.OooOOo0(sArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            sOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(ND.OooOO0o(sArr, iOooO0O0))).Ooooooo();
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final long o0OO0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(jArr, "$this$random");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return C5457xD.OooOO0o(jArr, abstractC5369vk.OooOOO0(C5457xD.OooOOO(jArr)));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o0OO000(byte[] bArr, byte[] bArr2) {
        C4897ooooo0.OooOOOo(bArr, "$this$plus");
        C4897ooooo0.OooOOOo(bArr2, "elements");
        return C1667gD.OooO0o0(C2602o0O000o0.o00O0oo0(bArr, bArr2));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final long[] o0OO000o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Collection<C5399wD> collection) {
        C4897ooooo0.OooOOOo(jArr, "$this$plus");
        C4897ooooo0.OooOOOo(collection, "elements");
        int iOooOOO = C5457xD.OooOOO(jArr);
        long[] jArrCopyOf = Arrays.copyOf(jArr, C5457xD.OooOOO(jArr) + collection.size());
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        Iterator<C5399wD> it = collection.iterator();
        while (it.hasNext()) {
            jArrCopyOf[iOooOOO] = it.next().ooOO();
            iOooOOO++;
        }
        return C5457xD.OooO0o0(jArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o0OO00O(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$component1");
        return C1667gD.OooOO0o(bArr, 0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o0OO00OO(int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$plus");
        return C5008qD.OooO0o0(C2602o0O000o0.o00OO0OO(iArr, i));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] o0OO00Oo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Collection<C1605fD> collection) {
        C4897ooooo0.OooOOOo(bArr, "$this$plus");
        C4897ooooo0.OooOOOo(collection, "elements");
        int iOooOOO = C1667gD.OooOOO(bArr);
        byte[] bArrCopyOf = Arrays.copyOf(bArr, C1667gD.OooOOO(bArr) + collection.size());
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        Iterator<C1605fD> it = collection.iterator();
        while (it.hasNext()) {
            bArrCopyOf[iOooOOO] = it.next().Ooooooo();
            iOooOOO++;
        }
        return C1667gD.OooO0o0(bArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o0OO00o(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$random");
        return o0OO0O0O(bArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0OO00o0(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$random");
        return o0OoOoO(iArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o0OO00oo(long[] jArr, long[] jArr2) {
        C4897ooooo0.OooOOOo(jArr, "$this$plus");
        C4897ooooo0.OooOOOo(jArr2, "elements");
        return C5457xD.OooO0o0(C2602o0O000o0.oo0O(jArr, jArr2));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0OO0O0(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$random");
        return o0OO0(jArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final byte o0OO0O0O(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(bArr, "$this$random");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return C1667gD.OooOO0o(bArr, abstractC5369vk.OooOOO0(C1667gD.OooOOO(bArr)));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o0OO0OoO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$random");
        return o0OOooO0(sArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o0OO0Ooo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$randomOrNull");
        return o0OO0o00(iArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC0687Ja
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    public static final C1605fD o0OO0o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(bArr, "$this$randomOrNull");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        return C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, abstractC5369vk.OooOOO0(C1667gD.OooOOO(bArr))));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o0OO0o0(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$randomOrNull");
        return o0OO0o(bArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC0687Ja
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    public static final C4948pD o0OO0o00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(iArr, "$this$randomOrNull");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        return C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, abstractC5369vk.OooOOO0(C5008qD.OooOOO(iArr))));
    }

    @InterfaceC0687Ja
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    public static final C5399wD o0OO0o0O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(jArr, "$this$randomOrNull");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        return C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, abstractC5369vk.OooOOO0(C5457xD.OooOOO(jArr))));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o0OO0o0o(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$randomOrNull");
        return o0OO0o0O(jArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC0687Ja
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    public static final MD o0OO0oO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(sArr, "$this$randomOrNull");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        return MD.OooO0Oo(ND.OooOO0o(sArr, abstractC5369vk.OooOOO0(ND.OooOOO(sArr))));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o0OO0oO0(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$randomOrNull");
        return o0OO0oO(sArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o0OO0oOO(byte[] bArr, InterfaceC4244oo0OO0oo<? super C1605fD, ? super C1605fD, C1605fD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$reduce");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            bOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).Ooooooo();
        }
        return bOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0OO0oOo(long[] jArr, InterfaceC4244oo0OO0oo<? super C5399wD, ? super C5399wD, C5399wD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$reduce");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            jOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).ooOO();
        }
        return jOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o0OO0oo0(short[] sArr, InterfaceC4244oo0OO0oo<? super MD, ? super MD, MD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$reduce");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (ND.OooOOo0(sArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            sOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).Ooooooo();
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0OO0ooO(int[] iArr, InterfaceC4245oo0OOO00<? super Integer, ? super C4948pD, ? super C4948pD, C4948pD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$reduceIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            iOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, iOooO0O0))).ooOO();
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o0OO0ooo(byte[] bArr, InterfaceC4245oo0OOO00<? super Integer, ? super C1605fD, ? super C1605fD, C1605fD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$reduceIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            bOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, iOooO0O0))).Ooooooo();
        }
        return bOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o0OOO0(byte[] bArr, InterfaceC4245oo0OOO00<? super Integer, ? super C1605fD, ? super C1605fD, C1605fD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$reduceIndexedOrNull");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            bOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, iOooO0O0))).Ooooooo();
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0OOO00(long[] jArr, InterfaceC4245oo0OOO00<? super Integer, ? super C5399wD, ? super C5399wD, C5399wD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$reduceIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            jOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, iOooO0O0))).ooOO();
        }
        return jOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o0OOO00o(int[] iArr, InterfaceC4245oo0OOO00<? super Integer, ? super C4948pD, ? super C4948pD, C4948pD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$reduceIndexedOrNull");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            iOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, iOooO0O0))).ooOO();
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o0OOO0O(long[] jArr, InterfaceC4245oo0OOO00<? super Integer, ? super C5399wD, ? super C5399wD, C5399wD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$reduceIndexedOrNull");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            jOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, iOooO0O0))).ooOO();
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o0OOO0O0(short[] sArr, InterfaceC4245oo0OOO00<? super Integer, ? super MD, ? super MD, MD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$reduceIndexedOrNull");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            sOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(ND.OooOO0o(sArr, iOooO0O0))).Ooooooo();
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o0OOO0OO(byte[] bArr, InterfaceC4244oo0OO0oo<? super C1605fD, ? super C1605fD, C1605fD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$reduceOrNull");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            bOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0()))).Ooooooo();
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o0OOO0Oo(int[] iArr, InterfaceC4244oo0OO0oo<? super C4948pD, ? super C4948pD, C4948pD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$reduceOrNull");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            iOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).ooOO();
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super MD, ? super V>> M o0OOO0o(short[] sArr, M m, InterfaceC4234oo0OO00<? super MD, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$associateWithTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            m.put(MD.OooO0Oo(sOooOO0o), interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o0OOO0o0(long[] jArr, InterfaceC4244oo0OO0oo<? super C5399wD, ? super C5399wD, C5399wD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$reduceOrNull");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            jOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.OooO0O0()))).ooOO();
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o0OOO0oO(short[] sArr, InterfaceC4244oo0OO0oo<? super MD, ? super MD, MD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$reduceOrNull");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            sOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).Ooooooo();
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o0OOO0oo(byte[] bArr, InterfaceC4244oo0OO0oo<? super C1605fD, ? super C1605fD, C1605fD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$reduceRight");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, iO0oo0ooo);
        for (int i = iO0oo0ooo - 1; i >= 0; i--) {
            bOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)), C1605fD.OooO0Oo(bOooOO0o)).Ooooooo();
        }
        return bOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o0OOOO(byte[] bArr, InterfaceC4245oo0OOO00<? super Integer, ? super C1605fD, ? super C1605fD, C1605fD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$reduceRightIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, iO0oo0ooo);
        for (int i = iO0oo0ooo - 1; i >= 0; i--) {
            bOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)), C1605fD.OooO0Oo(bOooOO0o)).Ooooooo();
        }
        return bOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o0OOOO0(short[] sArr, InterfaceC4244oo0OO0oo<? super MD, ? super MD, MD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$reduceRight");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sOooOO0o = ND.OooOO0o(sArr, iO0ooO0Oo);
        for (int i = iO0ooO0Oo - 1; i >= 0; i--) {
            sOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(MD.OooO0Oo(ND.OooOO0o(sArr, i)), MD.OooO0Oo(sOooOO0o)).Ooooooo();
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0OOOO00(long[] jArr, InterfaceC4244oo0OO0oo<? super C5399wD, ? super C5399wD, C5399wD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$reduceRight");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, iO0ooO0O);
        for (int i = iO0ooO0O - 1; i >= 0; i--) {
            jOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)), C5399wD.OooO0Oo(jOooOO0o)).ooOO();
        }
        return jOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0OOOO0o(int[] iArr, InterfaceC4245oo0OOO00<? super Integer, ? super C4948pD, ? super C4948pD, C4948pD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$reduceRightIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, iO0ooO00o);
        for (int i = iO0ooO00o - 1; i >= 0; i--) {
            iOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)), C4948pD.OooO0Oo(iOooOO0o)).ooOO();
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0OOOOO(long[] jArr, InterfaceC4245oo0OOO00<? super Integer, ? super C5399wD, ? super C5399wD, C5399wD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$reduceRightIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, iO0ooO0O);
        for (int i = iO0ooO0O - 1; i >= 0; i--) {
            jOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)), C5399wD.OooO0Oo(jOooOO0o)).ooOO();
        }
        return jOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o0OOOOO0(short[] sArr, InterfaceC4245oo0OOO00<? super Integer, ? super MD, ? super MD, MD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$reduceRightIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sOooOO0o = ND.OooOO0o(sArr, iO0ooO0Oo);
        for (int i = iO0ooO0Oo - 1; i >= 0; i--) {
            sOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), MD.OooO0Oo(ND.OooOO0o(sArr, i)), MD.OooO0Oo(sOooOO0o)).Ooooooo();
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o0OOOOOO(int[] iArr, InterfaceC4245oo0OOO00<? super Integer, ? super C4948pD, ? super C4948pD, C4948pD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$reduceRightIndexedOrNull");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o < 0) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, iO0ooO00o);
        for (int i = iO0ooO00o - 1; i >= 0; i--) {
            iOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)), C4948pD.OooO0Oo(iOooOO0o)).ooOO();
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o0OOOOOo(byte[] bArr, InterfaceC4245oo0OOO00<? super Integer, ? super C1605fD, ? super C1605fD, C1605fD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$reduceRightIndexedOrNull");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo < 0) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, iO0oo0ooo);
        for (int i = iO0oo0ooo - 1; i >= 0; i--) {
            bOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)), C1605fD.OooO0Oo(bOooOO0o)).Ooooooo();
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o0OOOOo(short[] sArr, InterfaceC4245oo0OOO00<? super Integer, ? super MD, ? super MD, MD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$reduceRightIndexedOrNull");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo < 0) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, iO0ooO0Oo);
        for (int i = iO0ooO0Oo - 1; i >= 0; i--) {
            sOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), MD.OooO0Oo(ND.OooOO0o(sArr, i)), MD.OooO0Oo(sOooOO0o)).Ooooooo();
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0OOOOoO(int[] iArr, InterfaceC4244oo0OO0oo<? super C4948pD, ? super C4948pD, C4948pD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$reduceRight");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, iO0ooO00o);
        for (int i = iO0ooO00o - 1; i >= 0; i--) {
            iOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)), C4948pD.OooO0Oo(iOooOO0o)).ooOO();
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o0OOOOoo(long[] jArr, InterfaceC4245oo0OOO00<? super Integer, ? super C5399wD, ? super C5399wD, C5399wD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$reduceRightIndexedOrNull");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O < 0) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, iO0ooO0O);
        for (int i = iO0ooO0O - 1; i >= 0; i--) {
            jOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)), C5399wD.OooO0Oo(jOooOO0o)).ooOO();
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o0OOOo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$reverse");
        C2585o0O000o.oOo0O000(iArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o0OOOo0(int[] iArr, InterfaceC4244oo0OO0oo<? super C4948pD, ? super C4948pD, C4948pD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$reduceRightOrNull");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr);
        if (iO0ooO00o < 0) {
            return null;
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, iO0ooO00o);
        for (int i = iO0ooO00o - 1; i >= 0; i--) {
            iOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)), C4948pD.OooO0Oo(iOooOO0o)).ooOO();
        }
        return C4948pD.OooO0Oo(iOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o0OOOo00(byte[] bArr, InterfaceC4244oo0OO0oo<? super C1605fD, ? super C1605fD, C1605fD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$reduceRightOrNull");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr);
        if (iO0oo0ooo < 0) {
            return null;
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, iO0oo0ooo);
        for (int i = iO0oo0ooo - 1; i >= 0; i--) {
            bOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)), C1605fD.OooO0Oo(bOooOO0o)).Ooooooo();
        }
        return C1605fD.OooO0Oo(bOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o0OOOo0O(long[] jArr, InterfaceC4244oo0OO0oo<? super C5399wD, ? super C5399wD, C5399wD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$reduceRightOrNull");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O < 0) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, iO0ooO0O);
        for (int i = iO0ooO0O - 1; i >= 0; i--) {
            jOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)), C5399wD.OooO0Oo(jOooOO0o)).ooOO();
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o0OOOo0o(short[] sArr, InterfaceC4244oo0OO0oo<? super MD, ? super MD, MD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$reduceRightOrNull");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr);
        if (iO0ooO0Oo < 0) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, iO0ooO0Oo);
        for (int i = iO0ooO0Oo - 1; i >= 0; i--) {
            sOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(MD.OooO0Oo(ND.OooOO0o(sArr, i)), MD.OooO0Oo(sOooOO0o)).Ooooooo();
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o0OOOoO(byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "$this$reverse");
        C2585o0O000o.oOo00OO(bArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o0OOOoO0(long[] jArr, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "$this$reverse");
        C2585o0O000o.oOo0oO0o(jArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o0OOOoOo(short[] sArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "$this$reverse");
        C2585o0O000o.oOoO0ooo(sArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o0OOOoo(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$reverse");
        C2585o0O000o.oOo0O00O(jArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o0OOOoo0(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$reverse");
        C2585o0O000o.oOo00O(bArr);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o0OOOooO(int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "$this$reverse");
        C2585o0O000o.oOo0O00(iArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final void o0OOOooo(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$reverse");
        C2585o0O000o.oOoO0ooO(sArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1605fD> o0OOo00(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$reversed");
        if (C1667gD.OooOOo0(bArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<C1605fD> listO00ooOo = C3124o0ooooo0.o00ooOo(C1667gD.OooO0O0(bArr));
        C3122o0ooooOo.o000Ooo(listO00ooOo);
        return listO00ooOo;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C4948pD> o0OOo000(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$reversed");
        if (C5008qD.OooOOo0(iArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<C4948pD> listO00ooOo = C3124o0ooooo0.o00ooOo(C5008qD.OooO0O0(iArr));
        C3122o0ooooOo.o000Ooo(listO00ooOo);
        return listO00ooOo;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C5399wD> o0OOo00O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$reversed");
        if (C5457xD.OooOOo0(jArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<C5399wD> listO00ooOo = C3124o0ooooo0.o00ooOo(C5457xD.OooO0O0(jArr));
        C3122o0ooooOo.o000Ooo(listO00ooOo);
        return listO00ooOo;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<MD> o0OOo00o(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$reversed");
        if (ND.OooOOo0(sArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<MD> listO00ooOo = C3124o0ooooo0.o00ooOo(ND.OooO0O0(sArr));
        C3122o0ooooOo.o000Ooo(listO00ooOo);
        return listO00ooOo;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o0OOo0O(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$reversedArray");
        return C5457xD.OooO0o0(C2585o0O000o.oOoOOO0(jArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o0OOo0O0(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$reversedArray");
        return C5008qD.OooO0o0(C2585o0O000o.oOoOOO00(iArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o0OOo0OO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$reversedArray");
        return ND.OooO0o0(C2585o0O000o.oOoOOO0o(sArr));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOo0Oo(long[] jArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super C5399wD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$runningFold");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C5457xD.OooOOO(jArr) + 1);
        arrayList.add(r);
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOo0o(int[] iArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super C4948pD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$runningFold");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C5008qD.OooOOO(iArr) + 1);
        arrayList.add(r);
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOo0o0(byte[] bArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super C1605fD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$runningFold");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C1667gD.OooOOO(bArr) + 1);
        arrayList.add(r);
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOo0oO(short[] sArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super MD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$runningFold");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (ND.OooOOo0(sArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(ND.OooOOO(sArr) + 1);
        arrayList.add(r);
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, MD.OooO0Oo(ND.OooOO0o(sArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOo0oo(byte[] bArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super C1605fD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$runningFoldIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C1667gD.OooOOO(bArr) + 1);
        arrayList.add(r);
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C4948pD> o0OOoO(int[] iArr, InterfaceC4244oo0OO0oo<? super C4948pD, ? super C4948pD, C4948pD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$runningReduce");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        ArrayList arrayList = new ArrayList(C5008qD.OooOOO(iArr));
        arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 1; i < iOooOOO; i++) {
            iOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).ooOO();
            arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOoO0(long[] jArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super C5399wD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$runningFoldIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C5457xD.OooOOO(jArr) + 1);
        arrayList.add(r);
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOoO00(short[] sArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super MD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$runningFoldIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (ND.OooOOo0(sArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(ND.OooOOO(sArr) + 1);
        arrayList.add(r);
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, MD.OooO0Oo(ND.OooOO0o(sArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOoO0O(int[] iArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super C4948pD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$runningFoldIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C5008qD.OooOOO(iArr) + 1);
        arrayList.add(r);
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C1605fD> o0OOoO0o(byte[] bArr, InterfaceC4244oo0OO0oo<? super C1605fD, ? super C1605fD, C1605fD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$runningReduce");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        ArrayList arrayList = new ArrayList(C1667gD.OooOOO(bArr));
        arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 1; i < iOooOOO; i++) {
            bOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).Ooooooo();
            arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C5399wD> o0OOoOO(long[] jArr, InterfaceC4244oo0OO0oo<? super C5399wD, ? super C5399wD, C5399wD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$runningReduce");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        ArrayList arrayList = new ArrayList(C5457xD.OooOOO(jArr));
        arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 1; i < iOooOOO; i++) {
            jOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).ooOO();
            arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<MD> o0OOoOOO(short[] sArr, InterfaceC4244oo0OO0oo<? super MD, ? super MD, MD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$runningReduce");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (ND.OooOOo0(sArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        ArrayList arrayList = new ArrayList(ND.OooOOO(sArr));
        arrayList.add(MD.OooO0Oo(sOooOO0o));
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 1; i < iOooOOO; i++) {
            sOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(ND.OooOO0o(sArr, i))).Ooooooo();
            arrayList.add(MD.OooO0Oo(sOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C1605fD> o0OOoOo(byte[] bArr, InterfaceC4245oo0OOO00<? super Integer, ? super C1605fD, ? super C1605fD, C1605fD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$runningReduceIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        ArrayList arrayList = new ArrayList(C1667gD.OooOOO(bArr));
        arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 1; i < iOooOOO; i++) {
            bOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), C1605fD.OooO0Oo(bOooOO0o), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).Ooooooo();
            arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C4948pD> o0OOoOo0(int[] iArr, InterfaceC4245oo0OOO00<? super Integer, ? super C4948pD, ? super C4948pD, C4948pD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$runningReduceIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        ArrayList arrayList = new ArrayList(C5008qD.OooOOO(iArr));
        arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 1; i < iOooOOO; i++) {
            iOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).ooOO();
            arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOoo(byte[] bArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super C1605fD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$scan");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C1667gD.OooOOO(bArr) + 1);
        arrayList.add(r);
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<MD> o0OOoo0(short[] sArr, InterfaceC4245oo0OOO00<? super Integer, ? super MD, ? super MD, MD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$runningReduceIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (ND.OooOOo0(sArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        ArrayList arrayList = new ArrayList(ND.OooOOO(sArr));
        arrayList.add(MD.OooO0Oo(sOooOO0o));
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 1; i < iOooOOO; i++) {
            sOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(ND.OooOO0o(sArr, i))).Ooooooo();
            arrayList.add(MD.OooO0Oo(sOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C5399wD> o0OOoo0O(long[] jArr, InterfaceC4245oo0OOO00<? super Integer, ? super C5399wD, ? super C5399wD, C5399wD> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$runningReduceIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            return C3114o0oooOoO.Oooo00o();
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        ArrayList arrayList = new ArrayList(C5457xD.OooOOO(jArr));
        arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 1; i < iOooOOO; i++) {
            jOooOO0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).ooOO();
            arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOoo0o(long[] jArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super C5399wD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$scan");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C5457xD.OooOOO(jArr) + 1);
        arrayList.add(r);
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOooO(int[] iArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super C4948pD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$scan");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C5008qD.OooOOO(iArr) + 1);
        arrayList.add(r);
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final short o0OOooO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(sArr, "$this$random");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return ND.OooOO0o(sArr, abstractC5369vk.OooOOO0(ND.OooOOO(sArr)));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOooOO(short[] sArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super MD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$scan");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (ND.OooOOo0(sArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(ND.OooOOO(sArr) + 1);
        arrayList.add(r);
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, MD.OooO0Oo(ND.OooOO0o(sArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOooOo(byte[] bArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super C1605fD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$scanIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C1667gD.OooOOo0(bArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C1667gD.OooOOO(bArr) + 1);
        arrayList.add(r);
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOooo(long[] jArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super C5399wD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$scanIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5457xD.OooOOo0(jArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C5457xD.OooOOO(jArr) + 1);
        arrayList.add(r);
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0OOooo0(short[] sArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super MD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$scanIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (ND.OooOOo0(sArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(ND.OooOOO(sArr) + 1);
        arrayList.add(r);
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, MD.OooO0Oo(ND.OooOO0o(sArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0OOoooO(int[] iArr, InterfaceC4244oo0OO0oo<? super C4948pD, ? super C4948pD, C4948pD> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$reduce");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iOooOO0o = C5008qD.OooOO0o(iArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            iOooOO0o = interfaceC4244oo0OO0oo.Ooooo00(C4948pD.OooO0Oo(iOooOO0o), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).ooOO();
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C4948pD> o0Oo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(iArr, "$this$slice");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : YC.OooO00o(C5008qD.OooO0o0(C2602o0O000o0.o0000oOO(iArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1)));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0Oo0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(jArr, "$this$shuffle");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr); iO0ooO0O > 0; iO0ooO0O--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO0O + 1);
            long jOooOO0o = C5457xD.OooOO0o(jArr, iO0ooO0O);
            C5457xD.OooOOoo(jArr, iO0ooO0O, C5457xD.OooOO0o(jArr, iOooOOO0));
            C5457xD.OooOOoo(jArr, iOooOOO0, jOooOO0o);
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0Oo00o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$shuffle");
        o0Oo00oO(iArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0Oo00o0(int[] iArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super C4948pD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$scanIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (C5008qD.OooOOo0(iArr)) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(C5008qD.OooOOO(iArr) + 1);
        arrayList.add(r);
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0Oo00oO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(iArr, "$this$shuffle");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr); iO0ooO00o > 0; iO0ooO00o--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO00o + 1);
            int iOooOO0o = C5008qD.OooOO0o(iArr, iO0ooO00o);
            C5008qD.OooOOoo(iArr, iO0ooO00o, C5008qD.OooOO0o(iArr, iOooOOO0));
            C5008qD.OooOOoo(iArr, iOooOOO0, iOooOO0o);
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0Oo00oo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$shuffle");
        o0Oo0O00(bArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0Oo0O(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$single");
        return C4948pD.OooOO0o(C2585o0O000o.oOoo0OO(iArr));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0Oo0O0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$shuffle");
        o0Oo0O0O(sArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0Oo0O00(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(bArr, "$this$shuffle");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr); iO0oo0ooo > 0; iO0oo0ooo--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0oo0ooo + 1);
            byte bOooOO0o = C1667gD.OooOO0o(bArr, iO0oo0ooo);
            C1667gD.OooOOoo(bArr, iO0oo0ooo, C1667gD.OooOO0o(bArr, iOooOOO0));
            C1667gD.OooOOoo(bArr, iOooOOO0, bOooOO0o);
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0Oo0O0O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(sArr, "$this$shuffle");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr); iO0ooO0Oo > 0; iO0ooO0Oo--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO0Oo + 1);
            short sOooOO0o = ND.OooOO0o(sArr, iO0ooO0Oo);
            ND.OooOOoo(sArr, iO0ooO0Oo, ND.OooOO0o(sArr, iOooOOO0));
            ND.OooOOoo(sArr, iOooOOO0, sOooOO0o);
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o0Oo0OO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$single");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        C1605fD c1605fDOooO0Oo = null;
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                c1605fDOooO0Oo = C1605fD.OooO0Oo(bOooOO0o);
                z = true;
            }
        }
        if (z) {
            return c1605fDOooO0Oo.Ooooooo();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte o0Oo0OO0(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$single");
        return C1605fD.OooOO0o(C2585o0O000o.oOoo0Oo0(bArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o0Oo0OOO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$single");
        return MD.OooOO0o(C2585o0O000o.oOoo0o0(sArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C1605fD o0Oo0OOo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$singleOrNull");
        if (C1667gD.OooOOO(bArr) == 1) {
            return C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0));
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD o0Oo0Oo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$singleOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        C5399wD c5399wDOooO0Oo = null;
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                if (z) {
                    return null;
                }
                c5399wDOooO0Oo = C5399wD.OooO0Oo(jOooOO0o);
                z = true;
            }
        }
        if (z) {
            return c5399wDOooO0Oo;
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C1605fD o0Oo0Oo0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$singleOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        C1605fD c1605fDOooO0Oo = null;
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                if (z) {
                    return null;
                }
                c1605fDOooO0Oo = C1605fD.OooO0Oo(bOooOO0o);
                z = true;
            }
        }
        if (z) {
            return c1605fDOooO0Oo;
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C5399wD o0Oo0OoO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$singleOrNull");
        if (C5457xD.OooOOO(jArr) == 1) {
            return C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0));
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final MD o0Oo0Ooo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$singleOrNull");
        if (ND.OooOOO(sArr) == 1) {
            return MD.OooO0Oo(ND.OooOO0o(sArr, 0));
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD o0Oo0o00(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$singleOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        MD mdOooO0Oo = null;
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                if (z) {
                    return null;
                }
                mdOooO0Oo = MD.OooO0Oo(sOooOO0o);
                z = true;
            }
        }
        if (z) {
            return mdOooO0Oo;
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C5399wD> o0Oo0o0O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(jArr, "$this$slice");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, it.next().intValue())));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C4948pD> o0Oo0o0o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(iArr, "$this$slice");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.next().intValue())));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1605fD> o0Oo0oO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(bArr, "$this$slice");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.next().intValue())));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<MD> o0Oo0oO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(sArr, "$this$slice");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(MD.OooO0Oo(ND.OooOO0o(sArr, it.next().intValue())));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C4948pD o0Oo0oOo(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$singleOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        C4948pD c4948pDOooO0Oo = null;
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                if (z) {
                    return null;
                }
                c4948pDOooO0Oo = C4948pD.OooO0Oo(iOooOO0o);
                z = true;
            }
        }
        if (z) {
            return c4948pDOooO0Oo;
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0Oo0oo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$component1");
        return C5008qD.OooOO0o(iArr, 0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<MD> o0Oo0oo0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(sArr, "$this$slice");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : YC.OooO0Oo(ND.OooO0o0(C2602o0O000o0.o0000ooO(sArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1)));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C5399wD> o0Oo0ooO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(jArr, "$this$slice");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : YC.OooO0OO(C5457xD.OooO0o0(C2602o0O000o0.o0000oOo(jArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1)));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1605fD> o0Oo0ooo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(bArr, "$this$slice");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : YC.OooO0O0(C1667gD.OooO0o0(C2602o0O000o0.o0000o0O(bArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1)));
    }

    public static /* synthetic */ void o0OoO(long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = C5457xD.OooOOO(jArr);
        }
        o0OoO0oo(jArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final long[] o0OoO0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(jArr, "$this$sliceArray");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return C5457xD.OooO0o0(C2585o0O000o.oOoooO0O(jArr, c4661ooOoOoo));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final short[] o0OoO000(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(sArr, "$this$sliceArray");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return ND.OooO0o0(C2585o0O000o.oOooooO0(sArr, c4661ooOoOoo));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C5399wD o0OoO00O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Comparator<? super C5399wD> comparator) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            if (comparator.compare(C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(jOooOO0o2)) < 0) {
                jOooOO0o = jOooOO0o2;
            }
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final long[] o0OoO0OO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(jArr, "$this$sliceArray");
        C4897ooooo0.OooOOOo(collection, "indices");
        return C5457xD.OooO0o0(C2585o0O000o.oOoooO0o(jArr, collection));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final int[] o0OoO0Oo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(iArr, "$this$sliceArray");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return C5008qD.OooO0o0(C2585o0O000o.oOoooO00(iArr, c4661ooOoOoo));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C5399wD> o0OoO0o(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "$this$drop");
        if (i >= 0) {
            return o0o00oOO(jArr, C0555Ek.OooOo0(C5457xD.OooOOO(jArr) - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] o0OoO0o0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(bArr, "$this$sliceArray");
        C4897ooooo0.OooOOOo(collection, "indices");
        return C1667gD.OooO0o0(C2585o0O000o.oOooo000(bArr, collection));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o0OoO0oO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$sort");
        if (C5008qD.OooOOO(iArr) > 1) {
            WC.OooOO0o(iArr, 0, C5008qD.OooOOO(iArr));
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0OoO0oo(@InterfaceC1993ka long[] jArr, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "$this$sort");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, C5457xD.OooOOO(jArr));
        WC.OooO(jArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0OoOO(@InterfaceC1993ka short[] sArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "$this$sort");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, ND.OooOOO(sArr));
        WC.OooOO0O(sArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0OoOO00(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "$this$sort");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, C1667gD.OooOOO(bArr));
        WC.OooOO0(bArr, i, i2);
    }

    public static /* synthetic */ void o0OoOO0o(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = C1667gD.OooOOO(bArr);
        }
        o0OoOO00(bArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o0OoOOO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$sort");
        if (C5457xD.OooOOO(jArr) > 1) {
            WC.OooO(jArr, 0, C5457xD.OooOOO(jArr));
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o0OoOOO0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$sort");
        if (C1667gD.OooOOO(bArr) > 1) {
            WC.OooOO0(bArr, 0, C1667gD.OooOOO(bArr));
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0OoOOOO(@InterfaceC1993ka int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "$this$sort");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, C5008qD.OooOOO(iArr));
        WC.OooOO0o(iArr, i, i2);
    }

    public static /* synthetic */ void o0OoOOOo(int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = C5008qD.OooOOO(iArr);
        }
        o0OoOOOO(iArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o0OoOOo(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$sortDescending");
        if (C5008qD.OooOOO(iArr) > 1) {
            o0OoO0oO(iArr);
            C2585o0O000o.oOo0O000(iArr);
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o0OoOOo0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$sort");
        if (ND.OooOOO(sArr) > 1) {
            WC.OooOO0O(sArr, 0, ND.OooOOO(sArr));
        }
    }

    public static /* synthetic */ void o0OoOOoO(short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = ND.OooOOO(sArr);
        }
        o0OoOO(sArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o0OoOo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$sortDescending");
        if (C5457xD.OooOOO(jArr) > 1) {
            o0OoOOO(jArr);
            C2585o0O000o.oOo0O00O(jArr);
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o0OoOo0(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$asLongArray");
        return jArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0OoOo00(@InterfaceC1993ka long[] jArr, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "$this$sortDescending");
        o0OoO0oo(jArr, i, i2);
        C2585o0O000o.oOo0oO0o(jArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0OoOo0O(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "$this$sortDescending");
        o0OoOO00(bArr, i, i2);
        C2585o0O000o.oOo00OO(bArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o0OoOo0o(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$sortDescending");
        if (C1667gD.OooOOO(bArr) > 1) {
            o0OoOOO0(bArr);
            C2585o0O000o.oOo00O(bArr);
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final int o0OoOoO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(iArr, "$this$random");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (C5008qD.OooOOo0(iArr)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return C5008qD.OooOO0o(iArr, abstractC5369vk.OooOOO0(C5008qD.OooOOO(iArr)));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0OoOoO0(@InterfaceC1993ka int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "$this$sortDescending");
        o0OoOOOO(iArr, i, i2);
        C2585o0O000o.oOo0O00(iArr, i, i2);
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final byte o0OoOoOO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$max");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        byte bOooOO0o = C1667gD.OooOO0o(bArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte bOooOO0o2 = C1667gD.OooOO0o(bArr, it.OooO0O0());
            if (C4897ooooo0.OooOo00(bOooOO0o & 255, bOooOO0o2 & 255) < 0) {
                bOooOO0o = bOooOO0o2;
            }
        }
        return bOooOO0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C5399wD o0OoOoOo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$maxOrNull");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            if (Long.compare(jOooOO0o ^ Long.MIN_VALUE, jOooOO0o2 ^ Long.MIN_VALUE) < 0) {
                jOooOO0o = jOooOO0o2;
            }
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C4948pD> o0OoOoo(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$sorted");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        int[] iArrOooO0o0 = C5008qD.OooO0o0(iArrCopyOf);
        o0OoO0oO(iArrOooO0o0);
        return YC.OooO00o(iArrOooO0o0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static final void o0OoOoo0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$sortDescending");
        if (ND.OooOOO(sArr) > 1) {
            o0OoOOo0(sArr);
            C2585o0O000o.oOoO0ooO(sArr);
        }
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1605fD> o0OoOooO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$sorted");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        byte[] bArrOooO0o0 = C1667gD.OooO0o0(bArrCopyOf);
        o0OoOOO0(bArrOooO0o0);
        return YC.OooO0O0(bArrOooO0o0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0Ooo(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$sum");
        int iOooOO0o = C4948pD.OooOO0o(0);
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + C4948pD.OooOO0o(ND.OooOO0o(sArr, i) & MD.OooOo0O));
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final int[] o0Ooo0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$sortedArrayDescending");
        if (C5008qD.OooOOo0(iArr)) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        int[] iArrOooO0o0 = C5008qD.OooO0o0(iArrCopyOf);
        o0OoOOo(iArrOooO0o0);
        return iArrOooO0o0;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<MD> o0Ooo00(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$sorted");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        short[] sArrOooO0o0 = ND.OooO0o0(sArrCopyOf);
        o0OoOOo0(sArrOooO0o0);
        return YC.OooO0Oo(sArrOooO0o0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C5399wD> o0Ooo000(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$sorted");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        long[] jArrOooO0o0 = C5457xD.OooO0o0(jArrCopyOf);
        o0OoOOO(jArrOooO0o0);
        return YC.OooO0OO(jArrOooO0o0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final int[] o0Ooo00O(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$sortedArray");
        if (C5008qD.OooOOo0(iArr)) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        int[] iArrOooO0o0 = C5008qD.OooO0o0(iArrCopyOf);
        o0OoO0oO(iArrOooO0o0);
        return iArrOooO0o0;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final short[] o0Ooo00o(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$sortedArray");
        if (ND.OooOOo0(sArr)) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        short[] sArrOooO0o0 = ND.OooO0o0(sArrCopyOf);
        o0OoOOo0(sArrOooO0o0);
        return sArrOooO0o0;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final long[] o0Ooo0O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$sortedArrayDescending");
        if (C5457xD.OooOOo0(jArr)) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        long[] jArrOooO0o0 = C5457xD.OooO0o0(jArrCopyOf);
        o0OoOo(jArrOooO0o0);
        return jArrOooO0o0;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] o0Ooo0O0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$sortedArrayDescending");
        if (C1667gD.OooOOo0(bArr)) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        byte[] bArrOooO0o0 = C1667gD.OooO0o0(bArrCopyOf);
        o0OoOo0o(bArrOooO0o0);
        return bArrOooO0o0;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C5399wD> o0Ooo0Oo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$sortedDescending");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        long[] jArrOooO0o0 = C5457xD.OooO0o0(jArrCopyOf);
        o0OoOOO(jArrOooO0o0);
        return o0OOo00O(jArrOooO0o0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0Ooo0o(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$sum");
        return C4948pD.OooOO0o(C2585o0O000o.oo00oo(iArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<MD> o0Ooo0o0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$sortedDescending");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        short[] sArrOooO0o0 = ND.OooO0o0(sArrCopyOf);
        o0OoOOo0(sArrOooO0o0);
        return o0OOo00o(sArrOooO0o0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0Ooo0oO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$sum");
        int iOooOO0o = C4948pD.OooOO0o(0);
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + C4948pD.OooOO0o(C1667gD.OooOO0o(bArr, i) & 255));
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0Ooo0oo(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$sum");
        return C5399wD.OooOO0o(C2585o0O000o.oo00ooO(jArr));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final Double o0OooO0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$minOfOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5008qD.OooOOo0(iArr)) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, it.OooO0O0()))).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o0OooOo(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$reversedArray");
        return C1667gD.OooO0o0(C2585o0O000o.oOoOO0o(bArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final int[] o0OooOoo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(iArr, "$this$sliceArray");
        C4897ooooo0.OooOOOo(collection, "indices");
        return C5008qD.OooO0o0(C2585o0O000o.oOoooO0(iArr, collection));
    }

    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0Oooo(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$sumBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int iOooOO0o = 0;
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0Oooo0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$sumBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C1667gD.OooOOO(bArr);
        int iOooOO0o = 0;
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0Oooo0o(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$sumBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5457xD.OooOOO(jArr);
        int iOooOO0o = 0;
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0OoooO(short[] sArr, InterfaceC4234oo0OO00<? super MD, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$sumBy");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = ND.OooOOO(sArr);
        int iOooOO0o = 0;
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C4948pD> o0OoooO0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$sortedDescending");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        int[] iArrOooO0o0 = C5008qD.OooO0o0(iArrCopyOf);
        o0OoO0oO(iArrOooO0o0);
        return o0OOo000(iArrOooO0o0);
    }

    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0OoooOO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$sumByDouble");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C1667gD.OooOOO(bArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iOooOOO; i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0OoooOo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$sumByDouble");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5457xD.OooOOO(jArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iOooOOO; i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0Ooooo(short[] sArr, InterfaceC4234oo0OO00<? super MD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$sumByDouble");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = ND.OooOOO(sArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iOooOOO; i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0Ooooo0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$sumByDouble");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5008qD.OooOOO(iArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iOooOOO; i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0OooooO(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C1667gD.OooOOO(bArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iOooOOO; i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUByte")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int o0o00(@InterfaceC1993ka C1605fD[] c1605fDArr) {
        C4897ooooo0.OooOOOo(c1605fDArr, "<this>");
        int iOooOO0o = 0;
        for (C1605fD c1605fD : c1605fDArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + C4948pD.OooOO0o(c1605fD.Ooooooo() & 255));
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0o000(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C1667gD.OooOOO(bArr);
        int iIntValue = 0;
        for (int i = 0; i < iOooOOO; i++) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0o0000(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5008qD.OooOOO(iArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iOooOOO; i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0o0000o(short[] sArr, InterfaceC4234oo0OO00<? super MD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = ND.OooOOO(sArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iOooOOO; i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0o000O(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5457xD.OooOOO(jArr);
        int iIntValue = 0;
        for (int i = 0; i < iOooOOO; i++) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0o000O0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5008qD.OooOOO(iArr);
        int iIntValue = 0;
        for (int i = 0; i < iOooOOO; i++) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0o000OO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = ND.OooOOO(sArr);
        int iIntValue = 0;
        for (int i = 0; i < iOooOOO; i++) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0o000Oo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C1667gD.OooOOO(bArr);
        long jLongValue = 0;
        for (int i = 0; i < iOooOOO; i++) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0o000o0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5008qD.OooOOO(iArr);
        long jLongValue = 0;
        for (int i = 0; i < iOooOOO; i++) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0o000oO(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5457xD.OooOOO(jArr);
        long jLongValue = 0;
        for (int i = 0; i < iOooOOO; i++) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0o000oo(short[] sArr, InterfaceC4234oo0OO00<? super MD, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = ND.OooOOO(sArr);
        long jLongValue = 0;
        for (int i = 0; i < iOooOOO; i++) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0o00O(short[] sArr, InterfaceC4234oo0OO00<? super MD, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0o00O0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0o00O00(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0o00O0O(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int o0o00O0o(@InterfaceC1993ka C4948pD[] c4948pDArr) {
        C4897ooooo0.OooOOOo(c4948pDArr, "<this>");
        int iOooOO0o = 0;
        for (C4948pD c4948pD : c4948pDArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + c4948pD.ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0o00OO0(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0o00OOO(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i))).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0o00OOo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0o00Oo(short[] sArr, InterfaceC4234oo0OO00<? super MD, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, i))).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long o0o00Oo0(@InterfaceC1993ka C5399wD[] c5399wDArr) {
        C4897ooooo0.OooOOOo(c5399wDArr, "<this>");
        long jOooOO0o = 0;
        for (C5399wD c5399wD : c5399wDArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + c5399wD.ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUShort")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int o0o00OoO(@InterfaceC1993ka MD[] mdArr) {
        C4897ooooo0.OooOOOo(mdArr, "<this>");
        int iOooOO0o = 0;
        for (MD md : mdArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + C4948pD.OooOO0o(md.Ooooooo() & MD.OooOo0O));
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1605fD> o0o00Ooo(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "$this$take");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= C1667gD.OooOOO(bArr)) {
            return C3124o0ooooo0.o00ooOO(C1667gD.OooO0O0(bArr));
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0)));
        }
        ArrayList arrayList = new ArrayList(i);
        int iOooOOO = C1667gD.OooOOO(bArr);
        int i2 = 0;
        for (int i3 = 0; i3 < iOooOOO; i3++) {
            arrayList.add(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i3)));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1605fD> o0o00o(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "$this$takeLast");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int iOooOOO = C1667gD.OooOOO(bArr);
        if (i >= iOooOOO) {
            return C3124o0ooooo0.o00ooOO(C1667gD.OooO0O0(bArr));
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, iOooOOO - 1)));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = iOooOOO - i; i2 < iOooOOO; i2++) {
            arrayList.add(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i2)));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C4948pD> o0o00o0(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$take");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= C5008qD.OooOOO(iArr)) {
            return C3124o0ooooo0.o00ooOO(C5008qD.OooO0O0(iArr));
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0)));
        }
        ArrayList arrayList = new ArrayList(i);
        int iOooOOO = C5008qD.OooOOO(iArr);
        int i2 = 0;
        for (int i3 = 0; i3 < iOooOOO; i3++) {
            arrayList.add(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i3)));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<MD> o0o00o00(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "$this$take");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= ND.OooOOO(sArr)) {
            return C3124o0ooooo0.o00ooOO(ND.OooO0O0(sArr));
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(MD.OooO0Oo(ND.OooOO0o(sArr, 0)));
        }
        ArrayList arrayList = new ArrayList(i);
        int iOooOOO = ND.OooOOO(sArr);
        int i2 = 0;
        for (int i3 = 0; i3 < iOooOOO; i3++) {
            arrayList.add(MD.OooO0Oo(ND.OooOO0o(sArr, i3)));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C5399wD> o0o00o0O(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "$this$take");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= C5457xD.OooOOO(jArr)) {
            return C3124o0ooooo0.o00ooOO(C5457xD.OooO0O0(jArr));
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, 0)));
        }
        ArrayList arrayList = new ArrayList(i);
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i2 = 0;
        for (int i3 = 0; i3 < iOooOOO; i3++) {
            arrayList.add(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i3)));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C4948pD> o0o00oO(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "$this$takeLast");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int iOooOOO = C5008qD.OooOOO(iArr);
        if (i >= iOooOOO) {
            return C3124o0ooooo0.o00ooOO(C5008qD.OooO0O0(iArr));
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, iOooOOO - 1)));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = iOooOOO - i; i2 < iOooOOO; i2++) {
            arrayList.add(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i2)));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<MD> o0o00oO0(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "$this$takeLast");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int iOooOOO = ND.OooOOO(sArr);
        if (i >= iOooOOO) {
            return C3124o0ooooo0.o00ooOO(ND.OooO0O0(sArr));
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(MD.OooO0Oo(ND.OooOO0o(sArr, iOooOOO - 1)));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = iOooOOO - i; i2 < iOooOOO; i2++) {
            arrayList.add(MD.OooO0Oo(ND.OooOO0o(sArr, i2)));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C5399wD> o0o00oOO(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "$this$takeLast");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int iOooOOO = C5457xD.OooOOO(jArr);
        if (i >= iOooOOO) {
            return C3124o0ooooo0.o00ooOO(C5457xD.OooO0O0(jArr));
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, iOooOOO - 1)));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = iOooOOO - i; i2 < iOooOOO; i2++) {
            arrayList.add(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i2)));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C1605fD> o0o00oOo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$takeLastWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0oo0ooo = C2585o0O000o.o0oo0ooo(bArr); -1 < iO0oo0ooo; iO0oo0ooo--) {
            if (!interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, iO0oo0ooo))).booleanValue()) {
                return o000O0oo(bArr, iO0oo0ooo + 1);
            }
        }
        return C3124o0ooooo0.o00ooOO(C1667gD.OooO0O0(bArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C4948pD> o0o00oo(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$takeLastWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO00o = C2585o0O000o.o0ooO00o(iArr); -1 < iO0ooO00o; iO0ooO00o--) {
            if (!interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, iO0ooO00o))).booleanValue()) {
                return o000OO00(iArr, iO0ooO00o + 1);
            }
        }
        return C3124o0ooooo0.o00ooOO(C5008qD.OooO0O0(iArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C5399wD> o0o00oo0(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$takeLastWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr); -1 < iO0ooO0O; iO0ooO0O--) {
            if (!interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, iO0ooO0O))).booleanValue()) {
                return o0OoO0o(jArr, iO0ooO0O + 1);
            }
        }
        return C3124o0ooooo0.o00ooOO(C5457xD.OooO0O0(jArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<MD> o0o00ooO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$takeLastWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr); -1 < iO0ooO0Oo; iO0ooO0Oo--) {
            if (!interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, iO0ooO0Oo))).booleanValue()) {
                return o000O(sArr, iO0ooO0Oo + 1);
            }
        }
        return C3124o0ooooo0.o00ooOO(ND.OooO0O0(sArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C1605fD> o0o00ooo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$takeWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                break;
            }
            arrayList.add(C1605fD.OooO0Oo(bOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final long[] o0o0O(@InterfaceC1993ka C5399wD[] c5399wDArr) {
        C4897ooooo0.OooOOOo(c5399wDArr, "<this>");
        int length = c5399wDArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = c5399wDArr[i].ooOO();
        }
        return C5457xD.OooO0o0(jArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] o0o0O0(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$toIntArray");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C4948pD> o0o0O00(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$takeWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                break;
            }
            arrayList.add(C4948pD.OooO0Oo(iOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<C5399wD> o0o0O000(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$takeWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                break;
            }
            arrayList.add(C5399wD.OooO0Oo(jOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final List<MD> o0o0O00O(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$takeWhile");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        int iOooOOO = ND.OooOOO(sArr);
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                break;
            }
            arrayList.add(MD.OooO0Oo(sOooOO0o));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o0o0O00o(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$toByteArray");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o0o0O0O(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$toShortArray");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o0o0O0O0(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$toLongArray");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final C1605fD[] o0o0O0OO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$toTypedArray");
        int iOooOOO = C1667gD.OooOOO(bArr);
        C1605fD[] c1605fDArr = new C1605fD[iOooOOO];
        for (int i = 0; i < iOooOOO; i++) {
            c1605fDArr[i] = C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i));
        }
        return c1605fDArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final MD[] o0o0O0o(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$toTypedArray");
        int iOooOOO = ND.OooOOO(sArr);
        MD[] mdArr = new MD[iOooOOO];
        for (int i = 0; i < iOooOOO; i++) {
            mdArr[i] = MD.OooO0Oo(ND.OooOO0o(sArr, i));
        }
        return mdArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final C5399wD[] o0o0O0o0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$toTypedArray");
        int iOooOOO = C5457xD.OooOOO(jArr);
        C5399wD[] c5399wDArr = new C5399wD[iOooOOO];
        for (int i = 0; i < iOooOOO; i++) {
            c5399wDArr[i] = C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i));
        }
        return c5399wDArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] o0o0O0oO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        return C1667gD.OooO0o0(bArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] o0o0O0oo(@InterfaceC1993ka C1605fD[] c1605fDArr) {
        C4897ooooo0.OooOOOo(c1605fDArr, "<this>");
        int length = c1605fDArr.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = c1605fDArr[i].Ooooooo();
        }
        return C1667gD.OooO0o0(bArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final Iterable<C4615ooOo0Oo<C5399wD>> o0o0OO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$withIndex");
        return new C4617ooOo0OoO(new OooO0O0(jArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] o0o0OO0(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        return ND.OooO0o0(sArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final Iterable<C4615ooOo0Oo<C4948pD>> o0o0OO0O(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$withIndex");
        return new C4617ooOo0OoO(new OooO00o(iArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final Iterable<C4615ooOo0Oo<C1605fD>> o0o0OO0o(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$withIndex");
        return new C4617ooOo0OoO(new OooO0OO(bArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, V> List<V> o0o0OOO(int[] iArr, Iterable<? extends R> iterable, InterfaceC4244oo0OO0oo<? super C4948pD, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$zip");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = C5008qD.OooOOO(iArr);
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), iOooOOO));
        int i = 0;
        for (R r : iterable) {
            if (i >= iOooOOO) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final Iterable<C4615ooOo0Oo<MD>> o0o0OOO0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$withIndex");
        return new C4617ooOo0OoO(new C1223OooO0Oo(sArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, V> List<V> o0o0OOOO(long[] jArr, R[] rArr, InterfaceC4244oo0OO0oo<? super C5399wD, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$zip");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(C5457xD.OooOOO(jArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final <R> List<C1996kd<C4948pD, R>> o0o0OOOo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$zip");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(C5008qD.OooOOO(iArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            arrayList.add(MB.OooO00o(C4948pD.OooO0Oo(iOooOO0o), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final <R> List<C1996kd<C5399wD, R>> o0o0OOo0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(jArr, "$this$zip");
        C4897ooooo0.OooOOOo(iterable, "other");
        int iOooOOO = C5457xD.OooOOO(jArr);
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), iOooOOO));
        int i = 0;
        for (R r : iterable) {
            if (i >= iOooOOO) {
                break;
            }
            arrayList.add(MB.OooO00o(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final <R> List<C1996kd<C4948pD, R>> o0o0OOoO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(iArr, "$this$zip");
        C4897ooooo0.OooOOOo(iterable, "other");
        int iOooOOO = C5008qD.OooOOO(iArr);
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), iOooOOO));
        int i = 0;
        for (R r : iterable) {
            if (i >= iOooOOO) {
                break;
            }
            arrayList.add(MB.OooO00o(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V> List<V> o0o0OOoo(byte[] bArr, byte[] bArr2, InterfaceC4244oo0OO0oo<? super C1605fD, ? super C1605fD, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$zip");
        C4897ooooo0.OooOOOo(bArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(C1667gD.OooOOO(bArr), C1667gD.OooOOO(bArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr2, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R o0o0Oo(long[] jArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super C5399wD, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$foldIndexed");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iOooOOO = C5457xD.OooOOO(jArr);
        int i = 0;
        int i2 = 0;
        while (i < iOooOOO) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)));
            i++;
            i2++;
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final <R> List<C1996kd<MD, R>> o0o0Oo0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(sArr, "$this$zip");
        C4897ooooo0.OooOOOo(iterable, "other");
        int iOooOOO = ND.OooOOO(sArr);
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), iOooOOO));
        int i = 0;
        for (R r : iterable) {
            if (i >= iOooOOO) {
                break;
            }
            arrayList.add(MB.OooO00o(MD.OooO0Oo(ND.OooOO0o(sArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final C4948pD[] o0o0Oo00(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$toTypedArray");
        int iOooOOO = C5008qD.OooOOO(iArr);
        C4948pD[] c4948pDArr = new C4948pD[iOooOOO];
        for (int i = 0; i < iOooOOO; i++) {
            c4948pDArr[i] = C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i));
        }
        return c4948pDArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final <R> List<C1996kd<C1605fD, R>> o0o0Oo0O(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(bArr, "$this$zip");
        C4897ooooo0.OooOOOo(iterable, "other");
        int iOooOOO = C1667gD.OooOOO(bArr);
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), iOooOOO));
        int i = 0;
        for (R r : iterable) {
            if (i >= iOooOOO) {
                break;
            }
            arrayList.add(MB.OooO00o(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V> List<V> o0o0Oo0o(int[] iArr, int[] iArr2, InterfaceC4244oo0OO0oo<? super C4948pD, ? super C4948pD, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$zip");
        C4897ooooo0.OooOOOo(iArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(C5008qD.OooOOO(iArr), C5008qD.OooOOO(iArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr2, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, V> List<V> o0o0OoO(byte[] bArr, R[] rArr, InterfaceC4244oo0OO0oo<? super C1605fD, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$zip");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(C1667gD.OooOOO(bArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final short[] o0o0OoO0(@InterfaceC1993ka MD[] mdArr) {
        C4897ooooo0.OooOOOo(mdArr, "<this>");
        int length = mdArr.length;
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            sArr[i] = mdArr[i].Ooooooo();
        }
        return ND.OooO0o0(sArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V> List<V> o0o0OoOO(long[] jArr, long[] jArr2, InterfaceC4244oo0OO0oo<? super C5399wD, ? super C5399wD, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$zip");
        C4897ooooo0.OooOOOo(jArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(C5457xD.OooOOO(jArr), C5457xD.OooOOO(jArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr2, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, V> List<V> o0o0OoOo(long[] jArr, Iterable<? extends R> iterable, InterfaceC4244oo0OO0oo<? super C5399wD, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "$this$zip");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = C5457xD.OooOOO(jArr);
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), iOooOOO));
        int i = 0;
        for (R r : iterable) {
            if (i >= iOooOOO) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, V> List<V> o0o0Ooo0(byte[] bArr, Iterable<? extends R> iterable, InterfaceC4244oo0OO0oo<? super C1605fD, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$zip");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = C1667gD.OooOOO(bArr);
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), iOooOOO));
        int i = 0;
        for (R r : iterable) {
            if (i >= iOooOOO) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0o0o00O(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$sumOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOOO = C5457xD.OooOOO(jArr);
        double dDoubleValue = 0.0d;
        for (int i = 0; i < iOooOOO; i++) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] o0oO0O00(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(bArr, "$this$sliceArray");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return C1667gD.OooO0o0(C2585o0O000o.oOooOooo(bArr, c4661ooOoOoo));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R o0oO0O0o(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C1667gD.OooOOo0(bArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, it.OooO0O0())));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> C5399wD o0oO0Ooo(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$minByOrNull");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (C5457xD.OooOOo0(jArr)) {
            return null;
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        int iO0ooO0O = C2585o0O000o.o0ooO0O(jArr);
        if (iO0ooO0O == 0) {
            return C5399wD.OooO0Oo(jOooOO0o);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0O).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                jOooOO0o = jOooOO0o2;
                rOooOoO = rOooOoO2;
            }
        }
        return C5399wD.OooO0Oo(jOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] o0oOO0Oo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$sortedArray");
        if (C1667gD.OooOOo0(bArr)) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        byte[] bArrOooO0o0 = C1667gD.OooO0o0(bArrCopyOf);
        o0OoOOO0(bArrOooO0o0);
        return bArrOooO0o0;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1605fD> o0oOOO0o(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$sortedDescending");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        byte[] bArrOooO0o0 = C1667gD.OooO0o0(bArrCopyOf);
        o0OoOOO0(bArrOooO0o0);
        return o0OOo00(bArrOooO0o0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final short[] o0oOOOoo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$sortedArrayDescending");
        if (ND.OooOOo0(sArr)) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        short[] sArrOooO0o0 = ND.OooO0o0(sArrCopyOf);
        o0OoOoo0(sArrOooO0o0);
        return sArrOooO0o0;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0oOOo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$map");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(C1667gD.OooOOO(bArr));
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, V> List<V> o0oOOoOO(int[] iArr, R[] rArr, InterfaceC4244oo0OO0oo<? super C4948pD, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "$this$zip");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(C5008qD.OooOOO(iArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, V> List<V> o0oOOoOo(short[] sArr, R[] rArr, InterfaceC4244oo0OO0oo<? super MD, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$zip");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(ND.OooOOO(sArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(MD.OooO0Oo(ND.OooOO0o(sArr, i)), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V> List<V> o0oOOoo(short[] sArr, short[] sArr2, InterfaceC4244oo0OO0oo<? super MD, ? super MD, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$zip");
        C4897ooooo0.OooOOOo(sArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(ND.OooOOO(sArr), ND.OooOOO(sArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(MD.OooO0Oo(ND.OooOO0o(sArr, i)), MD.OooO0Oo(ND.OooOO0o(sArr2, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final <R> List<C1996kd<C5399wD, R>> o0oOOoo0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$zip");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(C5457xD.OooOOO(jArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            arrayList.add(MB.OooO00o(C5399wD.OooO0Oo(jOooOO0o), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R, V> List<V> o0oOOooO(short[] sArr, Iterable<? extends R> iterable, InterfaceC4244oo0OO0oo<? super MD, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$zip");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iOooOOO = ND.OooOOO(sArr);
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), iOooOOO));
        int i = 0;
        for (R r : iterable) {
            if (i >= iOooOOO) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(MD.OooO0Oo(ND.OooOO0o(sArr, i)), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1996kd<C1605fD, C1605fD>> o0oOOooo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka byte[] bArr2) {
        C4897ooooo0.OooOOOo(bArr, "$this$zip");
        C4897ooooo0.OooOOOo(bArr2, "other");
        int iMin = Math.min(C1667gD.OooOOO(bArr), C1667gD.OooOOO(bArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)), C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr2, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final <R> List<C1996kd<MD, R>> o0oOo0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$zip");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(ND.OooOOO(sArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            arrayList.add(MB.OooO00o(MD.OooO0Oo(sOooOO0o), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1996kd<MD, MD>> o0oOo00(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka short[] sArr2) {
        C4897ooooo0.OooOOOo(sArr, "$this$zip");
        C4897ooooo0.OooOOOo(sArr2, "other");
        int iMin = Math.min(ND.OooOOO(sArr), ND.OooOOO(sArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(MD.OooO0Oo(ND.OooOO0o(sArr, i)), MD.OooO0Oo(ND.OooOO0o(sArr2, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int o0oOo000(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$single");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        C4948pD c4948pDOooO0Oo = null;
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                c4948pDOooO0Oo = C4948pD.OooO0Oo(iOooOO0o);
                z = true;
            }
        }
        if (z) {
            return c4948pDOooO0Oo.ooOO();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final <R> List<C1996kd<C1605fD, R>> o0oOo00O(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(bArr, "$this$zip");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(C1667gD.OooOOO(bArr), rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            arrayList.add(MB.OooO00o(C1605fD.OooO0Oo(bOooOO0o), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1996kd<C5399wD, C5399wD>> o0oOo0O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka long[] jArr2) {
        C4897ooooo0.OooOOOo(jArr, "$this$zip");
        C4897ooooo0.OooOOOo(jArr2, "other");
        int iMin = Math.min(C5457xD.OooOOO(jArr), C5457xD.OooOOO(jArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i)), C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr2, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final MD o0oOo0O0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Comparator<? super MD> comparator) {
        C4897ooooo0.OooOOOo(sArr, "$this$minWithOrNull");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (ND.OooOOo0(sArr)) {
            return null;
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            if (comparator.compare(MD.OooO0Oo(sOooOO0o), MD.OooO0Oo(sOooOO0o2)) > 0) {
                sOooOO0o = sOooOO0o2;
            }
        }
        return MD.OooO0Oo(sOooOO0o);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short o0oOo0o0(short[] sArr, InterfaceC4234oo0OO00<? super MD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$single");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = ND.OooOOO(sArr);
        MD mdOooO0Oo = null;
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            short sOooOO0o = ND.OooOO0o(sArr, i);
            if (interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(sOooOO0o)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                mdOooO0Oo = MD.OooO0Oo(sOooOO0o);
                z = true;
            }
        }
        if (z) {
            return mdOooO0Oo.Ooooooo();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final long[] o0oOoOoo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$sortedArray");
        if (C5457xD.OooOOo0(jArr)) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        long[] jArrOooO0o0 = C5457xD.OooO0o0(jArrCopyOf);
        o0OoOOO(jArrOooO0o0);
        return jArrOooO0o0;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC0687Ja
    @InterfaceC4004oOooooOO
    public static final C4948pD o0oOoo00(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$singleOrNull");
        if (C5008qD.OooOOO(iArr) == 1) {
            return C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, 0));
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0oOooO0(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$single");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        C5399wD c5399wDOooO0Oo = null;
        boolean z = false;
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                c5399wDOooO0Oo = C5399wD.OooO0Oo(jOooOO0o);
                z = true;
            }
        }
        if (z) {
            return c5399wDOooO0Oo.ooOO();
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final List<C1996kd<C4948pD, C4948pD>> o0oOooOO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka int[] iArr2) {
        C4897ooooo0.OooOOOo(iArr, "$this$zip");
        C4897ooooo0.OooOOOo(iArr2, "other");
        int iMin = Math.min(C5008qD.OooOOO(iArr), C5008qD.OooOOO(iArr2));
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr, i)), C4948pD.OooO0Oo(C5008qD.OooOO0o(iArr2, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final double o0ooO(short[] sArr, InterfaceC4234oo0OO00<? super MD, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minOf");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0))).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0()))).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0ooO0O0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$shuffle");
        o0Oo0(jArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0ooOO(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$map");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(C5457xD.OooOOO(jArr));
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(C5457xD.OooOO0o(jArr, i))));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super C4948pD, ? super V>> M o0ooOO0(int[] iArr, M m, InterfaceC4234oo0OO00<? super C4948pD, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$associateWithTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            m.put(C4948pD.OooO0Oo(iOooOO0o), interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final short[] o0ooOOO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(sArr, "$this$sliceArray");
        C4897ooooo0.OooOOOo(collection, "indices");
        return ND.OooO0o0(C2585o0O000o.oOooooO(sArr, collection));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long o0ooOOOO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$single");
        return C5399wD.OooOO0o(C2585o0O000o.oOoo0OOo(jArr));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super C1605fD, ? super V>> M o0ooOOo(byte[] bArr, M m, InterfaceC4234oo0OO00<? super C1605fD, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$associateWithTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            m.put(C1605fD.OooO0Oo(bOooOO0o), interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    public static final void o0ooOOoo(@InterfaceC1993ka short[] sArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "$this$sortDescending");
        o0OoOO(sArr, i, i2);
        C2585o0O000o.oOoO0ooo(sArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super C5399wD, ? super V>> M o0ooOoO(long[] jArr, M m, InterfaceC4234oo0OO00<? super C5399wD, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$associateWithTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            m.put(C5399wD.OooO0Oo(jOooOO0o), interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)));
        }
        return m;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final short o0ooOoOO(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$max");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        short sOooOO0o = ND.OooOO0o(sArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short sOooOO0o2 = ND.OooOO0o(sArr, it.OooO0O0());
            if (C4897ooooo0.OooOo00(sOooOO0o & MD.OooOo0O, 65535 & sOooOO0o2) < 0) {
                sOooOO0o = sOooOO0o2;
            }
        }
        return sOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long[] o0ooo(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        return C5457xD.OooO0o0(jArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final int[] oO0OO(@InterfaceC1993ka C4948pD[] c4948pDArr) {
        C4897ooooo0.OooOOOo(c4948pDArr, "<this>");
        int length = c4948pDArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = c4948pDArr[i].ooOO();
        }
        return C5008qD.OooO0o0(iArr);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int[] oO0Oo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        return C5008qD.OooO0o0(iArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <C extends Collection<? super C1605fD>> C oOO00O(byte[] bArr, C c, InterfaceC4234oo0OO00<? super C1605fD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$filterNotTo");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            if (!interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o)).booleanValue()) {
                c.add(C1605fD.OooO0Oo(bOooOO0o));
            }
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R oOooo0o(short[] sArr, R r, InterfaceC4244oo0OO0oo<? super MD, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "$this$foldRight");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO0Oo = C2585o0O000o.o0ooO0Oo(sArr); iO0ooO0Oo >= 0; iO0ooO0Oo--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(MD.OooO0Oo(ND.OooOO0o(sArr, iO0ooO0Oo)), r);
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <V> Map<C5399wD, V> oo000o(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$associateWith");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C5457xD.OooOOO(jArr)), 16));
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            linkedHashMap.put(C5399wD.OooO0Oo(jOooOO0o), interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final C5399wD oo00o(long[] jArr, InterfaceC4234oo0OO00<? super C5399wD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "$this$find");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5457xD.OooOOO(jArr);
        for (int i = 0; i < iOooOOO; i++) {
            long jOooOO0o = C5457xD.OooOO0o(jArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C5399wD.OooO0Oo(jOooOO0o)).booleanValue()) {
                return C5399wD.OooO0Oo(jOooOO0o);
            }
        }
        return null;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <K, M extends Map<? super K, List<C1605fD>>> M oo00oO(byte[] bArr, M m, InterfaceC4234oo0OO00<? super C1605fD, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$groupByTo");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            byte bOooOO0o = C1667gD.OooOO0o(bArr, i);
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(bOooOO0o));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(C1605fD.OooO0Oo(bOooOO0o));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R oo0O(byte[] bArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super C1605fD, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "$this$fold");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
        }
        return r;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final <R> R oo0OOoo(short[] sArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super MD, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "$this$minOfWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (ND.OooOOo0(sArr)) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, 0)));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(MD.OooO0Oo(ND.OooOO0o(sArr, it.OooO0O0())));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int oo0o0O0(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "$this$first");
        return C4948pD.OooOO0o(C2585o0O000o.o0o000OO(iArr));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final long oo0o0Oo(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "$this$component1");
        return C5457xD.OooOO0o(jArr, 0);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] oo0oO0(short[] sArr, short[] sArr2) {
        C4897ooooo0.OooOOOo(sArr, "$this$plus");
        C4897ooooo0.OooOOOo(sArr2, "elements");
        return ND.OooO0o0(C2602o0O000o0.o00OOO(sArr, sArr2));
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final int oo0oOO0(int[] iArr, InterfaceC4234oo0OO00<? super C4948pD, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "$this$first");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int iOooOOO = C5008qD.OooOOO(iArr);
        for (int i = 0; i < iOooOOO; i++) {
            int iOooOO0o = C5008qD.OooOO0o(iArr, i);
            if (interfaceC4234oo0OO00.OooOoO(C4948pD.OooO0Oo(iOooOO0o)).booleanValue()) {
                return iOooOO0o;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final byte[] oo0oOOo(byte[] bArr, InterfaceC4234oo0OO00<? super C1605fD, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "$this$onEach");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        int iOooOOO = C1667gD.OooOOO(bArr);
        for (int i = 0; i < iOooOOO; i++) {
            interfaceC4234oo0OO00.OooOoO(C1605fD.OooO0Oo(C1667gD.OooOO0o(bArr, i)));
        }
        return bArr;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final short[] oo0ooO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Collection<MD> collection) {
        C4897ooooo0.OooOOOo(sArr, "$this$plus");
        C4897ooooo0.OooOOOo(collection, "elements");
        int iOooOOO = ND.OooOOO(sArr);
        short[] sArrCopyOf = Arrays.copyOf(sArr, ND.OooOOO(sArr) + collection.size());
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        Iterator<MD> it = collection.iterator();
        while (it.hasNext()) {
            sArrCopyOf[iOooOOO] = it.next().Ooooooo();
            iOooOOO++;
        }
        return ND.OooO0o0(sArrCopyOf);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final short[] ooOO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "$this$asShortArray");
        return sArr;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow-U")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC4004oOooooOO
    public static final long oooOO0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Comparator<? super C5399wD> comparator) {
        C4897ooooo0.OooOOOo(jArr, "$this$minWith");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (C5457xD.OooOOo0(jArr)) {
            throw new NoSuchElementException();
        }
        long jOooOO0o = C5457xD.OooOO0o(jArr, 0);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, C2585o0O000o.o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long jOooOO0o2 = C5457xD.OooOO0o(jArr, it.OooO0O0());
            if (comparator.compare(C5399wD.OooO0Oo(jOooOO0o), C5399wD.OooO0Oo(jOooOO0o2)) > 0) {
                jOooOO0o = jOooOO0o2;
            }
        }
        return jOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    @InterfaceC4629ooOoO0
    public static final MD oooo00o(short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "$this$elementAtOrNull");
        return o00Ooo0o(sArr, i);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static /* synthetic */ void o00Oo0o0(int[] iArr) {
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static /* synthetic */ void o00Oo0oO(byte[] bArr) {
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static /* synthetic */ void o00OoO00(short[] sArr) {
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static /* synthetic */ void o00OoO0o(int[] iArr) {
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static /* synthetic */ void o00OoOO0(byte[] bArr) {
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static /* synthetic */ void o00OoOOO(long[] jArr) {
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static /* synthetic */ void o00OoOo0(short[] sArr) {
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4004oOooooOO
    public static /* synthetic */ void o0oOO(long[] jArr) {
    }
}
