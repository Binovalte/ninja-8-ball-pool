.class public final Lcom/ninja/engine/O0OoO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/xb;
    .locals 1
    .param p0    # Landroidx/lifecycle/LiveData;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "This extension method is not required when using Kotlin 1.4. You should remove \"import androidx.lifecycle.observe\""
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TT;>;",
            "Lcom/ninja/engine/O0O000O;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TT;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Lcom/ninja/engine/xb<",
            "TT;>;"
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
    const-string v0, "owner"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onChanged"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/ninja/engine/O0OoO0o$OooO00o;

    .line 17
    .line 18
    invoke-direct {v0, p2}, Lcom/ninja/engine/O0OoO0o$OooO00o;-><init>(Lcom/ninja/engine/oo0OO00;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1, v0}, Landroidx/lifecycle/LiveData;->OooOO0O(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/xb;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
