.class public final Lcom/ninja/engine/sr$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/sr;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# static fields
.field public static final synthetic OooO00o:Lcom/ninja/engine/sr$OooO00o;

.field public static final OooO0O0:Lcom/ninja/engine/sr;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0OO:Lcom/ninja/engine/sr;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/sr$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/sr$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/sr$OooO00o;->OooO00o:Lcom/ninja/engine/sr$OooO00o;

    .line 7
    .line 8
    new-instance v0, Lcom/ninja/engine/Yu;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/ninja/engine/Yu;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/sr$OooO00o;->OooO0O0:Lcom/ninja/engine/sr;

    .line 14
    .line 15
    new-instance v0, Lcom/ninja/engine/Zu;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/ninja/engine/Zu;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/ninja/engine/sr$OooO00o;->OooO0OO:Lcom/ninja/engine/sr;

    .line 21
    .line 22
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

.method public static synthetic OooO0O0(Lcom/ninja/engine/sr$OooO00o;JJILjava/lang/Object;)Lcom/ninja/engine/sr;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const-wide/16 p1, 0x0

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    const-wide p3, 0x7fffffffffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/ninja/engine/sr$OooO00o;->OooO00o(JJ)Lcom/ninja/engine/sr;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method


# virtual methods
.method public final OooO00o(JJ)Lcom/ninja/engine/sr;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/av;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/ninja/engine/av;-><init>(JJ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final OooO0OO()Lcom/ninja/engine/sr;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/sr$OooO00o;->OooO0O0:Lcom/ninja/engine/sr;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0Oo()Lcom/ninja/engine/sr;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/sr$OooO00o;->OooO0OO:Lcom/ninja/engine/sr;

    .line 2
    .line 3
    return-object v0
.end method
