.class public final Lcom/ninja/engine/oOOo0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nDurationConversions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,33:1\n731#2,2:34\n*S KotlinDebug\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n*L\n33#1:34,2\n*E\n"
    }
.end annotation

.annotation build Lcom/ninja/engine/oooOooO0;
    name = "DurationConversionsJDK8Kt"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDurationConversions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n+ 2 Duration.kt\nkotlin/time/Duration\n*L\n1#1,33:1\n731#2,2:34\n*S KotlinDebug\n*F\n+ 1 DurationConversions.kt\nkotlin/time/jdk8/DurationConversionsJDK8Kt\n*L\n33#1:34,2\n*E\n"
.end annotation


# direct methods
.method public static final OooO00o(J)Ljava/time/Duration;
    .locals 2
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOoOoO0;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.6"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oOOo00o0;->Oooo(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/oOOo00o0;->OoooO(J)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    int-to-long p0, p0

    .line 10
    invoke-static {v0, v1, p0, p1}, Lcom/ninja/engine/oOOo00oo;->OooO00o(JJ)Ljava/time/Duration;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string p1, "toComponents-impl(...)"

    .line 15
    .line 16
    invoke-static {p0, p1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public static final OooO0O0(Ljava/time/Duration;)J
    .locals 4
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/oOoOoO0;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.6"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/oOOo00o;->OooO00o(Ljava/time/Duration;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    sget-object v2, Lcom/ninja/engine/oOOo0O0O;->OooOo0o:Lcom/ninja/engine/oOOo0O0O;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/oOOo0O0;->o00Oo0(JLcom/ninja/engine/oOOo0O0O;)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-static {p0}, Lcom/ninja/engine/oOOo00oO;->OooO00o(Ljava/time/Duration;)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    sget-object v2, Lcom/ninja/engine/oOOo0O0O;->OooOo00:Lcom/ninja/engine/oOOo0O0O;

    .line 21
    .line 22
    invoke-static {p0, v2}, Lcom/ninja/engine/oOOo0O0;->o00O0O(ILcom/ninja/engine/oOOo0O0O;)J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/oOOo00o0;->Oooooo(JJ)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    return-wide v0
.end method
