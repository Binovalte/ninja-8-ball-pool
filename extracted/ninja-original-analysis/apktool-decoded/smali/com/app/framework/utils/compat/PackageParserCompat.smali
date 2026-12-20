.class public Lcom/app/framework/utils/compat/PackageParserCompat;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final API_LEVEL:I

.field public static final GIDS:[I

.field private static final myUserId:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [I

    sput-object v0, Lcom/app/framework/utils/compat/PackageParserCompat;->GIDS:[I

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    sput v0, Lcom/app/framework/utils/compat/PackageParserCompat;->API_LEVEL:I

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static collectCertificates(Landroid/content/pm/PackageParser;Landroid/content/pm/PackageParser$Package;I)V
    .locals 4

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isPie()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const-class p0, Lcom/ninja/engine/dy;

    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/dy;

    invoke-interface {p0, p1, v2}, Lcom/ninja/engine/dy;->collectCertificates(Landroid/content/pm/PackageParser$Package;Z)Ljava/lang/Void;

    goto :goto_0

    :cond_0
    sget v0, Lcom/app/framework/utils/compat/PackageParserCompat;->API_LEVEL:I

    const/16 v3, 0x18

    if-lt v0, v3, :cond_1

    const-class p0, Lcom/ninja/engine/ooooOOO0;

    invoke-static {p0, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/ooooOOO0;

    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/ooooOOO0;->collectCertificates(Landroid/content/pm/PackageParser$Package;I)Ljava/lang/Void;

    goto :goto_0

    :cond_1
    const/16 v1, 0x17

    if-lt v0, v1, :cond_2

    const-class v0, Lcom/ninja/engine/oo0OoOO;

    invoke-static {v0, p0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/oo0OoOO;

    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/oo0OoOO;->collectCertificates(Landroid/content/pm/PackageParser$Package;I)Ljava/lang/Void;

    goto :goto_0

    :cond_2
    const/16 v1, 0x16

    if-lt v0, v1, :cond_3

    const-class v0, Lcom/ninja/engine/OooOOOO;

    invoke-static {v0, p0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/OooOOOO;

    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/OooOOOO;->collectCertificates(Landroid/content/pm/PackageParser$Package;I)Ljava/lang/Void;

    goto :goto_0

    :cond_3
    const/16 v1, 0x15

    if-lt v0, v1, :cond_4

    const-class v0, Lcom/ninja/engine/oO0oo0oo;

    invoke-static {v0, p0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/oO0oo0oo;

    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/oO0oo0oo;->collectCertificates(Landroid/content/pm/PackageParser$Package;I)Ljava/lang/Void;

    goto :goto_0

    :cond_4
    const-class v0, Lcom/ninja/engine/sU;

    const/4 v1, 0x0

    invoke-static {v0, p0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/sU;

    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/sU;->collectCertificates(Landroid/content/pm/PackageParser$Package;I)Ljava/lang/Void;

    :goto_0
    return-void
.end method

.method public static createParser(Ljava/io/File;)Landroid/content/pm/PackageParser;
    .locals 3

    sget p0, Lcom/app/framework/utils/compat/PackageParserCompat;->API_LEVEL:I

    const/16 v0, 0x17

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-lt p0, v0, :cond_0

    const-class p0, Lcom/ninja/engine/ooO00ooo;

    invoke-static {p0, v2, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/ooO00ooo;

    invoke-interface {p0}, Lcom/ninja/engine/ooO00ooo;->_new()Landroid/content/pm/PackageParser;

    move-result-object p0

    return-object p0

    :cond_0
    const/16 v0, 0x16

    if-lt p0, v0, :cond_1

    const-class p0, Lcom/ninja/engine/o0OO0oo0;

    invoke-static {p0, v2, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/o0OO0oo0;

    invoke-interface {p0}, Lcom/ninja/engine/o0OO0oo0;->_new()Landroid/content/pm/PackageParser;

    move-result-object p0

    return-object p0

    :cond_1
    const/16 v0, 0x15

    if-lt p0, v0, :cond_2

    const-class p0, Lcom/ninja/engine/oOOoOO0o;

    invoke-static {p0, v2, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/oOOoOO0o;

    invoke-interface {p0}, Lcom/ninja/engine/oOOoOO0o;->_new()Landroid/content/pm/PackageParser;

    move-result-object p0

    return-object p0

    :cond_2
    return-object v2
.end method

.method public static parsePackage(Landroid/content/pm/PackageParser;Ljava/io/File;I)Landroid/content/pm/PackageParser$Package;
    .locals 3

    sget v0, Lcom/app/framework/utils/compat/PackageParserCompat;->API_LEVEL:I

    const/16 v1, 0x17

    const/4 v2, 0x1

    if-lt v0, v1, :cond_0

    const-class v0, Lcom/ninja/engine/oo0OoOO;

    invoke-static {v0, p0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/oo0OoOO;

    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/oo0OoOO;->parsePackage(Ljava/io/File;I)Landroid/content/pm/PackageParser$Package;

    move-result-object p0

    return-object p0

    :cond_0
    const/16 v1, 0x16

    if-lt v0, v1, :cond_1

    const-class v0, Lcom/ninja/engine/OooOOOO;

    invoke-static {v0, p0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/OooOOOO;

    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/OooOOOO;->parsePackage(Ljava/io/File;I)Landroid/content/pm/PackageParser$Package;

    move-result-object p0

    return-object p0

    :cond_1
    const/16 v1, 0x15

    if-lt v0, v1, :cond_2

    const-class v0, Lcom/ninja/engine/oO0oo0oo;

    invoke-static {v0, p0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/oO0oo0oo;

    invoke-interface {p0, p1, p2}, Lcom/ninja/engine/oO0oo0oo;->parsePackage(Ljava/io/File;I)Landroid/content/pm/PackageParser$Package;

    move-result-object p0

    return-object p0

    :cond_2
    const-class v0, Lcom/ninja/engine/sU;

    invoke-static {v0, p0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/sU;

    new-instance v0, Landroid/util/DisplayMetrics;

    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    const/4 v1, 0x0

    invoke-interface {p0, p1, v1, v0, p2}, Lcom/ninja/engine/sU;->parsePackage(Ljava/io/File;Ljava/lang/String;Landroid/util/DisplayMetrics;I)Landroid/content/pm/PackageParser$Package;

    move-result-object p0

    return-object p0
.end method
