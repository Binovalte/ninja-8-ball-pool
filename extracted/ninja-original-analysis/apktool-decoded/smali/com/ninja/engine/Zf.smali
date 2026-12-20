.class public final Lcom/ninja/engine/Zf;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;)Lcom/ninja/engine/Yf;
    .locals 1
    .param p0    # Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "mediaType"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/Yf$OooO00o;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/ninja/engine/Yf$OooO00o;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lcom/ninja/engine/Yf$OooO00o;->OooO0O0(Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;)Lcom/ninja/engine/Yf$OooO00o;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/ninja/engine/Yf$OooO00o;->OooO00o()Lcom/ninja/engine/Yf;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;ILjava/lang/Object;)Lcom/ninja/engine/Yf;
    .locals 0

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/ninja/engine/o000Oooo$OooOO0$OooO0O0;->OooO00o:Lcom/ninja/engine/o000Oooo$OooOO0$OooO0O0;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/Zf;->OooO00o(Lcom/ninja/engine/o000Oooo$OooOO0$OooO0o;)Lcom/ninja/engine/Yf;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
