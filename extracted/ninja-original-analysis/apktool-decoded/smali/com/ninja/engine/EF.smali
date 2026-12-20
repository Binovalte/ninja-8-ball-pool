.class public Lcom/ninja/engine/EF;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/EF;

.field public static final OooO0O0:[Lcom/ninja/engine/DF;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/EF;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/EF;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/EF;->OooO00o:Lcom/ninja/engine/EF;

    .line 7
    .line 8
    invoke-static {}, Lcom/ninja/engine/EF;->OooO0O0()Lcom/ninja/engine/oO0oo0Oo;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x7

    .line 13
    new-array v1, v1, [Lcom/ninja/engine/DF;

    .line 14
    .line 15
    sget-object v2, Lcom/ninja/engine/ew;->OooO00o:Lcom/ninja/engine/ew;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object v2, v1, v3

    .line 19
    .line 20
    sget-object v2, Lcom/ninja/engine/La;->OooO00o:Lcom/ninja/engine/La;

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    aput-object v2, v1, v3

    .line 24
    .line 25
    sget-object v2, Lcom/ninja/engine/o0OOooo;->OooO00o:Lcom/ninja/engine/o0OOooo;

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    aput-object v2, v1, v3

    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    aput-object v0, v1, v2

    .line 32
    .line 33
    sget-object v0, Lcom/ninja/engine/G0;->OooO00o:Lcom/ninja/engine/DF;

    .line 34
    .line 35
    const/4 v2, 0x4

    .line 36
    aput-object v0, v1, v2

    .line 37
    .line 38
    sget-object v0, Lcom/ninja/engine/xh;->OooO00o:Lcom/ninja/engine/DF;

    .line 39
    .line 40
    const/4 v2, 0x5

    .line 41
    aput-object v0, v1, v2

    .line 42
    .line 43
    sget-object v0, Lcom/ninja/engine/Jx;->OooO00o:Lcom/ninja/engine/DF;

    .line 44
    .line 45
    const/4 v2, 0x6

    .line 46
    aput-object v0, v1, v2

    .line 47
    .line 48
    sput-object v1, Lcom/ninja/engine/EF;->OooO0O0:[Lcom/ninja/engine/DF;

    .line 49
    .line 50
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

.method public static OooO0O0()Lcom/ninja/engine/oO0oo0Oo;
    .locals 2

    .line 1
    const-class v0, Ljava/lang/Runtime;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getPackage()Ljava/lang/Package;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Package;->getSpecificationVersion()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v1, "1.6"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    sget-object v0, Lcom/ninja/engine/oO0oo0Oo;->OooO0O0:Lcom/ninja/engine/oO0oo0Oo;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v0, Lcom/ninja/engine/oO0oo0Oo;->OooO00o:Lcom/ninja/engine/oO0oo0Oo;

    .line 25
    .line 26
    :goto_0
    return-object v0
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Object;)Lcom/ninja/engine/DF;
    .locals 5

    .line 1
    sget-object v0, Lcom/ninja/engine/EF;->OooO0O0:[Lcom/ninja/engine/DF;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_1

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-interface {v3, p1}, Lcom/ninja/engine/DF;->OooO0o0(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    return-object v3

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    sget-object p1, Lcom/ninja/engine/ub;->OooO00o:Lcom/ninja/engine/DF;

    .line 20
    .line 21
    return-object p1
.end method
