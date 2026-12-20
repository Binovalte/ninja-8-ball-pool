.class public final Lcom/ninja/engine/Ib;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/O0O000O;ZLcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/Gb;
    .locals 1
    .param p0    # Landroidx/activity/OnBackPressedDispatcher;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/activity/OnBackPressedDispatcher;",
            "Lcom/ninja/engine/O0O000O;",
            "Z",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/Gb;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Lcom/ninja/engine/Gb;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onBackPressed"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/Ib$OooO00o;

    .line 12
    .line 13
    invoke-direct {v0, p2, p3}, Lcom/ninja/engine/Ib$OooO00o;-><init>(ZLcom/ninja/engine/oo0OO00;)V

    .line 14
    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0}, Landroidx/activity/OnBackPressedDispatcher;->OooO0oo(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/Gb;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/activity/OnBackPressedDispatcher;->OooO(Lcom/ninja/engine/Gb;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-object v0
.end method

.method public static synthetic OooO0O0(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/O0O000O;ZLcom/ninja/engine/oo0OO00;ILjava/lang/Object;)Lcom/ninja/engine/Gb;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/Ib;->OooO00o(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/O0O000O;ZLcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/Gb;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
