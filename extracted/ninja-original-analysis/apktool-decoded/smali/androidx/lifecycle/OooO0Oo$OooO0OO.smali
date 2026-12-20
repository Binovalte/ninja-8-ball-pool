.class public final Landroidx/lifecycle/OooO0Oo$OooO0OO;
.super Lcom/ninja/engine/oO0O0ooO;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "androidx.lifecycle.CoroutineLiveData"
    f = "CoroutineLiveData.kt"
    i = {
        0x0,
        0x0,
        0x1
    }
    l = {
        0xe4,
        0xe5
    }
    m = "emitSource$lifecycle_livedata_ktx_release"
    n = {
        "this",
        "source",
        "this"
    }
    s = {
        "L$0",
        "L$1",
        "L$0"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/OooO0Oo;->OooOo0o(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public synthetic OooOo:Ljava/lang/Object;

.field public OooOo0O:Ljava/lang/Object;

.field public OooOo0o:Ljava/lang/Object;

.field public OooOoO:I

.field public final synthetic OooOoO0:Landroidx/lifecycle/OooO0Oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/OooO0Oo<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/OooO0Oo;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/OooO0Oo<",
            "TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Landroidx/lifecycle/OooO0Oo$OooO0OO;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOoO0:Landroidx/lifecycle/OooO0Oo;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/ninja/engine/oO0O0ooO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOo:Ljava/lang/Object;

    iget p1, p0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOoO:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOoO:I

    iget-object p1, p0, Landroidx/lifecycle/OooO0Oo$OooO0OO;->OooOoO0:Landroidx/lifecycle/OooO0Oo;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Landroidx/lifecycle/OooO0Oo;->OooOo0o(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
