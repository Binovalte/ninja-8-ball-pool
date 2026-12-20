.class public final enum Lcom/ninja/engine/k9$OooOO0O;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/k9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "OooOO0O"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/ninja/engine/k9$OooOO0O;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum OooOOoo:Lcom/ninja/engine/k9$OooOO0O;

.field public static final OooOo0:I = 0x0

.field public static final enum OooOo00:Lcom/ninja/engine/k9$OooOO0O;

.field public static final OooOo0O:I = 0x1

.field public static final synthetic OooOo0o:[Lcom/ninja/engine/k9$OooOO0O;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/ninja/engine/k9$OooOO0O;

    .line 2
    .line 3
    const-string v1, "TOP"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/k9$OooOO0O;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/ninja/engine/k9$OooOO0O;->OooOOoo:Lcom/ninja/engine/k9$OooOO0O;

    .line 10
    .line 11
    new-instance v1, Lcom/ninja/engine/k9$OooOO0O;

    .line 12
    .line 13
    const-string v3, "BOTTOM"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4}, Lcom/ninja/engine/k9$OooOO0O;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/ninja/engine/k9$OooOO0O;->OooOo00:Lcom/ninja/engine/k9$OooOO0O;

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    new-array v3, v3, [Lcom/ninja/engine/k9$OooOO0O;

    .line 23
    .line 24
    aput-object v0, v3, v2

    .line 25
    .line 26
    aput-object v1, v3, v4

    .line 27
    .line 28
    sput-object v3, Lcom/ninja/engine/k9$OooOO0O;->OooOo0o:[Lcom/ninja/engine/k9$OooOO0O;

    .line 29
    .line 30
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

.method public static valueOf(Ljava/lang/String;)Lcom/ninja/engine/k9$OooOO0O;
    .locals 1

    .line 1
    const-class v0, Lcom/ninja/engine/k9$OooOO0O;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/ninja/engine/k9$OooOO0O;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/ninja/engine/k9$OooOO0O;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/k9$OooOO0O;->OooOo0o:[Lcom/ninja/engine/k9$OooOO0O;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/ninja/engine/k9$OooOO0O;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/ninja/engine/k9$OooOO0O;

    .line 8
    .line 9
    return-object v0
.end method
