.class public Landroidx/fragment/app/OooO0OO$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/OooO0OO;->OooOo0o(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;

.field public final synthetic OooO0O0:Landroid/view/ViewGroup;

.field public final synthetic OooO0OO:Landroid/view/View;

.field public final synthetic OooO0Oo:Landroidx/fragment/app/OooO0OO$OooOO0O;

.field public final synthetic OooO0o0:Landroidx/fragment/app/OooO0OO;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0OO;Landroidx/fragment/app/OooOO0O$OooO0o0;Landroid/view/ViewGroup;Landroid/view/View;Landroidx/fragment/app/OooO0OO$OooOO0O;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO0o0:Landroidx/fragment/app/OooO0OO;

    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;

    iput-object p3, p0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO0O0:Landroid/view/ViewGroup;

    iput-object p4, p0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO0OO:Landroid/view/View;

    iput-object p5, p0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO0Oo:Landroidx/fragment/app/OooO0OO$OooOO0O;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 1

    iget-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO0O0:Landroid/view/ViewGroup;

    new-instance v0, Landroidx/fragment/app/OooO0OO$OooO0o0$OooO00o;

    invoke-direct {v0, p0}, Landroidx/fragment/app/OooO0OO$OooO0o0$OooO00o;-><init>(Landroidx/fragment/app/OooO0OO$OooO0o0;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    const/4 p1, 0x2

    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Animation from operation "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " has ended."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    return-void
.end method

.method public onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 0

    return-void
.end method

.method public onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 1

    const/4 p1, 0x2

    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Animation from operation "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0o0;->OooO00o:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " has reached onAnimationStart."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    return-void
.end method
