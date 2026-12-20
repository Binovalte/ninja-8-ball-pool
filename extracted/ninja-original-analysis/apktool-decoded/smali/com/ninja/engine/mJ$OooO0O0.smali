.class public final Lcom/ninja/engine/mJ$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/mJ;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/mJ$OooO0o;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/mJ$OooO0o0;

    invoke-direct {v0}, Lcom/ninja/engine/mJ$OooO0o0;-><init>()V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    goto :goto_1

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    new-instance v0, Lcom/ninja/engine/mJ$OooO0Oo;

    invoke-direct {v0}, Lcom/ninja/engine/mJ$OooO0Oo;-><init>()V

    goto :goto_0

    :cond_1
    new-instance v0, Lcom/ninja/engine/mJ$OooO0OO;

    invoke-direct {v0}, Lcom/ninja/engine/mJ$OooO0OO;-><init>()V

    goto :goto_0

    :goto_1
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/mJ;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/mJ$OooO0o0;

    invoke-direct {v0, p1}, Lcom/ninja/engine/mJ$OooO0o0;-><init>(Lcom/ninja/engine/mJ;)V

    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    goto :goto_1

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    new-instance v0, Lcom/ninja/engine/mJ$OooO0Oo;

    invoke-direct {v0, p1}, Lcom/ninja/engine/mJ$OooO0Oo;-><init>(Lcom/ninja/engine/mJ;)V

    goto :goto_0

    :cond_1
    new-instance v0, Lcom/ninja/engine/mJ$OooO0OO;

    invoke-direct {v0, p1}, Lcom/ninja/engine/mJ$OooO0OO;-><init>(Lcom/ninja/engine/mJ;)V

    goto :goto_0

    :goto_1
    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooO0o;->OooOO0(Lcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO00o()Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooO0o;->OooO0O0()Lcom/ninja/engine/mJ;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0O0(Lcom/ninja/engine/oOOO0;)Lcom/ninja/engine/mJ$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/oOOO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooO0o;->OooO0OO(Lcom/ninja/engine/oOOO0;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0OO(ILcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;
    .locals 1
    .param p2    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/mJ$OooO0o;->OooO0Oo(ILcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0Oo(ILcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;
    .locals 1
    .param p2    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/mJ$OooO0o;->OooO0o0(ILcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0o(Lcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooO0o;->OooO0oO(Lcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0o0(Lcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooO0o;->OooO0o(Lcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0oO(Lcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooO0o;->OooO0oo(Lcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0oo(Lcom/ninja/engine/ooOoOoOO;)Lcom/ninja/engine/mJ$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/mJ$OooO0o;->OooO(Lcom/ninja/engine/ooOoOoOO;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooOO0(IZ)Lcom/ninja/engine/mJ$OooO0O0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o:Lcom/ninja/engine/mJ$OooO0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/mJ$OooO0o;->OooOO0O(IZ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
