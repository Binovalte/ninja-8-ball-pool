.class public final Lcom/ninja/engine/OoooOOO;
.super Landroid/text/style/ClickableSpan;
.source "SourceFile"


# static fields
.field public static final OooO0Oo:Ljava/lang/String; = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation
.end field


# instance fields
.field public final OooO00o:I

.field public final OooO0O0:Lcom/ninja/engine/o0000OOO;

.field public final OooO0OO:I


# direct methods
.method public constructor <init>(ILcom/ninja/engine/o0000OOO;I)V
    .locals 0
    .param p2    # Lcom/ninja/engine/o0000OOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/OoooOOO;->OooO00o:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/OoooOOO;->OooO0O0:Lcom/ninja/engine/o0000OOO;

    .line 7
    .line 8
    iput p3, p0, Lcom/ninja/engine/OoooOOO;->OooO0OO:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance p1, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "ACCESSIBILITY_CLICKABLE_SPAN_ID"

    .line 7
    .line 8
    iget v1, p0, Lcom/ninja/engine/OoooOOO;->OooO00o:I

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/OoooOOO;->OooO0O0:Lcom/ninja/engine/o0000OOO;

    .line 14
    .line 15
    iget v1, p0, Lcom/ninja/engine/OoooOOO;->OooO0OO:I

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1}, Lcom/ninja/engine/o0000OOO;->o0000oO(ILandroid/os/Bundle;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method
