.class public final Lcom/ninja/engine/oo0ooo0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo0ooo0$OooO0o;
    }
.end annotation


# static fields
.field public static final OooOOO:Z = false

.field public static final OooOOO0:Z = false

.field public static final OooOOOO:Z = false

.field public static final OooOOOo:Z = true

.field public static final OooOOo:Z = false

.field public static final OooOOo0:Z = false

.field public static final OooOOoo:Z = false

.field public static final OooOo0:Ljava/lang/String; = ")]}\'\n"

.field public static final OooOo00:Lcom/ninja/engine/cC;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/cC<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field public final OooO:Z

.field public final OooO00o:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/util/Map<",
            "Lcom/ninja/engine/cC<",
            "*>;",
            "Lcom/ninja/engine/oo0ooo0$OooO0o<",
            "*>;>;>;"
        }
    .end annotation
.end field

.field public final OooO0O0:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/ninja/engine/cC<",
            "*>;",
            "Lcom/ninja/engine/PB<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final OooO0OO:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/QB;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0Oo:Lcom/ninja/engine/oO00oOOo;

.field public final OooO0o:Lcom/ninja/engine/oOoo;

.field public final OooO0o0:Lcom/ninja/engine/oOoOOOO;

.field public final OooO0oO:Z

.field public final OooO0oo:Z

.field public final OooOO0:Z

.field public final OooOO0O:Z

