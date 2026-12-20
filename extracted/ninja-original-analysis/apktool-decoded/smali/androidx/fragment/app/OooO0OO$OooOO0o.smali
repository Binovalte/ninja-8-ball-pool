.class public Landroidx/fragment/app/OooO0OO$OooOO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOO0o"
.end annotation


# instance fields
.field public final OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/o0o00oo0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooOO0O$OooO0o0;Lcom/ninja/engine/o0o00oo0;)V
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0:Lcom/ninja/engine/o0o00oo0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0:Lcom/ninja/engine/o0o00oo0;

    invoke-virtual {v0, v1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0Oo(Lcom/ninja/engine/o0o00oo0;)V

    return-void
.end method

.method public OooO0O0()Landroidx/fragment/app/OooOO0O$OooO0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;

    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/o0o00oo0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO0O0:Lcom/ninja/engine/o0o00oo0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()Z
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    iget-object v0, v0, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-static {v0}, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooO0o0(Landroid/view/View;)Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v0

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v1

    if-eq v0, v1, :cond_1

    sget-object v2, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    if-eq v0, v2, :cond_0

    if-eq v1, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method
