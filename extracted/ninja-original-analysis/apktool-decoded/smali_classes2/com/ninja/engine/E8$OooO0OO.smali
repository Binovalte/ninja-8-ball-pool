.class public abstract Lcom/ninja/engine/E8$OooO0OO;
.super Lcom/ninja/engine/OoO00;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOOO0OO0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/E8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "OooO0OO"
.end annotation


# static fields
.field public static final synthetic OooOo:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field public final OooOo0O:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final synthetic OooOo0o:Lcom/ninja/engine/E8;

.field private volatile synthetic isTaken:I
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/ninja/engine/E8$OooO0OO;

    .line 2
    .line 3
    const-string v1, "isTaken"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/E8$OooO0OO;->OooOo:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/E8;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/E8;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/E8$OooO0OO;->OooOo0o:Lcom/ninja/engine/E8;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/OoO00;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/E8$OooO0OO;->OooOo0O:Ljava/lang/Object;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Lcom/ninja/engine/E8$OooO0OO;->isTaken:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooO0Oo()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OoO00;->o0000()Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract o0000O()V
.end method

.method public abstract o0000OO()Z
.end method

.method public final o0000OO0()Z
    .locals 3

    .line 1
    sget-object v0, Lcom/ninja/engine/E8$OooO0OO;->OooOo:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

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
    return v0
.end method
