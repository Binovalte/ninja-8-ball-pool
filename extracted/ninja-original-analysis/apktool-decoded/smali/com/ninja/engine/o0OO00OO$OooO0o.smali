.class public final Lcom/ninja/engine/o0OO00OO$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0OO00OO$OooO0Oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0OO00OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/o0OO00OO$OooO0Oo<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/O0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/O0<",
            "TT;>;"
        }
    .end annotation
.end field

.field public OooO0O0:F


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/ninja/engine/O0<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x40800000    # -1.0f

    .line 5
    .line 6
    iput v0, p0, Lcom/ninja/engine/o0OO00OO$OooO0o;->OooO0O0:F

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/ninja/engine/O0;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/ninja/engine/o0OO00OO$OooO0o;->OooO00o:Lcom/ninja/engine/O0;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public OooO00o(F)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0OO00OO$OooO0o;->OooO0O0:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    iput p1, p0, Lcom/ninja/engine/o0OO00OO$OooO0o;->OooO0O0:F

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public OooO0O0()Lcom/ninja/engine/O0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/O0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00OO$OooO0o;->OooO00o:Lcom/ninja/engine/O0;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO(F)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0OO00OO$OooO0o;->OooO00o:Lcom/ninja/engine/O0;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/O0;->OooO0oo()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    return p1
.end method

.method public OooO0Oo()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00OO$OooO0o;->OooO00o:Lcom/ninja/engine/O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0;->OooO0O0()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0o0()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00OO$OooO0o;->OooO00o:Lcom/ninja/engine/O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0;->OooO0o0()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isEmpty()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
