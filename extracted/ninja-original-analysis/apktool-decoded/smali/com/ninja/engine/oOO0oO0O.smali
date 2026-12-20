.class public Lcom/ninja/engine/oOO0oO0O;
.super Lcom/ninja/engine/oOO0O0o0;
.source "SourceFile"


# instance fields
.field public OooOOO0:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/EI;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oOO0O0o0;-><init>(Lcom/ninja/engine/EI;)V

    .line 2
    .line 3
    .line 4
    instance-of p1, p1, Lcom/ninja/engine/ooOO00O0;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    sget-object p1, Lcom/ninja/engine/oOO0O0o0$OooO00o;->OooOo00:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 9
    .line 10
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/oOO0O0o0;->OooO0o0:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    sget-object p1, Lcom/ninja/engine/oOO0O0o0$OooO00o;->OooOo0:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :goto_1
    return-void
.end method


# virtual methods
.method public OooO0o0(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 8
    .line 9
    iput p1, p0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/ninja/engine/oOO0O0OO;

    .line 28
    .line 29
    invoke-interface {v0, v0}, Lcom/ninja/engine/oOO0O0OO;->OooO00o(Lcom/ninja/engine/oOO0O0OO;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method
