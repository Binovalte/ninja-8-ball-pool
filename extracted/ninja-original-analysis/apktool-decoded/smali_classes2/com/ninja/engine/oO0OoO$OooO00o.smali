.class public final Lcom/ninja/engine/oO0OoO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0OoO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# direct methods
.method public static OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object v0, Lcom/ninja/engine/oO0OoO$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO00o$OooO00o;

    .line 12
    .line 13
    invoke-interface {p1, p0, v0}, Lcom/ninja/engine/oO0OoO;->OooOO0o(Ljava/lang/Object;Lcom/ninja/engine/oo0OO0oo;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/ninja/engine/oO0OoO;

    .line 18
    .line 19
    :goto_0
    return-object p0
.end method
