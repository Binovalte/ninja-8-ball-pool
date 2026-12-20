.class public final Lcom/ninja/engine/tr;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/sr$OooO00o;JJ)Lcom/ninja/engine/sr;
    .locals 0
    .param p0    # Lcom/ninja/engine/sr$OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance p0, Lcom/ninja/engine/av;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/ninja/engine/oOOo00o0;->Oooo0o(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    invoke-static {p3, p4}, Lcom/ninja/engine/oOOo00o0;->Oooo0o(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide p3

    .line 11
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ninja/engine/av;-><init>(JJ)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/sr$OooO00o;JJILjava/lang/Object;)Lcom/ninja/engine/sr;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/oOOo00o0;->OooOo00:Lcom/ninja/engine/oOOo00o0$OooO00o;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/oOOo00o0$OooO00o;->OoooOOO()J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    :cond_0
    and-int/lit8 p5, p5, 0x2

    .line 12
    .line 13
    if-eqz p5, :cond_1

    .line 14
    .line 15
    sget-object p3, Lcom/ninja/engine/oOOo00o0;->OooOo00:Lcom/ninja/engine/oOOo00o0$OooO00o;

    .line 16
    .line 17
    invoke-virtual {p3}, Lcom/ninja/engine/oOOo00o0$OooO00o;->OooOOo0()J

    .line 18
    .line 19
    .line 20
    move-result-wide p3

    .line 21
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/ninja/engine/tr;->OooO00o(Lcom/ninja/engine/sr$OooO00o;JJ)Lcom/ninja/engine/sr;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
