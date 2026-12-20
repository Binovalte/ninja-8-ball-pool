.class public Lcom/ninja/engine/VA$OooO0O0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/VA;->OooOOo0(Landroid/animation/Animator;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/VA;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/VA;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/VA$OooO0O0;->OooO00o:Lcom/ninja/engine/VA;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VA$OooO0O0;->OooO00o:Lcom/ninja/engine/VA;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/VA;->OooOooo()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
