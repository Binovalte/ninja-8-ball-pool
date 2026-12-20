.class public Lcom/ninja/engine/JG$OooO0O0;
.super Lcom/ninja/engine/JG;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/JG;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooOO0:[F

.field public OooOO0O:Landroidx/constraintlayout/widget/OooO0O0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/JG;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v0, v0, [F

    .line 6
    .line 7
    iput-object v0, p0, Lcom/ninja/engine/JG$OooO0O0;->OooOO0:[F

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public OooO0o0(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/constraintlayout/widget/OooO0O0;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/ninja/engine/JG$OooO0O0;->OooOO0O:Landroidx/constraintlayout/widget/OooO0O0;

    .line 4
    .line 5
    return-void
.end method

.method public OooOOO0(Landroid/view/View;F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/JG$OooO0O0;->OooOO0:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oooooOo0;->OooO00o(F)F

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    aput p2, v0, v1

    .line 9
    .line 10
    iget-object p2, p0, Lcom/ninja/engine/JG$OooO0O0;->OooOO0O:Landroidx/constraintlayout/widget/OooO0O0;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/JG$OooO0O0;->OooOO0:[F

    .line 13
    .line 14
    invoke-static {p2, p1, v0}, Lcom/ninja/engine/oOo00O0O;->OooO0O0(Landroidx/constraintlayout/widget/OooO0O0;Landroid/view/View;[F)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
