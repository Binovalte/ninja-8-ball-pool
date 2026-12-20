.class public Lcom/ninja/engine/oo0o0O00;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooOOO:I = 0x0

.field public static final OooOOOO:I = -0x1


# instance fields
.field public OooO:I

.field public OooO00o:[I
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation
.end field

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:Lcom/ninja/engine/oo0o00o0;

.field public OooO0o:I

.field public final OooO0o0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/oo0o00o0;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oO:I

.field public OooO0oo:Z

.field public OooOO0:I

.field public OooOO0O:I

.field public OooOO0o:I
    .annotation build Lcom/ninja/engine/oO0000O;
    .end annotation
.end field

.field public OooOOO0:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/ninja/engine/oo0o0O00;->OooO00o:[I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/ninja/engine/oo0o0O00;->OooO0O0:I

    .line 9
    .line 10
    iput v0, p0, Lcom/ninja/engine/oo0o0O00;->OooO0OO:I

    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/ninja/engine/oo0o0O00;->OooO0o0:Ljava/util/List;

    .line 18
    .line 19
    const/4 v0, -0x1

    .line 20
    iput v0, p0, Lcom/ninja/engine/oo0o0O00;->OooOOO0:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0o0O00;->OooO0oO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0o0O00;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0o0O00;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0o0O00;->OooO0o:I

    .line 2
    .line 3
    return v0
.end method
