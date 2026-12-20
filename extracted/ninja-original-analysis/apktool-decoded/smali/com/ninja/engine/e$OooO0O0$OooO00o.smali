.class public final Lcom/ninja/engine/e$OooO0O0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/t;
.implements Lcom/ninja/engine/o0o00OoO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/e$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/t<",
        "Lcom/ninja/engine/e;",
        ">;",
        "Lcom/ninja/engine/o0o00OoO;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/Lb;

.field public OooO0O0:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Lb;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ninja/engine/e$OooO0O0$OooO00o;->OooO0O0:Z

    iput-object p1, p0, Lcom/ninja/engine/e$OooO0O0$OooO00o;->OooO00o:Lcom/ninja/engine/Lb;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/Lb;Lcom/ninja/engine/e$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/e$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/Lb;)V

    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/e;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/e$OooO0O0$OooO00o;->OooO0O0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/e$OooO0O0$OooO00o;->OooO00o:Lcom/ninja/engine/Lb;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/ninja/engine/Lb;->OooO00o(Lcom/ninja/engine/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public cancel()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/e$OooO0O0$OooO00o;->OooO0O0:Z

    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/e$OooO0O0$OooO00o;->OooO00o(Lcom/ninja/engine/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
