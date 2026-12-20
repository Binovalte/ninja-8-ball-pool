.class public final enum Lcom/app/framework/utils/compat/BuildCompat$ROMType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/utils/compat/BuildCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ROMType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/app/framework/utils/compat/BuildCompat$ROMType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/app/framework/utils/compat/BuildCompat$ROMType;

.field public static final enum COLOR_OS:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

.field public static final enum EMUI:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

.field public static final enum FLYME:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

.field public static final enum LETV:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

.field public static final enum MIUI:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

.field public static final enum OTHER:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

.field public static final enum SAMSUNG:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

.field public static final enum VIVO:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

.field public static final enum _360:Lcom/app/framework/utils/compat/BuildCompat$ROMType;


# direct methods
.method private static synthetic $values()[Lcom/app/framework/utils/compat/BuildCompat$ROMType;
    .locals 3

    const/16 v0, 0x9

    new-array v0, v0, [Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    sget-object v1, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->EMUI:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->MIUI:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->FLYME:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->COLOR_OS:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->LETV:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->VIVO:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->_360:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->SAMSUNG:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const/4 v2, 0x7

    aput-object v1, v0, v2

    sget-object v1, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->OTHER:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const/16 v2, 0x8

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const-string v1, "EMUI"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->EMUI:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    new-instance v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const-string v1, "MIUI"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->MIUI:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    new-instance v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const-string v1, "FLYME"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->FLYME:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    new-instance v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const-string v1, "COLOR_OS"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->COLOR_OS:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    new-instance v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const-string v1, "LETV"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->LETV:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    new-instance v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const-string v1, "VIVO"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->VIVO:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    new-instance v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const-string v1, "_360"

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->_360:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    new-instance v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const-string v1, "SAMSUNG"

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->SAMSUNG:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    new-instance v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    const-string v1, "OTHER"

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->OTHER:Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->$values()[Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    move-result-object v0

    sput-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->$VALUES:[Lcom/app/framework/utils/compat/BuildCompat$ROMType;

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

.method public static valueOf(Ljava/lang/String;)Lcom/app/framework/utils/compat/BuildCompat$ROMType;
    .locals 1

    const-class v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    return-object p0
.end method

.method public static values()[Lcom/app/framework/utils/compat/BuildCompat$ROMType;
    .locals 1

    sget-object v0, Lcom/app/framework/utils/compat/BuildCompat$ROMType;->$VALUES:[Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    invoke-virtual {v0}, [Lcom/app/framework/utils/compat/BuildCompat$ROMType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/app/framework/utils/compat/BuildCompat$ROMType;

    return-object v0
.end method
