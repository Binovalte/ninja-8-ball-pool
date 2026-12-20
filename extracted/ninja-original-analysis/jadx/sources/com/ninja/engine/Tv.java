package com.ninja.engine;

import java.util.Iterator;
import java.util.List;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "StreamsKt")
public final class Tv {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,680:1\n31#2:681\n*E\n"})
    public static final class OooO00o<T> implements InterfaceC1367bq<T> {
        public final /* synthetic */ Stream OooO00o;

        public OooO00o(Stream stream) {
            this.OooO00o = stream;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            Iterator<T> it = this.OooO00o.iterator();
            C4897ooooo0.OooOOOO(it, "iterator(...)");
            return it;
        }
    }

    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,680:1\n39#2:681\n*E\n"})
    public static final class OooO0O0 implements InterfaceC1367bq<Integer> {
        public final /* synthetic */ IntStream OooO00o;

        public OooO0O0(IntStream intStream) {
            this.OooO00o = intStream;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Integer> iterator() {
            PrimitiveIterator.OfInt it = this.OooO00o.iterator();
            C4897ooooo0.OooOOOO(it, "iterator(...)");
            return it;
        }
    }

    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,680:1\n47#2:681\n*E\n"})
    public static final class OooO0OO implements InterfaceC1367bq<Long> {
        public final /* synthetic */ LongStream OooO00o;

        public OooO0OO(LongStream longStream) {
            this.OooO00o = longStream;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Long> iterator() {
            PrimitiveIterator.OfLong it = this.OooO00o.iterator();
            C4897ooooo0.OooOOOO(it, "iterator(...)");
            return it;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Tv$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Streams.kt\nkotlin/streams/jdk8/StreamsKt\n*L\n1#1,680:1\n55#2:681\n*E\n"})
    public static final class C1092OooO0Oo implements InterfaceC1367bq<Double> {
        public final /* synthetic */ DoubleStream OooO00o;

        public C1092OooO0Oo(DoubleStream doubleStream) {
            this.OooO00o = doubleStream;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<Double> iterator() {
            PrimitiveIterator.OfDouble it = this.OooO00o.iterator();
            C4897ooooo0.OooOOOO(it, "iterator(...)");
            return it;
        }
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final List<Integer> OooO(@InterfaceC1993ka IntStream intStream) {
        C4897ooooo0.OooOOOo(intStream, "<this>");
        int[] array = intStream.toArray();
        C4897ooooo0.OooOOOO(array, "toArray(...)");
        return C2602o0O000o0.OooOOo(array);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final InterfaceC1367bq<Double> OooO0O0(@InterfaceC1993ka DoubleStream doubleStream) {
        C4897ooooo0.OooOOOo(doubleStream, "<this>");
        return new C1092OooO0Oo(doubleStream);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final InterfaceC1367bq<Integer> OooO0OO(@InterfaceC1993ka IntStream intStream) {
        C4897ooooo0.OooOOOo(intStream, "<this>");
        return new OooO0O0(intStream);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final InterfaceC1367bq<Long> OooO0Oo(@InterfaceC1993ka LongStream longStream) {
        C4897ooooo0.OooOOOo(longStream, "<this>");
        return new OooO0OO(longStream);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> Stream<T> OooO0o(@InterfaceC1993ka final InterfaceC1367bq<? extends T> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Stream<T> stream = StreamSupport.stream(new Supplier() { // from class: com.ninja.engine.Rv
            @Override // java.util.function.Supplier
            public final Object get() {
                return Tv.OooO0oO(interfaceC1367bq);
            }
        }, 16, false);
        C4897ooooo0.OooOOOO(stream, "stream(...)");
        return stream;
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> InterfaceC1367bq<T> OooO0o0(@InterfaceC1993ka Stream<T> stream) {
        C4897ooooo0.OooOOOo(stream, "<this>");
        return new OooO00o(stream);
    }

    public static final Spliterator OooO0oO(InterfaceC1367bq interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "$this_asStream");
        return Spliterators.spliteratorUnknownSize(interfaceC1367bq.iterator(), 16);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final List<Double> OooO0oo(@InterfaceC1993ka DoubleStream doubleStream) {
        C4897ooooo0.OooOOOo(doubleStream, "<this>");
        double[] array = doubleStream.toArray();
        C4897ooooo0.OooOOOO(array, "toArray(...)");
        return C2602o0O000o0.OooOOOo(array);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final List<Long> OooOO0(@InterfaceC1993ka LongStream longStream) {
        C4897ooooo0.OooOOOo(longStream, "<this>");
        long[] array = longStream.toArray();
        C4897ooooo0.OooOOOO(array, "toArray(...)");
        return C2602o0O000o0.OooOOoo(array);
    }

    @InterfaceC5048qt(version = "1.2")
    @InterfaceC1993ka
    public static final <T> List<T> OooOO0O(@InterfaceC1993ka Stream<T> stream) {
        C4897ooooo0.OooOOOo(stream, "<this>");
        Object objCollect = stream.collect(Collectors.toList());
        C4897ooooo0.OooOOOO(objCollect, "collect(...)");
        return (List) objCollect;
    }
}
