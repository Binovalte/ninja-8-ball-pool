.class public final Lcom/ninja/engine/o00o0oo0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o00o0oo0$OooO00o;
    }
.end annotation


# instance fields
.field public OooO00o:Landroid/widget/TextView;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:Landroid/view/textclassifier/TextClassifier;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 0
    .param p1    # Landroid/widget/TextView;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/o00o0oo0;->OooO00o:Landroid/widget/TextView;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO00o()Landroid/view/textclassifier/TextClassifier;
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        api = 0x1a
    .end annotation

    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo0;->OooO0O0:Landroid/view/textclassifier/TextClassifier;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo0;->OooO00o:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/o00o0oo0$OooO00o;->OooO00o(Landroid/widget/TextView;)Landroid/view/textclassifier/TextClassifier;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    return-object v0
.end method

.method public OooO0O0(Landroid/view/textclassifier/TextClassifier;)V
    .locals 0
    .param p1    # Landroid/view/textclassifier/TextClassifier;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        api = 0x1a
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00o0oo0;->OooO0O0:Landroid/view/textclassifier/TextClassifier;

    .line 2
    .line 3
    return-void
.end method
