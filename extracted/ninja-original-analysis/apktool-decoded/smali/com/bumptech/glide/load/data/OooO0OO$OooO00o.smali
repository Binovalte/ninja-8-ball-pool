.class public final Lcom/bumptech/glide/load/data/OooO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/bumptech/glide/load/data/OooO00o$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/load/data/OooO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/bumptech/glide/load/data/OooO00o$OooO00o<",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/o00oooOO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00oooOO;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/bumptech/glide/load/data/OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/o00oooOO;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/lang/Class;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/io/InputStream;

    return-object v0
.end method

.method public bridge synthetic OooO0O0(Ljava/lang/Object;)Lcom/bumptech/glide/load/data/OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    check-cast p1, Ljava/io/InputStream;

    invoke-virtual {p0, p1}, Lcom/bumptech/glide/load/data/OooO0OO$OooO00o;->OooO0OO(Ljava/io/InputStream;)Lcom/bumptech/glide/load/data/OooO00o;

    move-result-object p1

    return-object p1
.end method

.method public OooO0OO(Ljava/io/InputStream;)Lcom/bumptech/glide/load/data/OooO00o;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            ")",
            "Lcom/bumptech/glide/load/data/OooO00o<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/bumptech/glide/load/data/OooO0OO;

    iget-object v1, p0, Lcom/bumptech/glide/load/data/OooO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/o00oooOO;

    invoke-direct {v0, p1, v1}, Lcom/bumptech/glide/load/data/OooO0OO;-><init>(Ljava/io/InputStream;Lcom/ninja/engine/o00oooOO;)V

    return-object v0
.end method
