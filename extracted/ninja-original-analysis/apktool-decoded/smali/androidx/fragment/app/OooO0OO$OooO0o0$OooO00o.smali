.class public Landroidx/fragment/app/OooO0OO$OooO0o0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/OooO0OO$OooO0o0;->onAnimationEnd(Landroid/view/animation/Animation;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Landroidx/fragment/app/OooO0OO$OooO0o0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0OO$OooO0o0;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0o0$OooO00o;->OooOOoo:Landroidx/fragment/app/OooO0OO$OooO0o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0o0$OooO00o;->OooOOoo:Landroidx/fragment/app/OooO0OO$OooO0o0;

    iget-object v1, v0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO0O0:Landroid/view/ViewGroup;

    iget-object v0, v0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO0OO:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0o0$OooO00o;->OooOOoo:Landroidx/fragment/app/OooO0OO$OooO0o0;

    iget-object v0, v0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO0Oo:Landroidx/fragment/app/OooO0OO$OooOO0O;

    invoke-virtual {v0}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    return-void
.end method
