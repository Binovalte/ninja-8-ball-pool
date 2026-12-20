.class public final Lcom/ninja/engine/oOO00oo;
.super Lcom/ninja/engine/Ao;
.source "SourceFile"


# static fields
.field public static final OooOoOO:Lcom/ninja/engine/oOO00oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO00oo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOO00oo;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oOO00oo;->OooOoOO:Lcom/ninja/engine/oOO00oo;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    sget v1, Lcom/ninja/engine/cy;->OooO0OO:I

    .line 2
    .line 3
    sget v2, Lcom/ninja/engine/cy;->OooO0Oo:I

    .line 4
    .line 5
    sget-wide v3, Lcom/ninja/engine/cy;->OooO0o0:J

    .line 6
    .line 7
    const-string v5, "DefaultDispatcher"

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/Ao;-><init>(IIJLjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "Dispatchers.Default cannot be closed"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final o0000oo0()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/Ao;->close()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "Dispatchers.Default"

    .line 2
    .line 3
    return-object v0
.end method
