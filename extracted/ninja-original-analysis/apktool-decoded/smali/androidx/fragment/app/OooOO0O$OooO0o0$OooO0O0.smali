.class public final enum Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/OooOO0O$OooO0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

.field public static final enum OooOo0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

.field public static final enum OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

.field public static final synthetic OooOo0O:[Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;-><init>(Ljava/lang/String;I)V

    sput-object v0, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    new-instance v1, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    const-string v3, "ADDING"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;-><init>(Ljava/lang/String;I)V

    sput-object v1, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    new-instance v3, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    const-string v5, "REMOVING"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;-><init>(Ljava/lang/String;I)V

    sput-object v3, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->OooOo0:Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    const/4 v5, 0x3

    new-array v5, v5, [Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->OooOo0O:[Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;
    .locals 1

    const-class v0, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    return-object p0
.end method

.method public static values()[Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;
    .locals 1

    sget-object v0, Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->OooOo0O:[Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    invoke-virtual {v0}, [Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroidx/fragment/app/OooOO0O$OooO0o0$OooO0O0;

    return-object v0
.end method
