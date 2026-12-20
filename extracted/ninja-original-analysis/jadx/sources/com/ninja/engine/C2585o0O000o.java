package com.ninja.engine;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o0O000o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\n_Arrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,24423:1\n12524#1,2:24424\n12534#1,2:24426\n1282#1,2:24428\n1290#1,2:24430\n1298#1,2:24432\n1306#1,2:24434\n1314#1,2:24436\n1322#1,2:24438\n1330#1,2:24440\n1338#1,2:24442\n1346#1,2:24444\n2298#1,5:24446\n2311#1,5:24451\n2324#1,5:24456\n2337#1,5:24461\n2350#1,5:24466\n2363#1,5:24471\n2376#1,5:24476\n2389#1,5:24481\n2402#1,5:24486\n4307#1,2:24492\n4317#1,2:24494\n4327#1,2:24496\n4337#1,2:24498\n4347#1,2:24500\n4357#1,2:24502\n4367#1,2:24504\n4377#1,2:24506\n4387#1,2:24508\n3974#1:24510\n13374#1,2:24511\n3975#1,2:24513\n13376#1:24515\n3977#1:24516\n3988#1:24517\n13384#1,2:24518\n3989#1,2:24520\n13386#1:24522\n3991#1:24523\n4002#1:24524\n13394#1,2:24525\n4003#1,2:24527\n13396#1:24529\n4005#1:24530\n4016#1:24531\n13404#1,2:24532\n4017#1,2:24534\n13406#1:24536\n4019#1:24537\n4030#1:24538\n13414#1,2:24539\n4031#1,2:24541\n13416#1:24543\n4033#1:24544\n4044#1:24545\n13424#1,2:24546\n4045#1,2:24548\n13426#1:24550\n4047#1:24551\n4058#1:24552\n13434#1,2:24553\n4059#1,2:24555\n13436#1:24557\n4061#1:24558\n4072#1:24559\n13444#1,2:24560\n4073#1,2:24562\n13446#1:24564\n4075#1:24565\n4086#1:24566\n13454#1,2:24567\n4087#1,2:24569\n13456#1:24571\n4089#1:24572\n13374#1,3:24573\n13384#1,3:24576\n13394#1,3:24579\n13404#1,3:24582\n13414#1,3:24585\n13424#1,3:24588\n13434#1,3:24591\n13444#1,3:24594\n13454#1,3:24597\n4107#1,2:24600\n4217#1,2:24602\n4227#1,2:24604\n4237#1,2:24606\n4247#1,2:24608\n4257#1,2:24610\n4267#1,2:24612\n4277#1,2:24614\n4287#1,2:24616\n4297#1,2:24618\n9088#1,4:24620\n9103#1,4:24624\n9118#1,4:24628\n9133#1,4:24632\n9148#1,4:24636\n9163#1,4:24640\n9178#1,4:24644\n9193#1,4:24648\n9208#1,4:24652\n8801#1,4:24656\n8817#1,4:24660\n8833#1,4:24664\n8849#1,4:24668\n8865#1,4:24672\n8881#1,4:24676\n8897#1,4:24680\n8913#1,4:24684\n8929#1,4:24688\n8945#1,4:24692\n8961#1,4:24696\n8977#1,4:24700\n8993#1,4:24704\n9009#1,4:24708\n9025#1,4:24712\n9041#1,4:24716\n9057#1,4:24720\n9073#1,4:24724\n9376#1,4:24728\n10394#1,5:24732\n10405#1,5:24737\n10416#1,5:24742\n10427#1,5:24747\n10438#1,5:24752\n10449#1,5:24757\n10460#1,5:24762\n10471#1,5:24767\n10482#1,5:24772\n10497#1,5:24777\n10738#1,3:24782\n10741#1,3:24792\n10755#1,3:24795\n10758#1,3:24805\n10772#1,3:24808\n10775#1,3:24818\n10789#1,3:24821\n10792#1,3:24831\n10806#1,3:24834\n10809#1,3:24844\n10823#1,3:24847\n10826#1,3:24857\n10840#1,3:24860\n10843#1,3:24870\n10857#1,3:24873\n10860#1,3:24883\n10874#1,3:24886\n10877#1,3:24896\n10892#1,3:24899\n10895#1,3:24909\n10910#1,3:24912\n10913#1,3:24922\n10928#1,3:24925\n10931#1,3:24935\n10946#1,3:24938\n10949#1,3:24948\n10964#1,3:24951\n10967#1,3:24961\n10982#1,3:24964\n10985#1,3:24974\n11000#1,3:24977\n11003#1,3:24987\n11018#1,3:24990\n11021#1,3:25000\n11036#1,3:25003\n11039#1,3:25013\n11400#1,3:25142\n11410#1,3:25145\n11420#1,3:25148\n11430#1,3:25151\n11440#1,3:25154\n11450#1,3:25157\n11460#1,3:25160\n11470#1,3:25163\n11480#1,3:25166\n11266#1,4:25169\n11279#1,4:25173\n11292#1,4:25177\n11305#1,4:25181\n11318#1,4:25185\n11331#1,4:25189\n11344#1,4:25193\n11357#1,4:25197\n11370#1,4:25201\n11255#1:25205\n13374#1,2:25206\n13376#1:25209\n11256#1:25210\n13374#1,3:25211\n11391#1:25214\n13309#1:25215\n13310#1:25217\n11392#1:25218\n13309#1,2:25219\n13374#1,3:25221\n13384#1,3:25224\n13394#1,3:25227\n13404#1,3:25230\n13414#1,3:25233\n13424#1,3:25236\n13434#1,3:25239\n13444#1,3:25242\n13454#1,3:25245\n20623#1,2:25248\n20625#1,6:25251\n20839#1,2:25257\n20841#1,6:25260\n23035#1,6:25266\n23051#1,6:25272\n23067#1,6:25278\n23083#1,6:25284\n23099#1,6:25290\n23115#1,6:25296\n23131#1,6:25302\n23147#1,6:25308\n23163#1,6:25314\n23269#1,8:25320\n23287#1,8:25328\n23305#1,8:25336\n23323#1,8:25344\n23341#1,8:25352\n23359#1,8:25360\n23377#1,8:25368\n23395#1,8:25376\n23413#1,8:25384\n23511#1,6:25392\n23527#1,6:25398\n23543#1,6:25404\n23559#1,6:25410\n23575#1,6:25416\n23591#1,6:25422\n23607#1,6:25428\n23623#1,6:25434\n1#2:24491\n1#2:25208\n1#2:25216\n1#2:25250\n1#2:25259\n372#3,7:24785\n372#3,7:24798\n372#3,7:24811\n372#3,7:24824\n372#3,7:24837\n372#3,7:24850\n372#3,7:24863\n372#3,7:24876\n372#3,7:24889\n372#3,7:24902\n372#3,7:24915\n372#3,7:24928\n372#3,7:24941\n372#3,7:24954\n372#3,7:24967\n372#3,7:24980\n372#3,7:24993\n372#3,7:25006\n372#3,7:25016\n372#3,7:25023\n372#3,7:25030\n372#3,7:25037\n372#3,7:25044\n372#3,7:25051\n372#3,7:25058\n372#3,7:25065\n372#3,7:25072\n372#3,7:25079\n372#3,7:25086\n372#3,7:25093\n372#3,7:25100\n372#3,7:25107\n372#3,7:25114\n372#3,7:25121\n372#3,7:25128\n372#3,7:25135\n*S KotlinDebug\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n556#1:24424,2\n565#1:24426,2\n832#1:24428,2\n842#1:24430,2\n852#1:24432,2\n862#1:24434,2\n872#1:24436,2\n882#1:24438,2\n892#1:24440,2\n902#1:24442,2\n912#1:24444,2\n922#1:24446,5\n932#1:24451,5\n942#1:24456,5\n952#1:24461,5\n962#1:24466,5\n972#1:24471,5\n982#1:24476,5\n992#1:24481,5\n1002#1:24486,5\n3792#1:24492,2\n3801#1:24494,2\n3810#1:24496,2\n3819#1:24498,2\n3828#1:24500,2\n3837#1:24502,2\n3846#1:24504,2\n3855#1:24506,2\n3864#1:24508,2\n3875#1:24510\n3875#1:24511,2\n3875#1:24513,2\n3875#1:24515\n3875#1:24516\n3886#1:24517\n3886#1:24518,2\n3886#1:24520,2\n3886#1:24522\n3886#1:24523\n3897#1:24524\n3897#1:24525,2\n3897#1:24527,2\n3897#1:24529\n3897#1:24530\n3908#1:24531\n3908#1:24532,2\n3908#1:24534,2\n3908#1:24536\n3908#1:24537\n3919#1:24538\n3919#1:24539,2\n3919#1:24541,2\n3919#1:24543\n3919#1:24544\n3930#1:24545\n3930#1:24546,2\n3930#1:24548,2\n3930#1:24550\n3930#1:24551\n3941#1:24552\n3941#1:24553,2\n3941#1:24555,2\n3941#1:24557\n3941#1:24558\n3952#1:24559\n3952#1:24560,2\n3952#1:24562,2\n3952#1:24564\n3952#1:24565\n3963#1:24566\n3963#1:24567,2\n3963#1:24569,2\n3963#1:24571\n3963#1:24572\n3974#1:24573,3\n3988#1:24576,3\n4002#1:24579,3\n4016#1:24582,3\n4030#1:24585,3\n4044#1:24588,3\n4058#1:24591,3\n4072#1:24594,3\n4086#1:24597,3\n4098#1:24600,2\n4117#1:24602,2\n4126#1:24604,2\n4135#1:24606,2\n4144#1:24608,2\n4153#1:24610,2\n4162#1:24612,2\n4171#1:24614,2\n4180#1:24616,2\n4189#1:24618,2\n8407#1:24620,4\n8422#1:24624,4\n8437#1:24628,4\n8452#1:24632,4\n8467#1:24636,4\n8482#1:24640,4\n8497#1:24644,4\n8512#1:24648,4\n8527#1:24652,4\n8542#1:24656,4\n8557#1:24660,4\n8572#1:24664,4\n8587#1:24668,4\n8602#1:24672,4\n8617#1:24676,4\n8632#1:24680,4\n8647#1:24684,4\n8662#1:24688,4\n8676#1:24692,4\n8690#1:24696,4\n8704#1:24700,4\n8718#1:24704,4\n8732#1:24708,4\n8746#1:24712,4\n8760#1:24716,4\n8774#1:24720,4\n8788#1:24724,4\n9227#1:24728,4\n9972#1:24732,5\n9981#1:24737,5\n9990#1:24742,5\n9999#1:24747,5\n10008#1:24752,5\n10017#1:24757,5\n10026#1:24762,5\n10035#1:24767,5\n10044#1:24772,5\n10057#1:24777,5\n10513#1:24782,3\n10513#1:24792,3\n10525#1:24795,3\n10525#1:24805,3\n10537#1:24808,3\n10537#1:24818,3\n10549#1:24821,3\n10549#1:24831,3\n10561#1:24834,3\n10561#1:24844,3\n10573#1:24847,3\n10573#1:24857,3\n10585#1:24860,3\n10585#1:24870,3\n10597#1:24873,3\n10597#1:24883,3\n10609#1:24886,3\n10609#1:24896,3\n10622#1:24899,3\n10622#1:24909,3\n10635#1:24912,3\n10635#1:24922,3\n10648#1:24925,3\n10648#1:24935,3\n10661#1:24938,3\n10661#1:24948,3\n10674#1:24951,3\n10674#1:24961,3\n10687#1:24964,3\n10687#1:24974,3\n10700#1:24977,3\n10700#1:24987,3\n10713#1:24990,3\n10713#1:25000,3\n10726#1:25003,3\n10726#1:25013,3\n11065#1:25142,3\n11075#1:25145,3\n11085#1:25148,3\n11095#1:25151,3\n11105#1:25154,3\n11115#1:25157,3\n11125#1:25160,3\n11135#1:25163,3\n11145#1:25166,3\n11155#1:25169,4\n11165#1:25173,4\n11175#1:25177,4\n11185#1:25181,4\n11195#1:25185,4\n11205#1:25189,4\n11215#1:25193,4\n11225#1:25197,4\n11235#1:25201,4\n11245#1:25205\n11245#1:25206,2\n11245#1:25209\n11245#1:25210\n11255#1:25211,3\n11383#1:25214\n11383#1:25215\n11383#1:25217\n11383#1:25218\n11391#1:25219,2\n18891#1:25221,3\n18903#1:25224,3\n18915#1:25227,3\n18927#1:25230,3\n18939#1:25233,3\n18951#1:25236,3\n18963#1:25239,3\n18975#1:25242,3\n18987#1:25245,3\n21455#1:25248,2\n21455#1:25251,6\n21617#1:25257,2\n21617#1:25260,6\n22944#1:25266,6\n22954#1:25272,6\n22964#1:25278,6\n22974#1:25284,6\n22984#1:25290,6\n22994#1:25296,6\n23004#1:25302,6\n23014#1:25308,6\n23024#1:25314,6\n23178#1:25320,8\n23188#1:25328,8\n23198#1:25336,8\n23208#1:25344,8\n23218#1:25352,8\n23228#1:25360,8\n23238#1:25368,8\n23248#1:25376,8\n23258#1:25384,8\n23430#1:25392,6\n23440#1:25398,6\n23450#1:25404,6\n23460#1:25410,6\n23470#1:25416,6\n23480#1:25422,6\n23490#1:25428,6\n23500#1:25434,6\n11245#1:25208\n11383#1:25216\n21455#1:25250\n21617#1:25259\n10513#1:24785,7\n10525#1:24798,7\n10537#1:24811,7\n10549#1:24824,7\n10561#1:24837,7\n10573#1:24850,7\n10585#1:24863,7\n10597#1:24876,7\n10609#1:24889,7\n10622#1:24902,7\n10635#1:24915,7\n10648#1:24928,7\n10661#1:24941,7\n10674#1:24954,7\n10687#1:24967,7\n10700#1:24980,7\n10713#1:24993,7\n10726#1:25006,7\n10740#1:25016,7\n10757#1:25023,7\n10774#1:25030,7\n10791#1:25037,7\n10808#1:25044,7\n10825#1:25051,7\n10842#1:25058,7\n10859#1:25065,7\n10876#1:25072,7\n10894#1:25079,7\n10912#1:25086,7\n10930#1:25093,7\n10948#1:25100,7\n10966#1:25107,7\n10984#1:25114,7\n11002#1:25121,7\n11020#1:25128,7\n11038#1:25135,7\n*E\n"})
public class C2585o0O000o extends C2602o0O000o0 {

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooO */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24030#2:71\n*E\n"})
    public static final class OooO implements Iterable<Character>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ char[] OooOOoo;

