.class public final synthetic Lcom/ninja/engine/eo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/savedstate/OooO00o$OooO0OO;


# instance fields
.field public final synthetic OooO00o:Landroidx/lifecycle/OooOOo;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/OooOOo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/eo;->OooO00o:Landroidx/lifecycle/OooOOo;

    return-void
.end method


# virtual methods
.method public final OooO00o()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/eo;->OooO00o:Landroidx/lifecycle/OooOOo;

    invoke-static {v0}, Landroidx/lifecycle/OooOOo;->OooO00o(Landroidx/lifecycle/OooOOo;)Landroid/os/Bundle;

    move-result-object v0

    return-object v0
.end method
