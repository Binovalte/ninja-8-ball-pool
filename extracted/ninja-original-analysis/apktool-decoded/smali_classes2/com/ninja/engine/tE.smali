.class public final Lcom/ninja/engine/tE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/O00O0O0;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/O00O0O0<",
        "TT;>;",
        "Ljava/io/Serializable;"
    }
.end annotation


# instance fields
.field public OooOOoo:Lcom/ninja/engine/oo0OO00o;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00o<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public OooOo00:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO00o;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "initializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/tE;->OooOOoo:Lcom/ninja/engine/oo0OO00o;

    .line 10
    .line 11
    sget-object p1, Lcom/ninja/engine/ED;->OooO00o:Lcom/ninja/engine/ED;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/tE;->OooOo00:Ljava/lang/Object;

    .line 14
    .line 15
    return-void
.end method

.method private final OooO0O0()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOo0oO;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/tE;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/ninja/engine/ooOo0oO;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public OooO00o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tE;->OooOo00:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/ED;->OooO00o:Lcom/ninja/engine/ED;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/tE;->OooOo00:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/ED;->OooO00o:Lcom/ninja/engine/ED;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/tE;->OooOOoo:Lcom/ninja/engine/oo0OO00o;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/ninja/engine/tE;->OooOo00:Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/ninja/engine/tE;->OooOOoo:Lcom/ninja/engine/oo0OO00o;

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/tE;->OooOo00:Ljava/lang/Object;

    .line 22
    .line 23
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/tE;->OooO00o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/tE;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, "Lazy value not initialized yet."

    .line 17
    .line 18
    :goto_0
    return-object v0
.end method
