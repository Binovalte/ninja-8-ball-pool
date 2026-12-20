.class final enum Lcom/app/framework/BlackBoxCore$ProcessType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/BlackBoxCore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ProcessType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/app/framework/BlackBoxCore$ProcessType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/app/framework/BlackBoxCore$ProcessType;

.field public static final enum BAppClient:Lcom/app/framework/BlackBoxCore$ProcessType;

.field public static final enum Main:Lcom/app/framework/BlackBoxCore$ProcessType;

.field public static final enum Server:Lcom/app/framework/BlackBoxCore$ProcessType;


# direct methods
.method private static synthetic $values()[Lcom/app/framework/BlackBoxCore$ProcessType;
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Lcom/app/framework/BlackBoxCore$ProcessType;

    sget-object v1, Lcom/app/framework/BlackBoxCore$ProcessType;->Server:Lcom/app/framework/BlackBoxCore$ProcessType;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/BlackBoxCore$ProcessType;->BAppClient:Lcom/app/framework/BlackBoxCore$ProcessType;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/BlackBoxCore$ProcessType;->Main:Lcom/app/framework/BlackBoxCore$ProcessType;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/app/framework/BlackBoxCore$ProcessType;

    const-string v1, "Server"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/app/framework/BlackBoxCore$ProcessType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/BlackBoxCore$ProcessType;->Server:Lcom/app/framework/BlackBoxCore$ProcessType;

    new-instance v0, Lcom/app/framework/BlackBoxCore$ProcessType;

    const-string v1, "BAppClient"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/app/framework/BlackBoxCore$ProcessType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/BlackBoxCore$ProcessType;->BAppClient:Lcom/app/framework/BlackBoxCore$ProcessType;

    new-instance v0, Lcom/app/framework/BlackBoxCore$ProcessType;

    const-string v1, "Main"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/app/framework/BlackBoxCore$ProcessType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/BlackBoxCore$ProcessType;->Main:Lcom/app/framework/BlackBoxCore$ProcessType;

    invoke-static {}, Lcom/app/framework/BlackBoxCore$ProcessType;->$values()[Lcom/app/framework/BlackBoxCore$ProcessType;

    move-result-object v0

    sput-object v0, Lcom/app/framework/BlackBoxCore$ProcessType;->$VALUES:[Lcom/app/framework/BlackBoxCore$ProcessType;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/app/framework/BlackBoxCore$ProcessType;
    .locals 1

    const-class v0, Lcom/app/framework/BlackBoxCore$ProcessType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/app/framework/BlackBoxCore$ProcessType;

    return-object p0
.end method

.method public static values()[Lcom/app/framework/BlackBoxCore$ProcessType;
    .locals 1

    sget-object v0, Lcom/app/framework/BlackBoxCore$ProcessType;->$VALUES:[Lcom/app/framework/BlackBoxCore$ProcessType;

    invoke-virtual {v0}, [Lcom/app/framework/BlackBoxCore$ProcessType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/app/framework/BlackBoxCore$ProcessType;

    return-object v0
.end method
