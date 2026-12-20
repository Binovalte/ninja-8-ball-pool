.class public final Lcom/ninja/engine/o0OO0o0o$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Zz$OooO0Oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0OO0o0o;->setEntries(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0OO0o0o;

.field public final synthetic OooO0O0:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OO0o0o;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0OO0o0o$OooO0Oo;->OooO00o:Lcom/ninja/engine/o0OO0o0o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/o0OO0o0o$OooO0Oo;->OooO0O0:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/Zz;Landroid/view/View;I)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Zz;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "toggleSwitchButton"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget p1, Lcom/ninja/engine/dk$OooO0oO;->o0000O0O:I

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    check-cast p1, Landroid/widget/TextView;

    .line 20
    .line 21
    iget-object p2, p0, Lcom/ninja/engine/o0OO0o0o$OooO0Oo;->OooO0O0:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Ljava/lang/CharSequence;

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    iget-object p2, p0, Lcom/ninja/engine/o0OO0o0o$OooO0Oo;->OooO00o:Lcom/ninja/engine/o0OO0o0o;

    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/ninja/engine/o0OO0o0o;->getTextSize()F

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    const/4 p3, 0x0

    .line 39
    invoke-virtual {p1, p3, p2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    new-instance p1, Lcom/ninja/engine/WB;

    .line 44
    .line 45
    const-string p2, "null cannot be cast to non-null type android.widget.TextView"

    .line 46
    .line 47
    invoke-direct {p1, p2}, Lcom/ninja/engine/WB;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method
