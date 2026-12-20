.class public Lcom/ninja/engine/e9$OooO0OO$OooO00o;
.super Lcom/ninja/engine/OoooOOo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/e9$OooO0OO;->OoooOO0(Landroid/view/View;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0Oo:I

.field public final synthetic OooO0o:Lcom/ninja/engine/e9$OooO0OO;

.field public final synthetic OooO0o0:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/e9$OooO0OO;IZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/e9$OooO0OO$OooO00o;->OooO0o:Lcom/ninja/engine/e9$OooO0OO;

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/e9$OooO0OO$OooO00o;->OooO0Oo:I

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/ninja/engine/e9$OooO0OO$OooO00o;->OooO0o0:Z

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/ninja/engine/OoooOOo;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 8
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/e9$OooO0OO$OooO00o;->OooO0o:Lcom/ninja/engine/e9$OooO0OO;

    .line 5
    .line 6
    iget v1, p0, Lcom/ninja/engine/e9$OooO0OO$OooO00o;->OooO0Oo:I

    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/e9$OooO0OO;->Oooo0O0(Lcom/ninja/engine/e9$OooO0OO;I)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    iget-boolean v6, p0, Lcom/ninja/engine/e9$OooO0OO$OooO00o;->OooO0o0:Z

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/view/View;->isSelected()Z

    .line 15
    .line 16
    .line 17
    move-result v7

    .line 18
    const/4 v3, 0x1

    .line 19
    const/4 v4, 0x1

    .line 20
    const/4 v5, 0x1

    .line 21
    invoke-static/range {v2 .. v7}, Lcom/ninja/engine/o0000OOO$OooO0oO;->OooOO0(IIIIZZ)Lcom/ninja/engine/o0000OOO$OooO0oO;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->o0000ooO(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
