.class public Landroidx/fragment/app/OooO0OO$OooO0OO;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/OooO0OO;->OooOo0o(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/view/ViewGroup;

.field public final synthetic OooO0O0:Landroid/view/View;

.field public final synthetic OooO0OO:Z

.field public final synthetic OooO0Oo:Landroidx/fragment/app/OooOO0O$OooO0o0;

.field public final synthetic OooO0o:Landroidx/fragment/app/OooO0OO;

.field public final synthetic OooO0o0:Landroidx/fragment/app/OooO0OO$OooOO0O;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0OO;Landroid/view/ViewGroup;Landroid/view/View;ZLandroidx/fragment/app/OooOO0O$OooO0o0;Landroidx/fragment/app/OooO0OO$OooOO0O;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0o:Landroidx/fragment/app/OooO0OO;

    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO00o:Landroid/view/ViewGroup;

    iput-object p3, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0O0:Landroid/view/View;

    iput-boolean p4, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0OO:Z

    iput-object p5, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0Oo:Landroidx/fragment/app/OooOO0O$OooO0o0;

    iput-object p6, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0o0:Landroidx/fragment/app/OooO0OO$OooOO0O;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO00o:Landroid/view/ViewGroup;

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0O0:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    iget-boolean p1, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0OO:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0Oo:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o0()Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;

    move-result-object p1

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0O0:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0OO;->OooO0OO(Landroid/view/View;)V

    :cond_0
    iget-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0o0:Landroidx/fragment/app/OooO0OO$OooOO0O;

    invoke-virtual {p1}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    const/4 p1, 0x2

    invoke-static {p1}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Animator from operation "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0OO;->OooO0Oo:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " has ended."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    return-void
.end method
