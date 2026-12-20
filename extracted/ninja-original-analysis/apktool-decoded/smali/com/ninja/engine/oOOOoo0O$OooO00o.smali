.class public Lcom/ninja/engine/oOOOoo0O$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0000o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOOOoo0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oOOOoo0O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOOoo0O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOOoo0O$OooO00o;->OooO00o:Lcom/ninja/engine/oOOOoo0O;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;Lcom/ninja/engine/o0000o$OooO00o;)Z
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0000o$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/oOOOoo0O$OooO00o;->OooO00o:Lcom/ninja/engine/oOOOoo0O;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oOOOoo0O;->OooOooO(Landroid/view/View;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/ninja/engine/oOOOoo0O$OooO00o;->OooO00o:Lcom/ninja/engine/oOOOoo0O;

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oOOOoo0O;->OooOOo(Landroid/view/View;)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    const/4 v0, 0x2

    .line 16
    if-eq p2, v0, :cond_0

    .line 17
    .line 18
    iget-object p2, p0, Lcom/ninja/engine/oOOOoo0O$OooO00o;->OooO00o:Lcom/ninja/engine/oOOOoo0O;

    .line 19
    .line 20
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oOOOoo0O;->OooO0o(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method
