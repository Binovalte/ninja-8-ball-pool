.class public Lcom/ninja/engine/oo0o00O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Em;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Em<",
        "Lcom/ninja/engine/oo0o00O0;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooO00o:Ljava/lang/String; = "GifEncoder"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/Bc;)Lcom/ninja/engine/oOOooooO;
    .locals 0
    .param p1    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object p1, Lcom/ninja/engine/oOOooooO;->OooOOoo:Lcom/ninja/engine/oOOooooO;

    .line 2
    .line 3
    return-object p1
.end method

.method public bridge synthetic OooO0O0(Ljava/lang/Object;Ljava/io/File;Lcom/ninja/engine/Bc;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/vm;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/oo0o00O;->OooO0OO(Lcom/ninja/engine/vm;Ljava/io/File;Lcom/ninja/engine/Bc;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(Lcom/ninja/engine/vm;Ljava/io/File;Lcom/ninja/engine/Bc;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "Lcom/ninja/engine/oo0o00O0;",
            ">;",
            "Ljava/io/File;",
            "Lcom/ninja/engine/Bc;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/ninja/engine/vm;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o00O0;

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p1}, Lcom/ninja/engine/oo0o00O0;->OooO0o()Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1, p2}, Lcom/ninja/engine/o0OoOo;->OooO0o(Ljava/nio/ByteBuffer;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    const-string p1, "GifEncoder"

    .line 17
    .line 18
    const/4 p2, 0x5

    .line 19
    invoke-static {p1, p2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    :goto_0
    return p1
.end method
