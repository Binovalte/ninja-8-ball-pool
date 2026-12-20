.class public final synthetic Lcom/ninja/engine/DG;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOo0O$OooO0O0;->OooO00o:Landroidx/lifecycle/OooOo0O$OooO0O0$OooO00o;

    return-void
.end method

.method public static OooO00o(Landroidx/lifecycle/OooOo0O$OooO0O0;Ljava/lang/Class;)Lcom/ninja/engine/zG;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string p0, "modelClass"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    const-string p1, "Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method."

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public static OooO0O0(Landroidx/lifecycle/OooOo0O$OooO0O0;Ljava/lang/Class;Lcom/ninja/engine/oO0o0o0;)Lcom/ninja/engine/zG;
    .locals 1
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0o0o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "extras"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Landroidx/lifecycle/OooOo0O$OooO0O0;->OooO00o(Ljava/lang/Class;)Lcom/ninja/engine/zG;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static varargs OooO0OO([Lcom/ninja/engine/BG;)Landroidx/lifecycle/OooOo0O$OooO0O0;
    .locals 1
    .param p0    # [Lcom/ninja/engine/BG;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/BG<",
            "*>;)",
            "Landroidx/lifecycle/OooOo0O$OooO0O0;"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/lifecycle/OooOo0O$OooO0O0;->OooO00o:Landroidx/lifecycle/OooOo0O$OooO0O0$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroidx/lifecycle/OooOo0O$OooO0O0$OooO00o;->OooO00o([Lcom/ninja/engine/BG;)Landroidx/lifecycle/OooOo0O$OooO0O0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
