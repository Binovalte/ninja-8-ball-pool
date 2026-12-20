.class public Lcom/ninja/engine/VA$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/VA;->o00000(Landroid/animation/Animator;Lcom/ninja/engine/o00ooo0o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o00ooo0o;

.field public final synthetic OooO0O0:Lcom/ninja/engine/VA;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/VA;Lcom/ninja/engine/o00ooo0o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/VA$OooO00o;->OooO0O0:Lcom/ninja/engine/VA;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/VA$OooO00o;->OooO00o:Lcom/ninja/engine/o00ooo0o;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VA$OooO00o;->OooO00o:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00ooo0o;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/VA$OooO00o;->OooO0O0:Lcom/ninja/engine/VA;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/ninja/engine/VA;->Oooo:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VA$OooO00o;->OooO0O0:Lcom/ninja/engine/VA;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/VA;->Oooo:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method
