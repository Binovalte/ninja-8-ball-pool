.class public Lcom/ninja/engine/CF;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/CF;

.field public static final OooO0O0:[Lcom/ninja/engine/BF;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/CF;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/CF;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/CF;->OooO00o:Lcom/ninja/engine/CF;

    .line 7
    .line 8
    const/16 v0, 0x9

    .line 9
    .line 10
    new-array v0, v0, [Lcom/ninja/engine/BF;

    .line 11
    .line 12
    sget-object v1, Lcom/ninja/engine/K7;->OooO00o:Lcom/ninja/engine/K7;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-object v1, v0, v2

    .line 16
    .line 17
    sget-object v1, Lcom/ninja/engine/J7;->OooO00o:Lcom/ninja/engine/J7;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    aput-object v1, v0, v2

    .line 21
    .line 22
    sget-object v1, Lcom/ninja/engine/o0OoO00o;->OooO00o:Lcom/ninja/engine/o0OoO00o;

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    aput-object v1, v0, v2

    .line 26
    .line 27
    sget-object v1, Lcom/ninja/engine/ew;->OooO00o:Lcom/ninja/engine/ew;

    .line 28
    .line 29
    const/4 v2, 0x3

    .line 30
    aput-object v1, v0, v2

    .line 31
    .line 32
    sget-object v1, Lcom/ninja/engine/oO0oo0Oo;->OooO00o:Lcom/ninja/engine/oO0oo0Oo;

    .line 33
    .line 34
    const/4 v2, 0x4

    .line 35
    aput-object v1, v0, v2

    .line 36
    .line 37
    sget-object v1, Lcom/ninja/engine/La;->OooO00o:Lcom/ninja/engine/La;

    .line 38
    .line 39
    const/4 v2, 0x5

    .line 40
    aput-object v1, v0, v2

    .line 41
    .line 42
    sget-object v1, Lcom/ninja/engine/o0OOooo;->OooO00o:Lcom/ninja/engine/o0OOooo;

    .line 43
    .line 44
    const/4 v2, 0x6

    .line 45
    aput-object v1, v0, v2

    .line 46
    .line 47
    sget-object v1, Lcom/ninja/engine/o0O000;->OooO00o:Lcom/ninja/engine/o0O000;

    .line 48
    .line 49
    const/4 v2, 0x7

    .line 50
    aput-object v1, v0, v2

    .line 51
    .line 52
    sget-object v1, Lcom/ninja/engine/ooOoO0O0;->OooO00o:Lcom/ninja/engine/ooOoO0O0;

    .line 53
    .line 54
    const/16 v2, 0x8

    .line 55
    .line 56
    aput-object v1, v0, v2

    .line 57
    .line 58
    sput-object v0, Lcom/ninja/engine/CF;->OooO0O0:[Lcom/ninja/engine/BF;

    .line 59
    .line 60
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
.method public OooO00o(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/oO0O0Oo0;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/ninja/engine/CF;->OooO0O0:[Lcom/ninja/engine/BF;

    .line 10
    .line 11
    array-length v2, v1

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_1

    .line 14
    .line 15
    aget-object v4, v1, v3

    .line 16
    .line 17
    invoke-interface {v4, v0}, Lcom/ninja/engine/BF;->OooO0Oo(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    if-eqz v5, :cond_0

    .line 22
    .line 23
    invoke-interface {v4, p1, p2, p3}, Lcom/ninja/engine/BF;->OooO0O0(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/oO0O0Oo0;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance p1, Lcom/ninja/engine/bn$OooO00o;

    .line 32
    .line 33
    invoke-direct {p1}, Lcom/ninja/engine/bn$OooO00o;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object p2, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO00o:Lcom/ninja/engine/ooOOOoo;

    .line 37
    .line 38
    invoke-virtual {p2}, Lcom/ninja/engine/ooOOOoo;->OooO0Oo()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    iget-object p3, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 43
    .line 44
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    invoke-virtual {p1, p2, v0, p3}, Lcom/ninja/engine/bn$OooO00o;->OooOO0O(Ljava/lang/String;Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    return-object p1
.end method
