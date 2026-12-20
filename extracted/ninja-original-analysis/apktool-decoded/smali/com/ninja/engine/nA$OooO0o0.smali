.class public Lcom/ninja/engine/nA$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o00OoOO0$OooO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/nA;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o0"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/nA;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/nA;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/nA$OooO0o0;->OooO00o:Lcom/ninja/engine/nA;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(I)Z
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/nA$OooO0o0;->OooO00o:Lcom/ninja/engine/nA;

    .line 4
    .line 5
    iget-boolean v0, p1, Lcom/ninja/engine/nA;->OooOO0o:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/ninja/engine/oOO000;->OooO0o()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/ninja/engine/nA$OooO0o0;->OooO00o:Lcom/ninja/engine/nA;

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p1, Lcom/ninja/engine/nA;->OooOO0o:Z

    .line 18
    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public onCreatePanelView(I)Landroid/view/View;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Landroid/view/View;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/nA$OooO0o0;->OooO00o:Lcom/ninja/engine/nA;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/ninja/engine/nA;->OooO:Lcom/ninja/engine/oOO000;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/ninja/engine/oOO000;->OooO()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p1, v0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method
