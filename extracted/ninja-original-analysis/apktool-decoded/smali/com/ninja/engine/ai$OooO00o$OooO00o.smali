.class public final Lcom/ninja/engine/ai$OooO00o$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/ai$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO00o<",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic OooOo0:Ljava/util/function/Consumer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Consumer<",
            "Landroid/os/ProfilingResult;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Landroid/os/ProfilingManager;


# direct methods
.method public constructor <init>(Landroid/os/ProfilingManager;Ljava/util/function/Consumer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/ProfilingManager;",
            "Ljava/util/function/Consumer<",
            "Landroid/os/ProfilingResult;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ai$OooO00o$OooO00o;->OooOo00:Landroid/os/ProfilingManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/ai$OooO00o$OooO00o;->OooOo0:Ljava/util/function/Consumer;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final OooO0OO()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ai$OooO00o$OooO00o;->OooOo00:Landroid/os/ProfilingManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/ai$OooO00o$OooO00o;->OooOo0:Ljava/util/function/Consumer;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/ProfilingManager;->unregisterForAllProfilingResults(Ljava/util/function/Consumer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic OooOO0O()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ai$OooO00o$OooO00o;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 5
    .line 6
    return-object v0
.end method