        public OooO(char[] cArr) {
            this.OooOOoo = cArr;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<Character> iterator() {
            return C2567o00ooo00.OooO0OO(this.OooOOoo);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooO00o */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n23966#2:71\n*E\n"})
    public static final class OooO00o<T> implements Iterable<T>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ Object[] OooOOoo;

        public OooO00o(Object[] objArr) {
            this.OooOOoo = objArr;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return C2564o00ooOoo.OooO00o(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n23974#2:71\n*E\n"})
    public static final class OooO0O0 implements Iterable<Byte>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ byte[] OooOOoo;

        public OooO0O0(byte[] bArr) {
            this.OooOOoo = bArr;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<Byte> iterator() {
            return C2567o00ooo00.OooO0O0(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooO0OO */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n23982#2:71\n*E\n"})
    public static final class OooO0OO implements Iterable<Short>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ short[] OooOOoo;

        public OooO0OO(short[] sArr) {
            this.OooOOoo = sArr;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<Short> iterator() {
            return C2567o00ooo00.OooO0oo(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n23990#2:71\n*E\n"})
    public static final class C2586OooO0Oo implements Iterable<Integer>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ int[] OooOOoo;

        public C2586OooO0Oo(int[] iArr) {
            this.OooOOoo = iArr;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<Integer> iterator() {
            return C2567o00ooo00.OooO0o(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooO0o */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24006#2:71\n*E\n"})
    public static final class OooO0o implements Iterable<Float>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ float[] OooOOoo;

        public OooO0o(float[] fArr) {
            this.OooOOoo = fArr;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<Float> iterator() {
            return C2567o00ooo00.OooO0o0(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n23998#2:71\n*E\n"})
    public static final class C2587OooO0o0 implements Iterable<Long>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ long[] OooOOoo;

        public C2587OooO0o0(long[] jArr) {
            this.OooOOoo = jArr;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<Long> iterator() {
            return C2567o00ooo00.OooO0oO(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24014#2:71\n*E\n"})
    public static final class C2588OooO0oO implements Iterable<Double>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ double[] OooOOoo;

        public C2588OooO0oO(double[] dArr) {
            this.OooOOoo = dArr;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<Double> iterator() {
            return C2567o00ooo00.OooO0Oo(this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n24022#2:71\n*E\n"})
    public static final class C2589OooO0oo implements Iterable<Boolean>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ boolean[] OooOOoo;

        public C2589OooO0oo(boolean[] zArr) {
            this.OooOOoo = zArr;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<Boolean> iterator() {
            return C2567o00ooo00.OooO00o(this.OooOOoo);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOO0 */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n24040#2:681\n*E\n"})
    public static final class OooOO0<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ Object[] OooO00o;

        public OooOO0(Object[] objArr) {
            this.OooO00o = objArr;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return C2564o00ooOoo.OooO00o(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOO0O */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n24050#2:681\n*E\n"})
    public static final class OooOO0O implements InterfaceC1367bq<Byte> {
        public final /* synthetic */ byte[] OooO00o;

        public OooOO0O(byte[] bArr) {
            this.OooO00o = bArr;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Byte> iterator() {
            return C2567o00ooo00.OooO0O0(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n24060#2:681\n*E\n"})
    public static final class C2590OooOO0o implements InterfaceC1367bq<Short> {
        public final /* synthetic */ short[] OooO00o;

        public C2590OooOO0o(short[] sArr) {
            this.OooO00o = sArr;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Short> iterator() {
            return C2567o00ooo00.OooO0oo(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOOO */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n24080#2:681\n*E\n"})
    public static final class OooOOO implements InterfaceC1367bq<Long> {
        public final /* synthetic */ long[] OooO00o;

        public OooOOO(long[] jArr) {
            this.OooO00o = jArr;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Long> iterator() {
            return C2567o00ooo00.OooO0oO(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOOO0 */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n24070#2:681\n*E\n"})
    public static final class OooOOO0 implements InterfaceC1367bq<Integer> {
        public final /* synthetic */ int[] OooO00o;

        public OooOOO0(int[] iArr) {
            this.OooO00o = iArr;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Integer> iterator() {
            return C2567o00ooo00.OooO0o(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOOOO */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n24090#2:681\n*E\n"})
    public static final class OooOOOO implements InterfaceC1367bq<Float> {
        public final /* synthetic */ float[] OooO00o;

        public OooOOOO(float[] fArr) {
            this.OooO00o = fArr;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Float> iterator() {
            return C2567o00ooo00.OooO0o0(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOOOo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n24100#2:681\n*E\n"})
    public static final class C2591OooOOOo implements InterfaceC1367bq<Double> {
        public final /* synthetic */ double[] OooO00o;

        public C2591OooOOOo(double[] dArr) {
            this.OooO00o = dArr;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Double> iterator() {
            return C2567o00ooo00.OooO0Oo(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOOo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n24120#2:681\n*E\n"})
    public static final class C2592OooOOo implements InterfaceC1367bq<Character> {
        public final /* synthetic */ char[] OooO00o;

        public C2592OooOOo(char[] cArr) {
            this.OooO00o = cArr;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Character> iterator() {
            return C2567o00ooo00.OooO0OO(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOOo0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,680:1\n24110#2:681\n*E\n"})
    public static final class C2593OooOOo0 implements InterfaceC1367bq<Boolean> {
        public final /* synthetic */ boolean[] OooO00o;

        public C2593OooOOo0(boolean[] zArr) {
            this.OooO00o = zArr;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Boolean> iterator() {
            return C2567o00ooo00.OooO00o(this.OooO00o);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOOoo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\n_Arrays.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt$groupingBy$1\n*L\n1#1,24423:1\n*E\n"})
    public static final class C2594OooOOoo<K, T> implements InterfaceC4380oo0ooOOO<T, K> {
        public final /* synthetic */ T[] OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<T, K> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C2594OooOOoo(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
            this.OooO00o = tArr;
            this.OooO0O0 = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.InterfaceC4380oo0ooOOO
        public K OooO00o(T t) {
            return this.OooO0O0.OooOoO(t);
        }

        @Override // com.ninja.engine.InterfaceC4380oo0ooOOO
        @InterfaceC1993ka
        public Iterator<T> OooO0O0() {
            return C2564o00ooOoo.OooO00o(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOo */
    public static final class OooOo extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends Long>> {
        public final /* synthetic */ long[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo(long[] jArr) {
            super(0);
            this.OooOo00 = jArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<Long> OooOO0O() {
            return C2567o00ooo00.OooO0oO(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOo0, reason: case insensitive filesystem */
    public static final class C2595OooOo0 extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends Byte>> {
        public final /* synthetic */ byte[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2595OooOo0(byte[] bArr) {
            super(0);
            this.OooOo00 = bArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<Byte> OooOO0O() {
            return C2567o00ooo00.OooO0O0(this.OooOo00);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOo00 */
    public static final class OooOo00<T> extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends T>> {
        public final /* synthetic */ T[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOo00(T[] tArr) {
            super(0);
            this.OooOo00 = tArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> OooOO0O() {
            return C2564o00ooOoo.OooO00o(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOo0O, reason: case insensitive filesystem */
    public static final class C2596OooOo0O extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends Short>> {
        public final /* synthetic */ short[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2596OooOo0O(short[] sArr) {
            super(0);
            this.OooOo00 = sArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<Short> OooOO0O() {
            return C2567o00ooo00.OooO0oo(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOo0o, reason: case insensitive filesystem */
    public static final class C2597OooOo0o extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends Integer>> {
        public final /* synthetic */ int[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2597OooOo0o(int[] iArr) {
            super(0);
            this.OooOo00 = iArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<Integer> OooOO0O() {
            return C2567o00ooo00.OooO0o(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOoO, reason: case insensitive filesystem */
    public static final class C2598OooOoO extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends Double>> {
        public final /* synthetic */ double[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2598OooOoO(double[] dArr) {
            super(0);
            this.OooOo00 = dArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<Double> OooOO0O() {
            return C2567o00ooo00.OooO0Oo(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOoO0, reason: case insensitive filesystem */
    public static final class C2599OooOoO0 extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends Float>> {
        public final /* synthetic */ float[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2599OooOoO0(float[] fArr) {
            super(0);
            this.OooOo00 = fArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<Float> OooOO0O() {
            return C2567o00ooo00.OooO0o0(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOoOO, reason: case insensitive filesystem */
    public static final class C2600OooOoOO extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends Boolean>> {
        public final /* synthetic */ boolean[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2600OooOoOO(boolean[] zArr) {
            super(0);
            this.OooOo00 = zArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<Boolean> OooOO0O() {
            return C2567o00ooo00.OooO00o(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O000o$OooOoo0, reason: case insensitive filesystem */
    public static final class C2601OooOoo0 extends O000OO0O implements InterfaceC4236oo0OO00o<Iterator<? extends Character>> {
        public final /* synthetic */ char[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2601OooOoo0(char[] cArr) {
            super(0);
            this.OooOo00 = cArr;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<Character> OooOO0O() {
            return C2567o00ooo00.OooO0OO(this.OooOo00);
        }
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, List<Character>>> M o(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (char c : cArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(c));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, Boolean> o0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(zArr.length), 16));
        for (boolean z : zArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)), Boolean.valueOf(z));
        }
        return linkedHashMap;
    }

    public static final boolean o00o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean o00o0o(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (double d : dArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o00o0o0O(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (byte b : bArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o00o0o0o(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (char c : cArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o00o0oO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i : iArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o00o0oO0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (float f : fArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o00o0oOO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (long j : jArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean o00o0oOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : tArr) {
            if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o00o0oo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (boolean z : zArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o00o0oo0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (short s : sArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static boolean o00o0ooo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return !(bArr.length == 0);
    }

    public static final boolean o00oO0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean o00oO000(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (char c : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean o00oO00O(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return !(dArr.length == 0);
    }

    public static final boolean o00oO00o(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean o00oO0O0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return !(iArr.length == 0);
    }

    public static final boolean o00oOO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final <T> boolean o00oOOO0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return !(tArr.length == 0);
    }

    public static final <T> boolean o00oOOOO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean o00oOOOo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return !(sArr.length == 0);
    }

    public static final boolean o00oOOo0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean o00oOOoO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return !(zArr.length == 0);
    }

    public static final boolean o00oOo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return !(fArr.length == 0);
    }

    public static final boolean o00oOo00(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (boolean z : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1993ka
    public static final Iterable<Character> o00oOo0O(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr.length == 0 ? C3114o0oooOoO.Oooo00o() : new OooO(cArr);
    }

    @InterfaceC1993ka
    public static final Iterable<Double> o00oOo0o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr.length == 0 ? C3114o0oooOoO.Oooo00o() : new C2588OooO0oO(dArr);
    }

    @InterfaceC1993ka
    public static final Iterable<Integer> o00oOoO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr.length == 0 ? C3114o0oooOoO.Oooo00o() : new C2586OooO0Oo(iArr);
    }

    @InterfaceC1993ka
    public static final Iterable<Float> o00oOoO0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr.length == 0 ? C3114o0oooOoO.Oooo00o() : new OooO0o(fArr);
    }

    @InterfaceC1993ka
    public static final Iterable<Long> o00oOoOO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr.length == 0 ? C3114o0oooOoO.Oooo00o() : new C2587OooO0o0(jArr);
    }

    @InterfaceC1993ka
    public static <T> Iterable<T> o00oOoOo(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr.length == 0 ? C3114o0oooOoO.Oooo00o() : new OooO00o(tArr);
    }

    @InterfaceC1993ka
    public static final Iterable<Short> o00oOoo0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr.length == 0 ? C3114o0oooOoO.Oooo00o() : new OooO0OO(sArr);
    }

    @InterfaceC1993ka
    public static final Iterable<Byte> o00oOooO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr.length == 0 ? C3114o0oooOoO.Oooo00o() : new OooO0O0(bArr);
    }

    @InterfaceC1993ka
    public static final Iterable<Boolean> o00oOooo(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr.length == 0 ? C3114o0oooOoO.Oooo00o() : new C2589OooO0oo(zArr);
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00oo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(cArr.length), 16));
        for (char c : cArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<Character> o00oo0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr.length == 0 ? C1775hq.OooO0oO() : new C2592OooOOo(cArr);
    }

    public static final boolean o00oo000(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return !(cArr.length == 0);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<Byte> o00oo00O(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr.length == 0 ? C1775hq.OooO0oO() : new OooOO0O(bArr);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<Integer> o00oo0O(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr.length == 0 ? C1775hq.OooO0oO() : new OooOOO0(iArr);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<Float> o00oo0O0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr.length == 0 ? C1775hq.OooO0oO() : new OooOOOO(fArr);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<Double> o00oo0OO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr.length == 0 ? C1775hq.OooO0oO() : new C2591OooOOOo(dArr);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<Long> o00oo0Oo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr.length == 0 ? C1775hq.OooO0oO() : new OooOOO(jArr);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<Short> o00oo0o(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr.length == 0 ? C1775hq.OooO0oO() : new C2590OooOO0o(sArr);
    }

    @InterfaceC1993ka
    public static <T> InterfaceC1367bq<T> o00oo0o0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr.length == 0 ? C1775hq.OooO0oO() : new OooOO0(tArr);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<Boolean> o00oo0oO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr.length == 0 ? C1775hq.OooO0oO() : new C2593OooOOo0(zArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T, K, V> Map<K, V> o00ooO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(tArr.length), 16));
        for (android.R.bool boolVar : tArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(boolVar);
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooO0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(fArr.length), 16));
        for (float f : fArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooO00(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(dArr.length), 16));
        for (double d : dArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooO0O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(iArr.length), 16));
        for (int i : iArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooO0o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(jArr.length), 16));
        for (long j : jArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooOO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(zArr.length), 16));
        for (boolean z : zArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooOO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(sArr.length), 16));
        for (short s : sArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, Byte> o00ooOOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(bArr.length), 16));
        for (byte b : bArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)), Byte.valueOf(b));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, Character> o00ooOo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(cArr.length), 16));
        for (char c : cArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)), Character.valueOf(c));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooOo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(bArr.length), 16));
        for (byte b : bArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)), interfaceC4234oo0OO01.OooOoO(Byte.valueOf(b)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooOoO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(cArr.length), 16));
        for (char c : cArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)), interfaceC4234oo0OO01.OooOoO(Character.valueOf(c)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, Double> o00ooOoo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(dArr.length), 16));
        for (double d : dArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)), Double.valueOf(d));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, Float> o00ooo0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(fArr.length), 16));
        for (float f : fArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)), Float.valueOf(f));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooo00(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(dArr.length), 16));
        for (double d : dArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)), interfaceC4234oo0OO01.OooOoO(Double.valueOf(d)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooo0O(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(fArr.length), 16));
        for (float f : fArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)), interfaceC4234oo0OO01.OooOoO(Float.valueOf(f)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, Integer> o00ooo0o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(iArr.length), 16));
        for (int i : iArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)), Integer.valueOf(i));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00oooO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(iArr.length), 16));
        for (int i : iArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)), interfaceC4234oo0OO01.OooOoO(Integer.valueOf(i)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, Long> o00oooOO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(jArr.length), 16));
        for (long j : jArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)), Long.valueOf(j));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00oooOo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(jArr.length), 16));
        for (long j : jArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)), interfaceC4234oo0OO01.OooOoO(Long.valueOf(j)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <T, K, V> Map<K, V> o00oooo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(tArr.length), 16));
        for (T t : tArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO01.OooOoO(t));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <T, K> Map<K, T> o00oooo0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(tArr.length), 16));
        for (T t : tArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(t), t);
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, Short> o00ooooO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(sArr.length), 16));
        for (short s : sArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)), Short.valueOf(s));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o00ooooo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(sArr.length), 16));
        for (short s : sArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)), interfaceC4234oo0OO01.OooOoO(Short.valueOf(s)));
        }
        return linkedHashMap;
    }

    @InterfaceC4629ooOoO0
    public static final char o0O(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr[4];
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (long j : jArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)), interfaceC4234oo0OO01.OooOoO(Long.valueOf(j)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, ? super Character>> M o0O000(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (char c : cArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)), Character.valueOf(c));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o0O00000(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(zArr.length), 16));
        for (boolean z : zArr) {
            linkedHashMap.put(interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)), interfaceC4234oo0OO01.OooOoO(Boolean.valueOf(z)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, ? super Byte>> M o0O0000O(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (byte b : bArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)), Byte.valueOf(b));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O0000o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (byte b : bArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)), interfaceC4234oo0OO01.OooOoO(Byte.valueOf(b)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O000O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (char c : cArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)), interfaceC4234oo0OO01.OooOoO(Character.valueOf(c)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O000Oo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (double d : dArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)), interfaceC4234oo0OO01.OooOoO(Double.valueOf(d)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, ? super Integer>> M o0O000o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (int i : iArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)), Integer.valueOf(i));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O000o0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (float f : fArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)), interfaceC4234oo0OO01.OooOoO(Float.valueOf(f)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, ? super Long>> M o0O000oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (long j : jArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)), Long.valueOf(j));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (short s : sArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)), interfaceC4234oo0OO01.OooOoO(Short.valueOf(s)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <T, K, M extends Map<? super K, ? super T>> M o0O00O0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (T t : tArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(t), t);
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, ? super Short>> M o0O00O0o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (short s : sArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)), Short.valueOf(s));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, ? super Boolean>> M o0O00OO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (boolean z : zArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)), Boolean.valueOf(z));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00OOO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (boolean z : zArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)), interfaceC4234oo0OO01.OooOoO(Boolean.valueOf(z)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00Oo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (byte b : bArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00OoO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (double d : dArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00Ooo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (float f : fArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (short s : sArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00o00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (int i : iArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00o0O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (long j : jArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, ? super V>> M o0O00o0o(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (T t : tArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O00oO0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (boolean z : zArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V> Map<Byte, V> o0O0O0O(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(bArr.length), 16));
        for (byte b : bArr) {
            linkedHashMap.put(Byte.valueOf(b), interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V> Map<Float, V> o0O0O0Oo(float[] fArr, InterfaceC4234oo0OO00<? super Float, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(fArr.length), 16));
        for (float f : fArr) {
            linkedHashMap.put(Float.valueOf(f), interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V> Map<Long, V> o0O0O0o(long[] jArr, InterfaceC4234oo0OO00<? super Long, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(jArr.length), 16));
        for (long j : jArr) {
            linkedHashMap.put(Long.valueOf(j), interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V> Map<Integer, V> o0O0O0o0(int[] iArr, InterfaceC4234oo0OO00<? super Integer, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(iArr.length), 16));
        for (int i : iArr) {
            linkedHashMap.put(Integer.valueOf(i), interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o0O0O0oO(@InterfaceC1993ka K[] kArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(kArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(kArr.length), 16));
        for (K k : kArr) {
            linkedHashMap.put(k, interfaceC4234oo0OO00.OooOoO(k));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V> Map<Short, V> o0O0O0oo(short[] sArr, InterfaceC4234oo0OO00<? super Short, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(sArr.length), 16));
        for (short s : sArr) {
            linkedHashMap.put(Short.valueOf(s), interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)));
        }
        return linkedHashMap;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super Double, ? super V>> M o0O0OO(double[] dArr, M m, InterfaceC4234oo0OO00<? super Double, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (double d : dArr) {
            m.put(Double.valueOf(d), interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super Byte, ? super V>> M o0O0OO0(byte[] bArr, M m, InterfaceC4234oo0OO00<? super Byte, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (byte b : bArr) {
            m.put(Byte.valueOf(b), interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super Character, ? super V>> M o0O0OO0O(char[] cArr, M m, InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (char c : cArr) {
            m.put(Character.valueOf(c), interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super Integer, ? super V>> M o0O0OOO(int[] iArr, M m, InterfaceC4234oo0OO00<? super Integer, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (int i : iArr) {
            m.put(Integer.valueOf(i), interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super Float, ? super V>> M o0O0OOO0(float[] fArr, M m, InterfaceC4234oo0OO00<? super Float, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (float f : fArr) {
            m.put(Float.valueOf(f), interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super Long, ? super V>> M o0O0OOOo(long[] jArr, M m, InterfaceC4234oo0OO00<? super Long, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (long j : jArr) {
            m.put(Long.valueOf(j), interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0O0OOo(@InterfaceC1993ka K[] kArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super K, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(kArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (K k : kArr) {
            m.put(k, interfaceC4234oo0OO00.OooOoO(k));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super Short, ? super V>> M o0O0OOoO(short[] sArr, M m, InterfaceC4234oo0OO00<? super Short, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (short s : sArr) {
            m.put(Short.valueOf(s), interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V, M extends Map<? super Boolean, ? super V>> M o0O0OOoo(boolean[] zArr, M m, InterfaceC4234oo0OO00<? super Boolean, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        for (boolean z : zArr) {
            m.put(Boolean.valueOf(z), interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)));
        }
        return m;
    }

    public static final double o0O0Oo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        double d = 0.0d;
        int i = 0;
        for (long j : jArr) {
            d += j;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / ((double) i);
    }

    public static final double o0O0Oo0(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        double d = 0.0d;
        int i = 0;
        for (double d2 : dArr) {
            d += d2;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / ((double) i);
    }

    public static final double o0O0Oo0O(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        double d = 0.0d;
        int i = 0;
        for (float f : fArr) {
            d += (double) f;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / ((double) i);
    }

    public static final double o0O0Oo0o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        double d = 0.0d;
        int i = 0;
        for (int i2 : iArr) {
            d += (double) i2;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfFloat")
    public static final double o0O0OoO(@InterfaceC1993ka Float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        double dFloatValue = 0.0d;
        int i = 0;
        for (Float f : fArr) {
            dFloatValue += (double) f.floatValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfByte")
    public static final double o0O0OoO0(@InterfaceC1993ka Byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        double dByteValue = 0.0d;
        int i = 0;
        for (Byte b : bArr) {
            dByteValue += (double) b.byteValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dByteValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfInt")
    public static final double o0O0OoOo(@InterfaceC1993ka Integer[] numArr) {
        C4897ooooo0.OooOOOo(numArr, "<this>");
        double dIntValue = 0.0d;
        int i = 0;
        for (Integer num : numArr) {
            dIntValue += (double) num.intValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dIntValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfShort")
    public static final double o0O0Ooo(@InterfaceC1993ka Short[] shArr) {
        C4897ooooo0.OooOOOo(shArr, "<this>");
        double dShortValue = 0.0d;
        int i = 0;
        for (Short sh : shArr) {
            dShortValue += (double) sh.shortValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dShortValue / ((double) i);
    }

    @InterfaceC4821oooOooO0(name = "averageOfLong")
    public static final double o0O0Ooo0(@InterfaceC1993ka Long[] lArr) {
        C4897ooooo0.OooOOOo(lArr, "<this>");
        double dLongValue = 0.0d;
        int i = 0;
        for (Long l : lArr) {
            dLongValue += l.longValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dLongValue / ((double) i);
    }

    @InterfaceC4629ooOoO0
    public static final byte o0O0OooO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr[0];
    }

    public static final double o0O0Oooo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        double d = 0.0d;
        int i = 0;
        for (short s : sArr) {
            d += (double) s;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / ((double) i);
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, V> o0O0o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(bArr.length), 16));
        for (byte b : bArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
            linkedHashMap.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return linkedHashMap;
    }

    @InterfaceC4629ooOoO0
    public static final long o0O0o0(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr[0];
    }

    @InterfaceC4629ooOoO0
    public static final double o0O0o00(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr[0];
    }

    @InterfaceC4629ooOoO0
    public static final char o0O0o000(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr[0];
    }

    @InterfaceC4629ooOoO0
    public static final float o0O0o00O(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr[0];
    }

    @InterfaceC4629ooOoO0
    public static final int o0O0o00o(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr[0];
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o0O0o0O(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr[0];
    }

    @InterfaceC4629ooOoO0
    public static final short o0O0o0OO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr[0];
    }

    @InterfaceC4629ooOoO0
    public static final boolean o0O0o0Oo(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr[0];
    }

    @InterfaceC4629ooOoO0
    public static final char o0O0o0o(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr[1];
    }

    @InterfaceC4629ooOoO0
    public static final byte o0O0o0o0(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr[1];
    }

    @InterfaceC4629ooOoO0
    public static final float o0O0o0oO(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr[1];
    }

    @InterfaceC4629ooOoO0
    public static final int o0O0o0oo(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr[1];
    }

    @InterfaceC4629ooOoO0
    public static final char o0O0oO(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr[2];
    }

    @InterfaceC4629ooOoO0
    public static final short o0O0oO0(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr[1];
    }

    @InterfaceC4629ooOoO0
    public static final boolean o0O0oO0O(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr[1];
    }

    @InterfaceC4629ooOoO0
    public static final byte o0O0oO0o(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr[2];
    }

    @InterfaceC4629ooOoO0
    public static final float o0O0oOO(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr[2];
    }

    @InterfaceC4629ooOoO0
    public static final double o0O0oOO0(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr[2];
    }

    @InterfaceC4629ooOoO0
    public static final long o0O0oOOO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr[2];
    }

    @InterfaceC4629ooOoO0
    public static final boolean o0O0oOo(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr[2];
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o0O0oOo0(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr[2];
    }

    @InterfaceC4629ooOoO0
    public static final byte o0O0oOoO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr[3];
    }

    @InterfaceC4629ooOoO0
    public static final char o0O0oOoo(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr[3];
    }

    @InterfaceC4629ooOoO0
    public static final float o0O0oo(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr[3];
    }

    @InterfaceC4629ooOoO0
    public static final double o0O0oo0(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr[3];
    }

    @InterfaceC4629ooOoO0
    public static final int o0O0oo00(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr[2];
    }

    @InterfaceC4629ooOoO0
    public static final long o0O0oo0O(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr[1];
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V> Map<Double, V> o0O0oo0o(double[] dArr, InterfaceC4234oo0OO00<? super Double, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(dArr.length), 16));
        for (double d : dArr) {
            linkedHashMap.put(Double.valueOf(d), interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)));
        }
        return linkedHashMap;
    }

    @InterfaceC4629ooOoO0
    public static final int o0O0ooO0(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr[3];
    }

    @InterfaceC4629ooOoO0
    public static final long o0O0ooOO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr[3];
    }

    @InterfaceC4629ooOoO0
    public static final short o0O0ooo(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr[3];
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o0O0ooo0(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr[3];
    }

    @InterfaceC4629ooOoO0
    public static final boolean o0O0oooO(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr[3];
    }

    @InterfaceC4629ooOoO0
    public static final byte o0O0oooo(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr[4];
    }

    public static final <T> int o0OO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (T t : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC3490oOO0O(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'any { it == element }' instead to continue using this behavior, or '.asList().contains(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC0661Il(expression = "any { it == element }", imports = {}))
    public static final /* synthetic */ boolean o0OO0(float[] fArr, float f) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        for (float f2 : fArr) {
            if (f2 == f) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC4629ooOoO0
    public static final double o0OO000(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr[4];
    }

    @InterfaceC4629ooOoO0
    public static final float o0OO000o(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr[4];
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o0OO00OO(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr[4];
    }

    @InterfaceC4629ooOoO0
    public static final boolean o0OO00Oo(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr[4];
    }

    @InterfaceC3490oOO0O(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'any { it == element }' instead to continue using this behavior, or '.asList().contains(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC0661Il(expression = "any { it == element }", imports = {}))
    public static final /* synthetic */ boolean o0OO00o(double[] dArr, double d) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        for (double d2 : dArr) {
            if (d2 == d) {
                return true;
            }
        }
        return false;
    }

    public static boolean o0OO00o0(@InterfaceC1993ka byte[] bArr, byte b) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return oO0OOooo(bArr, b) >= 0;
    }

    @InterfaceC4629ooOoO0
    public static final short o0OO00oo(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr[4];
    }

    public static boolean o0OO0O0(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return oO0OO0oo(iArr, i) >= 0;
    }

    public static boolean o0OO0O0O(@InterfaceC1993ka long[] jArr, long j) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return oO0OOooO(jArr, j) >= 0;
    }

    public static <T> boolean o0OO0OoO(@InterfaceC1993ka T[] tArr, T t) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return oO000OOo(tArr, t) >= 0;
    }

    public static final boolean o0OO0Ooo(@InterfaceC1993ka boolean[] zArr, boolean z) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return ooOOOOoo(zArr, z) >= 0;
    }

    @InterfaceC4629ooOoO0
    public static final int o0OO0o(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr.length;
    }

    public static final int o0OO0o0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC4629ooOoO0
    public static final int o0OO0o00(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr.length;
    }

    @InterfaceC4629ooOoO0
    public static final int o0OO0o0O(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr.length;
    }

    public static final int o0OO0o0o(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (char c : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC4629ooOoO0
    public static final int o0OO0oO(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr.length;
    }

    public static final int o0OO0oO0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final int o0OO0oOO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final int o0OO0oOo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (int i2 : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC4629ooOoO0
    public static final int o0OO0oo0(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr.length;
    }

    public static final int o0OO0ooO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC4629ooOoO0
    public static final <T> int o0OO0ooo(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr.length;
    }

    @InterfaceC4629ooOoO0
    public static final int o0OOO0(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr.length;
    }

    @InterfaceC4629ooOoO0
    public static final int o0OOO00(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr.length;
    }

    public static final int o0OOO00o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC1993ka
    public static final List<Byte> o0OOO0O(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return C3124o0ooooo0.o00ooOO(oo0oOO(bArr));
    }

    public static final int o0OOO0O0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int i = 0;
        for (boolean z : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC1993ka
    public static final List<Character> o0OOO0OO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return C3124o0ooooo0.o00ooOO(oo0oOOO0(cArr));
    }

    @InterfaceC1993ka
    public static final List<Double> o0OOO0Oo(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return C3124o0ooooo0.o00ooOO(oo0oOOO(dArr));
    }

    @InterfaceC1993ka
    public static final List<Float> o0OOO0o0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return C3124o0ooooo0.o00ooOO(oo0oOOOo(fArr));
    }

    @InterfaceC1993ka
    public static final List<Integer> o0OOO0oO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return C3124o0ooooo0.o00ooOO(oo0oOOo0(iArr));
    }

    @InterfaceC1993ka
    public static final List<Long> o0OOO0oo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return C3124o0ooooo0.o00ooOO(oo0oOo00(jArr));
    }

    @InterfaceC1993ka
    public static final <K> List<Character> o0OOOO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)))) {
                arrayList.add(Character.valueOf(c));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> o0OOOO0(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return C3124o0ooooo0.o00ooOO(oo0oOo0o(zArr));
    }

    @InterfaceC1993ka
    public static final List<Short> o0OOOO00(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return C3124o0ooooo0.o00ooOO(oo0oOo0O(sArr));
    }

    @InterfaceC1993ka
    public static final <K> List<Byte> o0OOOO0o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)))) {
                arrayList.add(Byte.valueOf(b));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <K> List<Float> o0OOOOO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)))) {
                arrayList.add(Float.valueOf(f));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <K> List<Double> o0OOOOO0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)))) {
                arrayList.add(Double.valueOf(d));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <K> List<Integer> o0OOOOOO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)))) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <K> List<Long> o0OOOOOo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)))) {
                arrayList.add(Long.valueOf(j));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, K> List<T> o0OOOOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(t))) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0OOOOoO(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return C3124o0ooooo0.o00ooOO(oo0oOo0(tArr));
    }

    @InterfaceC1993ka
    public static final <K> List<Short> o0OOOOoo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)))) {
                arrayList.add(Short.valueOf(s));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Float> o0OOOo(@InterfaceC1993ka float[] fArr, int i) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (i >= 0) {
            return oo0Oo0O0(fArr, C0555Ek.OooOo0(fArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Byte> o0OOOo0(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (i >= 0) {
            return oo0Oo00(bArr, C0555Ek.OooOo0(bArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final <K> List<Boolean> o0OOOo00(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (hashSet.add(interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)))) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Character> o0OOOo0O(@InterfaceC1993ka char[] cArr, int i) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (i >= 0) {
            return oo0Oo00O(cArr, C0555Ek.OooOo0(cArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Double> o0OOOo0o(@InterfaceC1993ka double[] dArr, int i) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (i >= 0) {
            return oo0Oo00o(dArr, C0555Ek.OooOo0(dArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Long> o0OOOoO(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (i >= 0) {
            return oo0Oo0Oo(jArr, C0555Ek.OooOo0(jArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Integer> o0OOOoO0(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (i >= 0) {
            return oo0Oo0OO(iArr, C0555Ek.OooOo0(iArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0OOOoOo(@InterfaceC1993ka T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (i >= 0) {
            return oo0Oo0o0(tArr, C0555Ek.OooOo0(tArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Boolean> o0OOOoo(@InterfaceC1993ka boolean[] zArr, int i) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (i >= 0) {
            return oo0Oo0oO(zArr, C0555Ek.OooOo0(zArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Short> o0OOOoo0(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (i >= 0) {
            return oo0Oo0o(sArr, C0555Ek.OooOo0(sArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Byte> o0OOOooO(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (i >= 0) {
            return oo0OOo00(bArr, C0555Ek.OooOo0(bArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Character> o0OOOooo(@InterfaceC1993ka char[] cArr, int i) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (i >= 0) {
            return oo0OOo0(cArr, C0555Ek.OooOo0(cArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Float> o0OOo00(@InterfaceC1993ka float[] fArr, int i) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (i >= 0) {
            return oo0OOo(fArr, C0555Ek.OooOo0(fArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Double> o0OOo000(@InterfaceC1993ka double[] dArr, int i) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (i >= 0) {
            return oo0OOo0o(dArr, C0555Ek.OooOo0(dArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Integer> o0OOo00O(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (i >= 0) {
            return oo0OOoO(iArr, C0555Ek.OooOo0(iArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Long> o0OOo00o(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (i >= 0) {
            return oo0OOoOo(jArr, C0555Ek.OooOo0(jArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Boolean> o0OOo0O(@InterfaceC1993ka boolean[] zArr, int i) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (i >= 0) {
            return oo0Oo000(zArr, C0555Ek.OooOo0(zArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0OOo0O0(@InterfaceC1993ka T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (i >= 0) {
            return oo0OOoo0(tArr, C0555Ek.OooOo0(tArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final List<Byte> o0OOo0OO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0oo0ooo = o0oo0ooo(bArr); -1 < iO0oo0ooo; iO0oo0ooo--) {
            if (!interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[iO0oo0ooo])).booleanValue()) {
                return oo0OOo00(bArr, iO0oo0ooo + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Character> o0OOo0Oo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO000 = o0ooO000(cArr); -1 < iO0ooO000; iO0ooO000--) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[iO0ooO000])).booleanValue()) {
                return oo0OOo0(cArr, iO0ooO000 + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Float> o0OOo0o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO00O = o0ooO00O(fArr); -1 < iO0ooO00O; iO0ooO00O--) {
            if (!interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[iO0ooO00O])).booleanValue()) {
                return oo0OOo(fArr, iO0ooO00O + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Double> o0OOo0o0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO00 = o0ooO00(dArr); -1 < iO0ooO00; iO0ooO00--) {
            if (!interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[iO0ooO00])).booleanValue()) {
                return oo0OOo0o(dArr, iO0ooO00 + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Integer> o0OOo0oO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO00o = o0ooO00o(iArr); -1 < iO0ooO00o; iO0ooO00o--) {
            if (!interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[iO0ooO00o])).booleanValue()) {
                return oo0OOoO(iArr, iO0ooO00o + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Long> o0OOo0oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0O = o0ooO0O(jArr); -1 < iO0ooO0O; iO0ooO0O--) {
            if (!interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[iO0ooO0O])).booleanValue()) {
                return oo0OOoOo(jArr, iO0ooO0O + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Character> o0OOoO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (char c : cArr) {
            if (z) {
                arrayList.add(Character.valueOf(c));
            } else if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                arrayList.add(Character.valueOf(c));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Short> o0OOoO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0Oo = o0ooO0Oo(sArr); -1 < iO0ooO0Oo; iO0ooO0Oo--) {
            if (!interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[iO0ooO0Oo])).booleanValue()) {
                return oo0OOooo(sArr, iO0ooO0Oo + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0OOoO00(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0OO = o0ooO0OO(tArr); -1 < iO0ooO0OO; iO0ooO0OO--) {
            if (!interfaceC4234oo0OO00.OooOoO(tArr[iO0ooO0OO]).booleanValue()) {
                return oo0OOoo0(tArr, iO0ooO0OO + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Boolean> o0OOoO0O(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0o0 = o0ooO0o0(zArr); -1 < iO0ooO0o0; iO0ooO0o0--) {
            if (!interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[iO0ooO0o0])).booleanValue()) {
                return oo0Oo000(zArr, iO0ooO0o0 + 1);
            }
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Byte> o0OOoO0o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (byte b : bArr) {
            if (z) {
                arrayList.add(Byte.valueOf(b));
            } else if (!interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                arrayList.add(Byte.valueOf(b));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Double> o0OOoOO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (double d : dArr) {
            if (z) {
                arrayList.add(Double.valueOf(d));
            } else if (!interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                arrayList.add(Double.valueOf(d));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Float> o0OOoOOO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (float f : fArr) {
            if (z) {
                arrayList.add(Float.valueOf(f));
            } else if (!interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                arrayList.add(Float.valueOf(f));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Long> o0OOoOo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (long j : jArr) {
            if (z) {
                arrayList.add(Long.valueOf(j));
            } else if (!interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                arrayList.add(Long.valueOf(j));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Integer> o0OOoOo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i : iArr) {
            if (z) {
                arrayList.add(Integer.valueOf(i));
            } else if (!interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                arrayList.add(Integer.valueOf(i));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC4629ooOoO0
    public static final byte o0OOoo(byte[] bArr, int i, InterfaceC4234oo0OO00<? super Integer, Byte> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0oo0ooo(bArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).byteValue() : bArr[i];
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0OOoo0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (T t : tArr) {
            if (z) {
                arrayList.add(t);
            } else if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                arrayList.add(t);
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Short> o0OOoo0O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (short s : sArr) {
            if (z) {
                arrayList.add(Short.valueOf(s));
            } else if (!interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                arrayList.add(Short.valueOf(s));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> o0OOoo0o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (boolean z2 : zArr) {
            if (z) {
                arrayList.add(Boolean.valueOf(z2));
            } else if (!interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z2)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z2));
                z = true;
            }
        }
        return arrayList;
    }

    @InterfaceC4629ooOoO0
    public static final char o0OOooO(char[] cArr, int i, InterfaceC4234oo0OO00<? super Integer, Character> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO000(cArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).charValue() : cArr[i];
    }

    public static boolean o0OOooO0(@InterfaceC1993ka short[] sArr, short s) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return oO0OoOoO(sArr, s) >= 0;
    }

    @InterfaceC4629ooOoO0
    public static final double o0OOooOO(double[] dArr, int i, InterfaceC4234oo0OO00<? super Integer, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO00(dArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).doubleValue() : dArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final float o0OOooOo(float[] fArr, int i, InterfaceC4234oo0OO00<? super Integer, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO00O(fArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).floatValue() : fArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final long o0OOooo(long[] jArr, int i, InterfaceC4234oo0OO00<? super Integer, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO0O(jArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).longValue() : jArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final int o0OOooo0(int[] iArr, int i, InterfaceC4234oo0OO00<? super Integer, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO00o(iArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).intValue() : iArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final int o0OOoooO(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr.length;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Double>> C o0Oo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Double, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            double d = dArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Double.valueOf(d)).booleanValue()) {
                c.add(Double.valueOf(d));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC4629ooOoO0
    public static final Byte o0Oo0(byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return o0ooo0(bArr, i);
    }

    @InterfaceC4629ooOoO0
    public static final short o0Oo00o(short[] sArr, int i, InterfaceC4234oo0OO00<? super Integer, Short> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO0Oo(sArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).shortValue() : sArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o0Oo00o0(T[] tArr, int i, InterfaceC4234oo0OO00<? super Integer, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO0OO(tArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)) : tArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final boolean o0Oo00oO(boolean[] zArr, int i, InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO0o0(zArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue() : zArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final Boolean o0Oo00oo(boolean[] zArr, int i) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return o0ooo00o(zArr, i);
    }

    @InterfaceC4629ooOoO0
    public static final Long o0Oo0O(long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return o0oooO00(jArr, i);
    }

    @InterfaceC4629ooOoO0
    public static final Float o0Oo0O0(float[] fArr, int i) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return o0ooo0o(fArr, i);
    }

    @InterfaceC4629ooOoO0
    public static final Double o0Oo0O00(double[] dArr, int i) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return o0ooo0o0(dArr, i);
    }

    @InterfaceC4629ooOoO0
    public static final Integer o0Oo0O0O(int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return o0ooo0oo(iArr, i);
    }

    @InterfaceC4629ooOoO0
    public static final Short o0Oo0OO(short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return o0oooO0o(sArr, i);
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o0Oo0OO0(T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return (T) o0oooO0(tArr, i);
    }

    @InterfaceC1993ka
    public static final List<Float> o0Oo0OOO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                arrayList.add(Float.valueOf(f));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0Oo0OOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> o0Oo0Oo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Short> o0Oo0Oo0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                arrayList.add(Short.valueOf(s));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Byte> o0Oo0OoO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Byte, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Byte.valueOf(b)).booleanValue()) {
                arrayList.add(Byte.valueOf(b));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Double> o0Oo0Ooo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Double, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            double d = dArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Double.valueOf(d)).booleanValue()) {
                arrayList.add(Double.valueOf(d));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Float> o0Oo0o00(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Float, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            float f = fArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Float.valueOf(f)).booleanValue()) {
                arrayList.add(Float.valueOf(f));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Integer> o0Oo0o0O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            int i4 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Integer.valueOf(i3)).booleanValue()) {
                arrayList.add(Integer.valueOf(i3));
            }
            i++;
            i2 = i4;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Long> o0Oo0o0o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Long, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            long j = jArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Long.valueOf(j)).booleanValue()) {
                arrayList.add(Long.valueOf(j));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Short> o0Oo0oO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Short, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            short s = sArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Short.valueOf(s)).booleanValue()) {
                arrayList.add(Short.valueOf(s));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0Oo0oO0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            T t = tArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), t).booleanValue()) {
                arrayList.add(t);
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Character> o0Oo0oOo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char c = cArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(c)).booleanValue()) {
                arrayList.add(Character.valueOf(c));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> o0Oo0oo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Boolean, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        ArrayList arrayList = new ArrayList();
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            boolean z = zArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Boolean.valueOf(z)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Byte>> C o0Oo0ooO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Byte, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Byte.valueOf(b)).booleanValue()) {
                c.add(Byte.valueOf(b));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Character>> C o0Oo0ooo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char c2 = cArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(c2)).booleanValue()) {
                c.add(Character.valueOf(c2));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final List<Double> o0OoO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                arrayList.add(Double.valueOf(d));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Long>> C o0OoO0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Long, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            long j = jArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Long.valueOf(j)).booleanValue()) {
                c.add(Long.valueOf(j));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Integer>> C o0OoO000(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            int i4 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Integer.valueOf(i3)).booleanValue()) {
                c.add(Integer.valueOf(i3));
            }
            i++;
            i2 = i4;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, ? super V>> M o0OoO00O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (T t : tArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(t), interfaceC4234oo0OO01.OooOoO(t));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Short>> C o0OoO0OO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Short, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            short s = sArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Short.valueOf(s)).booleanValue()) {
                c.add(Short.valueOf(s));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final /* synthetic */ <R> List<R> o0OoO0Oo(Object[] objArr) {
        C4897ooooo0.OooOOOo(objArr, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            C4897ooooo0.OooOoO0(3, "R");
            if (obj instanceof Object) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final /* synthetic */ <R, C extends Collection<? super R>> C o0OoO0o0(Object[] objArr, C c) {
        C4897ooooo0.OooOOOo(objArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (Object obj : objArr) {
            C4897ooooo0.OooOoO0(3, "R");
            if (obj instanceof Object) {
                c.add(obj);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final List<Byte> o0OoO0oO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                arrayList.add(Byte.valueOf(b));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Character> o0OoO0oo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                arrayList.add(Character.valueOf(c));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Long> o0OoOO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                arrayList.add(Long.valueOf(j));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Float> o0OoOO00(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                arrayList.add(Float.valueOf(f));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Integer> o0OoOO0o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> o0OoOOO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Short> o0OoOOO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                arrayList.add(Short.valueOf(s));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static <T> List<T> o0OoOOOO(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return (List) o0OoOOOo(tArr, new ArrayList());
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super T>, T> C o0OoOOOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (T t : tArr) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Character>> C o0OoOOo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (char c2 : cArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2)).booleanValue()) {
                c.add(Character.valueOf(c2));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Byte>> C o0OoOOo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (byte b : bArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                c.add(Byte.valueOf(b));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T> List<T> o0OoOOoO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o0OoOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : tArr) {
            if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Double>> C o0OoOo00(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (double d : dArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                c.add(Double.valueOf(d));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Float>> C o0OoOo0O(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (float f : fArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                c.add(Float.valueOf(f));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Long>> C o0OoOo0o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (long j : jArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                c.add(Long.valueOf(j));
            }
        }
        return c;
    }

    public static boolean o0OoOoO(@InterfaceC1993ka char[] cArr, char c) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return oO0OoOOO(cArr, c) >= 0;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Short>> C o0OoOoO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (short s : sArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                c.add(Short.valueOf(s));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, ? super Float>> M o0OoOoOO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (float f : fArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)), Float.valueOf(f));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, ? super Double>> M o0OoOoOo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (double d : dArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)), Double.valueOf(d));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Byte>> C o0OoOoo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                c.add(Byte.valueOf(b));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Boolean>> C o0OoOoo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (boolean z : zArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                c.add(Boolean.valueOf(z));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Character>> C o0OoOooO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (char c2 : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2)).booleanValue()) {
                c.add(Character.valueOf(c2));
            }
        }
        return c;
    }

    @InterfaceC4629ooOoO0
    public static final Byte o0Ooo(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                byte b = bArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                    return Byte.valueOf(b);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Boolean>> C o0Ooo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (boolean z : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                c.add(Boolean.valueOf(z));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Float>> C o0Ooo00(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                c.add(Float.valueOf(f));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Double>> C o0Ooo000(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                c.add(Double.valueOf(d));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Integer>> C o0Ooo00O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                c.add(Integer.valueOf(i));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Short>> C o0Ooo00o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                c.add(Short.valueOf(s));
            }
        }
        return c;
    }

    @InterfaceC4629ooOoO0
    public static final Byte o0Ooo0O(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                return Byte.valueOf(b);
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Boolean o0Ooo0O0(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (boolean z : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Integer o0Ooo0Oo(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                return Integer.valueOf(i);
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o0Ooo0o(T[] tArr, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Long o0Ooo0o0(long[] jArr, InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                return Long.valueOf(j);
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Short o0Ooo0oO(short[] sArr, InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                return Short.valueOf(s);
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Boolean o0Ooo0oo(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                boolean z = zArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                    return Boolean.valueOf(z);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    public static final double o0OooO0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        double d = 0.0d;
        int i = 0;
        for (byte b : bArr) {
            d += (double) b;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / ((double) i);
    }

    @InterfaceC1993ka
    public static final List<Short> o0OooOo(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (i >= 0) {
            return oo0OOooo(sArr, C0555Ek.OooOo0(sArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Float>> C o0OooOoo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Float, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            float f = fArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Float.valueOf(f)).booleanValue()) {
                c.add(Float.valueOf(f));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC4629ooOoO0
    public static final Float o0Oooo(float[] fArr, InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                float f = fArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                    return Float.valueOf(f);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Character o0Oooo0(char[] cArr, InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char c = cArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                    return Character.valueOf(c);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Double o0Oooo0o(double[] dArr, InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                double d = dArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                    return Double.valueOf(d);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Integer o0OoooO(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                int i2 = iArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)).booleanValue()) {
                    return Integer.valueOf(i2);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Double o0OoooO0(double[] dArr, InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                return Double.valueOf(d);
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Long o0OoooOO(long[] jArr, InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                long j = jArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                    return Long.valueOf(j);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o0OoooOo(T[] tArr, InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                T t = tArr[length];
                if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                    return t;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    public static byte o0Ooooo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length != 0) {
            return bArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC4629ooOoO0
    public static final Short o0Ooooo0(short[] sArr, InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                short s = sArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                    return Short.valueOf(s);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    public static final byte o0OooooO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                return b;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final <T> T o0o00(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final double o0o000(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                return d;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final char o0o0000(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length != 0) {
            return cArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final double o0o0000o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length != 0) {
            return dArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final float o0o000O(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                return f;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final float o0o000O0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length != 0) {
            return fArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static int o0o000OO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int o0o000Oo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                return i;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static long o0o000o0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length != 0) {
            return jArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final long o0o000oO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                return j;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final <T> T o0o000oo(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c A[RETURN] */
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <T, R> R o0o00O(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        R rOooOoO;
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (T t : tArr) {
            rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            if (rOooOoO != null) {
                if (rOooOoO != null) {
                    return rOooOoO;
                }
                throw new NoSuchElementException("No element of the array was transformed to a non-null value.");
            }
        }
        rOooOoO = null;
        if (rOooOoO != null) {
            return rOooOoO;
        }
        throw new NoSuchElementException("No element of the array was transformed to a non-null value.");
    }

    public static final short o0o00O0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                return s;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static short o0o00O00(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length != 0) {
            return sArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final boolean o0o00O0O(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (zArr.length != 0) {
            return zArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final boolean o0o00O0o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (boolean z : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                return z;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC4629ooOoO0
    public static final <T, R> R o0o00OO0(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (T t : tArr) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            if (rOooOoO != null) {
                return rOooOoO;
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Boolean o0o00OOO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[0]);
    }

    @InterfaceC0687Ja
    public static final Boolean o0o00OOo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (boolean z : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Byte o0o00Oo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                return Byte.valueOf(b);
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Byte o0o00Oo0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[0]);
    }

    @InterfaceC0687Ja
    public static final Character o0o00OoO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[0]);
    }

    @InterfaceC0687Ja
    public static final Character o0o00Ooo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (char c : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                return Character.valueOf(c);
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Float o0o00o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                return Float.valueOf(f);
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Double o0o00o0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                return Double.valueOf(d);
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Double o0o00o00(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[0]);
    }

    @InterfaceC0687Ja
    public static final Float o0o00o0O(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[0]);
    }

    @InterfaceC0687Ja
    public static final Integer o0o00oO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                return Integer.valueOf(i);
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Integer o0o00oO0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[0]);
    }

    @InterfaceC0687Ja
    public static final Long o0o00oOO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[0]);
    }

    @InterfaceC0687Ja
    public static final Long o0o00oOo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                return Long.valueOf(j);
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final <T> T o0o00oo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final <T> T o0o00oo0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    @InterfaceC0687Ja
    public static final Short o0o00ooO(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[0]);
    }

    @InterfaceC0687Ja
    public static final Short o0o00ooo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                return Short.valueOf(s);
            }
        }
        return null;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0o0O(short[] sArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Short, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Short.valueOf(sArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0o0O0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0o0O00(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0o0O000(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0o0O00O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0o0O00o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> o0o0O0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(t));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0o0O0O0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0o0O0OO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)));
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0o0O0o(char[] cArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(cArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0o0O0o0(byte[] bArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Byte, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Byte.valueOf(bArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0o0O0oO(double[] dArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Double, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Double.valueOf(dArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0o0O0oo(float[] fArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Float, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Float.valueOf(fArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o0o0OO(float[] fArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super Float, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Float.valueOf(fArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o0o0OO0(byte[] bArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super Byte, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Byte.valueOf(bArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o0o0OO0O(char[] cArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(cArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o0o0OO0o(double[] dArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super Double, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Double.valueOf(dArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o0o0OOO(long[] jArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super Long, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Long.valueOf(jArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o0o0OOO0(int[] iArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Integer.valueOf(iArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R, C extends Collection<? super R>> C o0o0OOOO(T[] tArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o0o0OOOo(short[] sArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super Short, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Short.valueOf(sArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterableTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R, C extends Collection<? super R>> C o0o0OOo0(boolean[] zArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super Boolean, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Boolean.valueOf(zArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedSequence")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> List<R> o0o0OOoO(T[] tArr, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.o00ooo(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedSequenceTo")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R, C extends Collection<? super R>> C o0o0OOoo(T[] tArr, C c, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.o00ooo(c, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapSequence")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R> List<R> o0o0Oo0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            C3115o0oooo.o00ooo(arrayList, interfaceC4234oo0OO00.OooOoO(t));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> o0o0Oo00(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            C3115o0oooo.oo000o(arrayList, interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)));
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "flatMapSequenceTo")
    @InterfaceC1993ka
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    public static final <T, R, C extends Collection<? super R>> C o0o0Oo0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends InterfaceC1367bq<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (T t : tArr) {
            C3115o0oooo.o00ooo(c, interfaceC4234oo0OO00.OooOoO(t));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0o0Oo0o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (byte b : bArr) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0o0OoO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (char c2 : cArr) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2)));
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> List<R> o0o0OoO0(boolean[] zArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Boolean, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Boolean.valueOf(zArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0o0OoOO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (double d : dArr) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0o0OoOo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (float f : fArr) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0o0Ooo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (int i : iArr) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)));
        }
        return c;
    }

    public static final char o0o0o00O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (char c : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                return c;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o0oO0O00(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            T t = tArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), t).booleanValue()) {
                c.add(t);
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V> Map<Character, V> o0oO0O0o(char[] cArr, InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C0555Ek.OooOoo0(cArr.length, 128)), 16));
        for (char c : cArr) {
            linkedHashMap.put(Character.valueOf(c), interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0oO0Ooo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends C1996kd<? extends K, ? extends V>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (char c : cArr) {
            C1996kd<? extends K, ? extends V> c1996kdOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
            m.put(c1996kdOooOoO.OooO0o0(), c1996kdOooOoO.OooO0o());
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Long>> C o0oOO0Oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                c.add(Long.valueOf(j));
            }
        }
        return c;
    }

    @InterfaceC4629ooOoO0
    public static final Float o0oOOO0o(float[] fArr, InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                return Float.valueOf(f);
            }
        }
        return null;
    }

    @InterfaceC4629ooOoO0
    public static final Character o0oOOOoo(char[] cArr, InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (char c : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                return Character.valueOf(c);
            }
        }
        return null;
    }

    public static final boolean o0oOOo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0oOOoOO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (long j : jArr) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0oOOoOo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (short s : sArr) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)));
        }
        return c;
    }

    public static final <R> R o0oOOoo(@InterfaceC1993ka byte[] bArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Byte, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (byte b : bArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Byte.valueOf(b));
        }
        return r;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C o0oOOoo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (boolean z : zArr) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)));
        }
        return c;
    }

    public static final <R> R o0oOOooO(@InterfaceC1993ka char[] cArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (char c : cArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Character.valueOf(c));
        }
        return r;
    }

    public static final <R> R o0oOOooo(@InterfaceC1993ka double[] dArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Double, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (double d : dArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Double.valueOf(d));
        }
        return r;
    }

    public static final <R> R o0oOo(@InterfaceC1993ka char[] cArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Character, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Character.valueOf(cArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R o0oOo0(@InterfaceC1993ka long[] jArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Long, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (long j : jArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Long.valueOf(j));
        }
        return r;
    }

    public static final <R> R o0oOo00(@InterfaceC1993ka float[] fArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Float, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (float f : fArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Float.valueOf(f));
        }
        return r;
    }

    @InterfaceC1993ka
    public static final List<Double> o0oOo000(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                arrayList.add(Double.valueOf(d));
            }
        }
        return arrayList;
    }

    public static final <R> R o0oOo00O(@InterfaceC1993ka int[] iArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Integer, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int i : iArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Integer.valueOf(i));
        }
        return r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R> R o0oOo0O(@InterfaceC1993ka T[] tArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (android.R.bool boolVar : tArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, boolVar);
        }
        return r;
    }

    @InterfaceC4629ooOoO0
    public static final double o0oOo0O0(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr[1];
    }

    public static final <R> R o0oOo0OO(@InterfaceC1993ka short[] sArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Short, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (short s : sArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Short.valueOf(s));
        }
        return r;
    }

    public static final <R> R o0oOo0Oo(@InterfaceC1993ka boolean[] zArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Boolean, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (boolean z : zArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Boolean.valueOf(z));
        }
        return r;
    }

    public static final <R> R o0oOo0o(@InterfaceC1993ka byte[] bArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Byte, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Byte.valueOf(bArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    @InterfaceC1993ka
    public static final List<Integer> o0oOo0o0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public static final <R> R o0oOoO(@InterfaceC1993ka long[] jArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Long, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Long.valueOf(jArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R o0oOoO0(@InterfaceC1993ka double[] dArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Double, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Double.valueOf(dArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R o0oOoO0o(@InterfaceC1993ka float[] fArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Float, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Float.valueOf(fArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R o0oOoOO(@InterfaceC1993ka short[] sArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Short, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Short.valueOf(sArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R> R o0oOoOO0(@InterfaceC1993ka T[] tArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r, tArr[i]);
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R o0oOoOOO(@InterfaceC1993ka boolean[] zArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Boolean, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Boolean.valueOf(zArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R o0oOoOOo(@InterfaceC1993ka byte[] bArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Byte, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0oo0ooo = o0oo0ooo(bArr); iO0oo0ooo >= 0; iO0oo0ooo--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(Byte.valueOf(bArr[iO0oo0ooo]), r);
        }
        return r;
    }

    public static final <R> R o0oOoOo(@InterfaceC1993ka char[] cArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO000 = o0ooO000(cArr); iO0ooO000 >= 0; iO0ooO000--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cArr[iO0ooO000]), r);
        }
        return r;
    }

    public static final <R> R o0oOoOo0(@InterfaceC1993ka int[] iArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Integer, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Integer.valueOf(iArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R o0oOoOoO(@InterfaceC1993ka double[] dArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Double, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO00 = o0ooO00(dArr); iO0ooO00 >= 0; iO0ooO00--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(Double.valueOf(dArr[iO0ooO00]), r);
        }
        return r;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C o0oOoOoo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    public static final <R> R o0oOoo(@InterfaceC1993ka long[] jArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO0O = o0ooO0O(jArr); iO0ooO0O >= 0; iO0ooO0O--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[iO0ooO0O]), r);
        }
        return r;
    }

    public static final <R> R o0oOoo0(@InterfaceC1993ka float[] fArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO00O = o0ooO00O(fArr); iO0ooO00O >= 0; iO0ooO00O--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fArr[iO0ooO00O]), r);
        }
        return r;
    }

    @InterfaceC1993ka
    public static final List<Long> o0oOoo00(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                arrayList.add(Long.valueOf(j));
            }
        }
        return arrayList;
    }

    public static final <R> R o0oOoo0O(@InterfaceC1993ka int[] iArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO00o = o0ooO00o(iArr); iO0ooO00o >= 0; iO0ooO00o--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(iArr[iO0ooO00o]), r);
        }
        return r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R> R o0oOooO(@InterfaceC1993ka T[] tArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO0OO = o0ooO0OO(tArr); iO0ooO0OO >= 0; iO0ooO0OO--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(tArr[iO0ooO0OO], r);
        }
        return r;
    }

    @InterfaceC1993ka
    public static final List<Byte> o0oOooO0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                arrayList.add(Byte.valueOf(b));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C o0oOooOO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends Iterable<? extends R>> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (T t : tArr) {
            C3115o0oooo.oo000o(c, interfaceC4234oo0OO00.OooOoO(t));
        }
        return c;
    }

    public static final <R> R o0oOooOo(@InterfaceC1993ka short[] sArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Short, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO0Oo = o0ooO0Oo(sArr); iO0ooO0Oo >= 0; iO0ooO0Oo--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(Short.valueOf(sArr[iO0ooO0Oo]), r);
        }
        return r;
    }

    public static final <R> R o0oOooo(@InterfaceC1993ka byte[] bArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Byte, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0oo0ooo = o0oo0ooo(bArr); iO0oo0ooo >= 0; iO0oo0ooo--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0oo0ooo), Byte.valueOf(bArr[iO0oo0ooo]), r);
        }
        return r;
    }

    public static final <R> R o0oOooo0(@InterfaceC1993ka boolean[] zArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Boolean, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        for (int iO0ooO0o0 = o0ooO0o0(zArr); iO0ooO0o0 >= 0; iO0ooO0o0--) {
            r = interfaceC4244oo0OO0oo.Ooooo00(Boolean.valueOf(zArr[iO0ooO0o0]), r);
        }
        return r;
    }

    public static final <R> R o0oOoooO(@InterfaceC1993ka char[] cArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO000 = o0ooO000(cArr); iO0ooO000 >= 0; iO0ooO000--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO000), Character.valueOf(cArr[iO0ooO000]), r);
        }
        return r;
    }

    public static final <R> R o0oOoooo(@InterfaceC1993ka double[] dArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Double, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO00 = o0ooO00(dArr); iO0ooO00 >= 0; iO0ooO00--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO00), Double.valueOf(dArr[iO0ooO00]), r);
        }
        return r;
    }

    public static final void o0oo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (int i : iArr) {
            interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
        }
    }

    public static final <R> R o0oo0000(@InterfaceC1993ka float[] fArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Float, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO00O = o0ooO00O(fArr); iO0ooO00O >= 0; iO0ooO00O--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO00O), Float.valueOf(fArr[iO0ooO00O]), r);
        }
        return r;
    }

    public static final <R> R o0oo000O(@InterfaceC1993ka int[] iArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Integer, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO00o = o0ooO00o(iArr); iO0ooO00o >= 0; iO0ooO00o--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO00o), Integer.valueOf(iArr[iO0ooO00o]), r);
        }
        return r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, R> R o0oo00O(@InterfaceC1993ka T[] tArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super T, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO0OO = o0ooO0OO(tArr); iO0ooO0OO >= 0; iO0ooO0OO--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO0OO), tArr[iO0ooO0OO], r);
        }
        return r;
    }

    public static final <R> R o0oo00O0(@InterfaceC1993ka long[] jArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Long, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO0O = o0ooO0O(jArr); iO0ooO0O >= 0; iO0ooO0O--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO0O), Long.valueOf(jArr[iO0ooO0O]), r);
        }
        return r;
    }

    public static final <R> R o0oo00OO(@InterfaceC1993ka short[] sArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Short, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO0Oo = o0ooO0Oo(sArr); iO0ooO0Oo >= 0; iO0ooO0Oo--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO0Oo), Short.valueOf(sArr[iO0ooO0Oo]), r);
        }
        return r;
    }

    public static final <R> R o0oo00Oo(@InterfaceC1993ka boolean[] zArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Boolean, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        for (int iO0ooO0o0 = o0ooO0o0(zArr); iO0ooO0o0 >= 0; iO0ooO0o0--) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iO0ooO0o0), Boolean.valueOf(zArr[iO0ooO0o0]), r);
        }
        return r;
    }

    public static final void o0oo00o(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (char c : cArr) {
            interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
        }
    }

    public static final void o0oo00o0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (byte b : bArr) {
            interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
        }
    }

    public static final void o0oo00oO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (double d : dArr) {
            interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
        }
    }

    public static final void o0oo00oo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (float f : fArr) {
            interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
        }
    }

    public static final void o0oo0O(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Byte, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Byte.valueOf(bArr[i]));
            i++;
            i2++;
        }
    }

    public static final void o0oo0O0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (long j : jArr) {
            interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
        }
    }

    public static final <T> void o0oo0O0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (T t : tArr) {
            interfaceC4234oo0OO00.OooOoO(t);
        }
    }

    public static final void o0oo0O0o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (short s : sArr) {
            interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
        }
    }

    public static final void o0oo0OO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Double, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Double.valueOf(dArr[i]));
            i++;
            i2++;
        }
    }

    public static final void o0oo0OO0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(cArr[i]));
            i++;
            i2++;
        }
    }

    public static final void o0oo0OOO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Float, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Float.valueOf(fArr[i]));
            i++;
            i2++;
        }
    }

    public static final void o0oo0OOo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Integer.valueOf(iArr[i]));
            i++;
            i2++;
        }
    }

    public static final void o0oo0Oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Long, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Long.valueOf(jArr[i]));
            i++;
            i2++;
        }
    }

    public static final <T> void o0oo0OoO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]);
            i++;
            i2++;
        }
    }

    public static final void o0oo0Ooo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Short, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Short.valueOf(sArr[i]));
            i++;
            i2++;
        }
    }

    public static final void o0oo0o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (boolean z : zArr) {
            interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
        }
    }

    @InterfaceC1993ka
    public static C4661ooOoOoo o0oo0o0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return new C4661ooOoOoo(0, o0oo0ooo(bArr));
    }

    public static final void o0oo0o00(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Boolean, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Boolean.valueOf(zArr[i]));
            i++;
            i2++;
        }
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o0oo0o0O(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return new C4661ooOoOoo(0, o0ooO000(cArr));
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o0oo0o0o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return new C4661ooOoOoo(0, o0ooO00(dArr));
    }

    @InterfaceC1993ka
    public static C4661ooOoOoo o0oo0oO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return new C4661ooOoOoo(0, o0ooO00o(iArr));
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o0oo0oO0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return new C4661ooOoOoo(0, o0ooO00O(fArr));
    }

    @InterfaceC1993ka
    public static C4661ooOoOoo o0oo0oOo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return new C4661ooOoOoo(0, o0ooO0O(jArr));
    }

    @InterfaceC1993ka
    public static C4661ooOoOoo o0oo0oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return new C4661ooOoOoo(0, o0ooO0Oo(sArr));
    }

    @InterfaceC1993ka
    public static final <T> C4661ooOoOoo o0oo0oo0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return new C4661ooOoOoo(0, o0ooO0OO(tArr));
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o0oo0ooO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return new C4661ooOoOoo(0, o0ooO0o0(zArr));
    }

    public static int o0oo0ooo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr.length - 1;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <V> Map<Boolean, V> o0ooO(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, ? extends V> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(zArr.length), 16));
        for (boolean z : zArr) {
            linkedHashMap.put(Boolean.valueOf(z), interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)));
        }
        return linkedHashMap;
    }

    public static final int o0ooO00(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr.length - 1;
    }

    public static final int o0ooO000(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr.length - 1;
    }

    public static final int o0ooO00O(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr.length - 1;
    }

    public static int o0ooO00o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr.length - 1;
    }

    public static int o0ooO0O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr.length - 1;
    }

    @InterfaceC4629ooOoO0
    public static final Character o0ooO0O0(char[] cArr, int i) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return o0ooo0O(cArr, i);
    }

    public static final <T> int o0ooO0OO(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr.length - 1;
    }

    public static int o0ooO0Oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr.length - 1;
    }

    @InterfaceC4629ooOoO0
    public static final byte o0ooO0o(byte[] bArr, int i, InterfaceC4234oo0OO00<? super Integer, Byte> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0oo0ooo(bArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).byteValue() : bArr[i];
    }

    public static final int o0ooO0o0(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr.length - 1;
    }

    @InterfaceC4629ooOoO0
    public static final char o0ooO0oO(char[] cArr, int i, InterfaceC4234oo0OO00<? super Integer, Character> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO000(cArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).charValue() : cArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final double o0ooO0oo(double[] dArr, int i, InterfaceC4234oo0OO00<? super Integer, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO00(dArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).doubleValue() : dArr[i];
    }

    public static boolean o0ooOO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return !(jArr.length == 0);
    }

    @InterfaceC4629ooOoO0
    public static final float o0ooOO0O(float[] fArr, int i, InterfaceC4234oo0OO00<? super Integer, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO00O(fArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).floatValue() : fArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final int o0ooOO0o(int[] iArr, int i, InterfaceC4234oo0OO00<? super Integer, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO00o(iArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).intValue() : iArr[i];
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Boolean>> C o0ooOOO0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Boolean, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "predicate");
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            boolean z = zArr[i];
            int i3 = i2 + 1;
            if (interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Boolean.valueOf(z)).booleanValue()) {
                c.add(Boolean.valueOf(z));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final List<Character> o0ooOOOO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                arrayList.add(Character.valueOf(c));
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Integer>> C o0ooOOoo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i : iArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                c.add(Integer.valueOf(i));
            }
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, ? super V>> M o0ooOoOO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (int i : iArr) {
            m.put(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)), interfaceC4234oo0OO01.OooOoO(Integer.valueOf(i)));
        }
        return m;
    }

    @InterfaceC4629ooOoO0
    public static final long o0ooOoo(long[] jArr, int i, InterfaceC4234oo0OO00<? super Integer, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO0O(jArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).longValue() : jArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final <T> T o0ooOooo(T[] tArr, int i, InterfaceC4234oo0OO00<? super Integer, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO0OO(tArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)) : tArr[i];
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> List<R> o0ooo(T[] tArr, InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC0687Ja
    public static final Byte o0ooo0(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (i < 0 || i > o0oo0ooo(bArr)) {
            return null;
        }
        return Byte.valueOf(bArr[i]);
    }

    @InterfaceC4629ooOoO0
    public static final short o0ooo000(short[] sArr, int i, InterfaceC4234oo0OO00<? super Integer, Short> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO0Oo(sArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).shortValue() : sArr[i];
    }

    @InterfaceC4629ooOoO0
    public static final boolean o0ooo00O(boolean[] zArr, int i, InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i > o0ooO0o0(zArr)) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue() : zArr[i];
    }

    @InterfaceC0687Ja
    public static final Boolean o0ooo00o(@InterfaceC1993ka boolean[] zArr, int i) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (i < 0 || i > o0ooO0o0(zArr)) {
            return null;
        }
        return Boolean.valueOf(zArr[i]);
    }

    @InterfaceC0687Ja
    public static final Character o0ooo0O(@InterfaceC1993ka char[] cArr, int i) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (i < 0 || i > o0ooO000(cArr)) {
            return null;
        }
        return Character.valueOf(cArr[i]);
    }

    @InterfaceC0687Ja
    public static final Float o0ooo0o(@InterfaceC1993ka float[] fArr, int i) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (i < 0 || i > o0ooO00O(fArr)) {
            return null;
        }
        return Float.valueOf(fArr[i]);
    }

    @InterfaceC0687Ja
    public static final Double o0ooo0o0(@InterfaceC1993ka double[] dArr, int i) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (i < 0 || i > o0ooO00(dArr)) {
            return null;
        }
        return Double.valueOf(dArr[i]);
    }

    @InterfaceC0687Ja
    public static final Integer o0ooo0oo(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (i < 0 || i > o0ooO00o(iArr)) {
            return null;
        }
        return Integer.valueOf(iArr[i]);
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, List<V>> o0oooO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (byte b : bArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(Byte.valueOf(b)));
        }
        return linkedHashMap;
    }

    @InterfaceC0687Ja
    public static <T> T o0oooO0(@InterfaceC1993ka T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (i < 0 || i > o0ooO0OO(tArr)) {
            return null;
        }
        return tArr[i];
    }

    @InterfaceC0687Ja
    public static final Long o0oooO00(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (i < 0 || i > o0ooO0O(jArr)) {
            return null;
        }
        return Long.valueOf(jArr[i]);
    }

    @InterfaceC1993ka
    public static final <K> Map<K, List<Byte>> o0oooO0O(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (byte b : bArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Byte.valueOf(b));
        }
        return linkedHashMap;
    }

    @InterfaceC0687Ja
    public static final Short o0oooO0o(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (i < 0 || i > o0ooO0Oo(sArr)) {
            return null;
        }
        return Short.valueOf(sArr[i]);
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, List<V>> o0oooOO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (char c : cArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(Character.valueOf(c)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, List<Character>> o0oooOO0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (char c : cArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(c));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, List<Double>> o0oooOOo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (double d : dArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Double.valueOf(d));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, List<Float>> o0oooOo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (float f : fArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(f));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, List<V>> o0oooOo0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (double d : dArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(Double.valueOf(d)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, List<V>> o0oooOoO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (float f : fArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(Float.valueOf(f)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <T, K> Map<K, List<T>> o0oooo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : tArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, List<V>> o0oooo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i : iArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(Integer.valueOf(i)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, List<Integer>> o0oooo00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i : iArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Integer.valueOf(i));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, List<Long>> o0oooo0O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (long j : jArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Long.valueOf(j));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, List<V>> o0oooo0o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (long j : jArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(Long.valueOf(j)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T, K, V> Map<K, List<V>> o0ooooO0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (android.R.bool boolVar : tArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(boolVar);
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(boolVar));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K> Map<K, List<Short>> o0ooooOo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (short s : sArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Short.valueOf(s));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, List<V>> o0ooooo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (boolean z : zArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(Boolean.valueOf(z)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, V> Map<K, List<V>> o0ooooo0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (short s : sArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
            List<V> arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            arrayList.add(interfaceC4234oo0OO01.OooOoO(Short.valueOf(s)));
        }
        return linkedHashMap;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, List<Byte>>> M o0oooooO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (byte b : bArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Byte.valueOf(b));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, List<V>>> M o0oooooo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (byte b : bArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(Byte.valueOf(b)));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Boolean oO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Comparator<? super Boolean> comparator) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            boolean z2 = zArr[it.OooO0O0()];
            if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) < 0) {
                z = z2;
            }
        }
        return Boolean.valueOf(z);
    }

    @InterfaceC0687Ja
    public static final Double oO0(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[dArr.length - 1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, List<V>>> M oO000(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (long j : jArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(Long.valueOf(j)));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, List<V>>> M oO00000(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (char c : cArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(Character.valueOf(c)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, List<Double>>> M oO00000o(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (double d : dArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Double.valueOf(d));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, List<V>>> M oO0000O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (double d : dArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(Double.valueOf(d)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, List<Float>>> M oO0000Oo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (float f : fArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(f));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, List<Integer>>> M oO0000o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (int i : iArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Integer.valueOf(i));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, List<V>>> M oO0000o0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (float f : fArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(Float.valueOf(f)));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, List<V>>> M oO0000oO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (int i : iArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(Integer.valueOf(i)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, List<Long>>> M oO0000oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (long j : jArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Long.valueOf(j));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, List<V>>> M oO000O(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (boolean z : zArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(Boolean.valueOf(z)));
        }
        return m;
    }

    @InterfaceC1993ka
    public static final <T, K, M extends Map<? super K, List<T>>> M oO000O0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (T t : tArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T, K, V, M extends Map<? super K, List<V>>> M oO000O0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (T t : tArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(t));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <K, V, M extends Map<? super K, List<V>>> M oO000O0o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends K> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends V> interfaceC4234oo0OO01) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO01, "valueTransform");
        for (short s : sArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(interfaceC4234oo0OO01.OooOoO(Short.valueOf(s)));
        }
        return m;
    }

    public static <T> int oO000OOo(@InterfaceC1993ka T[] tArr, T t) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (C4897ooooo0.OooO0oO(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final int oO000Oo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int oO000Oo0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int oO000OoO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int oO000Ooo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int oO000o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[length])).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final int oO000o0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[length])).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final int oO000o00(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int oO000o0o(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[length])).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final int oO000oO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[length])).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final int oO000oO0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[length])).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final int oO000oOO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[length])).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    @InterfaceC1993ka
    public static final Set<Byte> oO000oOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Iterable<Byte> iterable) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Byte> setOo0oOO = oo0oOO(bArr);
        C3115o0oooo.o0000oO(setOo0oOO, iterable);
        return setOo0oOO;
    }

    @InterfaceC1993ka
    public static final Set<Double> oO000oo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Iterable<Double> iterable) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Double> setOo0oOOO = oo0oOOO(dArr);
        C3115o0oooo.o0000oO(setOo0oOOO, iterable);
        return setOo0oOOO;
    }

    @InterfaceC1993ka
    public static final Set<Character> oO000oo0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Iterable<Character> iterable) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Character> setOo0oOOO0 = oo0oOOO0(cArr);
        C3115o0oooo.o0000oO(setOo0oOOO0, iterable);
        return setOo0oOOO0;
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00O(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr.length == 0;
    }

    @InterfaceC1993ka
    public static final Set<Short> oO00O0o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Iterable<Short> iterable) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Short> setOo0oOo0O = oo0oOo0O(sArr);
        C3115o0oooo.o0000oO(setOo0oOo0O, iterable);
        return setOo0oOo0O;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> oO00O0o0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<T> setOo0oOo0 = oo0oOo0(tArr);
        C3115o0oooo.o0000oO(setOo0oOo0, iterable);
        return setOo0oOo0;
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00O0oO(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr.length == 0;
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00O0oo(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr.length == 0;
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00OO(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr.length == 0;
    }

    @InterfaceC4629ooOoO0
    public static final <T> boolean oO00OO0O(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr.length == 0;
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00OOO(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr.length == 0;
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00OOOo(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return !(bArr.length == 0);
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00OOo0(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return !(fArr.length == 0);
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00OOoO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return !(jArr.length == 0);
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00OOoo(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return !(sArr.length == 0);
    }

    @InterfaceC1993ka
    public static final <A extends Appendable> A oO00Oo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Float, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (float f : fArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            a.append(interfaceC4234oo0OO00 != null ? interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)) : String.valueOf(f));
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    @InterfaceC1993ka
    public static final <A extends Appendable> A oO00Oo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Byte, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            a.append(interfaceC4234oo0OO00 != null ? interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)) : String.valueOf((int) b));
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO00Oo00(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return !(zArr.length == 0);
    }

    @InterfaceC1993ka
    public static final <A extends Appendable> A oO00Oo0O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Character, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (char c : cArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (interfaceC4234oo0OO00 != null) {
                a.append(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)));
            } else {
                a.append(c);
            }
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    @InterfaceC1993ka
    public static final <A extends Appendable> A oO00Oo0o(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Double, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (double d : dArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            a.append(interfaceC4234oo0OO00 != null ? interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)) : String.valueOf(d));
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    @InterfaceC1993ka
    public static final <A extends Appendable> A oO00OoO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Long, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (long j : jArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            a.append(interfaceC4234oo0OO00 != null ? interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)) : String.valueOf(j));
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    @InterfaceC1993ka
    public static final <A extends Appendable> A oO00OoO0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Integer, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (int i3 : iArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            a.append(interfaceC4234oo0OO00 != null ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i3)) : String.valueOf(i3));
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    @InterfaceC1993ka
    public static final <A extends Appendable> A oO00OoOO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Short, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (short s : sArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            a.append(interfaceC4234oo0OO00 != null ? interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)) : String.valueOf((int) s));
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final char oO00o(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length != 0) {
            return cArr[o0ooO000(cArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC1993ka
    public static final String oO00o0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Long, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) oO00OoO(jArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final String oO00o00O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Character, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) oO00Oo0O(cArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final String oO00o00o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Float, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) oO00Oo(fArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final String oO00o0O(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Boolean, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) oO0oOOOo(zArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final String oO00o0O0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Short, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) oO00OoOO(sArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String oO00o0OO(char[] cArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return oO00o00O(cArr, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    public static /* synthetic */ String oO00o0Oo(float[] fArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return oO00o00o(fArr, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    public static /* synthetic */ String oO00o0o(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return oO0OOOoo(objArr, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    public static /* synthetic */ String oO00o0o0(long[] jArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return oO00o0(jArr, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    public static /* synthetic */ String oO00o0oO(boolean[] zArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return oO00o0O(zArr, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    public static final byte oO00o0oo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                byte b = bArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                    return b;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final float oO00oO0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length != 0) {
            return fArr[o0ooO00O(fArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final double oO00oO00(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                double d = dArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                    return d;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final int oO00oO0O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                int i2 = iArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)).booleanValue()) {
                    return i2;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final <T> T oO00oO0o(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[o0ooO0OO(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static short oO00oOO(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length != 0) {
            return sArr[o0ooO0Oo(sArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final <T> T oO00oOO0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                T t = tArr[length];
                if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                    return t;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final boolean oO00oOOo(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (zArr.length != 0) {
            return zArr[o0ooO0o0(zArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int oO00oOo(@InterfaceC1993ka char[] cArr, char c) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (c == cArr[length]) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static int oO00oOo0(@InterfaceC1993ka byte[] bArr, byte b) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (b == bArr[length]) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static int oO00ooO(@InterfaceC1993ka long[] jArr, long j) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (j == jArr[length]) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static int oO00ooO0(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (i == iArr[length]) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    public static int oO00ooOO(@InterfaceC1993ka short[] sArr, short s) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (s == sArr[length]) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final int oO00ooOo(@InterfaceC1993ka boolean[] zArr, boolean z) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (z == zArr[length]) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    @InterfaceC0687Ja
    public static final Byte oO00ooo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[bArr.length - 1]);
    }

    @InterfaceC0687Ja
    public static final Boolean oO00ooo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = zArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            boolean z = zArr[length];
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                return Boolean.valueOf(z);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    @InterfaceC0687Ja
    public static final Character oO00oooo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = cArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            char c = cArr[length];
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                return Character.valueOf(c);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Short, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Short.valueOf(sArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b : bArr) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)));
        }
        return arrayList;
    }

    @InterfaceC0687Ja
    public static final Integer oO0O00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = iArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            int i2 = iArr[length];
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2)).booleanValue()) {
                return Integer.valueOf(i2);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    @InterfaceC0687Ja
    public static final Double oO0O000(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = dArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            double d = dArr[length];
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                return Double.valueOf(d);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    @InterfaceC0687Ja
    public static final Integer oO0O000o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[iArr.length - 1]);
    }

    @InterfaceC0687Ja
    public static final Long oO0O00O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[jArr.length - 1]);
    }

    @InterfaceC0687Ja
    public static final <T> T oO0O00o(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[tArr.length - 1];
    }

    @InterfaceC0687Ja
    public static final Long oO0O00o0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = jArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            long j = jArr[length];
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                return Long.valueOf(j);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    @InterfaceC0687Ja
    public static final <T> T oO0O00oO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = tArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            T t = tArr[length];
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return t;
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    @InterfaceC0687Ja
    public static final Short oO0O00oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[sArr.length - 1]);
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s : sArr) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0O0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0O00(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c : cArr) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0O0o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0OO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)));
        }
        return arrayList;
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO0O0OOO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr.length == 0;
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO0O0OOo(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr.length == 0;
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0Oo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Float, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(fArr.length);
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Float.valueOf(fArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0Oo0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Double, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(dArr.length);
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Double.valueOf(dArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final Set<Integer> oO0O0OoO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Integer> setOo0oOOo0 = oo0oOOo0(iArr);
        C3115o0oooo.o0000oO(setOo0oOOo0, iterable);
        return setOo0oOOo0;
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> oO0O0o(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t : tArr) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(t));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0o0O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(iArr.length);
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Integer.valueOf(iArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> oO0O0oO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(tArr.length);
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> oO0O0oO0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Long, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(jArr.length);
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Long.valueOf(jArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> oO0O0oOO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            R rOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]);
            if (rOoooo00 != null) {
                arrayList.add(rOoooo00);
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C oO0O0oOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            R rOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]);
            if (rOoooo00 != null) {
                c.add(rOoooo00);
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0O0oo0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(cArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0O0ooO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Integer.valueOf(iArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0O0ooo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Long, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Long.valueOf(jArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oO0OO(long[] jArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Long, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Long.valueOf(jArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0OO00(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Boolean, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Boolean.valueOf(zArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC3490oOO0O(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfLast { it == element }' instead to continue using this behavior, or '.asList().lastIndexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC0661Il(expression = "indexOfLast { it == element }", imports = {}))
    public static final /* synthetic */ int oO0OO00O(double[] dArr, double d) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (d == dArr[length]) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final short oO0OO00o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                short s = sArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                    return s;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC1993ka
    public static final <T, R> List<R> oO0OO0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            if (rOooOoO != null) {
                arrayList.add(rOooOoO);
            }
        }
        return arrayList;
    }

    public static final int oO0OO0OO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C oO0OO0Oo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (T t : tArr) {
            R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
            if (rOooOoO != null) {
                c.add(rOooOoO);
            }
        }
        return c;
    }

    public static final char oO0OO0oO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char c = cArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                    return c;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static int oO0OO0oo(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0OOO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (char c2 : cArr) {
            c.add(interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2)));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0OOO0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (byte b : bArr) {
            c.add(interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final String oO0OOO00(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Byte, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) oO00Oo0(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public static byte oO0OOO0O(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length != 0) {
            return bArr[o0oo0ooo(bArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static /* synthetic */ String oO0OOO0o(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return ooOOo0(iArr, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0OOOO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (int i : iArr) {
            c.add(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0OOOO0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (float f : fArr) {
            c.add(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        return c;
    }

    public static /* synthetic */ String oO0OOOOo(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return oO0OOO00(bArr, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0OOOo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (long j : jArr) {
            c.add(interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)));
        }
        return c;
    }

    public static /* synthetic */ String oO0OOOo0(short[] sArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return oO00o0O0(sArr, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    public static /* synthetic */ String oO0OOOoO(double[] dArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return oO0OOoOO(dArr, charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final <T> String oO0OOOoo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super T, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) oOOoOOO0(tArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0OOo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (short s : sArr) {
            c.add(interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C oO0OOo0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (T t : tArr) {
            c.add(interfaceC4234oo0OO00.OooOoO(t));
        }
        return c;
    }

    public static final <T> int oO0OOo0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(tArr[i]).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int oO0OOo0o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0OOoO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (boolean z : zArr) {
            c.add(interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)));
        }
        return c;
    }

    @InterfaceC3490oOO0O(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfFirst { it == element }' instead to continue using this behavior, or '.asList().indexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC0661Il(expression = "indexOfFirst { it == element }", imports = {}))
    public static final /* synthetic */ int oO0OOoO0(double[] dArr, double d) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            if (d == dArr[i]) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC1993ka
    public static final String oO0OOoOO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Double, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) oO00Oo0o(dArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    public static final int oO0OOoo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static int oO0OOooO(@InterfaceC1993ka long[] jArr, long j) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (j == jArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static int oO0OOooo(@InterfaceC1993ka byte[] bArr, byte b) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (b == bArr[i]) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC4821oooOooO0(name = "flatMapIndexedIterable")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oO0Oo(int[] iArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, ? extends Iterable<? extends R>> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            C3115o0oooo.oo000o(arrayList, interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Integer.valueOf(iArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Byte oO0Oo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int iO0oo0ooo = o0oo0ooo(bArr);
        if (iO0oo0ooo == 0) {
            return Byte.valueOf(b);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                b = b2;
                rOooOoO = rOooOoO2;
            }
        }
        return Byte.valueOf(b);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Boolean oO0Oo00(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int iO0ooO0o0 = o0ooO0o0(zArr);
        if (iO0ooO0o0 == 0) {
            return Boolean.valueOf(z);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0o0).iterator();
        while (it.hasNext()) {
            boolean z2 = zArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                z = z2;
                rOooOoO = rOooOoO2;
            }
        }
        return Boolean.valueOf(z);
    }

    @InterfaceC0687Ja
    public static final Float oO0Oo00O(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Character oO0Oo0O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int iO0ooO000 = o0ooO000(cArr);
        if (iO0ooO000 == 0) {
            return Character.valueOf(c);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO000).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                c = c2;
                rOooOoO = rOooOoO2;
            }
        }
        return Character.valueOf(c);
    }

    @InterfaceC1993ka
    public static final Set<Float> oO0Oo0Oo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Iterable<Float> iterable) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Float> setOo0oOOOo = oo0oOOOo(fArr);
        C3115o0oooo.o0000oO(setOo0oOOOo, iterable);
        return setOo0oOOOo;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Float oO0Oo0o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        int iO0ooO00O = o0ooO00O(fArr);
        if (iO0ooO00O == 0) {
            return Float.valueOf(f);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00O).iterator();
        while (it.hasNext()) {
            float f2 = fArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                f = f2;
                rOooOoO = rOooOoO2;
            }
        }
        return Float.valueOf(f);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Double oO0Oo0o0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        int iO0ooO00 = o0ooO00(dArr);
        if (iO0ooO00 == 0) {
            return Double.valueOf(d);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00).iterator();
        while (it.hasNext()) {
            double d2 = dArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                d = d2;
                rOooOoO = rOooOoO2;
            }
        }
        return Double.valueOf(d);
    }

    @InterfaceC3490oOO0O(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfFirst { it == element }' instead to continue using this behavior, or '.asList().indexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC0661Il(expression = "indexOfFirst { it == element }", imports = {}))
    public static final /* synthetic */ int oO0Oo0oo(float[] fArr, float f) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            if (f == fArr[i]) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T, R extends Comparable<? super R>> T oO0OoO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int iO0ooO0OO = o0ooO0OO(tArr);
        if (iO0ooO0OO == 0) {
            return t;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0OO).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(t2);
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                t = t2;
                rOooOoO = rOooOoO2;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Long oO0OoO0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int iO0ooO0O = o0ooO0O(jArr);
        if (iO0ooO0O == 0) {
            return Long.valueOf(j);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0O).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                j = j2;
                rOooOoO = rOooOoO2;
            }
        }
        return Long.valueOf(j);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Integer oO0OoO00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int iO0ooO00o = o0ooO00o(iArr);
        if (iO0ooO00o == 0) {
            return Integer.valueOf(i);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00o).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                i = i2;
                rOooOoO = rOooOoO2;
            }
        }
        return Integer.valueOf(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Short oO0OoOO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        if (iO0ooO0Oo == 0) {
            return Short.valueOf(s);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                s = s2;
                rOooOoO = rOooOoO2;
            }
        }
        return Short.valueOf(s);
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC1993ka
    public static final <T, K> InterfaceC4380oo0ooOOO<T, K> oO0OoOO0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        return new C2594OooOOoo(tArr, interfaceC4234oo0OO00);
    }

    public static final int oO0OoOOO(@InterfaceC1993ka char[] cArr, char c) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            if (c == cArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static int oO0OoOoO(@InterfaceC1993ka short[] sArr, short s) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (s == sArr[i]) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> char oO0Ooo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c = cArr[0];
        int iO0ooO000 = o0ooO000(cArr);
        if (iO0ooO000 == 0) {
            return c;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO000).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                c = c2;
                rOooOoO = rOooOoO2;
            }
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> byte oO0Ooo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = bArr[0];
        int iO0oo0ooo = o0oo0ooo(bArr);
        if (iO0oo0ooo == 0) {
            return b;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                b = b2;
                rOooOoO = rOooOoO2;
            }
        }
        return b;
    }

    public static final <T> int oO0Ooo0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(tArr[length]).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final int oO0Ooo0o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[length])).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> double oO0OooO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double d = dArr[0];
        int iO0ooO00 = o0ooO00(dArr);
        if (iO0ooO00 == 0) {
            return d;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00).iterator();
        while (it.hasNext()) {
            double d2 = dArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                d = d2;
                rOooOoO = rOooOoO2;
            }
        }
        return d;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oO0OooO0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        for (double d : dArr) {
            c.add(interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)));
        }
        return c;
    }

    public static long oO0OooOo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length != 0) {
            return jArr[o0ooO0O(jArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> float oO0Oooo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float f = fArr[0];
        int iO0ooO00O = o0ooO00O(fArr);
        if (iO0ooO00O == 0) {
            return f;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00O).iterator();
        while (it.hasNext()) {
            float f2 = fArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                f = f2;
                rOooOoO = rOooOoO2;
            }
        }
        return f;
    }

    public static final float oO0OoooO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                float f = fArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                    return f;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, List<Short>>> M oO0Ooooo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (short s : sArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Short.valueOf(s));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0o(int[] iArr, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> long oO0o000(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j = jArr[0];
        int iO0ooO0O = o0ooO0O(jArr);
        if (iO0ooO0O == 0) {
            return j;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0O).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                j = j2;
                rOooOoO = rOooOoO2;
            }
        }
        return j;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> int oO0o0000(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i = iArr[0];
        int iO0ooO00o = o0ooO00o(iArr);
        if (iO0ooO00o == 0) {
            return i;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00o).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                i = i2;
                rOooOoO = rOooOoO2;
            }
        }
        return i;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T oO0o000O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        int iO0ooO0OO = o0ooO0OO(tArr);
        if (iO0ooO0OO == 0) {
            return t;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0OO).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(t2);
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                t = t2;
                rOooOoO = rOooOoO2;
            }
        }
        return t;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> boolean oO0o000o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z = zArr[0];
        int iO0ooO0o0 = o0ooO0o0(zArr);
        if (iO0ooO0o0 == 0) {
            return z;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0o0).iterator();
        while (it.hasNext()) {
            boolean z2 = zArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                z = z2;
                rOooOoO = rOooOoO2;
            }
        }
        return z;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oO0o0O(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oO0o0O0(char[] cArr, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oO0o0O00(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oO0o0O0O(double[] dArr, InterfaceC4234oo0OO00<? super Double, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oO0o0O0o(float[] fArr, InterfaceC4234oo0OO00<? super Float, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double oO0o0OO(T[] tArr, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(tArr[0]).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oO0o0OO0(long[] jArr, InterfaceC4234oo0OO00<? super Long, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oO0o0OOO(short[] sArr, InterfaceC4234oo0OO00<? super Short, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oO0o0OOo(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oO0o0Oo(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oO0o0OoO(char[] cArr, InterfaceC4234oo0OO00<? super Character, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oO0o0Ooo(double[] dArr, InterfaceC4234oo0OO00<? super Double, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC1993ka
    public static final <K, M extends Map<? super K, List<Boolean>>> M oO0o0o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka M m, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(m, "destination");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        for (boolean z : zArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
            Object arrayList = m.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Boolean.valueOf(z));
        }
        return m;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oO0o0o0(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oO0o0o00(float[] fArr, InterfaceC4234oo0OO00<? super Float, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oO0o0o0O(long[] jArr, InterfaceC4234oo0OO00<? super Long, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> float oO0o0o0o(T[] tArr, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(tArr[0]).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oO0o0oO(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oO0o0oO0(short[] sArr, InterfaceC4234oo0OO00<? super Short, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0o0oOo(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0o0oo(char[] cArr, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0o0ooO(double[] dArr, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0o0ooo(float[] fArr, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oO0oO(float[] fArr, InterfaceC4234oo0OO00<? super Float, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0oO0(char[] cArr, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R oO0oO00(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(tArr[0]);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]);
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0oO000(long[] jArr, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0oO00o(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0oO0O(float[] fArr, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0oO0O0(double[] dArr, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0oO0OO(int[] iArr, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0oO0Oo(short[] sArr, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oO0oO0o0(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oO0oO0oO(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oO0oO0oo(char[] cArr, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Double oO0oOO0(T[] tArr, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(tArr[0]).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oO0oOO00(long[] jArr, InterfaceC4234oo0OO00<? super Long, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oO0oOO0O(short[] sArr, InterfaceC4234oo0OO00<? super Short, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oO0oOO0o(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oO0oOOO(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC4629ooOoO0
    public static final boolean oO0oOOO0(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return !(iArr.length == 0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oO0oOOOO(char[] cArr, InterfaceC4234oo0OO00<? super Character, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC1993ka
    public static final <A extends Appendable> A oO0oOOOo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Boolean, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (boolean z : zArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            a.append(interfaceC4234oo0OO00 != null ? interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)) : String.valueOf(z));
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oO0oOOo(float[] fArr, InterfaceC4234oo0OO00<? super Float, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oO0oOOo0(double[] dArr, InterfaceC4234oo0OO00<? super Double, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oO0oOOoO(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oO0oOOoo(long[] jArr, InterfaceC4234oo0OO00<? super Long, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oOo(byte[] bArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oO0oOo0(short[] sArr, InterfaceC4234oo0OO00<? super Short, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Float oO0oOo00(T[] tArr, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(tArr[0]).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oO0oOo0O(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oOoO(double[] dArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oOoO0(char[] cArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oO0oOoOO(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oOoOo(int[] iArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R oO0oOoo(T[] tArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(tArr[0]);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]);
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oOoo0(long[] jArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oOooO(short[] sArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oOooo(float[] fArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character oO0oo(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            if (C4897ooooo0.OooOo00(c, c2) < 0) {
                c = c2;
            }
        }
        return Character.valueOf(c);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oo0(double[] dArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oo000(boolean[] zArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oo00O(byte[] bArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oo00o(char[] cArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oo0O(int[] iArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oo0O0(float[] fArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oo0OO(long[] jArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R oO0oo0Oo(T[] tArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(tArr[0]);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]);
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oo0o(boolean[] zArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oO0oo0o0(short[] sArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Byte oO0oo0oo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            if (b < b2) {
                b = b2;
            }
        }
        return Byte.valueOf(b);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float oO0ooO(@InterfaceC1993ka Float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, fArr[it.OooO0O0()].floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double oO0ooO0(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dMax = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dMax = Math.max(dMax, dArr[it.OooO0O0()]);
        }
        return Double.valueOf(dMax);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T extends Comparable<? super T>> T oO0ooO00(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            if (t.compareTo(t2) < 0) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double oO0ooO0O(@InterfaceC1993ka Double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0].doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, dArr[it.OooO0O0()].doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float oO0ooO0o(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fMax = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fMax = Math.max(fMax, fArr[it.OooO0O0()]);
        }
        return Float.valueOf(fMax);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Long oO0ooOO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            if (j < j2) {
                j = j2;
            }
        }
        return Long.valueOf(j);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Integer oO0ooOO0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            if (i < i2) {
                i = i2;
            }
        }
        return Integer.valueOf(i);
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final char oO0oooO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            if (C4897ooooo0.OooOo00(c, c2) < 0) {
                c = c2;
            }
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final byte oO0oooO0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            if (b < b2) {
                b = b2;
            }
        }
        return b;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double oO0oooOO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dMax = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dMax = Math.max(dMax, dArr[it.OooO0O0()]);
        }
        return dMax;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float oO0oooOo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fMax = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fMax = Math.max(fMax, fArr[it.OooO0O0()]);
        }
        return fMax;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final long oO0oooo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            if (j < j2) {
                j = j2;
            }
        }
        return j;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final int oO0oooo0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            if (i < i2) {
                i = i2;
            }
        }
        return i;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final short oO0ooooo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            if (s < s2) {
                s = s2;
            }
        }
        return s;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO(int[] iArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oOO0(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final int oOO00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Comparator<? super Integer> comparator) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            if (comparator.compare(Integer.valueOf(i), Integer.valueOf(i2)) < 0) {
                i = i2;
            }
        }
        return i;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Integer oOO000(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Comparator<? super Integer> comparator) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            if (comparator.compare(Integer.valueOf(i), Integer.valueOf(i2)) < 0) {
                i = i2;
            }
        }
        return Integer.valueOf(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character oOO0000(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Comparator<? super Character> comparator) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            if (comparator.compare(Character.valueOf(c), Character.valueOf(c2)) < 0) {
                c = c2;
            }
        }
        return Character.valueOf(c);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Byte oOO00000(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Comparator<? super Byte> comparator) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            if (comparator.compare(Byte.valueOf(b), Byte.valueOf(b2)) < 0) {
                b = b2;
            }
        }
        return Byte.valueOf(b);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double oOO0000O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Comparator<? super Double> comparator) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            double d2 = dArr[it.OooO0O0()];
            if (comparator.compare(Double.valueOf(d), Double.valueOf(d2)) < 0) {
                d = d2;
            }
        }
        return Double.valueOf(d);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float oOO0000o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Comparator<? super Float> comparator) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            float f2 = fArr[it.OooO0O0()];
            if (comparator.compare(Float.valueOf(f), Float.valueOf(f2)) < 0) {
                f = f2;
            }
        }
        return Float.valueOf(f);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Long oOO000O0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Comparator<? super Long> comparator) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            if (comparator.compare(Long.valueOf(j), Long.valueOf(j2)) < 0) {
                j = j2;
            }
        }
        return Long.valueOf(j);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T> T oOO000OO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            if (comparator.compare(t, t2) < 0) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Short oOO000Oo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Comparator<? super Short> comparator) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            if (comparator.compare(Short.valueOf(s), Short.valueOf(s2)) < 0) {
                s = s2;
            }
        }
        return Short.valueOf(s);
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final char oOO000o(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Comparator<? super Character> comparator) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            if (comparator.compare(Character.valueOf(c), Character.valueOf(c2)) < 0) {
                c = c2;
            }
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final byte oOO000o0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Comparator<? super Byte> comparator) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            if (comparator.compare(Byte.valueOf(b), Byte.valueOf(b2)) < 0) {
                b = b2;
            }
        }
        return b;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double oOO000oO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Comparator<? super Double> comparator) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double d = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            double d2 = dArr[it.OooO0O0()];
            if (comparator.compare(Double.valueOf(d), Double.valueOf(d2)) < 0) {
                d = d2;
            }
        }
        return d;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float oOO000oo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Comparator<? super Float> comparator) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float f = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            float f2 = fArr[it.OooO0O0()];
            if (comparator.compare(Float.valueOf(f), Float.valueOf(f2)) < 0) {
                f = f2;
            }
        }
        return f;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T> T oOO00O0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            if (comparator.compare(t, t2) < 0) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final long oOO00O00(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Comparator<? super Long> comparator) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            if (comparator.compare(Long.valueOf(j), Long.valueOf(j2)) < 0) {
                j = j2;
            }
        }
        return j;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final short oOO00O0O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Comparator<? super Short> comparator) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            if (comparator.compare(Short.valueOf(s), Short.valueOf(s2)) < 0) {
                s = s2;
            }
        }
        return s;
    }

    @InterfaceC4821oooOooO0(name = "maxWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final boolean oOO00O0o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Comparator<? super Boolean> comparator) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z = zArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            boolean z2 = zArr[it.OooO0O0()];
            if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) < 0) {
                z = z2;
            }
        }
        return z;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Byte oOO00OO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int iO0oo0ooo = o0oo0ooo(bArr);
        if (iO0oo0ooo == 0) {
            return Byte.valueOf(b);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                b = b2;
                rOooOoO = rOooOoO2;
            }
        }
        return Byte.valueOf(b);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Boolean oOO00OO0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int iO0ooO0o0 = o0ooO0o0(zArr);
        if (iO0ooO0o0 == 0) {
            return Boolean.valueOf(z);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0o0).iterator();
        while (it.hasNext()) {
            boolean z2 = zArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                z = z2;
                rOooOoO = rOooOoO2;
            }
        }
        return Boolean.valueOf(z);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Character oOO00OOO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int iO0ooO000 = o0ooO000(cArr);
        if (iO0ooO000 == 0) {
            return Character.valueOf(c);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO000).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                c = c2;
                rOooOoO = rOooOoO2;
            }
        }
        return Character.valueOf(c);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Double oOO00OOo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        int iO0ooO00 = o0ooO00(dArr);
        if (iO0ooO00 == 0) {
            return Double.valueOf(d);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00).iterator();
        while (it.hasNext()) {
            double d2 = dArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                d = d2;
                rOooOoO = rOooOoO2;
            }
        }
        return Double.valueOf(d);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Integer oOO00Oo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int iO0ooO00o = o0ooO00o(iArr);
        if (iO0ooO00o == 0) {
            return Integer.valueOf(i);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00o).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                i = i2;
                rOooOoO = rOooOoO2;
            }
        }
        return Integer.valueOf(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Float oOO00Oo0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        int iO0ooO00O = o0ooO00O(fArr);
        if (iO0ooO00O == 0) {
            return Float.valueOf(f);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00O).iterator();
        while (it.hasNext()) {
            float f2 = fArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                f = f2;
                rOooOoO = rOooOoO2;
            }
        }
        return Float.valueOf(f);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Short oOO00Ooo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        if (iO0ooO0Oo == 0) {
            return Short.valueOf(s);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                s = s2;
                rOooOoO = rOooOoO2;
            }
        }
        return Short.valueOf(s);
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> long oOO00o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j = jArr[0];
        int iO0ooO0O = o0ooO0O(jArr);
        if (iO0ooO0O == 0) {
            return j;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0O).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                j = j2;
                rOooOoO = rOooOoO2;
            }
        }
        return j;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> char oOO00o0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c = cArr[0];
        int iO0ooO000 = o0ooO000(cArr);
        if (iO0ooO000 == 0) {
            return c;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO000).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                c = c2;
                rOooOoO = rOooOoO2;
            }
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> byte oOO00o00(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = bArr[0];
        int iO0oo0ooo = o0oo0ooo(bArr);
        if (iO0oo0ooo == 0) {
            return b;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0oo0ooo).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                b = b2;
                rOooOoO = rOooOoO2;
            }
        }
        return b;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> float oOO00o0O(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float f = fArr[0];
        int iO0ooO00O = o0ooO00O(fArr);
        if (iO0ooO00O == 0) {
            return f;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00O).iterator();
        while (it.hasNext()) {
            float f2 = fArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                f = f2;
                rOooOoO = rOooOoO2;
            }
        }
        return f;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> int oOO00o0o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i = iArr[0];
        int iO0ooO00o = o0ooO00o(iArr);
        if (iO0ooO00o == 0) {
            return i;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00o).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                i = i2;
                rOooOoO = rOooOoO2;
            }
        }
        return i;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T oOO00oO0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        int iO0ooO0OO = o0ooO0OO(tArr);
        if (iO0ooO0OO == 0) {
            return t;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0OO).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(t2);
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                t = t2;
                rOooOoO = rOooOoO2;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oOO00oOO(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oOO00oOo(char[] cArr, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oOO00oo(double[] dArr, InterfaceC4234oo0OO00<? super Double, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oOO00ooO(float[] fArr, InterfaceC4234oo0OO00<? super Float, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> double oOO00ooo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double d = dArr[0];
        int iO0ooO00 = o0ooO00(dArr);
        if (iO0ooO00 == 0) {
            return d;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO00).iterator();
        while (it.hasNext()) {
            double d2 = dArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                d = d2;
                rOooOoO = rOooOoO2;
            }
        }
        return d;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oOO0O(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oOO0O0(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double oOO0O000(T[] tArr, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(tArr[0]).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oOO0O00O(short[] sArr, InterfaceC4234oo0OO00<? super Short, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oOO0O00o(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oOO0O0O(double[] dArr, InterfaceC4234oo0OO00<? super Double, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oOO0O0O0(char[] cArr, InterfaceC4234oo0OO00<? super Character, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oOO0O0OO(float[] fArr, InterfaceC4234oo0OO00<? super Float, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oOO0O0Oo(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> float oOO0O0o(T[] tArr, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(tArr[0]).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oOO0O0o0(long[] jArr, InterfaceC4234oo0OO00<? super Long, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final float oOO0O0oo(short[] sArr, InterfaceC4234oo0OO00<? super Short, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()])).floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0OO(float[] fArr, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0OO0(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0OO0O(char[] cArr, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0OO0o(double[] dArr, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0OOO(int[] iArr, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0OOOO(long[] jArr, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R oOO0OOOo(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(tArr[0]);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]);
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0OOo(short[] sArr, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0OOoO(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0OOoo(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0Oo(long[] jArr, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0Oo0(double[] dArr, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0Oo00(char[] cArr, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0Oo0O(float[] fArr, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0Oo0o(int[] iArr, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R oOO0OoO0(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(tArr[0]);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]);
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0o0O(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOO0o0O0(short[] sArr, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oOO0o0OO(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oOO0o0Oo(char[] cArr, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oOO0o0o(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oOO0o0o0(float[] fArr, InterfaceC4234oo0OO00<? super Float, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oOO0o0oO(long[] jArr, InterfaceC4234oo0OO00<? super Long, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Double oOO0o0oo(T[] tArr, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(tArr[0]).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oOO0oO(double[] dArr, InterfaceC4234oo0OO00<? super Double, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oOO0oO0(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oOO0oO00(short[] sArr, InterfaceC4234oo0OO00<? super Short, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oOO0oO0O(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oOO0oO0o(char[] cArr, InterfaceC4234oo0OO00<? super Character, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oOO0oOO(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oOO0oOO0(float[] fArr, InterfaceC4234oo0OO00<? super Float, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oOO0oOOO(long[] jArr, InterfaceC4234oo0OO00<? super Long, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> Float oOO0oOOo(T[] tArr, InterfaceC4234oo0OO00<? super T, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(tArr[0]).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oOO0oOo(short[] sArr, InterfaceC4234oo0OO00<? super Short, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Float oOO0oOoO(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        float fFloatValue = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0])).floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()])).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0oOoo(byte[] bArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0oo(long[] jArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0oo0(double[] dArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0oo00(char[] cArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0oo0O(float[] fArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0oo0o(int[] iArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R oOO0ooO0(T[] tArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(tArr[0]);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]);
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0ooOO(short[] sArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0ooOo(boolean[] zArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0ooo(char[] cArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (cArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0ooo0(byte[] bArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (bArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0oooO(double[] dArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOO0oooo(float[] fArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (fArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T> T oOOO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            if (comparator.compare(t, t2) > 0) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float oOOO0(@InterfaceC1993ka Float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, fArr[it.OooO0O0()].floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOOO00(boolean[] zArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOOO000(long[] jArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R> R oOOO000o(T[] tArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(tArr[0]);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]);
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Byte oOOO00O(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            if (b > b2) {
                b = b2;
            }
        }
        return Byte.valueOf(b);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character oOOO00Oo(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            if (C4897ooooo0.OooOo00(c, c2) > 0) {
                c = c2;
            }
        }
        return Character.valueOf(c);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double oOOO00o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dMin = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dMin = Math.min(dMin, dArr[it.OooO0O0()]);
        }
        return Double.valueOf(dMin);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T extends Comparable<? super T>> T oOOO00o0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            if (t.compareTo(t2) > 0) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double oOOO00oO(@InterfaceC1993ka Double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0].doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, dArr[it.OooO0O0()].doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float oOOO00oo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        float fMin = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fMin = Math.min(fMin, fArr[it.OooO0O0()]);
        }
        return Float.valueOf(fMin);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Integer oOOO0O0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            if (i > i2) {
                i = i2;
            }
        }
        return Integer.valueOf(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Long oOOO0O0o(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            if (j > j2) {
                j = j2;
            }
        }
        return Long.valueOf(j);
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final byte oOOO0OO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            if (b > b2) {
                b = b2;
            }
        }
        return b;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Short oOOO0OO0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            if (s > s2) {
                s = s2;
            }
        }
        return Short.valueOf(s);
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final char oOOO0OOO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            if (C4897ooooo0.OooOo00(c, c2) > 0) {
                c = c2;
            }
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double oOOO0OOo(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dMin = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dMin = Math.min(dMin, dArr[it.OooO0O0()]);
        }
        return dMin;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double oOOO0Oo(@InterfaceC1993ka Double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = dArr[0].doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, dArr[it.OooO0O0()].doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float oOOO0OoO(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fMin = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fMin = Math.min(fMin, fArr[it.OooO0O0()]);
        }
        return fMin;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float oOOO0Ooo(@InterfaceC1993ka Float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = fArr[0].floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, fArr[it.OooO0O0()].floatValue());
        }
        return fFloatValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Boolean oOOO0o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Comparator<? super Boolean> comparator) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            boolean z2 = zArr[it.OooO0O0()];
            if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) > 0) {
                z = z2;
            }
        }
        return Boolean.valueOf(z);
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final int oOOO0o0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            if (i > i2) {
                i = i2;
            }
        }
        return i;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final long oOOO0o0O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            if (j > j2) {
                j = j2;
            }
        }
        return j;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T oOOO0o0o(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            if (t.compareTo(t2) > 0) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character oOOO0oO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Comparator<? super Character> comparator) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            if (comparator.compare(Character.valueOf(c), Character.valueOf(c2)) > 0) {
                c = c2;
            }
        }
        return Character.valueOf(c);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Byte oOOO0oO0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Comparator<? super Byte> comparator) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            if (comparator.compare(Byte.valueOf(b), Byte.valueOf(b2)) > 0) {
                b = b2;
            }
        }
        return Byte.valueOf(b);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Long oOOO0oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Comparator<? super Long> comparator) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            if (comparator.compare(Long.valueOf(j), Long.valueOf(j2)) > 0) {
                j = j2;
            }
        }
        return Long.valueOf(j);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Integer oOOO0oo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Comparator<? super Integer> comparator) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            if (comparator.compare(Integer.valueOf(i), Integer.valueOf(i2)) > 0) {
                i = i2;
            }
        }
        return Integer.valueOf(i);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float oOOO0ooO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Comparator<? super Float> comparator) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            float f2 = fArr[it.OooO0O0()];
            if (comparator.compare(Float.valueOf(f), Float.valueOf(f2)) > 0) {
                f = f2;
            }
        }
        return Float.valueOf(f);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double oOOO0ooo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Comparator<? super Double> comparator) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            double d2 = dArr[it.OooO0O0()];
            if (comparator.compare(Double.valueOf(d), Double.valueOf(d2)) > 0) {
                d = d2;
            }
        }
        return Double.valueOf(d);
    }

    public static final boolean oOOOO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return dArr.length == 0;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final char oOOOO00(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Comparator<? super Character> comparator) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (cArr.length == 0) {
            throw new NoSuchElementException();
        }
        char c = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            char c2 = cArr[it.OooO0O0()];
            if (comparator.compare(Character.valueOf(c), Character.valueOf(c2)) > 0) {
                c = c2;
            }
        }
        return c;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final byte oOOOO000(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Comparator<? super Byte> comparator) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (bArr.length == 0) {
            throw new NoSuchElementException();
        }
        byte b = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            byte b2 = bArr[it.OooO0O0()];
            if (comparator.compare(Byte.valueOf(b), Byte.valueOf(b2)) > 0) {
                b = b2;
            }
        }
        return b;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float oOOOO00O(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Comparator<? super Float> comparator) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float f = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            float f2 = fArr[it.OooO0O0()];
            if (comparator.compare(Float.valueOf(f), Float.valueOf(f2)) > 0) {
                f = f2;
            }
        }
        return f;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final int oOOOO00o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Comparator<? super Integer> comparator) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int i2 = iArr[it.OooO0O0()];
            if (comparator.compare(Integer.valueOf(i), Integer.valueOf(i2)) > 0) {
                i = i2;
            }
        }
        return i;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <T> T oOOOO0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            if (comparator.compare(t, t2) > 0) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final long oOOOO0O0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Comparator<? super Long> comparator) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        long j = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            if (comparator.compare(Long.valueOf(j), Long.valueOf(j2)) > 0) {
                j = j2;
            }
        }
        return j;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Short oOOOO0OO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Comparator<? super Short> comparator) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            if (comparator.compare(Short.valueOf(s), Short.valueOf(s2)) > 0) {
                s = s2;
            }
        }
        return Short.valueOf(s);
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final short oOOOO0Oo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Comparator<? super Short> comparator) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            if (comparator.compare(Short.valueOf(s), Short.valueOf(s2)) > 0) {
                s = s2;
            }
        }
        return s;
    }

    public static final boolean oOOOO0o(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return bArr.length == 0;
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final boolean oOOOO0o0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Comparator<? super Boolean> comparator) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z = zArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            boolean z2 = zArr[it.OooO0O0()];
            if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) > 0) {
                z = z2;
            }
        }
        return z;
    }

    public static final boolean oOOOO0oO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean oOOOO0oo(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return cArr.length == 0;
    }

    @InterfaceC4821oooOooO0(name = "minOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final short oOOOOO(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            if (s > s2) {
                s = s2;
            }
        }
        return s;
    }

    public static final boolean oOOOOOoo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean oOOOOo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr.length == 0;
    }

    public static final boolean oOOOOo0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean oOOOOo00(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return fArr.length == 0;
    }

    public static final boolean oOOOOo0O(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr.length == 0;
    }

    public static final boolean oOOOOo0o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int i : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean oOOOOoO(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr.length == 0;
    }

    public static final boolean oOOOOoO0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean oOOOOoOO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (T t : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean oOOOOoo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean oOOOOoo0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr.length == 0;
    }

    public static final boolean oOOOOooO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return zArr.length == 0;
    }

    public static final boolean oOOOOooo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (boolean z : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final float[] oOOOo(float[] fArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Float, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Float.valueOf(fArr[i]));
            i++;
            i2++;
        }
        return fArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int[] oOOOo0(int[] iArr, InterfaceC4234oo0OO00<? super Integer, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (int i : iArr) {
            interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i));
        }
        return iArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final char[] oOOOo00(char[] cArr, InterfaceC4234oo0OO00<? super Character, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (char c : cArr) {
            interfaceC4234oo0OO00.OooOoO(Character.valueOf(c));
        }
        return cArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final byte[] oOOOo000(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (byte b : bArr) {
            interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b));
        }
        return bArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final double[] oOOOo00O(double[] dArr, InterfaceC4234oo0OO00<? super Double, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (double d : dArr) {
            interfaceC4234oo0OO00.OooOoO(Double.valueOf(d));
        }
        return dArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final float[] oOOOo00o(float[] fArr, InterfaceC4234oo0OO00<? super Float, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (float f : fArr) {
            interfaceC4234oo0OO00.OooOoO(Float.valueOf(f));
        }
        return fArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final long[] oOOOo0O(long[] jArr, InterfaceC4234oo0OO00<? super Long, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (long j : jArr) {
            interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
        }
        return jArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <T> T[] oOOOo0OO(T[] tArr, InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (T t : tArr) {
            interfaceC4234oo0OO00.OooOoO(t);
        }
        return tArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final short[] oOOOo0Oo(short[] sArr, InterfaceC4234oo0OO00<? super Short, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (short s : sArr) {
            interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
        }
        return sArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final byte[] oOOOo0o(byte[] bArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Byte, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Byte.valueOf(bArr[i]));
            i++;
            i2++;
        }
        return bArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean[] oOOOo0o0(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        for (boolean z : zArr) {
            interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
        }
        return zArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final char[] oOOOo0oO(char[] cArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Character, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(cArr[i]));
            i++;
            i2++;
        }
        return cArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final double[] oOOOo0oo(double[] dArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Double, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Double.valueOf(dArr[i]));
            i++;
            i2++;
        }
        return dArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R> R oOOOoO(short[] sArr, Comparator<? super R> comparator, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()]));
            if (comparator.compare(rOooOoO, rOooOoO2) > 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final int[] oOOOoO00(int[] iArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Integer.valueOf(iArr[i]));
            i++;
            i2++;
        }
        return iArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final long[] oOOOoO0O(long[] jArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Long, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Long.valueOf(jArr[i]));
            i++;
            i2++;
        }
        return jArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <T> T[] oOOOoO0o(T[] tArr, InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]);
            i++;
            i2++;
        }
        return tArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final boolean[] oOOOoOO(boolean[] zArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Boolean, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Boolean.valueOf(zArr[i]));
            i++;
            i2++;
        }
        return zArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final short[] oOOOoOO0(short[] sArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Short, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Short.valueOf(sArr[i]));
            i++;
            i2++;
        }
        return sArr;
    }

    @InterfaceC1993ka
    public static final C1996kd<List<Byte>, List<Byte>> oOOOoOOO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (byte b : bArr) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue();
            Byte bValueOf = Byte.valueOf(b);
            if (zBooleanValue) {
                arrayList.add(bValueOf);
            } else {
                arrayList2.add(bValueOf);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC1993ka
    public static final C1996kd<List<Character>, List<Character>> oOOOoOOo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (char c : cArr) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue();
            Character chValueOf = Character.valueOf(c);
            if (zBooleanValue) {
                arrayList.add(chValueOf);
            } else {
                arrayList2.add(chValueOf);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC1993ka
    public static final C1996kd<List<Float>, List<Float>> oOOOoOo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (float f : fArr) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue();
            Float fValueOf = Float.valueOf(f);
            if (zBooleanValue) {
                arrayList.add(fValueOf);
            } else {
                arrayList2.add(fValueOf);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC1993ka
    public static final C1996kd<List<Double>, List<Double>> oOOOoOo0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (double d : dArr) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue();
            Double dValueOf = Double.valueOf(d);
            if (zBooleanValue) {
                arrayList.add(dValueOf);
            } else {
                arrayList2.add(dValueOf);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC1993ka
    public static final C1996kd<List<Integer>, List<Integer>> oOOOoOoO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i : iArr) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue();
            Integer numValueOf = Integer.valueOf(i);
            if (zBooleanValue) {
                arrayList.add(numValueOf);
            } else {
                arrayList2.add(numValueOf);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC1993ka
    public static final C1996kd<List<Boolean>, List<Boolean>> oOOOoo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (boolean z : zArr) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue();
            Boolean boolValueOf = Boolean.valueOf(z);
            if (zBooleanValue) {
                arrayList.add(boolValueOf);
            } else {
                arrayList2.add(boolValueOf);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC1993ka
    public static final C1996kd<List<Long>, List<Long>> oOOOoo0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (long j : jArr) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue();
            Long lValueOf = Long.valueOf(j);
            if (zBooleanValue) {
                arrayList.add(lValueOf);
            } else {
                arrayList2.add(lValueOf);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC4821oooOooO0(name = "minWithOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double oOOOoo00(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Comparator<? super Double> comparator) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double d = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            double d2 = dArr[it.OooO0O0()];
            if (comparator.compare(Double.valueOf(d), Double.valueOf(d2)) > 0) {
                d = d2;
            }
        }
        return d;
    }

    @InterfaceC1993ka
    public static final <T> C1996kd<List<T>, List<T>> oOOOoo0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC1993ka
    public static final C1996kd<List<Short>, List<Short>> oOOOoo0o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (short s : sArr) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue();
            Short shValueOf = Short.valueOf(s);
            if (zBooleanValue) {
                arrayList.add(shValueOf);
            } else {
                arrayList2.add(shValueOf);
            }
        }
        return new C1996kd<>(arrayList, arrayList2);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final byte oOOOooO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (bArr.length != 0) {
            return bArr[abstractC5369vk.OooOOO0(bArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final byte oOOOooO0(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return oOOOooO(bArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final char oOOOooOO(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return oOOOooOo(cArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final char oOOOooOo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (cArr.length != 0) {
            return cArr[abstractC5369vk.OooOOO0(cArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final double oOOOooo0(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return oOOOoooO(dArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final double oOOOoooO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (dArr.length != 0) {
            return dArr[abstractC5369vk.OooOOO0(dArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final float oOOOoooo(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return oOOo0000(fArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Boolean oOOo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[abstractC5369vk.OooOOO0(zArr.length)]);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final long oOOo00(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (jArr.length != 0) {
            return jArr[abstractC5369vk.OooOOO0(jArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final int oOOo000(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return oOOo000O(iArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final float oOOo0000(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (fArr.length != 0) {
            return fArr[abstractC5369vk.OooOOO0(fArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.3")
    public static final int oOOo000O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (iArr.length != 0) {
            return iArr[abstractC5369vk.OooOOO0(iArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final long oOOo000o(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return oOOo00(jArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final <T> T oOOo00O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (tArr.length != 0) {
            return tArr[abstractC5369vk.OooOOO0(tArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <T> T oOOo00O0(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return (T) oOOo00O(tArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final short oOOo00Oo(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return oOOo00o0(sArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final boolean oOOo00o(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return oOOo00oO(zArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.3")
    public static final short oOOo00o0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (sArr.length != 0) {
            return sArr[abstractC5369vk.OooOOO0(sArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.3")
    public static final boolean oOOo00oO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (zArr.length != 0) {
            return zArr[abstractC5369vk.OooOOO0(zArr.length)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Boolean oOOo00oo(boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return oOOo0(zArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Character oOOo0O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[abstractC5369vk.OooOOO0(cArr.length)]);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Byte oOOo0O0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[abstractC5369vk.OooOOO0(bArr.length)]);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Byte oOOo0O00(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return oOOo0O0(bArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Character oOOo0O0O(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return oOOo0O(cArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Double oOOo0OO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[abstractC5369vk.OooOOO0(dArr.length)]);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Double oOOo0OO0(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return oOOo0OO(dArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Float oOOo0OOO(float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return oOOo0OOo(fArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Float oOOo0OOo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[abstractC5369vk.OooOOO0(fArr.length)]);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Integer oOOo0Oo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[abstractC5369vk.OooOOO0(iArr.length)]);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Integer oOOo0Oo0(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return oOOo0Oo(iArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Long oOOo0OoO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return oOOo0Ooo(jArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Long oOOo0Ooo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[abstractC5369vk.OooOOO0(jArr.length)]);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Short oOOo0o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[abstractC5369vk.OooOOO0(sArr.length)]);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <T> T oOOo0o0(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return (T) oOOo0o0O(tArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T> T oOOo0o0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[abstractC5369vk.OooOOO0(tArr.length)];
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final Short oOOo0o0o(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return oOOo0o(sArr, AbstractC5369vk.OooOOoo);
    }

    public static final char oOOo0oO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (cArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        char cCharValue = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            cCharValue = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cCharValue), Character.valueOf(cArr[it.OooO0O0()])).charValue();
        }
        return cCharValue;
    }

    public static final byte oOOo0oO0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Byte, ? super Byte, Byte> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (bArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bByteValue = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            bByteValue = interfaceC4244oo0OO0oo.Ooooo00(Byte.valueOf(bByteValue), Byte.valueOf(bArr[it.OooO0O0()])).byteValue();
        }
        return bByteValue;
    }

    public static final double oOOo0oOO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Double, ? super Double, Double> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (dArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        double dDoubleValue = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = interfaceC4244oo0OO0oo.Ooooo00(Double.valueOf(dDoubleValue), Double.valueOf(dArr[it.OooO0O0()])).doubleValue();
        }
        return dDoubleValue;
    }

    public static final float oOOo0oOo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super Float, Float> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (fArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        float fFloatValue = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fFloatValue), Float.valueOf(fArr[it.OooO0O0()])).floatValue();
        }
        return fFloatValue;
    }

    public static final int oOOo0oo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, Integer> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (iArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iIntValue = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            iIntValue = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(iIntValue), Integer.valueOf(iArr[it.OooO0O0()])).intValue();
        }
        return iIntValue;
    }

    public static final double oOOoO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Double, ? super Double, Double> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (dArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        double dDoubleValue = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            dDoubleValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Double.valueOf(dDoubleValue), Double.valueOf(dArr[iOooO0O0])).doubleValue();
        }
        return dDoubleValue;
    }

    public static final long oOOoO0O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, Long> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (jArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jLongValue = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            jLongValue = interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jLongValue), Long.valueOf(jArr[it.OooO0O0()])).longValue();
        }
        return jLongValue;
    }

    public static final <S, T extends S> S oOOoO0OO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (tArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sOoooo00 = (S) tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            sOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(sOoooo00, (Object) tArr[it.OooO0O0()]);
        }
        return sOoooo00;
    }

    public static final short oOOoO0Oo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Short, ? super Short, Short> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (sArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sShortValue = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            sShortValue = interfaceC4244oo0OO0oo.Ooooo00(Short.valueOf(sShortValue), Short.valueOf(sArr[it.OooO0O0()])).shortValue();
        }
        return sShortValue;
    }

    public static final boolean oOOoO0o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Boolean, ? super Boolean, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (zArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        boolean zBooleanValue = zArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            zBooleanValue = interfaceC4244oo0OO0oo.Ooooo00(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[it.OooO0O0()])).booleanValue();
        }
        return zBooleanValue;
    }

    public static final byte oOOoO0oO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Byte, ? super Byte, Byte> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (bArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bByteValue = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            bByteValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Byte.valueOf(bByteValue), Byte.valueOf(bArr[iOooO0O0])).byteValue();
        }
        return bByteValue;
    }

    public static final char oOOoO0oo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (cArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        char cCharValue = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            cCharValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Character.valueOf(cCharValue), Character.valueOf(cArr[iOooO0O0])).charValue();
        }
        return cCharValue;
    }

    public static final int oOOoOO00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Integer, ? super Integer, Integer> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (iArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iIntValue = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            iIntValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Integer.valueOf(iIntValue), Integer.valueOf(iArr[iOooO0O0])).intValue();
        }
        return iIntValue;
    }

    public static final long oOOoOO0O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Long, ? super Long, Long> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (jArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jLongValue = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            jLongValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Long.valueOf(jLongValue), Long.valueOf(jArr[iOooO0O0])).longValue();
        }
        return jLongValue;
    }

    public static final float oOOoOO0o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Float, ? super Float, Float> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (fArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        float fFloatValue = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            fFloatValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Float.valueOf(fFloatValue), Float.valueOf(fArr[iOooO0O0])).floatValue();
        }
        return fFloatValue;
    }

    public static final <S, T extends S> S oOOoOOO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (tArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sOooOo0o = (S) tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            sOooOo0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), sOooOo0o, (Object) tArr[iOooO0O0]);
        }
        return sOooOo0o;
    }

    @InterfaceC1993ka
    public static final <T, A extends Appendable> A oOOoOOO0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka A a, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super T, ? extends CharSequence> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(a, "buffer");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (T t : tArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            C1785hw.OooO0O0(a, t, interfaceC4234oo0OO00);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final short oOOoOOOO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Short, ? super Short, Short> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (sArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sShortValue = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            sShortValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Short.valueOf(sShortValue), Short.valueOf(sArr[iOooO0O0])).shortValue();
        }
        return sShortValue;
    }

    public static final boolean oOOoOOOo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Boolean, ? super Boolean, Boolean> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (zArr.length == 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        boolean zBooleanValue = zArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            zBooleanValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[iOooO0O0])).booleanValue();
        }
        return zBooleanValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Byte oOOoOOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Byte, ? super Byte, Byte> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (bArr.length == 0) {
            return null;
        }
        byte bByteValue = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            bByteValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Byte.valueOf(bByteValue), Byte.valueOf(bArr[iOooO0O0])).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Boolean oOOoOOo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Boolean, ? super Boolean, Boolean> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (zArr.length == 0) {
            return null;
        }
        boolean zBooleanValue = zArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            zBooleanValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[iOooO0O0])).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character oOOoOOoO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (cArr.length == 0) {
            return null;
        }
        char cCharValue = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            cCharValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Character.valueOf(cCharValue), Character.valueOf(cArr[iOooO0O0])).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double oOOoOOoo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Double, ? super Double, Double> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            dDoubleValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Double.valueOf(dDoubleValue), Double.valueOf(dArr[iOooO0O0])).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <S, T extends S> S oOOoOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (tArr.length == 0) {
            return null;
        }
        S sOooOo0o = (S) tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            sOooOo0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), sOooOo0o, (Object) tArr[iOooO0O0]);
        }
        return sOooOo0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float oOOoOo00(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Float, ? super Float, Float> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            fFloatValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Float.valueOf(fFloatValue), Float.valueOf(fArr[iOooO0O0])).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Integer oOOoOo0O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Integer, ? super Integer, Integer> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (iArr.length == 0) {
            return null;
        }
        int iIntValue = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            iIntValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Integer.valueOf(iIntValue), Integer.valueOf(iArr[iOooO0O0])).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Long oOOoOo0o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Long, ? super Long, Long> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (jArr.length == 0) {
            return null;
        }
        long jLongValue = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            jLongValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Long.valueOf(jLongValue), Long.valueOf(jArr[iOooO0O0])).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Boolean oOOoOoO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Boolean, ? super Boolean, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (zArr.length == 0) {
            return null;
        }
        boolean zBooleanValue = zArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            zBooleanValue = interfaceC4244oo0OO0oo.Ooooo00(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[it.OooO0O0()])).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Short oOOoOoO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Short, ? super Short, Short> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (sArr.length == 0) {
            return null;
        }
        short sShortValue = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            sShortValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(iOooO0O0), Short.valueOf(sShortValue), Short.valueOf(sArr[iOooO0O0])).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    @InterfaceC4629ooOoO0
    public static final <T> boolean oOOoOoOO(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return !(tArr.length == 0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Byte oOOoOoOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Byte, ? super Byte, Byte> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (bArr.length == 0) {
            return null;
        }
        byte bByteValue = bArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0oo0ooo(bArr)).iterator();
        while (it.hasNext()) {
            bByteValue = interfaceC4244oo0OO0oo.Ooooo00(Byte.valueOf(bByteValue), Byte.valueOf(bArr[it.OooO0O0()])).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Double oOOoOoo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Double, ? super Double, Double> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = interfaceC4244oo0OO0oo.Ooooo00(Double.valueOf(dDoubleValue), Double.valueOf(dArr[it.OooO0O0()])).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Character oOOoOoo0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (cArr.length == 0) {
            return null;
        }
        char cCharValue = cArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO000(cArr)).iterator();
        while (it.hasNext()) {
            cCharValue = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cCharValue), Character.valueOf(cArr[it.OooO0O0()])).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Float oOOoOooO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super Float, Float> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00O(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fFloatValue), Float.valueOf(fArr[it.OooO0O0()])).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    public static final boolean oOOoo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Boolean, ? super Boolean, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0o0 = o0ooO0o0(zArr);
        if (iO0ooO0o0 < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        boolean zBooleanValue = zArr[iO0ooO0o0];
        for (int i = iO0ooO0o0 - 1; i >= 0; i--) {
            zBooleanValue = interfaceC4244oo0OO0oo.Ooooo00(Boolean.valueOf(zArr[i]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return zBooleanValue;
    }

    public static final byte oOOoo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Byte, ? super Byte, Byte> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0oo0ooo = o0oo0ooo(bArr);
        if (iO0oo0ooo < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bByteValue = bArr[iO0oo0ooo];
        for (int i = iO0oo0ooo - 1; i >= 0; i--) {
            bByteValue = interfaceC4244oo0OO0oo.Ooooo00(Byte.valueOf(bArr[i]), Byte.valueOf(bByteValue)).byteValue();
        }
        return bByteValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Long oOOoo00(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, Long> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (jArr.length == 0) {
            return null;
        }
        long jLongValue = jArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            jLongValue = interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jLongValue), Long.valueOf(jArr[it.OooO0O0()])).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Integer oOOoo000(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, Integer> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (iArr.length == 0) {
            return null;
        }
        int iIntValue = iArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00o(iArr)).iterator();
        while (it.hasNext()) {
            iIntValue = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(iIntValue), Integer.valueOf(iArr[it.OooO0O0()])).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> S oOOoo00O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (tArr.length == 0) {
            return null;
        }
        S sOoooo00 = (S) tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            sOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(sOoooo00, (Object) tArr[it.OooO0O0()]);
        }
        return sOoooo00;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Short oOOoo00o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Short, ? super Short, Short> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (sArr.length == 0) {
            return null;
        }
        short sShortValue = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            sShortValue = interfaceC4244oo0OO0oo.Ooooo00(Short.valueOf(sShortValue), Short.valueOf(sArr[it.OooO0O0()])).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    public static final double oOOoo0O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Double, ? super Double, Double> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO00 = o0ooO00(dArr);
        if (iO0ooO00 < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        double dDoubleValue = dArr[iO0ooO00];
        for (int i = iO0ooO00 - 1; i >= 0; i--) {
            dDoubleValue = interfaceC4244oo0OO0oo.Ooooo00(Double.valueOf(dArr[i]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return dDoubleValue;
    }

    public static final char oOOoo0O0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO000 = o0ooO000(cArr);
        if (iO0ooO000 < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        char cCharValue = cArr[iO0ooO000];
        for (int i = iO0ooO000 - 1; i >= 0; i--) {
            cCharValue = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cArr[i]), Character.valueOf(cCharValue)).charValue();
        }
        return cCharValue;
    }

    public static final float oOOoo0OO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super Float, Float> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO00O = o0ooO00O(fArr);
        if (iO0ooO00O < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        float fFloatValue = fArr[iO0ooO00O];
        for (int i = iO0ooO00O - 1; i >= 0; i--) {
            fFloatValue = interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fArr[i]), Float.valueOf(fFloatValue)).floatValue();
        }
        return fFloatValue;
    }

    public static final int oOOoo0Oo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, Integer> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO00o = o0ooO00o(iArr);
        if (iO0ooO00o < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iIntValue = iArr[iO0ooO00o];
        for (int i = iO0ooO00o - 1; i >= 0; i--) {
            iIntValue = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(iArr[i]), Integer.valueOf(iIntValue)).intValue();
        }
        return iIntValue;
    }

    public static final long oOOoo0o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, Long> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0O = o0ooO0O(jArr);
        if (iO0ooO0O < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jLongValue = jArr[iO0ooO0O];
        for (int i = iO0ooO0O - 1; i >= 0; i--) {
            jLongValue = interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[i]), Long.valueOf(jLongValue)).longValue();
        }
        return jLongValue;
    }

    public static final <S, T extends S> S oOOoo0oO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super S, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0OO = o0ooO0OO(tArr);
        if (iO0ooO0OO < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sOoooo00 = (S) tArr[iO0ooO0OO];
        for (int i = iO0ooO0OO - 1; i >= 0; i--) {
            sOoooo00 = interfaceC4244oo0OO0oo.Ooooo00((Object) tArr[i], sOoooo00);
        }
        return sOoooo00;
    }

    public static final short oOOoo0oo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Short, ? super Short, Short> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        if (iO0ooO0Oo < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sShortValue = sArr[iO0ooO0Oo];
        for (int i = iO0ooO0Oo - 1; i >= 0; i--) {
            sShortValue = interfaceC4244oo0OO0oo.Ooooo00(Short.valueOf(sArr[i]), Short.valueOf(sShortValue)).shortValue();
        }
        return sShortValue;
    }

    public static final int oOOooO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Integer, ? super Integer, Integer> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO00o = o0ooO00o(iArr);
        if (iO0ooO00o < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        int iIntValue = iArr[iO0ooO00o];
        for (int i = iO0ooO00o - 1; i >= 0; i--) {
            iIntValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Integer.valueOf(iArr[i]), Integer.valueOf(iIntValue)).intValue();
        }
        return iIntValue;
    }

    public static final char oOOooO0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO000 = o0ooO000(cArr);
        if (iO0ooO000 < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        char cCharValue = cArr[iO0ooO000];
        for (int i = iO0ooO000 - 1; i >= 0; i--) {
            cCharValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Character.valueOf(cArr[i]), Character.valueOf(cCharValue)).charValue();
        }
        return cCharValue;
    }

    public static final byte oOOooO00(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Byte, ? super Byte, Byte> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0oo0ooo = o0oo0ooo(bArr);
        if (iO0oo0ooo < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        byte bByteValue = bArr[iO0oo0ooo];
        for (int i = iO0oo0ooo - 1; i >= 0; i--) {
            bByteValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Byte.valueOf(bArr[i]), Byte.valueOf(bByteValue)).byteValue();
        }
        return bByteValue;
    }

    public static final double oOOooO0O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Double, ? super Double, Double> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO00 = o0ooO00(dArr);
        if (iO0ooO00 < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        double dDoubleValue = dArr[iO0ooO00];
        for (int i = iO0ooO00 - 1; i >= 0; i--) {
            dDoubleValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Double.valueOf(dArr[i]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return dDoubleValue;
    }

    public static final float oOOooO0o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Float, ? super Float, Float> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO00O = o0ooO00O(fArr);
        if (iO0ooO00O < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        float fFloatValue = fArr[iO0ooO00O];
        for (int i = iO0ooO00O - 1; i >= 0; i--) {
            fFloatValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Float.valueOf(fArr[i]), Float.valueOf(fFloatValue)).floatValue();
        }
        return fFloatValue;
    }

    public static final long oOOooOO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Long, ? super Long, Long> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0O = o0ooO0O(jArr);
        if (iO0ooO0O < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        long jLongValue = jArr[iO0ooO0O];
        for (int i = iO0ooO0O - 1; i >= 0; i--) {
            jLongValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Long.valueOf(jArr[i]), Long.valueOf(jLongValue)).longValue();
        }
        return jLongValue;
    }

    public static final <S, T extends S> S oOOooOOO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super T, ? super S, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0OO = o0ooO0OO(tArr);
        if (iO0ooO0OO < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        S sOooOo0o = (S) tArr[iO0ooO0OO];
        for (int i = iO0ooO0OO - 1; i >= 0; i--) {
            sOooOo0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), (Object) tArr[i], sOooOo0o);
        }
        return sOooOo0o;
    }

    public static final short oOOooOOo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Short, ? super Short, Short> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        if (iO0ooO0Oo < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        short sShortValue = sArr[iO0ooO0Oo];
        for (int i = iO0ooO0Oo - 1; i >= 0; i--) {
            sShortValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Short.valueOf(sArr[i]), Short.valueOf(sShortValue)).shortValue();
        }
        return sShortValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Boolean oOOooOo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Boolean, ? super Boolean, Boolean> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0o0 = o0ooO0o0(zArr);
        if (iO0ooO0o0 < 0) {
            return null;
        }
        boolean zBooleanValue = zArr[iO0ooO0o0];
        for (int i = iO0ooO0o0 - 1; i >= 0; i--) {
            zBooleanValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Boolean.valueOf(zArr[i]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static final boolean oOOooOo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Boolean, ? super Boolean, Boolean> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0o0 = o0ooO0o0(zArr);
        if (iO0ooO0o0 < 0) {
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
        boolean zBooleanValue = zArr[iO0ooO0o0];
        for (int i = iO0ooO0o0 - 1; i >= 0; i--) {
            zBooleanValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Boolean.valueOf(zArr[i]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return zBooleanValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Byte oOOooOoO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Byte, ? super Byte, Byte> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0oo0ooo = o0oo0ooo(bArr);
        if (iO0oo0ooo < 0) {
            return null;
        }
        byte bByteValue = bArr[iO0oo0ooo];
        for (int i = iO0oo0ooo - 1; i >= 0; i--) {
            bByteValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Byte.valueOf(bArr[i]), Byte.valueOf(bByteValue)).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Character oOOooOoo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO000 = o0ooO000(cArr);
        if (iO0ooO000 < 0) {
            return null;
        }
        char cCharValue = cArr[iO0ooO000];
        for (int i = iO0ooO000 - 1; i >= 0; i--) {
            cCharValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Character.valueOf(cArr[i]), Character.valueOf(cCharValue)).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Long oOOooo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Long, ? super Long, Long> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0O = o0ooO0O(jArr);
        if (iO0ooO0O < 0) {
            return null;
        }
        long jLongValue = jArr[iO0ooO0O];
        for (int i = iO0ooO0O - 1; i >= 0; i--) {
            jLongValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Long.valueOf(jArr[i]), Long.valueOf(jLongValue)).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Float oOOooo0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Float, ? super Float, Float> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO00O = o0ooO00O(fArr);
        if (iO0ooO00O < 0) {
            return null;
        }
        float fFloatValue = fArr[iO0ooO00O];
        for (int i = iO0ooO00O - 1; i >= 0; i--) {
            fFloatValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Float.valueOf(fArr[i]), Float.valueOf(fFloatValue)).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Double oOOooo00(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Double, ? super Double, Double> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO00 = o0ooO00(dArr);
        if (iO0ooO00 < 0) {
            return null;
        }
        double dDoubleValue = dArr[iO0ooO00];
        for (int i = iO0ooO00 - 1; i >= 0; i--) {
            dDoubleValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Double.valueOf(dArr[i]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Integer oOOooo0o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Integer, ? super Integer, Integer> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO00o = o0ooO00o(iArr);
        if (iO0ooO00o < 0) {
            return null;
        }
        int iIntValue = iArr[iO0ooO00o];
        for (int i = iO0ooO00o - 1; i >= 0; i--) {
            iIntValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Integer.valueOf(iArr[i]), Integer.valueOf(iIntValue)).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Short oOOoooO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Short, ? super Short, Short> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        if (iO0ooO0Oo < 0) {
            return null;
        }
        short sShortValue = sArr[iO0ooO0Oo];
        for (int i = iO0ooO0Oo - 1; i >= 0; i--) {
            sShortValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Short.valueOf(sArr[i]), Short.valueOf(sShortValue)).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <S, T extends S> S oOOoooO0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super T, ? super S, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        int iO0ooO0OO = o0ooO0OO(tArr);
        if (iO0ooO0OO < 0) {
            return null;
        }
        S sOooOo0o = (S) tArr[iO0ooO0OO];
        for (int i = iO0ooO0OO - 1; i >= 0; i--) {
            sOooOo0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), (Object) tArr[i], sOooOo0o);
        }
        return sOooOo0o;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Boolean oOOoooOO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Boolean, ? super Boolean, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0o0 = o0ooO0o0(zArr);
        if (iO0ooO0o0 < 0) {
            return null;
        }
        boolean zBooleanValue = zArr[iO0ooO0o0];
        for (int i = iO0ooO0o0 - 1; i >= 0; i--) {
            zBooleanValue = interfaceC4244oo0OO0oo.Ooooo00(Boolean.valueOf(zArr[i]), Boolean.valueOf(zBooleanValue)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Byte oOOoooOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Byte, ? super Byte, Byte> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0oo0ooo = o0oo0ooo(bArr);
        if (iO0oo0ooo < 0) {
            return null;
        }
        byte bByteValue = bArr[iO0oo0ooo];
        for (int i = iO0oo0ooo - 1; i >= 0; i--) {
            bByteValue = interfaceC4244oo0OO0oo.Ooooo00(Byte.valueOf(bArr[i]), Byte.valueOf(bByteValue)).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Double oOOoooo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Double, ? super Double, Double> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO00 = o0ooO00(dArr);
        if (iO0ooO00 < 0) {
            return null;
        }
        double dDoubleValue = dArr[iO0ooO00];
        for (int i = iO0ooO00 - 1; i >= 0; i--) {
            dDoubleValue = interfaceC4244oo0OO0oo.Ooooo00(Double.valueOf(dArr[i]), Double.valueOf(dDoubleValue)).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Character oOOoooo0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO000 = o0ooO000(cArr);
        if (iO0ooO000 < 0) {
            return null;
        }
        char cCharValue = cArr[iO0ooO000];
        for (int i = iO0ooO000 - 1; i >= 0; i--) {
            cCharValue = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cArr[i]), Character.valueOf(cCharValue)).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Float oOOooooO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super Float, Float> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO00O = o0ooO00O(fArr);
        if (iO0ooO00O < 0) {
            return null;
        }
        float fFloatValue = fArr[iO0ooO00O];
        for (int i = iO0ooO00O - 1; i >= 0; i--) {
            fFloatValue = interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fArr[i]), Float.valueOf(fFloatValue)).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOo0(@InterfaceC1993ka float[] fArr, int i, int i2) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, fArr.length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            float f = fArr[i];
            fArr[i] = fArr[i4];
            fArr[i4] = f;
            i4--;
            i++;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Long oOo000(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, Long> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0O = o0ooO0O(jArr);
        if (iO0ooO0O < 0) {
            return null;
        }
        long jLongValue = jArr[iO0ooO0O];
        for (int i = iO0ooO0O - 1; i >= 0; i--) {
            jLongValue = interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[i]), Long.valueOf(jLongValue)).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Integer oOo0000(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, Integer> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO00o = o0ooO00o(iArr);
        if (iO0ooO00o < 0) {
            return null;
        }
        int iIntValue = iArr[iO0ooO00o];
        for (int i = iO0ooO00o - 1; i >= 0; i--) {
            iIntValue = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(iArr[i]), Integer.valueOf(iIntValue)).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    @InterfaceC0687Ja
    public static final Boolean oOo0000O(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[zArr.length - 1]);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> S oOo000O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super S, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0OO = o0ooO0OO(tArr);
        if (iO0ooO0OO < 0) {
            return null;
        }
        S sOoooo00 = (S) tArr[iO0ooO0OO];
        for (int i = iO0ooO0OO - 1; i >= 0; i--) {
            sOoooo00 = interfaceC4244oo0OO0oo.Ooooo00((Object) tArr[i], sOoooo00);
        }
        return sOoooo00;
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final float oOo000OO(@InterfaceC1993ka Float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            throw new NoSuchElementException();
        }
        float fFloatValue = fArr[0].floatValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(fArr)).iterator();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, fArr[it.OooO0O0()].floatValue());
        }
        return fFloatValue;
    }

    public static final <T> int oOo000Oo(@InterfaceC1993ka T[] tArr, T t) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (t == null) {
            int length = tArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (tArr[length] == null) {
                        return length;
                    }
                    if (i >= 0) {
                        length = i;
                    }
                }
            }
        } else {
            int length2 = tArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (C4897ooooo0.OooO0oO(t, tArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final Short oOo000o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Short, ? super Short, Short> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        if (iO0ooO0Oo < 0) {
            return null;
        }
        short sShortValue = sArr[iO0ooO0Oo];
        for (int i = iO0ooO0Oo - 1; i >= 0; i--) {
            sShortValue = interfaceC4244oo0OO0oo.Ooooo00(Short.valueOf(sArr[i]), Short.valueOf(sShortValue)).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    @InterfaceC0687Ja
    public static final Character oOo000o0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[cArr.length - 1]);
    }

    @InterfaceC0687Ja
    public static final Byte oOo000oo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = bArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            byte b = bArr[length];
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                return Byte.valueOf(b);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static void oOo00O(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int length = (bArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iO0oo0ooo = o0oo0ooo(bArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, length).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            byte b = bArr[iOooO0O0];
            bArr[iOooO0O0] = bArr[iO0oo0ooo];
            bArr[iO0oo0ooo] = b;
            iO0oo0ooo--;
        }
    }

    @InterfaceC1993ka
    public static final <T> T[] oOo00O0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        for (T t : tArr) {
            if (t == null) {
                throw new IllegalArgumentException("null element found in " + tArr + '.');
            }
        }
        return tArr;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOo00O0O(short[] sArr, InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    public static void oOo00OO(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, bArr.length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            byte b = bArr[i];
            bArr[i] = bArr[i4];
            bArr[i4] = b;
            i4--;
            i++;
        }
    }

    @InterfaceC1993ka
    public static final Set<Boolean> oOo00OO0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Iterable<Boolean> iterable) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Boolean> setOo0oOo0o = oo0oOo0o(zArr);
        C3115o0oooo.o0000oO(setOo0oOo0o, iterable);
        return setOo0oOo0o;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oOo00OOO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Double, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Double.valueOf(dArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C oOo00OOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Byte, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Byte.valueOf(bArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOo00Oo(@InterfaceC1993ka char[] cArr, int i, int i2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, cArr.length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            char c = cArr[i];
            cArr[i] = cArr[i4];
            cArr[i4] = c;
            i4--;
            i++;
        }
    }

    @InterfaceC4629ooOoO0
    public static final boolean oOo00Oo0(char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return !(cArr.length == 0);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R oOo00OoO(long[] jArr, InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    public static final void oOo00o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        int length = (dArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iO0ooO00 = o0ooO00(dArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, length).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            double d = dArr[iOooO0O0];
            dArr[iOooO0O0] = dArr[iO0ooO00];
            dArr[iO0ooO00] = d;
            iO0ooO00--;
        }
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T oOo00o00(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            throw new NoSuchElementException();
        }
        T t = tArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            if (t.compareTo(t2) < 0) {
                t = t2;
            }
        }
        return t;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final Short oOo00o0O(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0Oo(sArr)).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            if (s < s2) {
                s = s2;
            }
        }
        return Short.valueOf(s);
    }

    public static final double oOo00o0o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length != 0) {
            return dArr[o0ooO00(dArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOo00oO(@InterfaceC1993ka double[] dArr, int i, int i2) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, dArr.length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            double d = dArr[i];
            dArr[i] = dArr[i4];
            dArr[i4] = d;
            i4--;
            i++;
        }
    }

    public static final boolean oOo00oO0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                boolean z = zArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                    return z;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final void oOo00oo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        int length = (fArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iO0ooO00O = o0ooO00O(fArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, length).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            float f = fArr[iOooO0O0];
            fArr[iOooO0O0] = fArr[iO0ooO00O];
            fArr[iO0ooO00O] = f;
            iO0ooO00O--;
        }
    }

    @InterfaceC4821oooOooO0(name = "maxOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final double oOo00oo0(@InterfaceC1993ka Double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = dArr[0].doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, dArr[it.OooO0O0()].doubleValue());
        }
        return dDoubleValue;
    }

    public static int oOo00ooO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[o0ooO00o(iArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final long oOo00ooo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                long j = jArr[length];
                if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                    return j;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @InterfaceC5048qt(version = "1.4")
    public static void oOo0O00(@InterfaceC1993ka int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, iArr.length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            int i5 = iArr[i];
            iArr[i] = iArr[i4];
            iArr[i4] = i5;
            i4--;
            i++;
        }
    }

    public static void oOo0O000(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int length = (iArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iO0ooO00o = o0ooO00o(iArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, length).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            int i = iArr[iOooO0O0];
            iArr[iOooO0O0] = iArr[iO0ooO00o];
            iArr[iO0ooO00o] = i;
            iO0ooO00o--;
        }
    }

    public static void oOo0O00O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        int length = (jArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iO0ooO0O = o0ooO0O(jArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, length).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            long j = jArr[iOooO0O0];
            jArr[iOooO0O0] = jArr[iO0ooO0O];
            jArr[iO0ooO0O] = j;
            iO0ooO0O--;
        }
    }

    public static final <T> void oOo0O00o(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        int length = (tArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iO0ooO0OO = o0ooO0OO(tArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, length).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            T t = tArr[iOooO0O0];
            tArr[iOooO0O0] = tArr[iO0ooO0OO];
            tArr[iO0ooO0OO] = t;
            iO0ooO0OO--;
        }
    }

    public static final boolean oOo0o(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (char c : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final void oOo0o00(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        int length = (cArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iO0ooO000 = o0ooO000(cArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, length).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            char c = cArr[iOooO0O0];
            cArr[iOooO0O0] = cArr[iO0ooO000];
            cArr[iO0ooO000] = c;
            iO0ooO000--;
        }
    }

    @InterfaceC1993ka
    public static final <R> List<R> oOo0o0oO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Short, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(sArr.length);
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Short.valueOf(sArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    public static void oOo0oO0o(@InterfaceC1993ka long[] jArr, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, jArr.length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            long j = jArr[i];
            jArr[i] = jArr[i4];
            jArr[i4] = j;
            i4--;
            i++;
        }
    }

    @InterfaceC1993ka
    public static final <R> List<R> oOo0oooO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Byte, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(bArr.length);
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Byte.valueOf(bArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final void oOoO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        int length = (zArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iO0ooO0o0 = o0ooO0o0(zArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, length).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            boolean z = zArr[iOooO0O0];
            zArr[iOooO0O0] = zArr[iO0ooO0o0];
            zArr[iO0ooO0o0] = z;
            iO0ooO0o0--;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final <T> void oOoO0oo(@InterfaceC1993ka T[] tArr, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, tArr.length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            T t = tArr[i];
            tArr[i] = tArr[i4];
            tArr[i4] = t;
            i4--;
            i++;
        }
    }

    public static void oOoO0ooO(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        int length = (sArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, length).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            short s = sArr[iOooO0O0];
            sArr[iOooO0O0] = sArr[iO0ooO0Oo];
            sArr[iO0ooO0Oo] = s;
            iO0ooO0Oo--;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static void oOoO0ooo(@InterfaceC1993ka short[] sArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, sArr.length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            short s = sArr[i];
            sArr[i] = sArr[i4];
            sArr[i4] = s;
            i4--;
            i++;
        }
    }

    @InterfaceC1993ka
    public static final List<Float> oOoOO0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<Float> listOo0o = oo0o(fArr);
        C3122o0ooooOo.o000Ooo(listOo0o);
        return listOo0o;
    }

    @InterfaceC1993ka
    public static final List<Byte> oOoOO00(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<Byte> listOo0o0oo = oo0o0oo(bArr);
        C3122o0ooooOo.o000Ooo(listOo0o0oo);
        return listOo0o0oo;
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoOO000(@InterfaceC1993ka boolean[] zArr, int i, int i2) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        AbstractC0888OooOoo.OooOOoo.OooO0Oo(i, i2, zArr.length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            boolean z = zArr[i];
            zArr[i] = zArr[i4];
            zArr[i4] = z;
            i4--;
            i++;
        }
    }

    @InterfaceC1993ka
    public static final List<Character> oOoOO00O(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<Character> listOo0o0ooO = oo0o0ooO(cArr);
        C3122o0ooooOo.o000Ooo(listOo0o0ooO);
        return listOo0o0ooO;
    }

    @InterfaceC1993ka
    public static final List<Double> oOoOO00o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<Double> listOo0o0ooo = oo0o0ooo(dArr);
        C3122o0ooooOo.o000Ooo(listOo0o0ooo);
        return listOo0o0ooo;
    }

    @InterfaceC1993ka
    public static final List<Integer> oOoOO0O(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<Integer> listOo0oO000 = oo0oO000(iArr);
        C3122o0ooooOo.o000Ooo(listOo0oO000);
        return listOo0oO000;
    }

    @InterfaceC1993ka
    public static final <T> List<T> oOoOO0OO(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<T> listOo0oOO00 = oo0oOO00(tArr);
        C3122o0ooooOo.o000Ooo(listOo0oOO00);
        return listOo0oOO00;
    }

    @InterfaceC1993ka
    public static final List<Short> oOoOO0Oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<Short> listOo0oOO0O = oo0oOO0O(sArr);
        C3122o0ooooOo.o000Ooo(listOo0oOO0O);
        return listOo0oOO0O;
    }

    @InterfaceC1993ka
    public static byte[] oOoOO0o(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        int iO0oo0ooo = o0oo0ooo(bArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, iO0oo0ooo).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            bArr2[iO0oo0ooo - iOooO0O0] = bArr[iOooO0O0];
        }
        return bArr2;
    }

    @InterfaceC1993ka
    public static final List<Boolean> oOoOO0o0(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (zArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<Boolean> listOo0oOO0o = oo0oOO0o(zArr);
        C3122o0ooooOo.o000Ooo(listOo0oOO0o);
        return listOo0oOO0o;
    }

    @InterfaceC1993ka
    public static final char[] oOoOO0oO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArr2 = new char[cArr.length];
        int iO0ooO000 = o0ooO000(cArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, iO0ooO000).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            cArr2[iO0ooO000 - iOooO0O0] = cArr[iOooO0O0];
        }
        return cArr2;
    }

    @InterfaceC1993ka
    public static final float[] oOoOO0oo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArr2 = new float[fArr.length];
        int iO0ooO00O = o0ooO00O(fArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, iO0ooO00O).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            fArr2[iO0ooO00O - iOooO0O0] = fArr[iOooO0O0];
        }
        return fArr2;
    }

    @InterfaceC1993ka
    public static final boolean[] oOoOOO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (zArr.length == 0) {
            return zArr;
        }
        boolean[] zArr2 = new boolean[zArr.length];
        int iO0ooO0o0 = o0ooO0o0(zArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, iO0ooO0o0).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            zArr2[iO0ooO0o0 - iOooO0O0] = zArr[iOooO0O0];
        }
        return zArr2;
    }

    @InterfaceC1993ka
    public static long[] oOoOOO0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArr2 = new long[jArr.length];
        int iO0ooO0O = o0ooO0O(jArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, iO0ooO0O).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            jArr2[iO0ooO0O - iOooO0O0] = jArr[iOooO0O0];
        }
        return jArr2;
    }

    @InterfaceC1993ka
    public static int[] oOoOOO00(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArr2 = new int[iArr.length];
        int iO0ooO00o = o0ooO00o(iArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, iO0ooO00o).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            iArr2[iO0ooO00o - iOooO0O0] = iArr[iOooO0O0];
        }
        return iArr2;
    }

    @InterfaceC1993ka
    public static final <T> T[] oOoOOO0O(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) C2584o0O000Oo.OooO00o(tArr, tArr.length);
        int iO0ooO0OO = o0ooO0OO(tArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, iO0ooO0OO).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            tArr2[iO0ooO0OO - iOooO0O0] = tArr[iOooO0O0];
        }
        return tArr2;
    }

    @InterfaceC1993ka
    public static short[] oOoOOO0o(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArr2 = new short[sArr.length];
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, iO0ooO0Oo).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            sArr2[iO0ooO0Oo - iOooO0O0] = sArr[iOooO0O0];
        }
        return sArr2;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOOO(char[] cArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (cArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r);
        for (char c : cArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Character.valueOf(c));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOOO0(byte[] bArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Byte, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (bArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r);
        for (byte b : bArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Byte.valueOf(b));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOOOO(double[] dArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Double, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (dArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r);
        for (double d : dArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Double.valueOf(d));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOOOo(float[] fArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Float, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (fArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r);
        for (float f : fArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Float.valueOf(f));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOOo(int[] iArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Integer, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (iArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r);
        for (int i : iArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Integer.valueOf(i));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOOoO(long[] jArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Long, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (jArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r);
        for (long j : jArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Long.valueOf(j));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOOoo(short[] sArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Short, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (sArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r);
        for (short s : sArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Short.valueOf(s));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOo(double[] dArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Double, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (dArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r);
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Double.valueOf(dArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOo0(byte[] bArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Byte, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (bArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r);
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Byte.valueOf(bArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOo00(boolean[] zArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Boolean, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (zArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r);
        for (boolean z : zArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Boolean.valueOf(z));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Long> oOoOOo0O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        List<Long> listOo0oO = oo0oO(jArr);
        C3122o0ooooOo.o000Ooo(listOo0oO);
        return listOo0oO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOo0o(char[] cArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Character, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (cArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r);
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Character.valueOf(cArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOoO0(float[] fArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Float, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (fArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r);
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Float.valueOf(fArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOoOO(int[] iArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Integer, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (iArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r);
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Integer.valueOf(iArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOoOo(long[] jArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Long, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (jArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r);
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Long.valueOf(jArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOoo(short[] sArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Short, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (sArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r);
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Short.valueOf(sArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T, R> List<R> oOoOOoo0(@InterfaceC1993ka T[] tArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (tArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r);
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, tArr[i]);
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOOooO(boolean[] zArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Boolean, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (zArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r);
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Boolean.valueOf(zArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Byte> oOoOOooo(byte[] bArr, InterfaceC4244oo0OO0oo<? super Byte, ? super Byte, Byte> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (bArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        byte bByteValue = bArr[0];
        ArrayList arrayList = new ArrayList(bArr.length);
        arrayList.add(Byte.valueOf(bByteValue));
        int length = bArr.length;
        for (int i = 1; i < length; i++) {
            bByteValue = interfaceC4244oo0OO0oo.Ooooo00(Byte.valueOf(bByteValue), Byte.valueOf(bArr[i])).byteValue();
            arrayList.add(Byte.valueOf(bByteValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Boolean> oOoOo(boolean[] zArr, InterfaceC4245oo0OOO00<? super Integer, ? super Boolean, ? super Boolean, Boolean> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (zArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        boolean z = zArr[0];
        ArrayList arrayList = new ArrayList(zArr.length);
        arrayList.add(Boolean.valueOf(z));
        int length = zArr.length;
        int i = 1;
        while (i < length) {
            Boolean boolOooOo0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(zArr[i]));
            boolean zBooleanValue = boolOooOo0o.booleanValue();
            arrayList.add(boolOooOo0o);
            i++;
            z = zBooleanValue;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Integer> oOoOo0(int[] iArr, InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, Integer> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (iArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int iIntValue = iArr[0];
        ArrayList arrayList = new ArrayList(iArr.length);
        arrayList.add(Integer.valueOf(iIntValue));
        int length = iArr.length;
        for (int i = 1; i < length; i++) {
            iIntValue = interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(iIntValue), Integer.valueOf(iArr[i])).intValue();
            arrayList.add(Integer.valueOf(iIntValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Double> oOoOo00(double[] dArr, InterfaceC4244oo0OO0oo<? super Double, ? super Double, Double> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (dArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        double dDoubleValue = dArr[0];
        ArrayList arrayList = new ArrayList(dArr.length);
        arrayList.add(Double.valueOf(dDoubleValue));
        int length = dArr.length;
        for (int i = 1; i < length; i++) {
            dDoubleValue = interfaceC4244oo0OO0oo.Ooooo00(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i])).doubleValue();
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Character> oOoOo000(char[] cArr, InterfaceC4244oo0OO0oo<? super Character, ? super Character, Character> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (cArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        char c = cArr[0];
        ArrayList arrayList = new ArrayList(cArr.length);
        arrayList.add(Character.valueOf(c));
        int length = cArr.length;
        int i = 1;
        while (i < length) {
            Character chOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(c), Character.valueOf(cArr[i]));
            char cCharValue = chOoooo00.charValue();
            arrayList.add(chOoooo00);
            i++;
            c = cCharValue;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Float> oOoOo00O(float[] fArr, InterfaceC4244oo0OO0oo<? super Float, ? super Float, Float> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (fArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        float fFloatValue = fArr[0];
        ArrayList arrayList = new ArrayList(fArr.length);
        arrayList.add(Float.valueOf(fFloatValue));
        int length = fArr.length;
        for (int i = 1; i < length; i++) {
            fFloatValue = interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fFloatValue), Float.valueOf(fArr[i])).floatValue();
            arrayList.add(Float.valueOf(fFloatValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Short> oOoOo0O(short[] sArr, InterfaceC4244oo0OO0oo<? super Short, ? super Short, Short> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (sArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        short sShortValue = sArr[0];
        ArrayList arrayList = new ArrayList(sArr.length);
        arrayList.add(Short.valueOf(sShortValue));
        int length = sArr.length;
        for (int i = 1; i < length; i++) {
            sShortValue = interfaceC4244oo0OO0oo.Ooooo00(Short.valueOf(sShortValue), Short.valueOf(sArr[i])).shortValue();
            arrayList.add(Short.valueOf(sShortValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <S, T extends S> List<S> oOoOo0O0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super S, ? super T, ? extends S> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (tArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        S sOoooo00 = (Object) tArr[0];
        ArrayList arrayList = new ArrayList(tArr.length);
        arrayList.add(sOoooo00);
        int length = tArr.length;
        for (int i = 1; i < length; i++) {
            sOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(sOoooo00, (Object) tArr[i]);
            arrayList.add(sOoooo00);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Double> oOoOo0OO(double[] dArr, InterfaceC4245oo0OOO00<? super Integer, ? super Double, ? super Double, Double> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (dArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        double dDoubleValue = dArr[0];
        ArrayList arrayList = new ArrayList(dArr.length);
        arrayList.add(Double.valueOf(dDoubleValue));
        int length = dArr.length;
        for (int i = 1; i < length; i++) {
            dDoubleValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Double.valueOf(dDoubleValue), Double.valueOf(dArr[i])).doubleValue();
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Long> oOoOo0o(long[] jArr, InterfaceC4245oo0OOO00<? super Integer, ? super Long, ? super Long, Long> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (jArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        long jLongValue = jArr[0];
        ArrayList arrayList = new ArrayList(jArr.length);
        arrayList.add(Long.valueOf(jLongValue));
        int length = jArr.length;
        for (int i = 1; i < length; i++) {
            jLongValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Long.valueOf(jLongValue), Long.valueOf(jArr[i])).longValue();
            arrayList.add(Long.valueOf(jLongValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Integer> oOoOo0o0(int[] iArr, InterfaceC4245oo0OOO00<? super Integer, ? super Integer, ? super Integer, Integer> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (iArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int iIntValue = iArr[0];
        ArrayList arrayList = new ArrayList(iArr.length);
        arrayList.add(Integer.valueOf(iIntValue));
        int length = iArr.length;
        for (int i = 1; i < length; i++) {
            iIntValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Integer.valueOf(iIntValue), Integer.valueOf(iArr[i])).intValue();
            arrayList.add(Integer.valueOf(iIntValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <S, T extends S> List<S> oOoOo0oO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super S, ? super T, ? extends S> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (tArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        S sOooOo0o = (Object) tArr[0];
        ArrayList arrayList = new ArrayList(tArr.length);
        arrayList.add(sOooOo0o);
        int length = tArr.length;
        for (int i = 1; i < length; i++) {
            sOooOo0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), sOooOo0o, (Object) tArr[i]);
            arrayList.add(sOooOo0o);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Short> oOoOo0oo(short[] sArr, InterfaceC4245oo0OOO00<? super Integer, ? super Short, ? super Short, Short> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (sArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        short sShortValue = sArr[0];
        ArrayList arrayList = new ArrayList(sArr.length);
        arrayList.add(Short.valueOf(sShortValue));
        int length = sArr.length;
        for (int i = 1; i < length; i++) {
            sShortValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Short.valueOf(sShortValue), Short.valueOf(sArr[i])).shortValue();
            arrayList.add(Short.valueOf(sShortValue));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T, R> List<R> oOoOoO(@InterfaceC1993ka T[] tArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (tArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r);
        for (android.R.bool boolVar : tArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, boolVar);
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoO0(double[] dArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Double, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (dArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r);
        for (double d : dArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Double.valueOf(d));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoO00(char[] cArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (cArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r);
        for (char c : cArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Character.valueOf(c));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoO0O(float[] fArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Float, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (fArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r);
        for (float f : fArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Float.valueOf(f));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoO0o(long[] jArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Long, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (jArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r);
        for (long j : jArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Long.valueOf(j));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoOO(boolean[] zArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Boolean, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (zArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r);
        for (boolean z : zArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Boolean.valueOf(z));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoOO0(short[] sArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Short, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (sArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r);
        for (short s : sArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Short.valueOf(s));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoOOo(byte[] bArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Byte, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (bArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r);
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Byte.valueOf(bArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoOo(double[] dArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Double, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (dArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(dArr.length + 1);
        arrayList.add(r);
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Double.valueOf(dArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoOo0(char[] cArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Character, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (cArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(cArr.length + 1);
        arrayList.add(r);
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Character.valueOf(cArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoOoo(int[] iArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Integer, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (iArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r);
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Integer.valueOf(iArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoOoo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO000 = o0ooO000(cArr); iO0ooO000 > 0; iO0ooO000--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO000 + 1);
            char c = cArr[iO0ooO000];
            cArr[iO0ooO000] = cArr[iOooOOO0];
            cArr[iOooOOO0] = c;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoo0(boolean[] zArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Boolean, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (zArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(zArr.length + 1);
        arrayList.add(r);
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Boolean.valueOf(zArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOoOoo00(short[] sArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Short, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (sArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(sArr.length + 1);
        arrayList.add(r);
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Short.valueOf(sArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Long> oOoOoo0O(long[] jArr, InterfaceC4244oo0OO0oo<? super Long, ? super Long, Long> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (jArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        long jLongValue = jArr[0];
        ArrayList arrayList = new ArrayList(jArr.length);
        arrayList.add(Long.valueOf(jLongValue));
        int length = jArr.length;
        for (int i = 1; i < length; i++) {
            jLongValue = interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jLongValue), Long.valueOf(jArr[i])).longValue();
            arrayList.add(Long.valueOf(jLongValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoOoo0o(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        oOoOoo(cArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoOoooO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO00 = o0ooO00(dArr); iO0ooO00 > 0; iO0ooO00--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO00 + 1);
            double d = dArr[iO0ooO00];
            dArr[iO0ooO00] = dArr[iOooOOO0];
            dArr[iOooOOO0] = d;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoOoooo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        oOoo0000(fArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC0687Ja
    public static final Double oOoo(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 1) {
            return Double.valueOf(dArr[0]);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Short oOoo0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = sArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            short s = sArr[length];
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                return Short.valueOf(s);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoo00(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO0O = o0ooO0O(jArr); iO0ooO0O > 0; iO0ooO0O--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO0O + 1);
            long j = jArr[iO0ooO0O];
            jArr[iO0ooO0O] = jArr[iOooOOO0];
            jArr[iOooOOO0] = j;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoo000(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        oOoo000O(iArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoo0000(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO00O = o0ooO00O(fArr); iO0ooO00O > 0; iO0ooO00O--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO00O + 1);
            float f = fArr[iO0ooO00O];
            fArr[iO0ooO00O] = fArr[iOooOOO0];
            fArr[iOooOOO0] = f;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoo000O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO00o = o0ooO00o(iArr); iO0ooO00o > 0; iO0ooO00o--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO00o + 1);
            int i = iArr[iO0ooO00o];
            iArr[iO0ooO00o] = iArr[iOooOOO0];
            iArr[iOooOOO0] = i;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoo000o(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        oOoo00(jArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final <T> void oOoo00O0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        oOoo00OO(tArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final <T> void oOoo00OO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO0OO = o0ooO0OO(tArr); iO0ooO0OO > 0; iO0ooO0OO--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO0OO + 1);
            T t = tArr[iO0ooO0OO];
            tArr[iO0ooO0OO] = tArr[iOooOOO0];
            tArr[iOooOOO0] = t;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoo00Oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        oOoo00o0(sArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoo00o0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO0Oo = o0ooO0Oo(sArr); iO0ooO0Oo > 0; iO0ooO0Oo--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO0Oo + 1);
            short s = sArr[iO0ooO0Oo];
            sArr[iO0ooO0Oo] = sArr[iOooOOO0];
            sArr[iOooOOO0] = s;
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoo00oO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        oOoo00oo(zArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOoo00oo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0ooO0o0 = o0ooO0o0(zArr); iO0ooO0o0 > 0; iO0ooO0o0--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0ooO0o0 + 1);
            boolean z = zArr[iO0ooO0o0];
            zArr[iO0ooO0o0] = zArr[iOooOOO0];
            zArr[iOooOOO0] = z;
        }
    }

    public static final double oOoo0O(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        int length = dArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return dArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static char oOoo0O0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final byte oOoo0O00(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Byte bValueOf = null;
        boolean z = false;
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                bValueOf = Byte.valueOf(b);
                z = true;
            }
        }
        if (!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C4897ooooo0.OooOOO(bValueOf, "null cannot be cast to non-null type kotlin.Byte");
        return bValueOf.byteValue();
    }

    public static final char oOoo0O0O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Character chValueOf = null;
        boolean z = false;
        for (char c : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                chValueOf = Character.valueOf(c);
                z = true;
            }
        }
        if (!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C4897ooooo0.OooOOO(chValueOf, "null cannot be cast to non-null type kotlin.Char");
        return chValueOf.charValue();
    }

    public static int oOoo0OO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int length = iArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return iArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final double oOoo0OO0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Double dValueOf = null;
        boolean z = false;
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                dValueOf = Double.valueOf(d);
                z = true;
            }
        }
        if (!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C4897ooooo0.OooOOO(dValueOf, "null cannot be cast to non-null type kotlin.Double");
        return dValueOf.doubleValue();
    }

    public static final int oOoo0OOO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Integer numValueOf = null;
        boolean z = false;
        for (int i : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                numValueOf = Integer.valueOf(i);
                z = true;
            }
        }
        if (!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C4897ooooo0.OooOOO(numValueOf, "null cannot be cast to non-null type kotlin.Int");
        return numValueOf.intValue();
    }

    public static long oOoo0OOo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return jArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final long oOoo0Oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Long lValueOf = null;
        boolean z = false;
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                lValueOf = Long.valueOf(j);
                z = true;
            }
        }
        if (!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C4897ooooo0.OooOOO(lValueOf, "null cannot be cast to non-null type kotlin.Long");
        return lValueOf.longValue();
    }

    public static byte oOoo0Oo0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return bArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final <T> T oOoo0OoO(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final boolean oOoo0o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Boolean boolValueOf = null;
        boolean z = false;
        for (boolean z2 : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z2)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                boolValueOf = Boolean.valueOf(z2);
                z = true;
            }
        }
        if (!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C4897ooooo0.OooOOO(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
        return boolValueOf.booleanValue();
    }

    public static short oOoo0o0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        int length = sArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return sArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final <T> T oOoo0o00(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                t = t2;
                z = true;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static final short oOoo0o0O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Short shValueOf = null;
        boolean z = false;
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                shValueOf = Short.valueOf(s);
                z = true;
            }
        }
        if (!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C4897ooooo0.OooOOO(shValueOf, "null cannot be cast to non-null type kotlin.Short");
        return shValueOf.shortValue();
    }

    public static final boolean oOoo0o0o(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        int length = zArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return zArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final float oOoo0oO(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return fArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    @InterfaceC0687Ja
    public static final Boolean oOoo0oO0(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (zArr.length == 1) {
            return Boolean.valueOf(zArr[0]);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Boolean oOoo0oOO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Boolean boolValueOf = null;
        boolean z = false;
        for (boolean z2 : zArr) {
            if (interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z2)).booleanValue()) {
                if (z) {
                    return null;
                }
                boolValueOf = Boolean.valueOf(z2);
                z = true;
            }
        }
        if (z) {
            return boolValueOf;
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Byte oOoo0oOo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 1) {
            return Byte.valueOf(bArr[0]);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Byte oOoo0oo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Byte bValueOf = null;
        boolean z = false;
        for (byte b : bArr) {
            if (interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                if (z) {
                    return null;
                }
                bValueOf = Byte.valueOf(b);
                z = true;
            }
        }
        if (z) {
            return bValueOf;
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Character oOoo0ooO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 1) {
            return Character.valueOf(cArr[0]);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Character oOoo0ooo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Character chValueOf = null;
        boolean z = false;
        for (char c : cArr) {
            if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                if (z) {
                    return null;
                }
                chValueOf = Character.valueOf(c);
                z = true;
            }
        }
        if (z) {
            return chValueOf;
        }
        return null;
    }

    @InterfaceC1993ka
    public static final List<Byte> oOooO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf(bArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @InterfaceC0687Ja
    public static final Integer oOooO0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Integer numValueOf = null;
        boolean z = false;
        for (int i : iArr) {
            if (interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                if (z) {
                    return null;
                }
                numValueOf = Integer.valueOf(i);
                z = true;
            }
        }
        if (z) {
            return numValueOf;
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Float oOooO00(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 1) {
            return Float.valueOf(fArr[0]);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Double oOooO000(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Double dValueOf = null;
        boolean z = false;
        for (double d : dArr) {
            if (interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                if (z) {
                    return null;
                }
                dValueOf = Double.valueOf(d);
                z = true;
            }
        }
        if (z) {
            return dValueOf;
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Float oOooO00O(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Float fValueOf = null;
        boolean z = false;
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                if (z) {
                    return null;
                }
                fValueOf = Float.valueOf(f);
                z = true;
            }
        }
        if (z) {
            return fValueOf;
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Integer oOooO00o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 1) {
            return Integer.valueOf(iArr[0]);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Long oOooO0O0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 1) {
            return Long.valueOf(jArr[0]);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Long oOooO0OO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Long lValueOf = null;
        boolean z = false;
        for (long j : jArr) {
            if (interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                if (z) {
                    return null;
                }
                lValueOf = Long.valueOf(j);
                z = true;
            }
        }
        if (z) {
            return lValueOf;
        }
        return null;
    }

    @InterfaceC0687Ja
    public static <T> T oOooO0Oo(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Short oOooO0o(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 1) {
            return Short.valueOf(sArr[0]);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final <T> T oOooO0o0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : tArr) {
            if (interfaceC4234oo0OO00.OooOoO(t2).booleanValue()) {
                if (z) {
                    return null;
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final Short oOooO0oO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Short shValueOf = null;
        boolean z = false;
        for (short s : sArr) {
            if (interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                if (z) {
                    return null;
                }
                shValueOf = Short.valueOf(s);
                z = true;
            }
        }
        if (z) {
            return shValueOf;
        }
        return null;
    }

    @InterfaceC1993ka
    public static final List<Byte> oOooO0oo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : C2602o0O000o0.OooOOO(C2602o0O000o0.o0000o0O(bArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    @InterfaceC1993ka
    public static final List<Float> oOooOO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : C2602o0O000o0.OooOOo0(C2602o0O000o0.o0000oO0(fArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    @InterfaceC1993ka
    public static final List<Character> oOooOO0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Character.valueOf(cArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Character> oOooOO00(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : C2602o0O000o0.OooOOOO(C2602o0O000o0.o0000o0o(cArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    @InterfaceC1993ka
    public static final List<Double> oOooOO0O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : C2602o0O000o0.OooOOOo(C2602o0O000o0.o0000o(dArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    @InterfaceC1993ka
    public static final List<Double> oOooOO0o(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(dArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Integer> oOooOOO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : C2602o0O000o0.OooOOo(C2602o0O000o0.o0000oOO(iArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    @InterfaceC1993ka
    public static final List<Float> oOooOOO0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(fArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final double[] oOooOOOO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArr2 = new double[dArr.length];
        int iO0ooO00 = o0ooO00(dArr);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(0, iO0ooO00).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            dArr2[iO0ooO00 - iOooO0O0] = dArr[iOooO0O0];
        }
        return dArr2;
    }

    @InterfaceC1993ka
    public static final List<Integer> oOooOOOo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(iArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Long> oOooOOo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : C2602o0O000o0.OooOOoo(C2602o0O000o0.o0000oOo(jArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOooOOoo(float[] fArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Float, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (fArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(fArr.length + 1);
        arrayList.add(r);
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Float.valueOf(fArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> oOooOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : C2602o0O000o0.OooOo00(C2602o0O000o0.o0000oo0(tArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    @InterfaceC1993ka
    public static final List<Long> oOooOo0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(jArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> oOooOoO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(tArr[it.next().intValue()]);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Short> oOooOoOO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : C2602o0O000o0.OooOo0(C2602o0O000o0.o0000ooO(sArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    @InterfaceC1993ka
    public static final List<Short> oOooOoOo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Short.valueOf(sArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> oOooOoo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "indices");
        int iOoooo00 = C3117o0oooo00.Ooooo00(iterable, 10);
        if (iOoooo00 == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        ArrayList arrayList = new ArrayList(iOoooo00);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(zArr[it.next().intValue()]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> oOooOoo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? C3114o0oooOoO.Oooo00o() : C2602o0O000o0.OooOo0O(C2602o0O000o0.o000(zArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final <T, R> List<R> oOooOooO(@InterfaceC1993ka T[] tArr, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (tArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r);
        for (android.R.bool boolVar : tArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, boolVar);
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static byte[] oOooOooo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? new byte[0] : C2602o0O000o0.o0000o0O(bArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double oOooo(double[] dArr, InterfaceC4234oo0OO00<? super Double, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC1993ka
    public static final double[] oOooo0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? new double[0] : C2602o0O000o0.o0000o(dArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    public static final float oOooo00(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Float fValueOf = null;
        boolean z = false;
        for (float f : fArr) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Array contains more than one matching element.");
                }
                fValueOf = Float.valueOf(f);
                z = true;
            }
        }
        if (!z) {
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        C4897ooooo0.OooOOO(fValueOf, "null cannot be cast to non-null type kotlin.Float");
        return fValueOf.floatValue();
    }

    @InterfaceC1993ka
    public static byte[] oOooo000(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "indices");
        byte[] bArr2 = new byte[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            bArr2[i] = bArr[it.next().intValue()];
            i++;
        }
        return bArr2;
    }

    @InterfaceC1993ka
    public static final char[] oOooo00O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? new char[0] : C2602o0O000o0.o0000o0o(cArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC1993ka
    public static final char[] oOooo00o(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "indices");
        char[] cArr2 = new char[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            cArr2[i] = cArr[it.next().intValue()];
            i++;
        }
        return cArr2;
    }

    @InterfaceC1993ka
    public static final double[] oOooo0O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "indices");
        double[] dArr2 = new double[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            dArr2[i] = dArr[it.next().intValue()];
            i++;
        }
        return dArr2;
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOooo0O0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(abstractC5369vk, "random");
        for (int iO0oo0ooo = o0oo0ooo(bArr); iO0oo0ooo > 0; iO0oo0ooo--) {
            int iOooOOO0 = abstractC5369vk.OooOOO0(iO0oo0ooo + 1);
            byte b = bArr[iO0oo0ooo];
            bArr[iO0oo0ooo] = bArr[iOooOOO0];
            bArr[iOooOOO0] = b;
        }
    }

    @InterfaceC1993ka
    public static final float[] oOooo0OO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? new float[0] : C2602o0O000o0.o0000oO0(fArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Byte> oOooo0Oo(byte[] bArr, InterfaceC4245oo0OOO00<? super Integer, ? super Byte, ? super Byte, Byte> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (bArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        byte bByteValue = bArr[0];
        ArrayList arrayList = new ArrayList(bArr.length);
        arrayList.add(Byte.valueOf(bByteValue));
        int length = bArr.length;
        for (int i = 1; i < length; i++) {
            bByteValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Byte.valueOf(bByteValue), Byte.valueOf(bArr[i])).byteValue();
            arrayList.add(Byte.valueOf(bByteValue));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final float[] oOooo0o0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "indices");
        float[] fArr2 = new float[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr2[i] = fArr[it.next().intValue()];
            i++;
        }
        return fArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    public static final <T, R> List<R> oOooo0oO(@InterfaceC1993ka T[] tArr, R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super T, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (tArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r);
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, tArr[i]);
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Character> oOooo0oo(char[] cArr, InterfaceC4245oo0OOO00<? super Integer, ? super Character, ? super Character, Character> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (cArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        char c = cArr[0];
        ArrayList arrayList = new ArrayList(cArr.length);
        arrayList.add(Character.valueOf(c));
        int length = cArr.length;
        int i = 1;
        while (i < length) {
            Character chOooOo0o = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Character.valueOf(c), Character.valueOf(cArr[i]));
            char cCharValue = chOooOo0o.charValue();
            arrayList.add(chOooOo0o);
            i++;
            c = cCharValue;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static int[] oOoooO0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "indices");
        int[] iArr2 = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr2[i] = iArr[it.next().intValue()];
            i++;
        }
        return iArr2;
    }

    @InterfaceC1993ka
    public static int[] oOoooO00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? new int[0] : C2602o0O000o0.o0000oOO(iArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC1993ka
    public static long[] oOoooO0O(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? new long[0] : C2602o0O000o0.o0000oOo(jArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC1993ka
    public static long[] oOoooO0o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "indices");
        long[] jArr2 = new long[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr2[i] = jArr[it.next().intValue()];
            i++;
        }
        return jArr2;
    }

    @InterfaceC1993ka
    public static final <T> T[] oOoooOO0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? (T[]) C2602o0O000o0.o0000oo0(tArr, 0, 0) : (T[]) C2602o0O000o0.o0000oo0(tArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC1993ka
    public static final <T> T[] oOoooo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "indices");
        T[] tArr2 = (T[]) C2584o0O000Oo.OooO00o(tArr, collection.size());
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            tArr2[i] = tArr[it.next().intValue()];
            i++;
        }
        return tArr2;
    }

    @InterfaceC1993ka
    public static short[] oOooooO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "indices");
        short[] sArr2 = new short[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            sArr2[i] = sArr[it.next().intValue()];
            i++;
        }
        return sArr2;
    }

    @InterfaceC1993ka
    public static short[] oOooooO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? new short[0] : C2602o0O000o0.o0000ooO(sArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> oOooooOO(int[] iArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Integer, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (iArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(iArr.length + 1);
        arrayList.add(r);
        for (int i : iArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Integer.valueOf(i));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final boolean[] oOooooOo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "indices");
        return c4661ooOoOoo.isEmpty() ? new boolean[0] : C2602o0O000o0.o000(zArr, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC1993ka
    public static final boolean[] oOooooo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Collection<Integer> collection) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(collection, "indices");
        boolean[] zArr2 = new boolean[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr2[i] = zArr[it.next().intValue()];
            i++;
        }
        return zArr2;
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oOooooo0(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        oOoOoooO(dArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> oo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Double, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(dArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Double.valueOf(dArr[i]), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final int oo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (int i : iArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC1993ka
    public static final char[] oo00(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        C4897ooooo0.OooOOOO(cArrCopyOf, "copyOf(...)");
        oo0000O0(cArrCopyOf);
        return cArrCopyOf;
    }

    public static final void oo000(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length > 1) {
            C2602o0O000o0.o00Oo0O0(jArr);
            oOo0O00O(jArr);
        }
    }

    public static final <T, R extends Comparable<? super R>> void oo00000(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length > 1) {
            C2602o0O000o0.o00OoOo0(tArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
        }
    }

    public static final <T, R extends Comparable<? super R>> void oo000000(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length > 1) {
            C2602o0O000o0.o00OoOo0(tArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
        }
    }

    public static final void oo00000O(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length > 1) {
            C2602o0O000o0.o00OOOo0(bArr);
            oOo00O(bArr);
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oo00000o(@InterfaceC1993ka byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C2602o0O000o0.o00OOOo(bArr, i, i2);
        oOo00OO(bArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oo0000O(@InterfaceC1993ka char[] cArr, int i, int i2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C2602o0O000o0.o00OOoo(cArr, i, i2);
        oOo00Oo(cArr, i, i2);
    }

    public static final void oo0000O0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length > 1) {
            C2602o0O000o0.o00OOOoO(cArr);
            oOo0o00(cArr);
        }
    }

    public static final void oo0000OO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length > 1) {
            C2602o0O000o0.o00OOooO(dArr);
            oOo00o(dArr);
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oo0000Oo(@InterfaceC1993ka double[] dArr, int i, int i2) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C2602o0O000o0.o00OOooo(dArr, i, i2);
        oOo00oO(dArr, i, i2);
    }

    @InterfaceC5048qt(version = "1.4")
    public static void oo0000o(@InterfaceC1993ka float[] fArr, int i, int i2) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C2602o0O000o0.o00Oo000(fArr, i, i2);
        oOo0(fArr, i, i2);
    }

    public static final void oo0000o0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length > 1) {
            C2602o0O000o0.o00OoOoO(fArr);
            oOo00oo(fArr);
        }
    }

    public static final void oo0000oO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length > 1) {
            C2602o0O000o0.o00Oo00(iArr);
            oOo0O000(iArr);
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static void oo0000oo(@InterfaceC1993ka int[] iArr, int i, int i2) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C2602o0O000o0.o00Oo00o(iArr, i, i2);
        oOo0O00(iArr, i, i2);
    }

    public static final void oo000O(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length > 1) {
            C2602o0O000o0.o00Oo0oo(sArr);
            oOoO0ooO(sArr);
        }
    }

    @InterfaceC5048qt(version = "1.4")
    public static void oo000O0(@InterfaceC1993ka long[] jArr, int i, int i2) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C2602o0O000o0.o00Oo0O(jArr, i, i2);
        oOo0oO0o(jArr, i, i2);
    }

    public static final <T extends Comparable<? super T>> void oo000O0O(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C2602o0O000o0.o00OoOo0(tArr, C3187oO00O0o.OooOo());
    }

    @InterfaceC5048qt(version = "1.4")
    public static final <T extends Comparable<? super T>> void oo000O0o(@InterfaceC1993ka T[] tArr, int i, int i2) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C2602o0O000o0.o00OoOo(tArr, C3187oO00O0o.OooOo(), i, i2);
    }

    @InterfaceC1993ka
    public static final List<Character> oo000OO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        Character[] chArrO00o0OOo = C2602o0O000o0.o00o0OOo(cArr);
        C2602o0O000o0.o00Oo0o(chArrO00o0OOo);
        return C2602o0O000o0.OooOo00(chArrO00o0OOo);
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void oo000OO0(@InterfaceC1993ka short[] sArr, int i, int i2) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C2602o0O000o0.o0oOO(sArr, i, i2);
        oOoO0ooo(sArr, i, i2);
    }

    @InterfaceC1993ka
    public static final List<Double> oo000OOO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        Double[] dArrO00o0Oo0 = C2602o0O000o0.o00o0Oo0(dArr);
        C2602o0O000o0.o00Oo0o(dArrO00o0Oo0);
        return C2602o0O000o0.OooOo00(dArrO00o0Oo0);
    }

    @InterfaceC1993ka
    public static final List<Float> oo000OOo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        Float[] fArrO00o0Oo = C2602o0O000o0.o00o0Oo(fArr);
        C2602o0O000o0.o00Oo0o(fArrO00o0Oo);
        return C2602o0O000o0.OooOo00(fArrO00o0Oo);
    }

    @InterfaceC1993ka
    public static final List<Integer> oo000Oo(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        Integer[] numArrO00o0OoO = C2602o0O000o0.o00o0OoO(iArr);
        C2602o0O000o0.o00Oo0o(numArrO00o0OoO);
        return C2602o0O000o0.OooOo00(numArrO00o0OoO);
    }

    @InterfaceC1993ka
    public static final List<Long> oo000OoO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        Long[] lArrO00o0Ooo = C2602o0O000o0.o00o0Ooo(jArr);
        C2602o0O000o0.o00Oo0o(lArrO00o0Ooo);
        return C2602o0O000o0.OooOo00(lArrO00o0Ooo);
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> List<T> oo000Ooo(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return C2602o0O000o0.OooOo00(oo000oo0(tArr));
    }

    @InterfaceC1993ka
    public static final byte[] oo000o0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00OOOo0(bArrCopyOf);
        return bArrCopyOf;
    }

    @InterfaceC1993ka
    public static final List<Short> oo000o00(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        Short[] shArrO00o0o00 = C2602o0O000o0.o00o0o00(sArr);
        C2602o0O000o0.o00Oo0o(shArrO00o0o00);
        return C2602o0O000o0.OooOo00(shArrO00o0o00);
    }

    @InterfaceC1993ka
    public static final char[] oo000o0O(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        C4897ooooo0.OooOOOO(cArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00OOOoO(cArrCopyOf);
        return cArrCopyOf;
    }

    @InterfaceC1993ka
    public static final double[] oo000o0o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        C4897ooooo0.OooOOOO(dArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00OOooO(dArrCopyOf);
        return dArrCopyOf;
    }

    @InterfaceC1993ka
    public static final int[] oo000oO(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00Oo00(iArrCopyOf);
        return iArrCopyOf;
    }

    @InterfaceC1993ka
    public static final float[] oo000oO0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        C4897ooooo0.OooOOOO(fArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00OoOoO(fArrCopyOf);
        return fArrCopyOf;
    }

    @InterfaceC1993ka
    public static final long[] oo000oOo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00Oo0O0(jArrCopyOf);
        return jArrCopyOf;
    }

    @InterfaceC1993ka
    public static final short[] oo000oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00Oo0oo(sArrCopyOf);
        return sArrCopyOf;
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T[] oo000oo0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length);
        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(...)");
        T[] tArr2 = (T[]) ((Comparable[]) objArrCopyOf);
        C2602o0O000o0.o00Oo0o(tArr2);
        return tArr2;
    }

    @InterfaceC1993ka
    public static final byte[] oo000ooO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        oo00000O(bArrCopyOf);
        return bArrCopyOf;
    }

    @InterfaceC1993ka
    public static final int[] oo00O00(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        oo0000oO(iArrCopyOf);
        return iArrCopyOf;
    }

    @InterfaceC1993ka
    public static final float[] oo00O000(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        C4897ooooo0.OooOOOO(fArrCopyOf, "copyOf(...)");
        oo0000o0(fArrCopyOf);
        return fArrCopyOf;
    }

    @InterfaceC1993ka
    public static final long[] oo00O00O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        oo000(jArrCopyOf);
        return jArrCopyOf;
    }

    @InterfaceC1993ka
    public static final double[] oo00O00o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        C4897ooooo0.OooOOOO(dArrCopyOf, "copyOf(...)");
        oo0000OO(dArrCopyOf);
        return dArrCopyOf;
    }

    @InterfaceC1993ka
    public static final short[] oo00O0O(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        oo000O(sArrCopyOf);
        return sArrCopyOf;
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> T[] oo00O0O0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (tArr.length == 0) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length);
        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(...)");
        T[] tArr2 = (T[]) ((Comparable[]) objArrCopyOf);
        C2602o0O000o0.o00OoOo0(tArr2, C3187oO00O0o.OooOo());
        return tArr2;
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Byte> oo00O0OO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00Ooo(bArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Character> oo00O0Oo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00OooO(cArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Float> oo00O0o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00o000(fArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Double> oo00O0o0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00Oooo(dArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Integer> oo00O0oO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00o00(iArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Long> oo00O0oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00o0o0(jArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Character> oo00OO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00OooO(cArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Short> oo00OO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00oO0(sArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <T, R extends Comparable<? super R>> List<T> oo00OO00(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00o00O(tArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Boolean> oo00OO0O(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00oO0O(zArr, new C3187oO00O0o.OooO00o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Byte> oo00OO0o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00Ooo(bArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Float> oo00OOO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00o000(fArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Double> oo00OOO0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00Oooo(dArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Integer> oo00OOOO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00o00(iArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Long> oo00OOOo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00o0o0(jArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <T, R extends Comparable<? super R>> List<T> oo00OOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00o00O(tArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Short> oo00OOoO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00oO0(sArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final <R extends Comparable<? super R>> List<Boolean> oo00OOoo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        return oo00oO0O(zArr, new C3187oO00O0o.OooO0OO(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final List<Float> oo00Oo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        C4897ooooo0.OooOOOO(fArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00OoOoO(fArrCopyOf);
        return oOoOO0(fArrCopyOf);
    }

    @InterfaceC1993ka
    public static final List<Character> oo00Oo0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        C4897ooooo0.OooOOOO(cArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00OOOoO(cArrCopyOf);
        return oOoOO00O(cArrCopyOf);
    }

    @InterfaceC1993ka
    public static final List<Byte> oo00Oo00(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00OOOo0(bArrCopyOf);
        return oOoOO00(bArrCopyOf);
    }

    @InterfaceC1993ka
    public static final <T> T[] oo00Oo0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        C4897ooooo0.OooOOOO(tArr2, "copyOf(...)");
        C2602o0O000o0.o00OoOo0(tArr2, comparator);
        return tArr2;
    }

    @InterfaceC1993ka
    public static final List<Double> oo00Oo0o(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        C4897ooooo0.OooOOOO(dArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00OOooO(dArrCopyOf);
        return oOoOO00o(dArrCopyOf);
    }

    @InterfaceC1993ka
    public static final List<Long> oo00OoO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        C4897ooooo0.OooOOOO(jArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00Oo0O0(jArrCopyOf);
        return oOoOOo0O(jArrCopyOf);
    }

    @InterfaceC1993ka
    public static final List<Integer> oo00OoO0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        C4897ooooo0.OooOOOO(iArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00Oo00(iArrCopyOf);
        return oOoOO0O(iArrCopyOf);
    }

    @InterfaceC1993ka
    public static final <T extends Comparable<? super T>> List<T> oo00OoOo(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return oo00o00O(tArr, C3187oO00O0o.OooOo());
    }

    @InterfaceC1993ka
    public static final List<Byte> oo00Ooo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Comparator<? super Byte> comparator) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Byte[] bArrO00o0OOO = C2602o0O000o0.o00o0OOO(bArr);
        C2602o0O000o0.o00OoOo0(bArrO00o0OOO, comparator);
        return C2602o0O000o0.OooOo00(bArrO00o0OOO);
    }

    @InterfaceC1993ka
    public static final List<Short> oo00Ooo0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        C4897ooooo0.OooOOOO(sArrCopyOf, "copyOf(...)");
        C2602o0O000o0.o00Oo0oo(sArrCopyOf);
        return oOoOO0Oo(sArrCopyOf);
    }

    @InterfaceC1993ka
    public static final List<Character> oo00OooO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Comparator<? super Character> comparator) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Character[] chArrO00o0OOo = C2602o0O000o0.o00o0OOo(cArr);
        C2602o0O000o0.o00OoOo0(chArrO00o0OOo, comparator);
        return C2602o0O000o0.OooOo00(chArrO00o0OOo);
    }

    @InterfaceC1993ka
    public static final List<Double> oo00Oooo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Comparator<? super Double> comparator) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Double[] dArrO00o0Oo0 = C2602o0O000o0.o00o0Oo0(dArr);
        C2602o0O000o0.o00OoOo0(dArrO00o0Oo0, comparator);
        return C2602o0O000o0.OooOo00(dArrO00o0Oo0);
    }

    @InterfaceC1993ka
    public static final List<Integer> oo00o00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Comparator<? super Integer> comparator) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Integer[] numArrO00o0OoO = C2602o0O000o0.o00o0OoO(iArr);
        C2602o0O000o0.o00OoOo0(numArrO00o0OoO, comparator);
        return C2602o0O000o0.OooOo00(numArrO00o0OoO);
    }

    @InterfaceC1993ka
    public static final List<Float> oo00o000(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Comparator<? super Float> comparator) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Float[] fArrO00o0Oo = C2602o0O000o0.o00o0Oo(fArr);
        C2602o0O000o0.o00OoOo0(fArrO00o0Oo, comparator);
        return C2602o0O000o0.OooOo00(fArrO00o0Oo);
    }

    @InterfaceC1993ka
    public static <T> List<T> oo00o00O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Comparator<? super T> comparator) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        return C2602o0O000o0.OooOo00(oo00Oo0O(tArr, comparator));
    }

    @InterfaceC1993ka
    public static final List<Long> oo00o0o0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Comparator<? super Long> comparator) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Long[] lArrO00o0Ooo = C2602o0O000o0.o00o0Ooo(jArr);
        C2602o0O000o0.o00OoOo0(lArrO00o0Ooo, comparator);
        return C2602o0O000o0.OooOo00(lArrO00o0Ooo);
    }

    @InterfaceC1993ka
    public static final List<Short> oo00oO0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Comparator<? super Short> comparator) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Short[] shArrO00o0o00 = C2602o0O000o0.o00o0o00(sArr);
        C2602o0O000o0.o00OoOo0(shArrO00o0o00, comparator);
        return C2602o0O000o0.OooOo00(shArrO00o0o00);
    }

    @InterfaceC1993ka
    public static final List<Boolean> oo00oO0O(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Comparator<? super Boolean> comparator) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(comparator, "comparator");
        Boolean[] boolArrO00o0OO = C2602o0O000o0.o00o0OO(zArr);
        C2602o0O000o0.o00OoOo0(boolArrO00o0OO, comparator);
        return C2602o0O000o0.OooOo00(boolArrO00o0OO);
    }

    @InterfaceC1993ka
    public static final Set<Byte> oo00oO0o(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Iterable<Byte> iterable) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Byte> setOo0oOO = oo0oOO(bArr);
        C3115o0oooo.o00000O(setOo0oOO, iterable);
        return setOo0oOO;
    }

    @InterfaceC1993ka
    public static final Set<Integer> oo00oOO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Integer> setOo0oOOo0 = oo0oOOo0(iArr);
        C3115o0oooo.o00000O(setOo0oOOo0, iterable);
        return setOo0oOOo0;
    }

    @InterfaceC1993ka
    public static final Set<Double> oo00oOO0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Iterable<Double> iterable) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Double> setOo0oOOO = oo0oOOO(dArr);
        C3115o0oooo.o00000O(setOo0oOOO, iterable);
        return setOo0oOOO;
    }

    @InterfaceC1993ka
    public static final Set<Long> oo00oOOO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Iterable<Long> iterable) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Long> setOo0oOo00 = oo0oOo00(jArr);
        C3115o0oooo.o00000O(setOo0oOo00, iterable);
        return setOo0oOo00;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> oo00oOOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<T> setOo0oOo0 = oo0oOo0(tArr);
        C3115o0oooo.o00000O(setOo0oOo0, iterable);
        return setOo0oOo0;
    }

    @InterfaceC1993ka
    public static final Set<Float> oo00oOo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Iterable<Float> iterable) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Float> setOo0oOOOo = oo0oOOOo(fArr);
        C3115o0oooo.o00000O(setOo0oOOOo, iterable);
        return setOo0oOOOo;
    }

    @InterfaceC1993ka
    public static final Set<Character> oo00oOoO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Iterable<Character> iterable) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Character> setOo0oOOO0 = oo0oOOO0(cArr);
        C3115o0oooo.o00000O(setOo0oOOO0, iterable);
        return setOo0oOOO0;
    }

    @InterfaceC1993ka
    public static final Set<Short> oo00oOoo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Iterable<Short> iterable) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Short> setOo0oOo0O = oo0oOo0O(sArr);
        C3115o0oooo.o00000O(setOo0oOo0O, iterable);
        return setOo0oOo0O;
    }

    public static int oo00oo(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        return i;
    }

    public static final double oo00oo0(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        double d = 0.0d;
        for (double d2 : dArr) {
            d += d2;
        }
        return d;
    }

    @InterfaceC1993ka
    public static final Set<Boolean> oo00oo00(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Iterable<Boolean> iterable) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Boolean> setOo0oOo0o = oo0oOo0o(zArr);
        C3115o0oooo.o00000O(setOo0oOo0o, iterable);
        return setOo0oOo0o;
    }

    public static final float oo00oo0O(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        float f = 0.0f;
        for (float f2 : fArr) {
            f += f2;
        }
        return f;
    }

    public static final int oo00oo0o(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int i = 0;
        for (byte b : bArr) {
            i += b;
        }
        return i;
    }

    public static long oo00ooO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        return j;
    }

    public static final int oo00ooO0(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        int i = 0;
        for (short s : sArr) {
            i += s;
        }
        return i;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final int oo00ooOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (byte b : bArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final int oo00ooo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (char c : cArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final int oo00oooO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (double d : dArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final int oo00oooo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (float f : fArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfByte")
    public static final int oo0O0(@InterfaceC1993ka Byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int iByteValue = 0;
        for (Byte b : bArr) {
            iByteValue += b.byteValue();
        }
        return iByteValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final double oo0O00(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (byte b : bArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final <T> int oo0O000(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (T t : tArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(t).intValue();
        }
        return iIntValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final int oo0O0000(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (long j : jArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final int oo0O000O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (short s : sArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final int oo0O000o(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (boolean z : zArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final double oo0O00O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (double d : dArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final double oo0O00O0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (char c : cArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final double oo0O00OO(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (float f : fArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final double oo0O00Oo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (int i : iArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final <T> double oo0O00o(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (T t : tArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(t).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final double oo0O00o0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (long j : jArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final double oo0O00oO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (short s : sArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC3490oOO0O(warningSince = "1.5")
    @InterfaceC3495oOO0O0o(message = "Use sumOf instead.", replaceWith = @InterfaceC0661Il(expression = "this.sumOf(selector)", imports = {}))
    public static final double oo0O00oo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (boolean z : zArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oo0O0O(float[] fArr, InterfaceC4234oo0OO00<? super Float, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (float f : fArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oo0O0O0(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (byte b : bArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oo0O0O0O(char[] cArr, InterfaceC4234oo0OO00<? super Character, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (char c : cArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oo0O0O0o(double[] dArr, InterfaceC4234oo0OO00<? super Double, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (double d : dArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oo0O0OO(long[] jArr, InterfaceC4234oo0OO00<? super Long, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (long j : jArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oo0O0OO0(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (int i : iArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    public static final double oo0O0OOO(@InterfaceC1993ka Double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        double dDoubleValue = 0.0d;
        for (Double d : dArr) {
            dDoubleValue += d.doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> double oo0O0OOo(T[] tArr, InterfaceC4234oo0OO00<? super T, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (T t : tArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(t).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oo0O0Oo0(short[] sArr, InterfaceC4234oo0OO00<? super Short, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (short s : sArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfDouble")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double oo0O0OoO(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        double dDoubleValue = 0.0d;
        for (boolean z : zArr) {
            dDoubleValue += interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).doubleValue();
        }
        return dDoubleValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfFloat")
    public static final float oo0O0Ooo(@InterfaceC1993ka Float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        float fFloatValue = 0.0f;
        for (Float f : fArr) {
            fFloatValue += f.floatValue();
        }
        return fFloatValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final int oo0O0o(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (int i : iArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final int oo0O0o0(char[] cArr, InterfaceC4234oo0OO00<? super Character, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (char c : cArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final int oo0O0o00(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (byte b : bArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final int oo0O0o0O(double[] dArr, InterfaceC4234oo0OO00<? super Double, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (double d : dArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final int oo0O0o0o(float[] fArr, InterfaceC4234oo0OO00<? super Float, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (float f : fArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final int oo0O0oO0(long[] jArr, InterfaceC4234oo0OO00<? super Long, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (long j : jArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final int oo0O0oOO(short[] sArr, InterfaceC4234oo0OO00<? super Short, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (short s : sArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final int oo0O0oOo(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (boolean z : zArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).intValue();
        }
        return iIntValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final long oo0O0oo(char[] cArr, InterfaceC4234oo0OO00<? super Character, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (char c : cArr) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final long oo0O0oo0(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (byte b : bArr) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final long oo0O0ooO(double[] dArr, InterfaceC4234oo0OO00<? super Double, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (double d : dArr) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final long oo0O0ooo(float[] fArr, InterfaceC4234oo0OO00<? super Float, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (float f : fArr) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long oo0OO(double[] dArr, InterfaceC4234oo0OO00<? super Double, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (double d : dArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int oo0OO0(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (byte b : bArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> long oo0OO00(T[] tArr, InterfaceC4234oo0OO00<? super T, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (T t : tArr) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(t).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    public static final long oo0OO000(@InterfaceC1993ka Long[] lArr) {
        C4897ooooo0.OooOOOo(lArr, "<this>");
        long jLongValue = 0;
        for (Long l : lArr) {
            jLongValue += l.longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final long oo0OO00o(long[] jArr, InterfaceC4234oo0OO00<? super Long, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (long j : jArr) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).longValue();
        }
        return jLongValue;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int oo0OO0O(long[] jArr, InterfaceC4234oo0OO00<? super Long, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (long j : jArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int oo0OO0O0(int[] iArr, InterfaceC4234oo0OO00<? super Integer, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (int i : iArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final <T> int oo0OO0OO(T[] tArr, InterfaceC4234oo0OO00<? super T, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (T t : tArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(t).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int oo0OO0Oo(double[] dArr, InterfaceC4234oo0OO00<? super Double, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (double d : dArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int oo0OO0o(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (boolean z : zArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int oo0OO0o0(short[] sArr, InterfaceC4234oo0OO00<? super Short, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (short s : sArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long oo0OO0oO(byte[] bArr, InterfaceC4234oo0OO00<? super Byte, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (byte b : bArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long oo0OO0oo(char[] cArr, InterfaceC4234oo0OO00<? super Character, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (char c : cArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long oo0OOO00(float[] fArr, InterfaceC4234oo0OO00<? super Float, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (float f : fArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC1993ka
    public static final List<Byte> oo0OOOO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        Byte[] bArrO00o0OOO = C2602o0O000o0.o00o0OOO(bArr);
        C2602o0O000o0.o00Oo0o(bArrO00o0OOO);
        return C2602o0O000o0.OooOo00(bArrO00o0OOO);
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long oo0OOOo(int[] iArr, InterfaceC4234oo0OO00<? super Integer, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (int i : iArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long oo0OOOoO(long[] jArr, InterfaceC4234oo0OO00<? super Long, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (long j : jArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long oo0OOOoo(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (boolean z : zArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC1993ka
    public static final List<Float> oo0OOo(@InterfaceC1993ka float[] fArr, int i) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= fArr.length) {
            return oo0o0o0(fArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Character> oo0OOo0(@InterfaceC1993ka char[] cArr, int i) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= cArr.length) {
            return oo0o0Ooo(cArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Character.valueOf(cArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (char c : cArr) {
            arrayList.add(Character.valueOf(c));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Byte> oo0OOo00(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= bArr.length) {
            return oo0o0OoO(bArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int oo0OOo0O(float[] fArr, InterfaceC4234oo0OO00<? super Float, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (float f : fArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC1993ka
    public static final List<Double> oo0OOo0o(@InterfaceC1993ka double[] dArr, int i) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= dArr.length) {
            return oo0o0o00(dArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Integer> oo0OOoO(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= iArr.length) {
            return oo0o0o0O(iArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (int i3 : iArr) {
            arrayList.add(Integer.valueOf(i3));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final int oo0OOoOO(char[] cArr, InterfaceC4234oo0OO00<? super Character, C4948pD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iOooOO0o = C4948pD.OooOO0o(0);
        for (char c : cArr) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC1993ka
    public static final List<Long> oo0OOoOo(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= jArr.length) {
            return oo0o0o0o(jArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "averageOfDouble")
    public static final double oo0OOoo(@InterfaceC1993ka Double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        double dDoubleValue = 0.0d;
        int i = 0;
        for (Double d : dArr) {
            dDoubleValue += d.doubleValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i);
    }

    @InterfaceC1993ka
    public static final <T> List<T> oo0OOoo0(@InterfaceC1993ka T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= tArr.length) {
            return oo0o0oO(tArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(tArr[0]);
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (T t : tArr) {
            arrayList.add(t);
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Short> oo0OOooo(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= sArr.length) {
            return oo0o0oOO(sArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Short.valueOf(sArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (short s : sArr) {
            arrayList.add(Short.valueOf(s));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Character> oo0Oo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO000 = o0ooO000(cArr); -1 < iO0ooO000; iO0ooO000--) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[iO0ooO000])).booleanValue()) {
                return o0OOOo0O(cArr, iO0ooO000 + 1);
            }
        }
        return oo0o0Ooo(cArr);
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final long oo0Oo0(short[] sArr, InterfaceC4234oo0OO00<? super Short, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (short s : sArr) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).longValue();
        }
        return jLongValue;
    }

    @InterfaceC1993ka
    public static final List<Byte> oo0Oo00(@InterfaceC1993ka byte[] bArr, int i) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int length = bArr.length;
        if (i >= length) {
            return oo0o0OoO(bArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Byte.valueOf(bArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Byte.valueOf(bArr[i2]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> oo0Oo000(@InterfaceC1993ka boolean[] zArr, int i) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        if (i >= zArr.length) {
            return oo0o0oOo(zArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Character> oo0Oo00O(@InterfaceC1993ka char[] cArr, int i) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int length = cArr.length;
        if (i >= length) {
            return oo0o0Ooo(cArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Character.valueOf(cArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Character.valueOf(cArr[i2]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Double> oo0Oo00o(@InterfaceC1993ka double[] dArr, int i) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int length = dArr.length;
        if (i >= length) {
            return oo0o0o00(dArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Double.valueOf(dArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Double.valueOf(dArr[i2]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Float> oo0Oo0O0(@InterfaceC1993ka float[] fArr, int i) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int length = fArr.length;
        if (i >= length) {
            return oo0o0o0(fArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Float.valueOf(fArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Float.valueOf(fArr[i2]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Integer> oo0Oo0OO(@InterfaceC1993ka int[] iArr, int i) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int length = iArr.length;
        if (i >= length) {
            return oo0o0o0O(iArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Integer.valueOf(iArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Integer.valueOf(iArr[i2]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Long> oo0Oo0Oo(@InterfaceC1993ka long[] jArr, int i) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int length = jArr.length;
        if (i >= length) {
            return oo0o0o0o(jArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Long.valueOf(jArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Long.valueOf(jArr[i2]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Short> oo0Oo0o(@InterfaceC1993ka short[] sArr, int i) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int length = sArr.length;
        if (i >= length) {
            return oo0o0oOO(sArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Short.valueOf(sArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Short.valueOf(sArr[i2]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> oo0Oo0o0(@InterfaceC1993ka T[] tArr, int i) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int length = tArr.length;
        if (i >= length) {
            return oo0o0oO(tArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(tArr[i2]);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> oo0Oo0oO(@InterfaceC1993ka boolean[] zArr, int i) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        int length = zArr.length;
        if (i >= length) {
            return oo0o0oOo(zArr);
        }
        if (i == 1) {
            return C3112o0oooOo.OooOO0O(Boolean.valueOf(zArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Boolean.valueOf(zArr[i2]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Byte> oo0Oo0oo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0oo0ooo = o0oo0ooo(bArr); -1 < iO0oo0ooo; iO0oo0ooo--) {
            if (!interfaceC4234oo0OO00.OooOoO(Byte.valueOf(bArr[iO0oo0ooo])).booleanValue()) {
                return o0OOOo0(bArr, iO0oo0ooo + 1);
            }
        }
        return oo0o0OoO(bArr);
    }

    @InterfaceC4821oooOooO0(name = "sumOfShort")
    public static final int oo0OoO(@InterfaceC1993ka Short[] shArr) {
        C4897ooooo0.OooOOOo(shArr, "<this>");
        int iShortValue = 0;
        for (Short sh : shArr) {
            iShortValue += sh.shortValue();
        }
        return iShortValue;
    }

    @InterfaceC1993ka
    public static final List<Float> oo0OoO0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO00O = o0ooO00O(fArr); -1 < iO0ooO00O; iO0ooO00O--) {
            if (!interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[iO0ooO00O])).booleanValue()) {
                return o0OOOo(fArr, iO0ooO00O + 1);
            }
        }
        return oo0o0o0(fArr);
    }

    @InterfaceC1993ka
    public static final List<Double> oo0OoO00(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO00 = o0ooO00(dArr); -1 < iO0ooO00; iO0ooO00--) {
            if (!interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[iO0ooO00])).booleanValue()) {
                return o0OOOo0o(dArr, iO0ooO00 + 1);
            }
        }
        return oo0o0o00(dArr);
    }

    @InterfaceC1993ka
    public static final List<Integer> oo0OoO0o(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO00o = o0ooO00o(iArr); -1 < iO0ooO00o; iO0ooO00o--) {
            if (!interfaceC4234oo0OO00.OooOoO(Integer.valueOf(iArr[iO0ooO00o])).booleanValue()) {
                return o0OOOoO0(iArr, iO0ooO00o + 1);
            }
        }
        return oo0o0o0O(iArr);
    }

    @InterfaceC1993ka
    public static final List<Long> oo0OoOO(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0O = o0ooO0O(jArr); -1 < iO0ooO0O; iO0ooO0O--) {
            if (!interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[iO0ooO0O])).booleanValue()) {
                return o0OOOoO(jArr, iO0ooO0O + 1);
            }
        }
        return oo0o0o0o(jArr);
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final long oo0OoOO0(int[] iArr, InterfaceC4234oo0OO00<? super Integer, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (int i : iArr) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).longValue();
        }
        return jLongValue;
    }

    @InterfaceC1993ka
    public static final <T> List<T> oo0OoOOO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0OO = o0ooO0OO(tArr); -1 < iO0ooO0OO; iO0ooO0OO--) {
            if (!interfaceC4234oo0OO00.OooOoO(tArr[iO0ooO0OO]).booleanValue()) {
                return o0OOOoOo(tArr, iO0ooO0OO + 1);
            }
        }
        return oo0o0oO(tArr);
    }

    @InterfaceC1993ka
    public static final List<Short> oo0OoOOo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0Oo = o0ooO0Oo(sArr); -1 < iO0ooO0Oo; iO0ooO0Oo--) {
            if (!interfaceC4234oo0OO00.OooOoO(Short.valueOf(sArr[iO0ooO0Oo])).booleanValue()) {
                return o0OOOoo0(sArr, iO0ooO0Oo + 1);
            }
        }
        return oo0o0oOO(sArr);
    }

    @InterfaceC1993ka
    public static final List<Byte> oo0OoOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Byte, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Byte.valueOf(b)).booleanValue()) {
                break;
            }
            arrayList.add(Byte.valueOf(b));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> oo0OoOo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        for (int iO0ooO0o0 = o0ooO0o0(zArr); -1 < iO0ooO0o0; iO0ooO0o0--) {
            if (!interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[iO0ooO0o0])).booleanValue()) {
                return o0OOOoo(zArr, iO0ooO0o0 + 1);
            }
        }
        return oo0o0oOo(zArr);
    }

    @InterfaceC1993ka
    public static final List<Character> oo0OoOoO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(c)).booleanValue()) {
                break;
            }
            arrayList.add(Character.valueOf(c));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Double> oo0OoOoo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Double, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Double.valueOf(d)).booleanValue()) {
                break;
            }
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "sumOfLong")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final long oo0Ooo(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, Long> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jLongValue = 0;
        for (boolean z : zArr) {
            jLongValue += interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).longValue();
        }
        return jLongValue;
    }

    @InterfaceC1993ka
    public static final List<Float> oo0Ooo00(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                break;
            }
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Integer> oo0Ooo0O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).booleanValue()) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Long> oo0Ooo0o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Long.valueOf(j)).booleanValue()) {
                break;
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T> List<T> oo0OooO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (!interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                break;
            }
            arrayList.add(t);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Short> oo0OooOO(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).booleanValue()) {
                break;
            }
            arrayList.add(Short.valueOf(s));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> oo0OooOo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (!interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z)).booleanValue()) {
                break;
            }
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final byte[] oo0Oooo(@InterfaceC1993ka Byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr2[i] = bArr[i].byteValue();
        }
        return bArr2;
    }

    @InterfaceC1993ka
    public static final boolean[] oo0Oooo0(@InterfaceC1993ka Boolean[] boolArr) {
        C4897ooooo0.OooOOOo(boolArr, "<this>");
        int length = boolArr.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = boolArr[i].booleanValue();
        }
        return zArr;
    }

    @InterfaceC1993ka
    public static final char[] oo0OoooO(@InterfaceC1993ka Character[] chArr) {
        C4897ooooo0.OooOOOo(chArr, "<this>");
        int length = chArr.length;
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = chArr[i].charValue();
        }
        return cArr;
    }

    @InterfaceC1993ka
    public static final List<Float> oo0o(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final HashSet<Character> oo0o0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return (HashSet) oo0o000(cArr, new HashSet(L0.OooOO0(C0555Ek.OooOoo0(cArr.length, 128))));
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Integer>> C oo0o00(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (int i : iArr) {
            c.add(Integer.valueOf(i));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Character>> C oo0o000(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (char c2 : cArr) {
            c.add(Character.valueOf(c2));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Byte>> C oo0o0000(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (byte b : bArr) {
            c.add(Byte.valueOf(b));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Double>> C oo0o000O(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (double d : dArr) {
            c.add(Double.valueOf(d));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Float>> C oo0o000o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (float f : fArr) {
            c.add(Float.valueOf(f));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Short>> C oo0o00O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (short s : sArr) {
            c.add(Short.valueOf(s));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Long>> C oo0o00O0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (long j : jArr) {
            c.add(Long.valueOf(j));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final double[] oo0o00OO(@InterfaceC1993ka Double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        int length = dArr.length;
        double[] dArr2 = new double[length];
        for (int i = 0; i < length; i++) {
            dArr2[i] = dArr[i].doubleValue();
        }
        return dArr2;
    }

    @InterfaceC1993ka
    public static final <C extends Collection<? super Boolean>> C oo0o00Oo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (boolean z : zArr) {
            c.add(Boolean.valueOf(z));
        }
        return c;
    }

    @InterfaceC1993ka
    public static final <T, C extends Collection<? super T>> C oo0o00o(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        for (T t : tArr) {
            c.add(t);
        }
        return c;
    }

    @InterfaceC1993ka
    public static final float[] oo0o00o0(@InterfaceC1993ka Float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            fArr2[i] = fArr[i].floatValue();
        }
        return fArr2;
    }

    @InterfaceC1993ka
    public static final HashSet<Byte> oo0o00oo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return (HashSet) oo0o0000(bArr, new HashSet(L0.OooOO0(bArr.length)));
    }

    @InterfaceC1993ka
    public static final HashSet<Long> oo0o0O(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return (HashSet) oo0o00O0(jArr, new HashSet(L0.OooOO0(jArr.length)));
    }

    @InterfaceC1993ka
    public static final HashSet<Double> oo0o0O00(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return (HashSet) oo0o000O(dArr, new HashSet(L0.OooOO0(dArr.length)));
    }

    @InterfaceC1993ka
    public static final HashSet<Float> oo0o0O0o(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return (HashSet) oo0o000o(fArr, new HashSet(L0.OooOO0(fArr.length)));
    }

    @InterfaceC1993ka
    public static final <T> HashSet<T> oo0o0OO0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return (HashSet) oo0o00o(tArr, new HashSet(L0.OooOO0(tArr.length)));
    }

    @InterfaceC1993ka
    public static final HashSet<Short> oo0o0OOO(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return (HashSet) oo0o00O(sArr, new HashSet(L0.OooOO0(sArr.length)));
    }

    @InterfaceC1993ka
    public static final HashSet<Boolean> oo0o0OOo(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return (HashSet) oo0o00Oo(zArr, new HashSet(L0.OooOO0(zArr.length)));
    }

    @InterfaceC1993ka
    public static final int[] oo0o0Oo0(@InterfaceC1993ka Integer[] numArr) {
        C4897ooooo0.OooOOOo(numArr, "<this>");
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    @InterfaceC1993ka
    public static final List<Byte> oo0o0OoO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? oo0o0oo(bArr) : C3112o0oooOo.OooOO0O(Byte.valueOf(bArr[0]));
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Character> oo0o0Ooo(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? oo0o0ooO(cArr) : C3112o0oooOo.OooOO0O(Character.valueOf(cArr[0]));
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final HashSet<Integer> oo0o0o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return (HashSet) oo0o00(iArr, new HashSet(L0.OooOO0(iArr.length)));
    }

    @InterfaceC1993ka
    public static final List<Float> oo0o0o0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? oo0o(fArr) : C3112o0oooOo.OooOO0O(Float.valueOf(fArr[0]));
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Double> oo0o0o00(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? oo0o0ooo(dArr) : C3112o0oooOo.OooOO0O(Double.valueOf(dArr[0]));
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Integer> oo0o0o0O(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? oo0oO000(iArr) : C3112o0oooOo.OooOO0O(Integer.valueOf(iArr[0]));
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Long> oo0o0o0o(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? oo0oO(jArr) : C3112o0oooOo.OooOO0O(Long.valueOf(jArr[0]));
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static <T> List<T> oo0o0oO(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? oo0oOO00(tArr) : C3112o0oooOo.OooOO0O(tArr[0]);
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Short> oo0o0oOO(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? oo0oOO0O(sArr) : C3112o0oooOo.OooOO0O(Short.valueOf(sArr[0]));
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Boolean> oo0o0oOo(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? oo0oOO0o(zArr) : C3112o0oooOo.OooOO0O(Boolean.valueOf(zArr[0]));
        }
        return C3114o0oooOoO.Oooo00o();
    }

    @InterfaceC1993ka
    public static final List<Byte> oo0o0oo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final long[] oo0o0oo0(@InterfaceC1993ka Long[] lArr) {
        C4897ooooo0.OooOOOo(lArr, "<this>");
        int length = lArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = lArr[i].longValue();
        }
        return jArr;
    }

    @InterfaceC1993ka
    public static final List<Character> oo0o0ooO(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c : cArr) {
            arrayList.add(Character.valueOf(c));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Double> oo0o0ooo(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Long> oo0oO(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    @InterfaceC4629ooOoO0
    public static final int oo0oO0(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr[4];
    }

    @InterfaceC1993ka
    public static final List<Integer> oo0oO000(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final Set<Byte> oo0oOO(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return (Set) oo0o0000(bArr, new LinkedHashSet(L0.OooOO0(bArr.length)));
    }

    @InterfaceC1993ka
    public static final <T> List<T> oo0oOO00(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return new ArrayList(C3114o0oooOoO.OooOo00(tArr));
    }

    @InterfaceC1993ka
    public static final List<Short> oo0oOO0O(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s : sArr) {
            arrayList.add(Short.valueOf(s));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<Boolean> oo0oOO0o(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final Set<Double> oo0oOOO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return (Set) oo0o000O(dArr, new LinkedHashSet(L0.OooOO0(dArr.length)));
    }

    @InterfaceC1993ka
    public static final Set<Character> oo0oOOO0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return (Set) oo0o000(cArr, new LinkedHashSet(L0.OooOO0(C0555Ek.OooOoo0(cArr.length, 128))));
    }

    @InterfaceC1993ka
    public static final Set<Float> oo0oOOOo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return (Set) oo0o000o(fArr, new LinkedHashSet(L0.OooOO0(fArr.length)));
    }

    @InterfaceC4629ooOoO0
    public static final short oo0oOOo(short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return sArr[2];
    }

    @InterfaceC1993ka
    public static final Set<Integer> oo0oOOo0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return (Set) oo0o00(iArr, new LinkedHashSet(L0.OooOO0(iArr.length)));
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T> int oo0oOOoO(T[] tArr, InterfaceC4234oo0OO00<? super T, Integer> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        int iIntValue = 0;
        for (T t : tArr) {
            iIntValue += interfaceC4234oo0OO00.OooOoO(t).intValue();
        }
        return iIntValue;
    }

    @InterfaceC1993ka
    public static final Set<Byte> oo0oOo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? (Set) oo0o0000(bArr, new LinkedHashSet(L0.OooOO0(bArr.length))) : C5375vq.OooO0o(Byte.valueOf(bArr[0]));
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC1993ka
    public static final <T> Set<T> oo0oOo0(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return (Set) oo0o00o(tArr, new LinkedHashSet(L0.OooOO0(tArr.length)));
    }

    @InterfaceC1993ka
    public static final Set<Long> oo0oOo00(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return (Set) oo0o00O0(jArr, new LinkedHashSet(L0.OooOO0(jArr.length)));
    }

    @InterfaceC1993ka
    public static final Set<Short> oo0oOo0O(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return (Set) oo0o00O(sArr, new LinkedHashSet(L0.OooOO0(sArr.length)));
    }

    @InterfaceC1993ka
    public static final Set<Boolean> oo0oOo0o(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return (Set) oo0o00Oo(zArr, new LinkedHashSet(L0.OooOO0(zArr.length)));
    }

    @InterfaceC1993ka
    public static final Set<Character> oo0oOoO0(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? (Set) oo0o000(cArr, new LinkedHashSet(L0.OooOO0(C0555Ek.OooOoo0(cArr.length, 128)))) : C5375vq.OooO0o(Character.valueOf(cArr[0]));
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC1993ka
    public static final Set<Double> oo0oOoOO(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? (Set) oo0o000O(dArr, new LinkedHashSet(L0.OooOO0(dArr.length))) : C5375vq.OooO0o(Double.valueOf(dArr[0]));
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC1993ka
    public static final Set<Float> oo0oOoOo(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? (Set) oo0o000o(fArr, new LinkedHashSet(L0.OooOO0(fArr.length))) : C5375vq.OooO0o(Float.valueOf(fArr[0]));
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC1993ka
    public static final Set<Integer> oo0oOoo0(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? (Set) oo0o00(iArr, new LinkedHashSet(L0.OooOO0(iArr.length))) : C5375vq.OooO0o(Integer.valueOf(iArr[0]));
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC1993ka
    public static final Set<Long> oo0oOooo(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? (Set) oo0o00O0(jArr, new LinkedHashSet(L0.OooOO0(jArr.length))) : C5375vq.OooO0o(Long.valueOf(jArr[0]));
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC1993ka
    public static final Iterable<C4615ooOo0Oo<Character>> oo0oo(@InterfaceC1993ka char[] cArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        return new C4617ooOo0OoO(new C2601OooOoo0(cArr));
    }

    @InterfaceC1993ka
    public static final Set<Double> oo0oo0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Iterable<Double> iterable) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Double> setOo0oOOO = oo0oOOO(dArr);
        C3115o0oooo.oo000o(setOo0oOOO, iterable);
        return setOo0oOOO;
    }

    @InterfaceC1993ka
    public static final short[] oo0oo00(@InterfaceC1993ka Short[] shArr) {
        C4897ooooo0.OooOOOo(shArr, "<this>");
        int length = shArr.length;
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            sArr[i] = shArr[i].shortValue();
        }
        return sArr;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> oo0oo000(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? (Set) oo0o00o(tArr, new LinkedHashSet(L0.OooOO0(tArr.length))) : C5375vq.OooO0o(tArr[0]);
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC1993ka
    public static final Set<Byte> oo0oo00O(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Iterable<Byte> iterable) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Byte> setOo0oOO = oo0oOO(bArr);
        C3115o0oooo.oo000o(setOo0oOO, iterable);
        return setOo0oOO;
    }

    @InterfaceC1993ka
    public static final Set<Character> oo0oo00o(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Iterable<Character> iterable) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Character> setOo0oOOO0 = oo0oOOO0(cArr);
        C3115o0oooo.oo000o(setOo0oOOO0, iterable);
        return setOo0oOOO0;
    }

    @InterfaceC1993ka
    public static final Set<Float> oo0oo0O0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Iterable<Float> iterable) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Float> setOo0oOOOo = oo0oOOOo(fArr);
        C3115o0oooo.oo000o(setOo0oOOOo, iterable);
        return setOo0oOOOo;
    }

    @InterfaceC1993ka
    public static final Set<Integer> oo0oo0OO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Iterable<Integer> iterable) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Integer> setOo0oOOo0 = oo0oOOo0(iArr);
        C3115o0oooo.oo000o(setOo0oOOo0, iterable);
        return setOo0oOOo0;
    }

    @InterfaceC1993ka
    public static final Set<Long> oo0oo0Oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Iterable<Long> iterable) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Long> setOo0oOo00 = oo0oOo00(jArr);
        C3115o0oooo.oo000o(setOo0oOo00, iterable);
        return setOo0oOo00;
    }

    @InterfaceC1993ka
    public static final Set<Short> oo0oo0o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Iterable<Short> iterable) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Short> setOo0oOo0O = oo0oOo0O(sArr);
        C3115o0oooo.oo000o(setOo0oOo0O, iterable);
        return setOo0oOo0O;
    }

    @InterfaceC1993ka
    public static final <T> Set<T> oo0oo0o0(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<T> setOo0oOo0 = oo0oOo0(tArr);
        C3115o0oooo.oo000o(setOo0oOo0, iterable);
        return setOo0oOo0;
    }

    @InterfaceC1993ka
    public static final Set<Boolean> oo0oo0oO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Iterable<Boolean> iterable) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Boolean> setOo0oOo0o = oo0oOo0o(zArr);
        C3115o0oooo.oo000o(setOo0oOo0o, iterable);
        return setOo0oOo0o;
    }

    @InterfaceC1993ka
    public static final Iterable<C4615ooOo0Oo<Byte>> oo0oo0oo(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return new C4617ooOo0OoO(new C2595OooOo0(bArr));
    }

    @InterfaceC4629ooOoO0
    public static final long oo0ooO(long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return jArr[4];
    }

    @InterfaceC1993ka
    public static final Iterable<C4615ooOo0Oo<Float>> oo0ooO0(@InterfaceC1993ka float[] fArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        return new C4617ooOo0OoO(new C2599OooOoO0(fArr));
    }

    @InterfaceC1993ka
    public static final Iterable<C4615ooOo0Oo<Double>> oo0ooO00(@InterfaceC1993ka double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return new C4617ooOo0OoO(new C2598OooOoO(dArr));
    }

    @InterfaceC1993ka
    public static final Iterable<C4615ooOo0Oo<Integer>> oo0ooO0o(@InterfaceC1993ka int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return new C4617ooOo0OoO(new C2597OooOo0o(iArr));
    }

    @InterfaceC1993ka
    public static final <T> Iterable<C4615ooOo0Oo<T>> oo0ooOO(@InterfaceC1993ka T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return new C4617ooOo0OoO(new OooOo00(tArr));
    }

    @InterfaceC1993ka
    public static final Iterable<C4615ooOo0Oo<Long>> oo0ooOO0(@InterfaceC1993ka long[] jArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        return new C4617ooOo0OoO(new OooOo(jArr));
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Byte, R>> oo0ooOOO(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(Byte.valueOf(bArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> oo0ooOOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka Iterable<? extends R> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Byte, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Byte.valueOf(bArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <V> List<V> oo0ooOo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka byte[] bArr2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Byte, ? super Byte, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(bArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(bArr.length, bArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Byte.valueOf(bArr[i]), Byte.valueOf(bArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<C1996kd<Byte, Byte>> oo0ooOo0(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka byte[] bArr2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(bArr2, "other");
        int iMin = Math.min(bArr.length, bArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(Byte.valueOf(bArr[i]), Byte.valueOf(bArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Byte, R>> oo0ooOoo(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(bArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            byte b = bArr[i];
            arrayList.add(MB.OooO00o(Byte.valueOf(b), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <V> List<V> oo0ooo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka char[] cArr2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super Character, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(cArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(cArr.length, cArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cArr[i]), Character.valueOf(cArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Character, R>> oo0ooo0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        int length = cArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(Character.valueOf(cArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> oo0ooo00(@InterfaceC1993ka byte[] bArr, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Byte, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(bArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Byte.valueOf(bArr[i]), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<C1996kd<Character, Character>> oo0ooo0O(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka char[] cArr2) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(cArr2, "other");
        int iMin = Math.min(cArr.length, cArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(Character.valueOf(cArr[i]), Character.valueOf(cArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> oo0ooo0o(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka Iterable<? extends R> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = cArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Double, R>> oo0oooO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        int length = dArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(Double.valueOf(dArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> oo0oooO0(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Character, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(cArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Character.valueOf(cArr[i]), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Character, R>> oo0oooOO(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(cArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            char c = cArr[i];
            arrayList.add(MB.OooO00o(Character.valueOf(c), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<C1996kd<Double, Double>> oo0oooo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka double[] dArr2) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(dArr2, "other");
        int iMin = Math.min(dArr.length, dArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(Double.valueOf(dArr[i]), Double.valueOf(dArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> oo0oooo0(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka Iterable<? extends R> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Double, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = dArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Double.valueOf(dArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <V> List<V> oo0ooooO(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka double[] dArr2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Double, ? super Double, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(dArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(dArr.length, dArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Double.valueOf(dArr[i]), Double.valueOf(dArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Double, R>> oo0ooooo(@InterfaceC1993ka double[] dArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(dArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            double d = dArr[i];
            arrayList.add(MB.OooO00o(Double.valueOf(d), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<C1996kd<Long, Long>> ooO00(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka long[] jArr2) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(jArr2, "other");
        int iMin = Math.min(jArr.length, jArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(Long.valueOf(jArr[i]), Long.valueOf(jArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Integer, R>> ooO000(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(Integer.valueOf(iArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<C1996kd<Float, Float>> ooO0000(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka float[] fArr2) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(fArr2, "other");
        int iMin = Math.min(fArr.length, fArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(Float.valueOf(fArr[i]), Float.valueOf(fArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Float, R>> ooO00000(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        int length = fArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(Float.valueOf(fArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <V> List<V> ooO0000O(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka float[] fArr2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super Float, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(fArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(fArr.length, fArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fArr[i]), Float.valueOf(fArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Float, R>> ooO0000o(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(fArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            float f = fArr[i];
            arrayList.add(MB.OooO00o(Float.valueOf(f), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<C1996kd<Integer, Integer>> ooO000O(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka int[] iArr2) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iArr2, "other");
        int iMin = Math.min(iArr.length, iArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(Integer.valueOf(iArr[i]), Integer.valueOf(iArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> ooO000O0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka Iterable<? extends R> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(iArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <V> List<V> ooO000OO(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka int[] iArr2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Integer, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(iArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(iArr.length, iArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(iArr[i]), Integer.valueOf(iArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Integer, R>> ooO000Oo(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(iArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            int i2 = iArr[i];
            arrayList.add(MB.OooO00o(Integer.valueOf(i2), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Long, R>> ooO000o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        int length = jArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(Long.valueOf(jArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> ooO000o0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(iArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(iArr[i]), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> ooO000oo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Iterable<? extends R> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = jArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R> List<C1996kd<T, R>> ooO00O00(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(tArr[i], r));
            i++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public static final <T, R, V> List<V> ooO00O0O(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka Iterable<? extends R> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(tArr[i], r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R, V> List<V> ooO00O0o(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(tArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(tArr[i], rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Short, R>> ooO00Ooo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        int length = sArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(Short.valueOf(sArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <V> List<V> ooO00o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka short[] sArr2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Short, ? super Short, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(sArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(sArr.length, sArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Short.valueOf(sArr[i]), Short.valueOf(sArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Short, R>> ooO00o0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(sArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            short s = sArr[i];
            arrayList.add(MB.OooO00o(Short.valueOf(s), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> ooO00o00(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka Iterable<? extends R> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Short, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = sArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Short.valueOf(sArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> ooO00o0O(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Short, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(sArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Short.valueOf(sArr[i]), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<C1996kd<Short, Short>> ooO00o0o(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka short[] sArr2) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(sArr2, "other");
        int iMin = Math.min(sArr.length, sArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(Short.valueOf(sArr[i]), Short.valueOf(sArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> ooO00oO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Iterable<? extends R> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Boolean, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = zArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Boolean.valueOf(zArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Boolean, R>> ooO00oO0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka Iterable<? extends R> iterable) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        int length = zArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(MB.OooO00o(Boolean.valueOf(zArr[i]), r));
            i++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Boolean, R>> ooO00oOO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(zArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            boolean z = zArr[i];
            arrayList.add(MB.OooO00o(Boolean.valueOf(z), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final List<C1996kd<Boolean, Boolean>> ooO00oo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka boolean[] zArr2) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(zArr2, "other");
        int iMin = Math.min(zArr.length, zArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(Boolean.valueOf(zArr[i]), Boolean.valueOf(zArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> ooO00oo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Boolean, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(zArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Boolean.valueOf(zArr[i]), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <V> List<V> ooO00ooO(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka boolean[] zArr2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Boolean, ? super Boolean, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(zArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(zArr.length, zArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Boolean.valueOf(zArr[i]), Boolean.valueOf(zArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R> List<C1996kd<T, R>> ooO0OOoO(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(tArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(MB.OooO00o(tArr[i], rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <V> List<V> ooO0OOoo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka long[] jArr2, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super Long, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(jArr2, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(jArr.length, jArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[i]), Long.valueOf(jArr2[i])));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> ooO0oo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(fArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fArr[i]), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, C extends Collection<? super R>> C ooOOO00O(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Float, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Float.valueOf(fArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC5048qt(version = "1.4")
    public static final void ooOOO0O0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        oOooo0O0(bArr, AbstractC5369vk.OooOOoo);
    }

    @InterfaceC1993ka
    public static final <R> List<R> ooOOO0Oo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Boolean, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(zArr.length);
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Boolean.valueOf(zArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Float> ooOOO0o0(float[] fArr, InterfaceC4245oo0OOO00<? super Integer, ? super Float, ? super Float, Float> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (fArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        float fFloatValue = fArr[0];
        ArrayList arrayList = new ArrayList(fArr.length);
        arrayList.add(Float.valueOf(fFloatValue));
        int length = fArr.length;
        for (int i = 1; i < length; i++) {
            fFloatValue = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Float.valueOf(fFloatValue), Float.valueOf(fArr[i])).floatValue();
            arrayList.add(Float.valueOf(fFloatValue));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> ooOOO0oO(long[] jArr, R r, InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Long, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        if (jArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(jArr.length + 1);
        arrayList.add(r);
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), r, Long.valueOf(jArr[i]));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4629ooOoO0
    public static final List<Boolean> ooOOO0oo(boolean[] zArr, InterfaceC4244oo0OO0oo<? super Boolean, ? super Boolean, Boolean> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (zArr.length == 0) {
            return C3114o0oooOoO.Oooo00o();
        }
        boolean z = zArr[0];
        ArrayList arrayList = new ArrayList(zArr.length);
        arrayList.add(Boolean.valueOf(z));
        int length = zArr.length;
        int i = 1;
        while (i < length) {
            Boolean boolOoooo00 = interfaceC4244oo0OO0oo.Ooooo00(Boolean.valueOf(z), Boolean.valueOf(zArr[i]));
            boolean zBooleanValue = boolOoooo00.booleanValue();
            arrayList.add(boolOoooo00);
            i++;
            z = zBooleanValue;
        }
        return arrayList;
    }

    public static final int ooOOOOOo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (interfaceC4234oo0OO00.OooOoO(Character.valueOf(cArr[length])).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    @InterfaceC3490oOO0O(errorSince = "1.6", hiddenSince = "1.7", warningSince = "1.4")
    @InterfaceC3495oOO0O0o(message = "The function has unclear behavior when searching for NaN or zero values and will be removed soon. Use 'indexOfLast { it == element }' instead to continue using this behavior, or '.asList().lastIndexOf(element: T)' to get the same search behavior as in a list.", replaceWith = @InterfaceC0661Il(expression = "indexOfLast { it == element }", imports = {}))
    public static final /* synthetic */ int ooOOOOoO(float[] fArr, float f) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (f == fArr[length]) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final int ooOOOOoo(@InterfaceC1993ka boolean[] zArr, boolean z) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            if (z == zArr[i]) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC1993ka
    public static final <R> List<R> ooOOOoO0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> ooOOOoOo(@InterfaceC1993ka char[] cArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Character, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(cArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        ArrayList arrayList = new ArrayList(cArr.length);
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Character.valueOf(cArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R> List<R> ooOOOoo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)));
        }
        return arrayList;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final <R> List<R> ooOOOooo(byte[] bArr, R r, InterfaceC4244oo0OO0oo<? super R, ? super Byte, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        if (bArr.length == 0) {
            return C3112o0oooOo.OooOO0O(r);
        }
        ArrayList arrayList = new ArrayList(bArr.length + 1);
        arrayList.add(r);
        for (byte b : bArr) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Byte.valueOf(b));
            arrayList.add(r);
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final String ooOOo0(@InterfaceC1993ka int[] iArr, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Integer, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        String string = ((StringBuilder) oO00OoO0(iArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC4234oo0OO00)).toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <R extends Comparable<? super R>> R ooOOoOO0(boolean[] zArr, InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[0]));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0o0(zArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(zArr[it.OooO0O0()]));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final <T, R extends Comparable<? super R>> R ooOOoOOO(T[] tArr, InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(tArr[0]);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0OO(tArr)).iterator();
        while (it.hasNext()) {
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(tArr[it.OooO0O0()]);
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                rOooOoO = rOooOoO2;
            }
        }
        return rOooOoO;
    }

    @InterfaceC4629ooOoO0
    public static final boolean ooOOoOOo(double[] dArr) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        return !(dArr.length == 0);
    }

    @InterfaceC0687Ja
    public static final Float ooOOoOo0(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = fArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            float f = fArr[length];
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                return Float.valueOf(f);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    @InterfaceC4629ooOoO0
    public static final boolean ooOOoOoO(int[] iArr) {
        C4897ooooo0.OooOOOo(iArr, "<this>");
        return iArr.length == 0;
    }

    @InterfaceC4821oooOooO0(name = "maxByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> short ooOOoOoo(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s = sArr[0];
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        if (iO0ooO0Oo == 0) {
            return s;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s2));
            if (rOooOoO.compareTo(rOooOoO2) < 0) {
                s = s2;
                rOooOoO = rOooOoO2;
            }
        }
        return s;
    }

    @InterfaceC1993ka
    public static final Set<Long> ooOOooOo(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka Iterable<Long> iterable) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        Set<Long> setOo0oOo00 = oo0oOo00(jArr);
        C3115o0oooo.o0000oO(setOo0oOo00, iterable);
        return setOo0oOo00;
    }

    @InterfaceC1993ka
    public static final <R> List<C1996kd<Long, R>> ooOo000o(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka R[] rArr) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        int iMin = Math.min(jArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            long j = jArr[i];
            arrayList.add(MB.OooO00o(Long.valueOf(j), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> ooOo00O0(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka R[] rArr, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Long, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(rArr, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int iMin = Math.min(jArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Long.valueOf(jArr[i]), rArr[i]));
        }
        return arrayList;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final long ooo00000(short[] sArr, InterfaceC4234oo0OO00<? super Short, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (short s : sArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(Short.valueOf(s)).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    @InterfaceC4629ooOoO0
    public static final <T> long ooo0000O(T[] tArr, InterfaceC4234oo0OO00<? super T, C5399wD> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        long jOooOO0o = C5399wD.OooOO0o(0L);
        for (T t : tArr) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + interfaceC4234oo0OO00.OooOoO(t).ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC1993ka
    public static final Iterable<C4615ooOo0Oo<Short>> ooo0O0oo(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        return new C4617ooOo0OoO(new C2596OooOo0O(sArr));
    }

    @InterfaceC1993ka
    public static final <K> Map<K, List<Boolean>> ooo0Oo0(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends K> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (boolean z : zArr) {
            K kOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
            Object arrayList = linkedHashMap.get(kOooOoO);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kOooOoO, arrayList);
            }
            ((List) arrayList).add(Boolean.valueOf(z));
        }
        return linkedHashMap;
    }

    @InterfaceC4821oooOooO0(name = "sumOfInt")
    public static final int ooo0OoO(@InterfaceC1993ka Integer[] numArr) {
        C4897ooooo0.OooOOOo(numArr, "<this>");
        int iIntValue = 0;
        for (Integer num : numArr) {
            iIntValue += num.intValue();
        }
        return iIntValue;
    }

    @InterfaceC1993ka
    public static final <T, R, C extends Collection<? super R>> C ooo0o(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka C c, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(c, "destination");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), tArr[i]));
            i++;
            i2++;
        }
        return c;
    }

    @InterfaceC1993ka
    public static final Set<Short> ooo0oOO(@InterfaceC1993ka short[] sArr) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? (Set) oo0o00O(sArr, new LinkedHashSet(L0.OooOO0(sArr.length))) : C5375vq.OooO0o(Short.valueOf(sArr[0]));
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC1993ka
    public static final Iterable<C4615ooOo0Oo<Boolean>> ooo0oooO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        return new C4617ooOo0OoO(new C2600OooOoOO(zArr));
    }

    @InterfaceC4629ooOoO0
    public static final <T> T oooOO0(T[] tArr) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        return tArr[1];
    }

    @InterfaceC1993ka
    public static final Set<Boolean> oooOooO(@InterfaceC1993ka boolean[] zArr) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? (Set) oo0o00Oo(zArr, new LinkedHashSet(L0.OooOO0(zArr.length))) : C5375vq.OooO0o(Boolean.valueOf(zArr[0]));
        }
        return C5433wq.OooOO0O();
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <R extends Comparable<? super R>> Long ooooO000(@InterfaceC1993ka long[] jArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Long, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int iO0ooO0O = o0ooO0O(jArr);
        if (iO0ooO0O == 0) {
            return Long.valueOf(j);
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0O).iterator();
        while (it.hasNext()) {
            long j2 = jArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Long.valueOf(j2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                j = j2;
                rOooOoO = rOooOoO2;
            }
        }
        return Long.valueOf(j);
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final Double ooooO0O0(double[] dArr, InterfaceC4234oo0OO00<? super Double, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(dArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO00(dArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Double.valueOf(dArr[it.OooO0O0()])).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> boolean ooooO0oo(@InterfaceC1993ka boolean[] zArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Boolean, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(zArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (zArr.length == 0) {
            throw new NoSuchElementException();
        }
        boolean z = zArr[0];
        int iO0ooO0o0 = o0ooO0o0(zArr);
        if (iO0ooO0o0 == 0) {
            return z;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0o0).iterator();
        while (it.hasNext()) {
            boolean z2 = zArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Boolean.valueOf(z2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                z = z2;
                rOooOoO = rOooOoO2;
            }
        }
        return z;
    }

    @InterfaceC4821oooOooO0(name = "minByOrThrow")
    @InterfaceC5048qt(version = "1.7")
    public static final <R extends Comparable<? super R>> short ooooOOo0(@InterfaceC1993ka short[] sArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Short, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(sArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        short s = sArr[0];
        int iO0ooO0Oo = o0ooO0Oo(sArr);
        if (iO0ooO0Oo == 0) {
            return s;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s));
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0Oo).iterator();
        while (it.hasNext()) {
            short s2 = sArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(Short.valueOf(s2));
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                s = s2;
                rOooOoO = rOooOoO2;
            }
        }
        return s;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0568Fc
    @InterfaceC4629ooOoO0
    public static final double ooooOoOO(long[] jArr, InterfaceC4234oo0OO00<? super Long, Double> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(jArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (jArr.length == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[0])).doubleValue();
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, o0ooO0O(jArr)).iterator();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, interfaceC4234oo0OO00.OooOoO(Long.valueOf(jArr[it.OooO0O0()])).doubleValue());
        }
        return dDoubleValue;
    }

    @InterfaceC5048qt(version = "1.4")
    @InterfaceC0687Ja
    public static final <T, R extends Comparable<? super R>> T ooooOoOo(@InterfaceC1993ka T[] tArr, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, ? extends R> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(tArr, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int iO0ooO0OO = o0ooO0OO(tArr);
        if (iO0ooO0OO == 0) {
            return t;
        }
        R rOooOoO = interfaceC4234oo0OO00.OooOoO(t);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, iO0ooO0OO).iterator();
        while (it.hasNext()) {
            T t2 = tArr[it.OooO0O0()];
            R rOooOoO2 = interfaceC4234oo0OO00.OooOoO(t2);
            if (rOooOoO.compareTo(rOooOoO2) > 0) {
                t = t2;
                rOooOoO = rOooOoO2;
            }
        }
        return t;
    }

    @InterfaceC1993ka
    public static final <R, V> List<V> oooooOo(@InterfaceC1993ka float[] fArr, @InterfaceC1993ka Iterable<? extends R> iterable, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super R, ? extends V> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(fArr, "<this>");
        C4897ooooo0.OooOOOo(iterable, "other");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "transform");
        int length = fArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C3117o0oooo00.Ooooo00(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fArr[i]), r));
            i++;
        }
        return arrayList;
    }
}
