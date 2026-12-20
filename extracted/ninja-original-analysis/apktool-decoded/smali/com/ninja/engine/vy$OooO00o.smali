.class public Lcom/ninja/engine/vy$OooO00o;
.super Lcom/ninja/engine/ry;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/vy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/vy;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/vy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/vy$OooO00o;->OooO00o:Lcom/ninja/engine/vy;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/ry;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/vy$OooO00o;->OooO00o:Lcom/ninja/engine/vy;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lcom/ninja/engine/vy;->OooO00o(Lcom/ninja/engine/vy;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/ninja/engine/vy$OooO00o;->OooO00o:Lcom/ninja/engine/vy;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/ninja/engine/vy;->OooO0O0(Lcom/ninja/engine/vy;)Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/ninja/engine/vy$OooO0O0;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lcom/ninja/engine/vy$OooO0O0;->OooO00o()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public OooO0O0(Landroid/graphics/Typeface;Z)V
    .locals 0
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/vy$OooO00o;->OooO00o:Lcom/ninja/engine/vy;

    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    invoke-static {p1, p2}, Lcom/ninja/engine/vy;->OooO00o(Lcom/ninja/engine/vy;Z)Z

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/vy$OooO00o;->OooO00o:Lcom/ninja/engine/vy;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/ninja/engine/vy;->OooO0O0(Lcom/ninja/engine/vy;)Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/ninja/engine/vy$OooO0O0;

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-interface {p1}, Lcom/ninja/engine/vy$OooO0O0;->OooO00o()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method
