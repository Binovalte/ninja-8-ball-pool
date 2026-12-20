.class public Landroidx/fragment/app/OooO0OO$OooOO0O;
.super Landroidx/fragment/app/OooO0OO$OooOO0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOO0O"
.end annotation


# instance fields
.field public OooO0OO:Z

.field public OooO0Oo:Z

.field public OooO0o0:Landroidx/fragment/app/OooO0Oo$OooO00o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooOO0O$OooO0o0;Lcom/ninja/engine/o0o00oo0;Z)V
    .locals 0
    .param p1    # Landroidx/fragment/app/OooOO0O$OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0o00oo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/fragment/app/OooO0OO$OooOO0o;-><init>(Landroidx/fragment/app/OooOO0O$OooO0o0;Lcom/ninja/engine/o0o00oo0;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Landroidx/fragment/app/OooO0OO$OooOO0O;->OooO0Oo:Z

    .line 6
    .line 7
    iput-boolean p3, p0, Landroidx/fragment/app/OooO0OO$OooOO0O;->OooO0OO:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public OooO0o0(Landroid/content/Context;)Landroidx/fragment/app/OooO0Oo$OooO00o;
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/fragment/app/OooO0OO$OooOO0O;->OooO0Oo:Z

    if-eqz v0, :cond_0

    iget-object p1, p0, Landroidx/fragment/app/OooO0OO$OooOO0O;->OooO0o0:Landroidx/fragment/app/OooO0Oo$OooO00o;

    return-object p1

    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v1

    sget-object v2, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    const/4 v3, 0x1

    if-ne v1, v2, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    iget-boolean v2, p0, Landroidx/fragment/app/OooO0OO$OooOO0O;->OooO0OO:Z

    invoke-static {p1, v0, v1, v2}, Landroidx/fragment/app/OooO0Oo;->OooO0O0(Landroid/content/Context;Landroidx/fragment/app/Fragment;ZZ)Landroidx/fragment/app/OooO0Oo$OooO00o;

    move-result-object p1

    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooOO0O;->OooO0o0:Landroidx/fragment/app/OooO0Oo$OooO00o;

    iput-boolean v3, p0, Landroidx/fragment/app/OooO0OO$OooOO0O;->OooO0Oo:Z

    return-object p1
.end method
