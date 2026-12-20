.class public final Lcom/ninja/engine/ooOOoOO$OooO00o;
.super Lcom/ninja/engine/oOOO0O00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/ooOOoOO;->Oooo00O(Lcom/ninja/engine/ooOOoO00;)Lcom/ninja/engine/oOOO0O00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public OooOOoo:I

.field public final synthetic OooOo00:Lcom/ninja/engine/ooOOoO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/ooOOoO00<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooOOoO00;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooOOoO00<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooOOoOO$OooO00o;->OooOo00:Lcom/ninja/engine/ooOOoO00;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/oOOO0O00;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0O0()J
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoOO$OooO00o;->OooOo00:Lcom/ninja/engine/ooOOoO00;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/ooOOoOO$OooO00o;->OooOOoo:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    iput v2, p0, Lcom/ninja/engine/ooOOoOO$OooO00o;->OooOOoo:I

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/ninja/engine/ooOOoO00;->OooOOoo(I)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoOO$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0o0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/ooOOoOO$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    return-void
.end method

.method public hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoOO$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/ooOOoOO$OooO00o;->OooOo00:Lcom/ninja/engine/ooOOoO00;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/ninja/engine/ooOOoO00;->OooOooO()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method
