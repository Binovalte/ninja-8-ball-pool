.class public Lcom/ninja/engine/g$OooOO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/g;->OooOoOO(Ljava/util/zip/ZipInputStream;Ljava/lang/String;)Lcom/ninja/engine/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/ninja/engine/C<",
        "Lcom/ninja/engine/e;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Ljava/util/zip/ZipInputStream;

.field public final synthetic OooO0O0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/util/zip/ZipInputStream;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/g$OooOO0;->OooO00o:Ljava/util/zip/ZipInputStream;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/g$OooOO0;->OooO0O0:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/C;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/C<",
            "Lcom/ninja/engine/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/g$OooOO0;->OooO00o:Ljava/util/zip/ZipInputStream;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/g$OooOO0;->OooO0O0:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/g;->OooOoo0(Ljava/util/zip/ZipInputStream;Ljava/lang/String;)Lcom/ninja/engine/C;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/g$OooOO0;->OooO00o()Lcom/ninja/engine/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
