.class public final Lcom/ninja/engine/vh;
.super Lcom/ninja/engine/ooOOoOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/ooOOoOO0<",
        "TZ;>;"
    }
.end annotation


# static fields
.field public static final OooOo:Landroid/os/Handler;

.field public static final OooOo0o:I = 0x1


# instance fields
.field public final OooOo0O:Lcom/ninja/engine/Sl;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lcom/ninja/engine/vh$OooO00o;

    .line 8
    .line 9
    invoke-direct {v2}, Lcom/ninja/engine/vh$OooO00o;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/ninja/engine/vh;->OooOo:Landroid/os/Handler;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/Sl;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3}, Lcom/ninja/engine/ooOOoOO0;-><init>(II)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/vh;->OooOo0O:Lcom/ninja/engine/Sl;

    .line 5
    .line 6
    return-void
.end method

.method public static OooO0OO(Lcom/ninja/engine/Sl;II)Lcom/ninja/engine/vh;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/Sl;",
            "II)",
            "Lcom/ninja/engine/vh<",
            "TZ;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/vh;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/vh;-><init>(Lcom/ninja/engine/Sl;II)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/vh;->OooOo0O:Lcom/ninja/engine/Sl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/Sl;->OooOoo(Lcom/ninja/engine/Nx;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0O(Ljava/lang/Object;Lcom/ninja/engine/hB;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/hB;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TZ;",
            "Lcom/ninja/engine/hB<",
            "-TZ;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooOOoOO0;->OooOOoo()Lcom/ninja/engine/Ll;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Lcom/ninja/engine/Ll;->OooOO0o()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/ninja/engine/vh;->OooOo:Landroid/os/Handler;

    .line 14
    .line 15
    const/4 p2, 0x1

    .line 16
    invoke-virtual {p1, p2, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public OooOo00(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method
