.class public Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0O0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/LI$OooO0OO$OooO00o;->onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/LI;

.field public final synthetic OooO0O0:Landroid/view/View;

.field public final synthetic OooO0OO:Lcom/ninja/engine/LI$OooO0OO$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/LI$OooO0OO$OooO00o;Lcom/ninja/engine/LI;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0O0;->OooO0OO:Lcom/ninja/engine/LI$OooO0OO$OooO00o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0O0;->OooO00o:Lcom/ninja/engine/LI;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0O0;->OooO0O0:Landroid/view/View;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0O0;->OooO00o:Lcom/ninja/engine/LI;

    .line 2
    .line 3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/ninja/engine/LI;->OooO(F)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0O0;->OooO0O0:Landroid/view/View;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO0O0;->OooO00o:Lcom/ninja/engine/LI;

    .line 11
    .line 12
    invoke-static {p1, v0}, Lcom/ninja/engine/LI$OooO0OO;->OooOOO0(Landroid/view/View;Lcom/ninja/engine/LI;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
