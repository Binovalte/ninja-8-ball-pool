.class public final Lcom/ninja/engine/oooO00OO;
.super Lcom/ninja/engine/oooOO00;
.source "SourceFile"


# static fields
.field public static final synthetic OooOo:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final OooOo0o:Lcom/ninja/engine/oo0OO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field private volatile synthetic _invoked:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/ninja/engine/oooO00OO;

    .line 2
    .line 3
    const-string v1, "_invoked"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/oooO00OO;->OooOo:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oo0OO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oooOO00;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oooO00OO;->OooOo0o:Lcom/ninja/engine/oo0OO00;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lcom/ninja/engine/oooO00OO;->_invoked:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oooO00OO;->o0000O(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 7
    .line 8
    return-object p1
.end method

.method public o0000O(Ljava/lang/Throwable;)V
    .locals 3
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/ninja/engine/oooO00OO;->OooOo:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/ninja/engine/oooO00OO;->OooOo0o:Lcom/ninja/engine/oo0OO00;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
