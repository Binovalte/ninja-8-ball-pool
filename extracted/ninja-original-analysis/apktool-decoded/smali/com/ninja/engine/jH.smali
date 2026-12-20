.class public final Lcom/ninja/engine/jH;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/oooOooO0;
    name = "ViewTreeFullyDrawnReporterOwner"
.end annotation


# direct methods
.method public static final OooO00o(Landroid/view/View;)Lcom/ninja/engine/oo0O0ooo;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "get"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/jH$OooO00o;->OooOo00:Lcom/ninja/engine/jH$OooO00o;

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/ninja/engine/eq;->OooOOO(Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Lcom/ninja/engine/jH$OooO0O0;->OooOo00:Lcom/ninja/engine/jH$OooO0O0;

    .line 13
    .line 14
    invoke-static {p0, v0}, Lcom/ninja/engine/eq;->o000OoO(Lcom/ninja/engine/bq;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/bq;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lcom/ninja/engine/eq;->o000000o(Lcom/ninja/engine/bq;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/ninja/engine/oo0O0ooo;

    .line 23
    .line 24
    return-object p0
.end method

.method public static final OooO0O0(Landroid/view/View;Lcom/ninja/engine/oo0O0ooo;)V
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0O0ooo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooO0;
        name = "set"
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fullyDrawnReporterOwner"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget v0, Lcom/ninja/engine/aj$OooO00o;->OooO00o:I

    .line 12
    .line 13
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
