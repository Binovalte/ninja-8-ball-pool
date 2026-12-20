.class public final Lcom/ninja/engine/CG;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Ljava/lang/String; = "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public static final OooO00o(Lcom/ninja/engine/zG;)Lcom/ninja/engine/oO0o0O0;
    .locals 4
    .param p0    # Lcom/ninja/engine/zG;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/ninja/engine/zG;->OooO0Oo(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/ninja/engine/oO0o0O0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_0
    new-instance v1, Lcom/ninja/engine/o0ooO0oO;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-static {v3, v2, v3}, Lcom/ninja/engine/Lw;->OooO0OO(Lcom/ninja/engine/oooO;ILjava/lang/Object;)Lcom/ninja/engine/oO00OO;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0o0()Lcom/ninja/engine/n0;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Lcom/ninja/engine/n0;->o0000o0O()Lcom/ninja/engine/n0;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-interface {v2, v3}, Lcom/ninja/engine/oO0OoO;->OoooOO0(Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-direct {v1, v2}, Lcom/ninja/engine/o0ooO0oO;-><init>(Lcom/ninja/engine/oO0OoO;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/zG;->OooO0o(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const-string v0, "setTagIfAbsent(\n        \u2026Main.immediate)\n        )"

    .line 45
    .line 46
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast p0, Lcom/ninja/engine/oO0o0O0;

    .line 50
    .line 51
    return-object p0
.end method
