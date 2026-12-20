.class public final Lcom/ninja/engine/oOooOO00$OooO0O0$OooO0O0;
.super Lcom/ninja/engine/oOooOO00$OooO0OO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$FileTreeWalkIterator$SingleFileState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOooOO00$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$FileTreeWalkIterator$SingleFileState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"
.end annotation


# instance fields
.field public OooO0O0:Z

.field public final synthetic OooO0OO:Lcom/ninja/engine/oOooOO00$OooO0O0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOooOO00$OooO0O0;Ljava/io/File;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOooOO00$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "rootFile"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/oOooOO00$OooO0O0$OooO0O0;->OooO0OO:Lcom/ninja/engine/oOooOO00$OooO0O0;

    .line 7
    .line 8
    invoke-direct {p0, p2}, Lcom/ninja/engine/oOooOO00$OooO0OO;-><init>(Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO0O0()Ljava/io/File;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOooOO00$OooO0O0$OooO0O0;->OooO0O0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/ninja/engine/oOooOO00$OooO0O0$OooO0O0;->OooO0O0:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/oOooOO00$OooO0OO;->OooO00o()Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method
