.class public final enum Lcom/ninja/engine/k9$OooOO0o;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/k9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "OooOO0o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/ninja/engine/k9$OooOO0o;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo:I = 0x1

.field public static final enum OooOo0:Lcom/ninja/engine/k9$OooOO0o;

.field public static final enum OooOo00:Lcom/ninja/engine/k9$OooOO0o;

.field public static final enum OooOo0O:Lcom/ninja/engine/k9$OooOO0o;

.field public static final OooOo0o:I = 0x0

.field public static final synthetic OooOoO:[Lcom/ninja/engine/k9$OooOO0o;

.field public static final OooOoO0:I = 0x2


# instance fields
.field public final OooOOoo:F


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/ninja/engine/k9$OooOO0o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/high16 v2, 0x3e800000    # 0.25f

    .line 5
    .line 6
    const-string v3, "LEFT"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/ninja/engine/k9$OooOO0o;-><init>(Ljava/lang/String;IF)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/ninja/engine/k9$OooOO0o;->OooOo00:Lcom/ninja/engine/k9$OooOO0o;

    .line 12
    .line 13
    new-instance v2, Lcom/ninja/engine/k9$OooOO0o;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const/high16 v4, 0x3f000000    # 0.5f

    .line 17
    .line 18
    const-string v5, "CENTER"

    .line 19
    .line 20
    invoke-direct {v2, v5, v3, v4}, Lcom/ninja/engine/k9$OooOO0o;-><init>(Ljava/lang/String;IF)V

    .line 21
    .line 22
    .line 23
    sput-object v2, Lcom/ninja/engine/k9$OooOO0o;->OooOo0:Lcom/ninja/engine/k9$OooOO0o;

    .line 24
    .line 25
    new-instance v4, Lcom/ninja/engine/k9$OooOO0o;

    .line 26
    .line 27
    const/4 v5, 0x2

    .line 28
    const/high16 v6, 0x3f400000    # 0.75f

    .line 29
    .line 30
    const-string v7, "RIGHT"

    .line 31
    .line 32
    invoke-direct {v4, v7, v5, v6}, Lcom/ninja/engine/k9$OooOO0o;-><init>(Ljava/lang/String;IF)V

    .line 33
    .line 34
    .line 35
    sput-object v4, Lcom/ninja/engine/k9$OooOO0o;->OooOo0O:Lcom/ninja/engine/k9$OooOO0o;

    .line 36
    .line 37
    const/4 v6, 0x3

    .line 38
    new-array v6, v6, [Lcom/ninja/engine/k9$OooOO0o;

    .line 39
    .line 40
    aput-object v0, v6, v1

    .line 41
    .line 42
    aput-object v2, v6, v3

    .line 43
    .line 44
    aput-object v4, v6, v5

    .line 45
    .line 46
    sput-object v6, Lcom/ninja/engine/k9$OooOO0o;->OooOoO:[Lcom/ninja/engine/k9$OooOO0o;

    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IF)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/ninja/engine/k9$OooOO0o;->OooOOoo:F

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/k9$OooOO0o;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/k9$OooOO0o;->OooOOoo:F

    .line 2
    .line 3
    return p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/ninja/engine/k9$OooOO0o;
    .locals 1

    .line 1
    const-class v0, Lcom/ninja/engine/k9$OooOO0o;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/ninja/engine/k9$OooOO0o;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/ninja/engine/k9$OooOO0o;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/k9$OooOO0o;->OooOoO:[Lcom/ninja/engine/k9$OooOO0o;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/ninja/engine/k9$OooOO0o;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/ninja/engine/k9$OooOO0o;

    .line 8
    .line 9
    return-object v0
.end method
