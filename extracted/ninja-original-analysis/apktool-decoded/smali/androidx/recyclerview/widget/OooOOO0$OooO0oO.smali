.class public Landroidx/recyclerview/widget/OooOOO0$OooO0oO;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0oO"
.end annotation


# instance fields
.field public OooO00o:Z

.field public final synthetic OooO0O0:Landroidx/recyclerview/widget/OooOOO0;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOOO0;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOOO0;

    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO00o:Z

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO00o:Z

    return-void
.end method

.method public onDown(Landroid/view/MotionEvent;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public onLongPress(Landroid/view/MotionEvent;)V
    .locals 3

    iget-boolean v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO00o:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOOO0;

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooOOO0;->OooOo00(Landroid/view/MotionEvent;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOOO0;

    iget-object v1, v1, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->o0Oo0oo(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOOO0;

    iget-object v2, v1, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    iget-object v1, v1, Landroidx/recyclerview/widget/OooOOO0;->OooOOo:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v2, v1, v0}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOOOo(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)Z

    move-result v1

    if-nez v1, :cond_1

    return-void

    :cond_1
    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v1

    iget-object v2, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOOO0;

    iget v2, v2, Landroidx/recyclerview/widget/OooOOO0;->OooOO0o:I

    if-ne v1, v2, :cond_2

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    move-result v2

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    move-result p1

    iget-object v1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOOO0;

    iput v2, v1, Landroidx/recyclerview/widget/OooOOO0;->OooO0Oo:F

    iput p1, v1, Landroidx/recyclerview/widget/OooOOO0;->OooO0o0:F

    const/4 p1, 0x0

    iput p1, v1, Landroidx/recyclerview/widget/OooOOO0;->OooO:F

    iput p1, v1, Landroidx/recyclerview/widget/OooOOO0;->OooO0oo:F

    iget-object p1, v1, Landroidx/recyclerview/widget/OooOOO0;->OooOOO0:Landroidx/recyclerview/widget/OooOOO0$OooO0o;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0o;->OooOo00()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oO;->OooO0O0:Landroidx/recyclerview/widget/OooOOO0;

    const/4 v1, 0x2

    invoke-virtual {p1, v0, v1}, Landroidx/recyclerview/widget/OooOOO0;->Oooo000(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;I)V

    :cond_2
    return-void
.end method
