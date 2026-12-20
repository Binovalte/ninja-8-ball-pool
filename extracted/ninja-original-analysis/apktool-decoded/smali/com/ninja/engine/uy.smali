.class public final Lcom/ninja/engine/uy;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/uy$OooO0o0;,
        Lcom/ninja/engine/uy$OooO0OO;,
        Lcom/ninja/engine/uy$OooO0O0;,
        Lcom/ninja/engine/uy$OooO00o;,
        Lcom/ninja/engine/uy$OooO0o;,
        Lcom/ninja/engine/uy$OooO0Oo;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x2

.field public static final OooO00o:Lcom/ninja/engine/ty;

.field public static final OooO0O0:Lcom/ninja/engine/ty;

.field public static final OooO0OO:Lcom/ninja/engine/ty;

.field public static final OooO0Oo:Lcom/ninja/engine/ty;

.field public static final OooO0o:Lcom/ninja/engine/ty;

.field public static final OooO0o0:Lcom/ninja/engine/ty;

.field public static final OooO0oO:I = 0x0

.field public static final OooO0oo:I = 0x1


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/uy$OooO0o0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/uy$OooO0o0;-><init>(Lcom/ninja/engine/uy$OooO0OO;Z)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/uy;->OooO00o:Lcom/ninja/engine/ty;

    .line 9
    .line 10
    new-instance v0, Lcom/ninja/engine/uy$OooO0o0;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {v0, v1, v3}, Lcom/ninja/engine/uy$OooO0o0;-><init>(Lcom/ninja/engine/uy$OooO0OO;Z)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/ninja/engine/uy;->OooO0O0:Lcom/ninja/engine/ty;

    .line 17
    .line 18
    new-instance v0, Lcom/ninja/engine/uy$OooO0o0;

    .line 19
    .line 20
    sget-object v1, Lcom/ninja/engine/uy$OooO0O0;->OooO00o:Lcom/ninja/engine/uy$OooO0O0;

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/uy$OooO0o0;-><init>(Lcom/ninja/engine/uy$OooO0OO;Z)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lcom/ninja/engine/uy;->OooO0OO:Lcom/ninja/engine/ty;

    .line 26
    .line 27
    new-instance v0, Lcom/ninja/engine/uy$OooO0o0;

    .line 28
    .line 29
    invoke-direct {v0, v1, v3}, Lcom/ninja/engine/uy$OooO0o0;-><init>(Lcom/ninja/engine/uy$OooO0OO;Z)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lcom/ninja/engine/uy;->OooO0Oo:Lcom/ninja/engine/ty;

    .line 33
    .line 34
    new-instance v0, Lcom/ninja/engine/uy$OooO0o0;

    .line 35
    .line 36
    sget-object v1, Lcom/ninja/engine/uy$OooO00o;->OooO0O0:Lcom/ninja/engine/uy$OooO00o;

    .line 37
    .line 38
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/uy$OooO0o0;-><init>(Lcom/ninja/engine/uy$OooO0OO;Z)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/ninja/engine/uy;->OooO0o0:Lcom/ninja/engine/ty;

    .line 42
    .line 43
    sget-object v0, Lcom/ninja/engine/uy$OooO0o;->OooO0O0:Lcom/ninja/engine/uy$OooO0o;

    .line 44
    .line 45
    sput-object v0, Lcom/ninja/engine/uy;->OooO0o:Lcom/ninja/engine/ty;

    .line 46
    .line 47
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

.method public static OooO00o(I)I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_1

    .line 3
    .line 4
    if-eq p0, v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    return v0
.end method

.method public static OooO0O0(I)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_1

    .line 3
    .line 4
    if-eq p0, v0, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p0, v1, :cond_0

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    :pswitch_0
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_1
    :pswitch_1
    return v0

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
