.class public abstract Lcom/ninja/engine/OooOoO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0OoO$OooO0OO;


# annotations
.annotation build Lcom/ninja/engine/ooOOOooo;
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.3"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B::",
        "Lcom/ninja/engine/oO0OoO$OooO0O0;",
        "E::TB;>",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oO0OoO$OooO0OO<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            "TE;>;"
        }
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/oO0OoO$OooO0OO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oO0OoO$OooO0OO<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO$OooO0OO;Lcom/ninja/engine/oo0OO00;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO$OooO0OO<",
            "TB;>;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            "+TE;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "baseKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "safeCast"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/ninja/engine/OooOoO0;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 15
    .line 16
    instance-of p2, p1, Lcom/ninja/engine/OooOoO0;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    check-cast p1, Lcom/ninja/engine/OooOoO0;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/ninja/engine/OooOoO0;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0OO;

    .line 23
    .line 24
    :cond_0
    iput-object p1, p0, Lcom/ninja/engine/OooOoO0;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0OO;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/oO0OoO$OooO0OO;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO$OooO0OO<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eq p1, p0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/OooOoO0;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO0OO;

    .line 9
    .line 10
    if-ne v0, p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 16
    :goto_1
    return p1
.end method

.method public final OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oO0OoO$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            ")TE;"
        }
    .end annotation

    .line 1
    const-string v0, "element"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/OooOoO0;->OooOOoo:Lcom/ninja/engine/oo0OO00;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 13
    .line 14
    return-object p1
.end method
