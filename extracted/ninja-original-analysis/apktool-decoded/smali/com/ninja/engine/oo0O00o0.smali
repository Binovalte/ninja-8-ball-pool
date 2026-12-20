.class public final synthetic Lcom/ninja/engine/oo0O00o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/savedstate/OooO00o$OooO0OO;


# instance fields
.field public final synthetic OooO00o:Landroidx/fragment/app/FragmentManager;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/FragmentManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oo0O00o0;->OooO00o:Landroidx/fragment/app/FragmentManager;

    return-void
.end method


# virtual methods
.method public final OooO00o()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0O00o0;->OooO00o:Landroidx/fragment/app/FragmentManager;

    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->OooO0o(Landroidx/fragment/app/FragmentManager;)Landroid/os/Bundle;

    move-result-object v0

    return-object v0
.end method