.field public final OooOO0o:Lcom/ninja/engine/oooOOOO;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/cC;->OooO0O0(Ljava/lang/Class;)Lcom/ninja/engine/cC;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/ninja/engine/oo0ooo0;->OooOo00:Lcom/ninja/engine/cC;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 13

    .line 1
    sget-object v1, Lcom/ninja/engine/oOoOOOO;->OooOoO:Lcom/ninja/engine/oOoOOOO;

    sget-object v2, Lcom/ninja/engine/oOoo0ooo;->OooOOoo:Lcom/ninja/engine/oOoo0ooo;

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v3

    sget-object v11, Lcom/ninja/engine/ooOOO0OO;->OooOOoo:Lcom/ninja/engine/ooOOO0OO;

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v12

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v12}, Lcom/ninja/engine/oo0ooo0;-><init>(Lcom/ninja/engine/oOoOOOO;Lcom/ninja/engine/oOoo;Ljava/util/Map;ZZZZZZZLcom/ninja/engine/ooOOO0OO;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oOoOOOO;Lcom/ninja/engine/oOoo;Ljava/util/Map;ZZZZZZZLcom/ninja/engine/ooOOO0OO;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOoOOOO;",
            "Lcom/ninja/engine/oOoo;",
            "Ljava/util/Map<",
            "Ljava/lang/reflect/Type;",
            "Lcom/ninja/engine/ooOoOOOo<",
            "*>;>;ZZZZZZZ",
            "Lcom/ninja/engine/ooOOO0OO;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/QB;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO00o:Ljava/lang/ThreadLocal;

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO0O0:Ljava/util/Map;

    new-instance v0, Lcom/ninja/engine/oO00oOOo;

    invoke-direct {v0, p3}, Lcom/ninja/engine/oO00oOOo;-><init>(Ljava/util/Map;)V

    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO0Oo:Lcom/ninja/engine/oO00oOOo;

    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0;->OooO0o0:Lcom/ninja/engine/oOoOOOO;

    iput-object p2, p0, Lcom/ninja/engine/oo0ooo0;->OooO0o:Lcom/ninja/engine/oOoo;

    iput-boolean p4, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oO:Z

    iput-boolean p6, p0, Lcom/ninja/engine/oo0ooo0;->OooO:Z

    iput-boolean p7, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oo:Z

    iput-boolean p8, p0, Lcom/ninja/engine/oo0ooo0;->OooOO0:Z

    iput-boolean p9, p0, Lcom/ninja/engine/oo0ooo0;->OooOO0O:Z

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    sget-object p4, Lcom/ninja/engine/SB;->OoooOo0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/tb;->OooO0O0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-interface {p3, p12}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OooOooO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OooOOO0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OooO0oO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OooO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OooOO0O:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-static {p11}, Lcom/ninja/engine/oo0ooo0;->OooOo00(Lcom/ninja/engine/ooOOO0OO;)Lcom/ninja/engine/PB;

    move-result-object p4

    sget-object p6, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    const-class p7, Ljava/lang/Long;

    invoke-static {p6, p7, p4}, Lcom/ninja/engine/SB;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    move-result-object p6

    invoke-interface {p3, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p6, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    const-class p7, Ljava/lang/Double;

    invoke-virtual {p0, p10}, Lcom/ninja/engine/oo0ooo0;->OooO0o0(Z)Lcom/ninja/engine/PB;

    move-result-object p8

    invoke-static {p6, p7, p8}, Lcom/ninja/engine/SB;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    move-result-object p6

    invoke-interface {p3, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p6, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const-class p7, Ljava/lang/Float;

    invoke-virtual {p0, p10}, Lcom/ninja/engine/oo0ooo0;->OooO0oo(Z)Lcom/ninja/engine/PB;

    move-result-object p8

    invoke-static {p6, p7, p8}, Lcom/ninja/engine/SB;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    move-result-object p6

    invoke-interface {p3, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p6, Lcom/ninja/engine/SB;->OooOo:Lcom/ninja/engine/QB;

    invoke-interface {p3, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p6, Lcom/ninja/engine/SB;->OooOOOO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p6, Lcom/ninja/engine/SB;->OooOOo0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-class p6, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-static {p4}, Lcom/ninja/engine/oo0ooo0;->OooO0O0(Lcom/ninja/engine/PB;)Lcom/ninja/engine/PB;

    move-result-object p7

    invoke-static {p6, p7}, Lcom/ninja/engine/SB;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    move-result-object p6

    invoke-interface {p3, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-class p6, Ljava/util/concurrent/atomic/AtomicLongArray;

    invoke-static {p4}, Lcom/ninja/engine/oo0ooo0;->OooO0OO(Lcom/ninja/engine/PB;)Lcom/ninja/engine/PB;

    move-result-object p4

    invoke-static {p6, p4}, Lcom/ninja/engine/SB;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    move-result-object p4

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OooOOoo:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OooOoO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->Oooo000:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->Oooo00o:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-class p4, Ljava/math/BigDecimal;

    sget-object p6, Lcom/ninja/engine/SB;->OooOoo0:Lcom/ninja/engine/PB;

    invoke-static {p4, p6}, Lcom/ninja/engine/SB;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    move-result-object p4

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const-class p4, Ljava/math/BigInteger;

    sget-object p6, Lcom/ninja/engine/SB;->OooOoo:Lcom/ninja/engine/PB;

    invoke-static {p4, p6}, Lcom/ninja/engine/SB;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    move-result-object p4

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->Oooo0O0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->Oooo0o0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->Oooo:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OoooO0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OoooOOO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->Oooo0oO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OooO0Oo:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/oO0oo0OO;->OooO0OO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OoooOO0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/Fz;->OooO0O0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/Gu;->OooO0O0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OoooO0O:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/o0O0000o;->OooO0OO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p4, Lcom/ninja/engine/SB;->OooO0O0:Lcom/ninja/engine/QB;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance p4, Lcom/ninja/engine/o0oooO;

    invoke-direct {p4, v0}, Lcom/ninja/engine/o0oooO;-><init>(Lcom/ninja/engine/oO00oOOo;)V

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance p4, Lcom/ninja/engine/F0;

    invoke-direct {p4, v0, p5}, Lcom/ninja/engine/F0;-><init>(Lcom/ninja/engine/oO00oOOo;Z)V

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance p4, Lcom/ninja/engine/oooOOOO;

    invoke-direct {p4, v0}, Lcom/ninja/engine/oooOOOO;-><init>(Lcom/ninja/engine/oO00oOOo;)V

    iput-object p4, p0, Lcom/ninja/engine/oo0ooo0;->OooOO0o:Lcom/ninja/engine/oooOOOO;

    invoke-interface {p3, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget-object p5, Lcom/ninja/engine/SB;->OoooOoO:Lcom/ninja/engine/QB;

    invoke-interface {p3, p5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-instance p5, Lcom/ninja/engine/ll;

    invoke-direct {p5, v0, p2, p1, p4}, Lcom/ninja/engine/ll;-><init>(Lcom/ninja/engine/oO00oOOo;Lcom/ninja/engine/oOoo;Lcom/ninja/engine/oOoOOOO;Lcom/ninja/engine/oooOOOO;)V

    invoke-interface {p3, p5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0;->OooO0OO:Ljava/util/List;

    return-void
.end method

.method public static OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oooOOoo;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooooOo()Lcom/ninja/engine/oooOoO0O;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object p1, Lcom/ninja/engine/oooOoO0O;->OooOoo0:Lcom/ninja/engine/oooOoO0O;

    .line 8
    .line 9
    if-ne p0, p1, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    new-instance p0, Lcom/ninja/engine/oooOOo0;

    .line 13
    .line 14
    const-string p1, "JSON document was not fully consumed."

    .line 15
    .line 16
    invoke-direct {p0, p1}, Lcom/ninja/engine/oooOOo0;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
    :try_end_0
    .catch Lcom/ninja/engine/v0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    :catch_0
    move-exception p0

    .line 21
    goto :goto_0

    .line 22
    :catch_1
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :goto_0
    new-instance p1, Lcom/ninja/engine/oooOOo0;

    .line 25
    .line 26
    invoke-direct {p1, p0}, Lcom/ninja/engine/oooOOo0;-><init>(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :goto_1
    new-instance p1, Lcom/ninja/engine/oooOoO0;

    .line 31
    .line 32
    invoke-direct {p1, p0}, Lcom/ninja/engine/oooOoO0;-><init>(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_1
    :goto_2
    return-void
.end method

.method public static OooO0O0(Lcom/ninja/engine/PB;)Lcom/ninja/engine/PB;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/PB<",
            "Ljava/lang/Number;",
            ">;)",
            "Lcom/ninja/engine/PB<",
            "Ljava/util/concurrent/atomic/AtomicLong;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0ooo0$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo0ooo0$OooO0Oo;-><init>(Lcom/ninja/engine/PB;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/PB;->OooO0Oo()Lcom/ninja/engine/PB;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooO0OO(Lcom/ninja/engine/PB;)Lcom/ninja/engine/PB;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/PB<",
            "Ljava/lang/Number;",
            ">;)",
            "Lcom/ninja/engine/PB<",
            "Ljava/util/concurrent/atomic/AtomicLongArray;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0ooo0$OooO0o0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/oo0ooo0$OooO0o0;-><init>(Lcom/ninja/engine/PB;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/PB;->OooO0Oo()Lcom/ninja/engine/PB;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooO0Oo(D)V
    .locals 2

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Ljava/lang/Double;->isInfinite(D)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p0, p1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p0, " is not a valid double value as per JSON specification. To override this"

    .line 25
    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string p0, " behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method."

    .line 30
    .line 31
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0
.end method

.method public static OooOo00(Lcom/ninja/engine/ooOOO0OO;)Lcom/ninja/engine/PB;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooOOO0OO;",
            ")",
            "Lcom/ninja/engine/PB<",
            "Ljava/lang/Number;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/ooOOO0OO;->OooOOoo:Lcom/ninja/engine/ooOOO0OO;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/ninja/engine/SB;->OooOo00:Lcom/ninja/engine/PB;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Lcom/ninja/engine/oo0ooo0$OooO0OO;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/ninja/engine/oo0ooo0$OooO0OO;-><init>()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/oooOOOoo;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oooOOOoo;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOoO0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0ooo0;->OooOO0(Lcom/ninja/engine/oooOOOoo;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2}, Lcom/ninja/engine/zh;->OooO0o0(Ljava/lang/Class;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public OooO0o()Lcom/ninja/engine/oOoOOOO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO0o0:Lcom/ninja/engine/oOoOOOO;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0o0(Z)Lcom/ninja/engine/PB;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/ninja/engine/PB<",
            "Ljava/lang/Number;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/SB;->OooOo0O:Lcom/ninja/engine/PB;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance p1, Lcom/ninja/engine/oo0ooo0$OooO00o;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lcom/ninja/engine/oo0ooo0$OooO00o;-><init>(Lcom/ninja/engine/oo0ooo0;)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method

.method public OooO0oO()Lcom/ninja/engine/oOoo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO0o:Lcom/ninja/engine/oOoo;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0oo(Z)Lcom/ninja/engine/PB;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/ninja/engine/PB<",
            "Ljava/lang/Number;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/SB;->OooOo0:Lcom/ninja/engine/PB;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance p1, Lcom/ninja/engine/oo0ooo0$OooO0O0;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lcom/ninja/engine/oo0ooo0$OooO0O0;-><init>(Lcom/ninja/engine/oo0ooo0;)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method

.method public OooOO0(Lcom/ninja/engine/oooOOOoo;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oooOOOoo;",
            "Ljava/lang/reflect/Type;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOoO0;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v0, Lcom/ninja/engine/oooOoO0o;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Lcom/ninja/engine/oooOoO0o;-><init>(Lcom/ninja/engine/oooOOOoo;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0, p2}, Lcom/ninja/engine/oo0ooo0;->OooOO0O(Lcom/ninja/engine/oooOOoo;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public OooOO0O(Lcom/ninja/engine/oooOOoo;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oooOOoo;",
            "Ljava/lang/reflect/Type;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOo0;,
            Lcom/ninja/engine/oooOoO0;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooOOo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p1, v1}, Lcom/ninja/engine/oooOOoo;->oo000o(Z)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p1}, Lcom/ninja/engine/oooOOoo;->OooooOo()Lcom/ninja/engine/oooOoO0O;

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p2}, Lcom/ninja/engine/cC;->OooO0OO(Ljava/lang/reflect/Type;)Lcom/ninja/engine/cC;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oo0ooo0;->OooOOOo(Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p2, p1}, Lcom/ninja/engine/PB;->OooO0o0(Lcom/ninja/engine/oooOOoo;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p2
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oooOOoo;->oo000o(Z)V

    .line 26
    .line 27
    .line 28
    return-object p2

    .line 29
    :catchall_0
    move-exception p2

    .line 30
    goto :goto_3

    .line 31
    :catch_0
    move-exception p2

    .line 32
    goto :goto_0

    .line 33
    :catch_1
    move-exception p2

    .line 34
    goto :goto_1

    .line 35
    :catch_2
    move-exception p2

    .line 36
    goto :goto_2

    .line 37
    :goto_0
    :try_start_1
    new-instance v1, Lcom/ninja/engine/oooOoO0;

    .line 38
    .line 39
    invoke-direct {v1, p2}, Lcom/ninja/engine/oooOoO0;-><init>(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    throw v1

    .line 43
    :goto_1
    new-instance v1, Lcom/ninja/engine/oooOoO0;

    .line 44
    .line 45
    invoke-direct {v1, p2}, Lcom/ninja/engine/oooOoO0;-><init>(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    :goto_2
    if-eqz v1, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oooOOoo;->oo000o(Z)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    return-object p1

    .line 56
    :cond_0
    :try_start_2
    new-instance v1, Lcom/ninja/engine/oooOoO0;

    .line 57
    .line 58
    invoke-direct {v1, p2}, Lcom/ninja/engine/oooOoO0;-><init>(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 62
    :goto_3
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oooOOoo;->oo000o(Z)V

    .line 63
    .line 64
    .line 65
    throw p2
.end method

.method public OooOO0o(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/Reader;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOoO0;,
            Lcom/ninja/engine/oooOOo0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooo0;->OooOo0(Ljava/io/Reader;)Lcom/ninja/engine/oooOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0ooo0;->OooOO0O(Lcom/ninja/engine/oooOOoo;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0ooo0;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oooOOoo;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p2}, Lcom/ninja/engine/zh;->OooO0o0(Ljava/lang/Class;)Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public OooOOO(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOoO0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0ooo0;->OooOOOO(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2}, Lcom/ninja/engine/zh;->OooO0o0(Ljava/lang/Class;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public OooOOO0(Ljava/io/Reader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/Reader;",
            "Ljava/lang/reflect/Type;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOo0;,
            Lcom/ninja/engine/oooOoO0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooo0;->OooOo0(Ljava/io/Reader;)Lcom/ninja/engine/oooOOoo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0ooo0;->OooOO0O(Lcom/ninja/engine/oooOOoo;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2, p1}, Lcom/ninja/engine/oo0ooo0;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oooOOoo;)V

    .line 10
    .line 11
    .line 12
    return-object p2
.end method

.method public OooOOOO(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/reflect/Type;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOoO0;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v0, Ljava/io/StringReader;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0, p2}, Lcom/ninja/engine/oo0ooo0;->OooOOO0(Ljava/io/Reader;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public OooOOOo(Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/cC<",
            "TT;>;)",
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO0O0:Ljava/util/Map;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/ninja/engine/oo0ooo0;->OooOo00:Lcom/ninja/engine/cC;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object v1, p1

    .line 9
    :goto_0
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/ninja/engine/PB;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO00o:Ljava/lang/ThreadLocal;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/util/Map;

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    new-instance v0, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/ninja/engine/oo0ooo0;->OooO00o:Ljava/lang/ThreadLocal;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const/4 v1, 0x0

    .line 41
    :goto_1
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Lcom/ninja/engine/oo0ooo0$OooO0o;

    .line 46
    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    return-object v2

    .line 50
    :cond_3
    :try_start_0
    new-instance v2, Lcom/ninja/engine/oo0ooo0$OooO0o;

    .line 51
    .line 52
    invoke-direct {v2}, Lcom/ninja/engine/oo0ooo0$OooO0o;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    iget-object v3, p0, Lcom/ninja/engine/oo0ooo0;->OooO0OO:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    :cond_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_6

    .line 69
    .line 70
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    check-cast v4, Lcom/ninja/engine/QB;

    .line 75
    .line 76
    invoke-interface {v4, p0, p1}, Lcom/ninja/engine/QB;->OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    if-eqz v4, :cond_4

    .line 81
    .line 82
    invoke-virtual {v2, v4}, Lcom/ninja/engine/oo0ooo0$OooO0o;->OooOO0(Lcom/ninja/engine/PB;)V

    .line 83
    .line 84
    .line 85
    iget-object v2, p0, Lcom/ninja/engine/oo0ooo0;->OooO0O0:Ljava/util/Map;

    .line 86
    .line 87
    invoke-interface {v2, p1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    .line 90
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    if-eqz v1, :cond_5

    .line 94
    .line 95
    iget-object p1, p0, Lcom/ninja/engine/oo0ooo0;->OooO00o:Ljava/lang/ThreadLocal;

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    .line 98
    .line 99
    .line 100
    :cond_5
    return-object v4

    .line 101
    :catchall_0
    move-exception v2

    .line 102
    goto :goto_2

    .line 103
    :cond_6
    :try_start_1
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 104
    .line 105
    new-instance v3, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    const-string v4, "GSON cannot handle "

    .line 111
    .line 112
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-direct {v2, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 126
    :goto_2
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    if-eqz v1, :cond_7

    .line 130
    .line 131
    iget-object p1, p0, Lcom/ninja/engine/oo0ooo0;->OooO00o:Ljava/lang/ThreadLocal;

    .line 132
    .line 133
    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->remove()V

    .line 134
    .line 135
    .line 136
    :cond_7
    throw v2
.end method

.method public OooOOo(Lcom/ninja/engine/QB;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/QB;",
            "Lcom/ninja/engine/cC<",
            "TT;>;)",
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO0OO:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/oo0ooo0;->OooOO0o:Lcom/ninja/engine/oooOOOO;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO0OO:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_3

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Lcom/ninja/engine/QB;

    .line 29
    .line 30
    if-nez v1, :cond_2

    .line 31
    .line 32
    if-ne v2, p1, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-interface {v2, p0, p2}, Lcom/ninja/engine/QB;->OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    return-object v2

    .line 43
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v1, "GSON cannot serialize "

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1
.end method

.method public OooOOo0(Ljava/lang/Class;)Lcom/ninja/engine/PB;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/cC;->OooO0O0(Ljava/lang/Class;)Lcom/ninja/engine/cC;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooo0;->OooOOOo(Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public OooOOoo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oo:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOo(Lcom/ninja/engine/oooOOOoo;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oo0ooo0;->OooOoo0(Lcom/ninja/engine/oooOOOoo;Ljava/lang/Appendable;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public OooOo0(Ljava/io/Reader;)Lcom/ninja/engine/oooOOoo;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oooOOoo;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/oooOOoo;-><init>(Ljava/io/Reader;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/ninja/engine/oo0ooo0;->OooOO0O:Z

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oooOOoo;->oo000o(Z)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public OooOo0O(Ljava/io/Writer;)Lcom/ninja/engine/oooOoOOo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, ")]}\'\n"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    new-instance v0, Lcom/ninja/engine/oooOoOOo;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lcom/ninja/engine/oooOoOOo;-><init>(Ljava/io/Writer;)V

    .line 13
    .line 14
    .line 15
    iget-boolean p1, p0, Lcom/ninja/engine/oo0ooo0;->OooOO0:Z

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const-string p1, "  "

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oooOoOOo;->o000oOoO(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-boolean p1, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oO:Z

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oooOoOOo;->OoooOo0(Z)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public OooOo0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOoO(Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oo0ooo0;->OooOooo(Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/lang/Appendable;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public OooOoO0(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0ooo0;->OooOo(Lcom/ninja/engine/oooOOOoo;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oo0ooo0;->OooOoO(Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public OooOoOO(Lcom/ninja/engine/oooOOOoo;Lcom/ninja/engine/oooOoOOo;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOo0;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/oooOoOOo;->OooOOO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p2, v1}, Lcom/ninja/engine/oooOoOOo;->OoooOOO(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/ninja/engine/oooOoOOo;->OooOO0o()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-boolean v2, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oo:Z

    .line 14
    .line 15
    invoke-virtual {p2, v2}, Lcom/ninja/engine/oooOoOOo;->OoooOO0(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/ninja/engine/oooOoOOo;->OooOO0O()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-boolean v3, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oO:Z

    .line 23
    .line 24
    invoke-virtual {p2, v3}, Lcom/ninja/engine/oooOoOOo;->OoooOo0(Z)V

    .line 25
    .line 26
    .line 27
    :try_start_0
    invoke-static {p1, p2}, Lcom/ninja/engine/Jv;->OooO0O0(Lcom/ninja/engine/oooOOOoo;Lcom/ninja/engine/oooOoOOo;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, v0}, Lcom/ninja/engine/oooOoOOo;->OoooOOO(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, v1}, Lcom/ninja/engine/oooOoOOo;->OoooOO0(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, v2}, Lcom/ninja/engine/oooOoOOo;->OoooOo0(Z)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p1

    .line 43
    :try_start_1
    new-instance v3, Lcom/ninja/engine/oooOOo0;

    .line 44
    .line 45
    invoke-direct {v3, p1}, Lcom/ninja/engine/oooOOo0;-><init>(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    throw v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    :goto_0
    invoke-virtual {p2, v0}, Lcom/ninja/engine/oooOoOOo;->OoooOOO(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, v1}, Lcom/ninja/engine/oooOoOOo;->OoooOO0(Z)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, v2}, Lcom/ninja/engine/oooOoOOo;->OoooOo0(Z)V

    .line 56
    .line 57
    .line 58
    throw p1
.end method

.method public OooOoo(Ljava/lang/Object;Ljava/lang/Appendable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOo0;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, p1, v0, p2}, Lcom/ninja/engine/oo0ooo0;->OooOooo(Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/lang/Appendable;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object p1, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0ooo0;->OooOoo0(Lcom/ninja/engine/oooOOOoo;Ljava/lang/Appendable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public OooOoo0(Lcom/ninja/engine/oooOOOoo;Ljava/lang/Appendable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOo0;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/Jv;->OooO0OO(Ljava/lang/Appendable;)Ljava/io/Writer;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oo0ooo0;->OooOo0O(Ljava/io/Writer;)Lcom/ninja/engine/oooOoOOo;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0ooo0;->OooOoOO(Lcom/ninja/engine/oooOOOoo;Lcom/ninja/engine/oooOoOOo;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catch_0
    move-exception p1

    .line 14
    new-instance p2, Lcom/ninja/engine/oooOOo0;

    .line 15
    .line 16
    invoke-direct {p2, p1}, Lcom/ninja/engine/oooOOo0;-><init>(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    throw p2
.end method

.method public OooOooO(Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/ninja/engine/oooOoOOo;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOo0;
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/ninja/engine/cC;->OooO0OO(Ljava/lang/reflect/Type;)Lcom/ninja/engine/cC;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oo0ooo0;->OooOOOo(Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p3}, Lcom/ninja/engine/oooOoOOo;->OooOOO0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {p3, v1}, Lcom/ninja/engine/oooOoOOo;->OoooOOO(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p3}, Lcom/ninja/engine/oooOoOOo;->OooOO0o()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-boolean v2, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oo:Z

    .line 22
    .line 23
    invoke-virtual {p3, v2}, Lcom/ninja/engine/oooOoOOo;->OoooOO0(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p3}, Lcom/ninja/engine/oooOoOOo;->OooOO0O()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iget-boolean v3, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oO:Z

    .line 31
    .line 32
    invoke-virtual {p3, v3}, Lcom/ninja/engine/oooOoOOo;->OoooOo0(Z)V

    .line 33
    .line 34
    .line 35
    :try_start_0
    invoke-virtual {p2, p3, p1}, Lcom/ninja/engine/PB;->OooO(Lcom/ninja/engine/oooOoOOo;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3, v0}, Lcom/ninja/engine/oooOoOOo;->OoooOOO(Z)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p3, v1}, Lcom/ninja/engine/oooOoOOo;->OoooOO0(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3, v2}, Lcom/ninja/engine/oooOoOOo;->OoooOo0(Z)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception p1

    .line 51
    :try_start_1
    new-instance p2, Lcom/ninja/engine/oooOOo0;

    .line 52
    .line 53
    invoke-direct {p2, p1}, Lcom/ninja/engine/oooOOo0;-><init>(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    :goto_0
    invoke-virtual {p3, v0}, Lcom/ninja/engine/oooOoOOo;->OoooOOO(Z)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p3, v1}, Lcom/ninja/engine/oooOoOOo;->OoooOO0(Z)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p3, v2}, Lcom/ninja/engine/oooOoOOo;->OoooOo0(Z)V

    .line 64
    .line 65
    .line 66
    throw p1
.end method

.method public OooOooo(Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/lang/Appendable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/ninja/engine/oooOOo0;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {p3}, Lcom/ninja/engine/Jv;->OooO0OO(Ljava/lang/Appendable;)Ljava/io/Writer;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p0, p3}, Lcom/ninja/engine/oo0ooo0;->OooOo0O(Ljava/io/Writer;)Lcom/ninja/engine/oooOoOOo;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/oo0ooo0;->OooOooO(Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/ninja/engine/oooOoOOo;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catch_0
    move-exception p1

    .line 14
    new-instance p2, Lcom/ninja/engine/oooOOo0;

    .line 15
    .line 16
    invoke-direct {p2, p1}, Lcom/ninja/engine/oooOOo0;-><init>(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    throw p2
.end method

.method public Oooo000(Ljava/lang/Object;)Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/ninja/engine/oooOOo0o;->OooOOoo:Lcom/ninja/engine/oooOOo0o;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/oo0ooo0;->Oooo00O(Ljava/lang/Object;Ljava/lang/reflect/Type;)Lcom/ninja/engine/oooOOOoo;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public Oooo00O(Ljava/lang/Object;Ljava/lang/reflect/Type;)Lcom/ninja/engine/oooOOOoo;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oooOoOOO;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oooOoOOO;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/oo0ooo0;->OooOooO(Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/ninja/engine/oooOoOOo;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/oooOoOOO;->o00oO0O()Lcom/ninja/engine/oooOOOoo;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "{serializeNulls:"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/ninja/engine/oo0ooo0;->OooO0oO:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ",factories:"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/oo0ooo0;->OooO0OO:Ljava/util/List;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ",instanceCreators:"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/ninja/engine/oo0ooo0;->OooO0Oo:Lcom/ninja/engine/oO00oOOo;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, "}"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method
