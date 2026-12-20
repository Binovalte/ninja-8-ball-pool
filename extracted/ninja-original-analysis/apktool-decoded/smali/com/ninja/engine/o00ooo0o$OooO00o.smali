.class public final Lcom/ninja/engine/o00ooo0o$OooO00o;
.super Ljava/util/AbstractSet;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00ooo0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/AbstractSet<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/o00ooo0o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00ooo0o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00ooo0o$OooO00o;->OooOOoo:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o00ooo0o$OooO0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o00ooo0o$OooO00o;->OooOOoo:Lcom/ninja/engine/o00ooo0o;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/o00ooo0o$OooO0Oo;-><init>(Lcom/ninja/engine/o00ooo0o;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00ooo0o$OooO00o;->OooOOoo:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/gt;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
