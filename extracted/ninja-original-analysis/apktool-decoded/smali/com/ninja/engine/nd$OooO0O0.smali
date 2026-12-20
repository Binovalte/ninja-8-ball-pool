.class public Lcom/ninja/engine/nd$OooO0O0;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/nd;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/ninja/engine/nd;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/nd;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/ninja/engine/nd$OooO0O0;->OooO00o:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/nd;Lcom/ninja/engine/nd$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/nd$OooO0O0;-><init>(Lcom/ninja/engine/nd;)V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/nd$OooO0O0;->OooO00o:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_3

    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/nd$OooO0O0;->OooO00o:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/ninja/engine/nd;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooO0oo(Lcom/ninja/engine/nd;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x5

    .line 25
    if-ge v0, v1, :cond_0

    .line 26
    .line 27
    invoke-static {p1, v1}, Lcom/ninja/engine/nd;->OooO(Lcom/ninja/engine/nd;I)I

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooOO0(Lcom/ninja/engine/nd;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-ge v0, v1, :cond_1

    .line 35
    .line 36
    invoke-static {p1, v1}, Lcom/ninja/engine/nd;->OooOO0O(Lcom/ninja/engine/nd;I)I

    .line 37
    .line 38
    .line 39
    :cond_1
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooOO0o(Lcom/ninja/engine/nd;)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/16 v1, 0x14

    .line 44
    .line 45
    if-ge v0, v1, :cond_2

    .line 46
    .line 47
    invoke-static {p1, v1}, Lcom/ninja/engine/nd;->OooOOO0(Lcom/ninja/engine/nd;I)I

    .line 48
    .line 49
    .line 50
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooOOO(Lcom/ninja/engine/nd;)Landroid/graphics/Paint;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooOO0o(Lcom/ninja/engine/nd;)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    int-to-float v1, v1

    .line 59
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooO0oo(Lcom/ninja/engine/nd;)I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    int-to-float v2, v2

    .line 64
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooOO0(Lcom/ninja/engine/nd;)I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    int-to-float v3, v3

    .line 69
    invoke-static {p1}, Lcom/ninja/engine/nd;->OooO0o0(Lcom/ninja/engine/nd;)I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method
