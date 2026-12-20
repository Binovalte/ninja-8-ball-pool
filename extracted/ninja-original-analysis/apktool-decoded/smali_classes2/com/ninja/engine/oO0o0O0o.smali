.class public final enum Lcom/ninja/engine/oO0o0O0o;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/qt;
    version = "1.3"
.end annotation

.annotation build Lcom/ninja/engine/ui;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/ninja/engine/oO0o0O0o;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum OooOOoo:Lcom/ninja/engine/oO0o0O0o;

.field public static final enum OooOo0:Lcom/ninja/engine/oO0o0O0o;

.field public static final enum OooOo00:Lcom/ninja/engine/oO0o0O0o;

.field public static final synthetic OooOo0O:[Lcom/ninja/engine/oO0o0O0o;

.field public static final synthetic OooOo0o:Lcom/ninja/engine/oOo0O000;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0o0O0o;

    .line 2
    .line 3
    const-string v1, "COROUTINE_SUSPENDED"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/oO0o0O0o;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/ninja/engine/oO0o0O0o;->OooOOoo:Lcom/ninja/engine/oO0o0O0o;

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/oO0o0O0o;

    .line 12
    .line 13
    const-string v1, "UNDECIDED"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/oO0o0O0o;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/ninja/engine/oO0o0O0o;->OooOo00:Lcom/ninja/engine/oO0o0O0o;

    .line 20
    .line 21
    new-instance v0, Lcom/ninja/engine/oO0o0O0o;

    .line 22
    .line 23
    const-string v1, "RESUMED"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/oO0o0O0o;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/ninja/engine/oO0o0O0o;->OooOo0:Lcom/ninja/engine/oO0o0O0o;

    .line 30
    .line 31
    invoke-static {}, Lcom/ninja/engine/oO0o0O0o;->OooO0OO()[Lcom/ninja/engine/oO0o0O0o;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/ninja/engine/oO0o0O0o;->OooOo0O:[Lcom/ninja/engine/oO0o0O0o;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/ninja/engine/oOo0O00O;->OooO0OO([Ljava/lang/Enum;)Lcom/ninja/engine/oOo0O000;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/ninja/engine/oO0o0O0o;->OooOo0o:Lcom/ninja/engine/oOo0O000;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic OooO0OO()[Lcom/ninja/engine/oO0o0O0o;
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [Lcom/ninja/engine/oO0o0O0o;

    .line 3
    .line 4
    sget-object v1, Lcom/ninja/engine/oO0o0O0o;->OooOOoo:Lcom/ninja/engine/oO0o0O0o;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lcom/ninja/engine/oO0o0O0o;->OooOo00:Lcom/ninja/engine/oO0o0O0o;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lcom/ninja/engine/oO0o0O0o;->OooOo0:Lcom/ninja/engine/oO0o0O0o;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    return-object v0
.end method

.method public static OooO0Oo()Lcom/ninja/engine/oOo0O000;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oOo0O000<",
            "Lcom/ninja/engine/oO0o0O0o;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0o0O0o;->OooOo0o:Lcom/ninja/engine/oOo0O000;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/ninja/engine/oO0o0O0o;
    .locals 1

    .line 1
    const-class v0, Lcom/ninja/engine/oO0o0O0o;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/ninja/engine/oO0o0O0o;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/ninja/engine/oO0o0O0o;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0o0O0o;->OooOo0O:[Lcom/ninja/engine/oO0o0O0o;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/ninja/engine/oO0o0O0o;

    .line 8
    .line 9
    return-object v0
.end method
