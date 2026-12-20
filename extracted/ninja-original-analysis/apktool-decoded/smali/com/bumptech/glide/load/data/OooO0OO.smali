.class public final Lcom/bumptech/glide/load/data/OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/bumptech/glide/load/data/OooO00o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/load/data/OooO0OO$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/bumptech/glide/load/data/OooO00o<",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooO0O0:I = 0x500000


# instance fields
.field public final OooO00o:Lcom/ninja/engine/fl;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/fl;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/fl;-><init>(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/bumptech/glide/load/data/OooO0OO;->OooO00o:Lcom/ninja/engine/fl;

    .line 10
    .line 11
    const/high16 p1, 0x500000

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/ninja/engine/fl;->mark(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/data/OooO0OO;->OooO00o:Lcom/ninja/engine/fl;

    invoke-virtual {v0}, Lcom/ninja/engine/fl;->OooO0O0()V

    return-void
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/data/OooO0OO;->OooO00o:Lcom/ninja/engine/fl;

    invoke-virtual {v0}, Lcom/ninja/engine/fl;->OooO0OO()V

    return-void
.end method

.method public bridge synthetic OooO0OO()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/bumptech/glide/load/data/OooO0OO;->OooO0Oo()Ljava/io/InputStream;

    move-result-object v0

    return-object v0
.end method

.method public OooO0Oo()Ljava/io/InputStream;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/load/data/OooO0OO;->OooO00o:Lcom/ninja/engine/fl;

    invoke-virtual {v0}, Lcom/ninja/engine/fl;->reset()V

    iget-object v0, p0, Lcom/bumptech/glide/load/data/OooO0OO;->OooO00o:Lcom/ninja/engine/fl;

    return-object v0
.end method
