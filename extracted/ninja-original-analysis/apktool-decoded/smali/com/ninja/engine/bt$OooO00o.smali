.class public Lcom/ninja/engine/bt$OooO00o;
.super Lcom/ninja/engine/at;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/bt;->OooOOo0(Lcom/ninja/engine/ur;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/bt;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/bt;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/bt$OooO00o;->OooO00o:Lcom/ninja/engine/bt;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/at;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;I)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x5

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/bt$OooO00o;->OooO00o:Lcom/ninja/engine/bt;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/bt;->cancel()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public OooO0O0(Landroid/view/View;F)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method
