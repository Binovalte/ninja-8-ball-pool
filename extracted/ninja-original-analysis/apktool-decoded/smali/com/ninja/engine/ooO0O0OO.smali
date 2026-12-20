.class public final Lcom/ninja/engine/ooO0O0OO;
.super Lcom/ninja/engine/ci;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    api = 0x23
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/ci<",
        "Lcom/ninja/engine/ooO0O0OO;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO0OO:Landroid/os/Bundle;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/ci;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Bundle;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/ooO0O0OO;->OooO0OO:Landroid/os/Bundle;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooO(I)Lcom/ninja/engine/ooO0O0OO;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0O0OO;->OooO0OO:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "KEY_DURATION_MS"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public OooO0O0()Landroid/os/Bundle;
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0O0OO;->OooO0OO:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()I
    .locals 1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public bridge synthetic OooO0Oo()Lcom/ninja/engine/ci;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O0OO;->OooO0oO()Lcom/ninja/engine/ooO0O0OO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooO0oO()Lcom/ninja/engine/ooO0O0OO;
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    return-object p0
.end method

.method public final OooO0oo(I)Lcom/ninja/engine/ooO0O0OO;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0O0OO;->OooO0OO:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "KEY_SIZE_KB"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final OooOO0(J)Lcom/ninja/engine/ooO0O0OO;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0O0OO;->OooO0OO:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "KEY_SAMPLING_INTERVAL_BYTES"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final OooOO0O(Z)Lcom/ninja/engine/ooO0O0OO;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO0O0OO;->OooO0OO:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "KEY_TRACK_JAVA_ALLOCATIONS"

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
