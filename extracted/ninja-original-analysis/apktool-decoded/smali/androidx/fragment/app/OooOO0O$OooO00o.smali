.class public Landroidx/fragment/app/OooOO0O$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/OooOO0O;->OooO00o(Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;Landroidx/fragment/app/OooO0oo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0Oo;

.field public final synthetic OooOo00:Landroidx/fragment/app/OooOO0O;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooOO0O;Landroidx/fragment/app/OooOO0O$OooO0Oo;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/OooOO0O$OooO00o;->OooOo00:Landroidx/fragment/app/OooOO0O;

    iput-object p2, p0, Landroidx/fragment/app/OooOO0O$OooO00o;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0Oo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO00o;->OooOo00:Landroidx/fragment/app/OooOO0O;

    iget-object v0, v0, Landroidx/fragment/app/OooOO0O;->OooO0O0:Ljava/util/ArrayList;

    iget-object v1, p0, Landroidx/fragment/app/OooOO0O$OooO00o;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0Oo;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/fragment/app/OooOO0O$OooO00o;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0Oo;

    invoke-virtual {v0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object v0

    iget-object v1, p0, Landroidx/fragment/app/OooOO0O$OooO00o;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0Oo;

    invoke-virtual {v1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v1

    iget-object v1, v1, Landroidx/fragment/app/Fragment;->OoooOoo:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooO0OO(Landroid/view/View;)V

    :cond_0
    return-void
.end method
