.class public final Lcom/ninja/engine/C6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/p0;


# annotations
.annotation build Lcom/ninja/engine/oooO0000;
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/C6;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/C6;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/C6;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/C6;->OooO00o:Lcom/ninja/engine/C6;

    .line 7
    .line 8
    return-void
.end method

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
.method public OooO00o()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/p0$OooO00o;->OooO00o(Lcom/ninja/engine/p0;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooO0O0(Ljava/util/List;)Lcom/ninja/engine/n0;
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/ninja/engine/p0;",
            ">;)",
            "Lcom/ninja/engine/n0;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/B6;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x2

    .line 5
    invoke-direct {p1, v0, v0, v1, v0}, Lcom/ninja/engine/B6;-><init>(Ljava/lang/Throwable;Ljava/lang/String;ILcom/ninja/engine/oOO000oo;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method
