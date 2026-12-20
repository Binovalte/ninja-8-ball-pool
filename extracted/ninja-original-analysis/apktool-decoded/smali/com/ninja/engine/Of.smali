.class public Lcom/ninja/engine/Of;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final OooO00o:Landroid/content/Context;

.field public final OooO0O0:I

.field public final OooO0OO:Landroid/content/Intent;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0Oo:I

.field public final OooO0o:Landroid/app/PendingIntent;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0o0:Landroid/os/Bundle;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0oO:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;Z)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Of;->OooO00o:Landroid/content/Context;

    iput p2, p0, Lcom/ninja/engine/Of;->OooO0O0:I

    iput-object p3, p0, Lcom/ninja/engine/Of;->OooO0OO:Landroid/content/Intent;

    iput p4, p0, Lcom/ninja/engine/Of;->OooO0Oo:I

    iput-object p5, p0, Lcom/ninja/engine/Of;->OooO0o0:Landroid/os/Bundle;

    iput-boolean p6, p0, Lcom/ninja/engine/Of;->OooO0oO:Z

    invoke-virtual {p0}, Lcom/ninja/engine/Of;->OooO00o()Landroid/app/PendingIntent;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/Of;->OooO0o:Landroid/app/PendingIntent;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILandroid/content/Intent;IZ)V
    .locals 7
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/content/Intent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p3

    move v4, p4

    move v6, p5

    .line 2
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/Of;-><init>(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;Z)V

    return-void
.end method


# virtual methods
.method public final OooO00o()Landroid/app/PendingIntent;
    .locals 6
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v4, p0, Lcom/ninja/engine/Of;->OooO0o0:Landroid/os/Bundle;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/Of;->OooO00o:Landroid/content/Context;

    .line 4
    .line 5
    iget v1, p0, Lcom/ninja/engine/Of;->OooO0O0:I

    .line 6
    .line 7
    iget-object v2, p0, Lcom/ninja/engine/Of;->OooO0OO:Landroid/content/Intent;

    .line 8
    .line 9
    iget v3, p0, Lcom/ninja/engine/Of;->OooO0Oo:I

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    iget-boolean v4, p0, Lcom/ninja/engine/Of;->OooO0oO:Z

    .line 14
    .line 15
    invoke-static {v0, v1, v2, v3, v4}, Lcom/ninja/engine/Pf;->OooO0o0(Landroid/content/Context;ILandroid/content/Intent;IZ)Landroid/app/PendingIntent;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-boolean v5, p0, Lcom/ninja/engine/Of;->OooO0oO:Z

    .line 21
    .line 22
    invoke-static/range {v0 .. v5}, Lcom/ninja/engine/Pf;->OooO0Oo(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;Z)Landroid/app/PendingIntent;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method public OooO0O0()Landroid/content/Context;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Of;->OooO00o:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Of;->OooO0Oo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()Landroid/content/Intent;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Of;->OooO0OO:Landroid/content/Intent;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Landroid/app/PendingIntent;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Of;->OooO0o:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()Landroid/os/Bundle;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Of;->OooO0o0:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Of;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/Of;->OooO0oO:Z

    .line 2
    .line 3
    return v0
.end method
