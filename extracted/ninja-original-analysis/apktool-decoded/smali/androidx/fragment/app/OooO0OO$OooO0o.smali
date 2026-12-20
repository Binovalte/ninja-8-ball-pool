.class public Landroidx/fragment/app/OooO0OO$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0o00oo0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/OooO0OO;->OooOo0o(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/view/View;

.field public final synthetic OooO0O0:Landroid/view/ViewGroup;

.field public final synthetic OooO0OO:Landroidx/fragment/app/OooO0OO$OooOO0O;

.field public final synthetic OooO0Oo:Landroidx/fragment/app/OooOO0O$OooO0o0;

.field public final synthetic OooO0o0:Landroidx/fragment/app/OooO0OO;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0OO;Landroid/view/View;Landroid/view/ViewGroup;Landroidx/fragment/app/OooO0OO$OooOO0O;Landroidx/fragment/app/OooOO0O$OooO0o0;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO0o0:Landroidx/fragment/app/OooO0OO;

    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO00o:Landroid/view/View;

    iput-object p3, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO0O0:Landroid/view/ViewGroup;

    iput-object p4, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO0OO:Landroidx/fragment/app/OooO0OO$OooOO0O;

    iput-object p5, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO0Oo:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 2

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO0O0:Landroid/view/ViewGroup;

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO00o:Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO0OO:Landroidx/fragment/app/OooO0OO$OooOO0O;

    invoke-virtual {v0}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    const/4 v0, 0x2

    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Animation from operation "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooO0o;->OooO0Oo:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " has been cancelled."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    return-void
.end method
