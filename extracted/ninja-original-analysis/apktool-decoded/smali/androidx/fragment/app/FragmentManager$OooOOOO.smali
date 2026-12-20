.class public Landroidx/fragment/app/FragmentManager$OooOOOO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0O0O0O;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/FragmentManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOOO"
.end annotation


# instance fields
.field public final OooO00o:Landroidx/lifecycle/OooO0oo;

.field public final OooO0O0:Lcom/ninja/engine/oo0O0O0O;

.field public final OooO0OO:Landroidx/lifecycle/OooOO0O;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/oo0O0O0O;Landroidx/lifecycle/OooOO0O;)V
    .locals 0
    .param p1    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0O0O0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroidx/lifecycle/OooOO0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/FragmentManager$OooOOOO;->OooO00o:Landroidx/lifecycle/OooO0oo;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/FragmentManager$OooOOOO;->OooO0O0:Lcom/ninja/engine/oo0O0O0O;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/fragment/app/FragmentManager$OooOOOO;->OooO0OO:Landroidx/lifecycle/OooOO0O;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager$OooOOOO;->OooO0O0:Lcom/ninja/engine/oo0O0O0O;

    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/oo0O0O0O;->OooO00o(Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method

.method public OooO0O0(Landroidx/lifecycle/OooO0oo$OooO0O0;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager$OooOOOO;->OooO00o:Landroidx/lifecycle/OooO0oo;

    invoke-virtual {v0}, Landroidx/lifecycle/OooO0oo;->OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooO0Oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)Z

    move-result p1

    return p1
.end method

.method public OooO0OO()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/FragmentManager$OooOOOO;->OooO00o:Landroidx/lifecycle/OooO0oo;

    iget-object v1, p0, Landroidx/fragment/app/FragmentManager$OooOOOO;->OooO0OO:Landroidx/lifecycle/OooOO0O;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooO0oo;->OooO0Oo(Lcom/ninja/engine/o0o0000O;)V

    return-void
.end method
