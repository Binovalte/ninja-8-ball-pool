.class public Lcom/ninja/engine/TT;
.super Landroid/app/Activity;
.source "SourceFile"


# annotations
.annotation build Lcom/yworks/util/annotation/Obfuscation;
.end annotation


# static fields
.field public static OooOOoo:F = 7.0f


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO00o(I)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/TT;->OooOO0O(I)V

    return-void
.end method

.method public static synthetic OooO0O0(I)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/TT;->OooOO0o(I)V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/TT;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/TT;->OooO(I)V

    return-void
.end method

.method public static synthetic OooO0Oo(I)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/TT;->OooO0oo(I)V

    return-void
.end method

.method public static synthetic OooO0o0(I)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/TT;->OooOO0(I)V

    return-void
.end method

.method public static synthetic OooO0oo(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOO0(I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-string p0, "Unknown Error"

    .line 6
    .line 7
    :goto_0
    invoke-static {v1, p0, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 12
    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v2, 0x1

    .line 16
    if-ne p0, v2, :cond_1

    .line 17
    .line 18
    const-string p0, "Wrong Password"

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const-string p0, "Login Successful"

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_1
    return-void
.end method

.method public static synthetic OooOO0O(I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p0, :cond_3

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq p0, v2, :cond_2

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq p0, v2, :cond_1

    .line 10
    .line 11
    const/16 v2, 0x9

    .line 12
    .line 13
    if-eq p0, v2, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const-string p0, "Login Successful"

    .line 17
    .line 18
    :goto_0
    invoke-static {v1, p0, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const-string p0, "Username Already Exists"

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const-string p0, "Wrong Password"

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    const-string p0, "Unknown Error"

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    return-void
.end method

.method public static synthetic OooOO0o(I)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p0, :cond_3

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-eq p0, v2, :cond_2

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq p0, v2, :cond_1

    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    if-eq p0, v2, :cond_0

    .line 13
    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v3, "Time left: "

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p0, "ms"

    .line 28
    .line 29
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    :goto_0
    invoke-static {v1, p0, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    const-string p0, "Key Expired"

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const-string p0, "Device changed"

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const-string p0, "Key not found"

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    const-string p0, "Unknown Error"

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :goto_1
    return-void
.end method


# virtual methods
.method public final synthetic OooO(I)V
    .locals 2

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    const-string p1, "Refreshed!"

    .line 7
    .line 8
    :goto_0
    invoke-static {p0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const-string p1, "Failed Refresh!"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :goto_1
    return-void
.end method

.method public final OooO0o()V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "downloadDir"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/PT;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/ninja/engine/PT;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, ""

    .line 14
    .line 15
    invoke-static {v0, v2, v2, v1}, Lcom/ninja/engine/IT;->OooOOo(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Lcom/ninja/engine/LT;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final OooO0oO()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/ninja/engine/IT;->OooOoo()V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/ninja/engine/IT;->OooO00o:F

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "Version: "

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final OooOOO()V
    .locals 2

    .line 1
    const-string v0, "https://msultan.com/"

    .line 2
    .line 3
    const-string v1, "test"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/IT;->OooOo0o(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final OooOOO0()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/OT;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/OT;-><init>(Lcom/ninja/engine/TT;)V

    .line 4
    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-static {v1, v2, v0}, Lcom/ninja/engine/IT;->OooOoO0(Ljava/lang/String;ILcom/ninja/engine/LT;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final OooOOOO()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/RT;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/RT;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "xAdminToken0123"

    .line 7
    .line 8
    invoke-static {v1, v0}, Lcom/ninja/engine/IT;->OooOOO(Ljava/lang/String;Lcom/ninja/engine/LT;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final OooOOOo()V
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/ZT;

    .line 2
    .line 3
    const-string v1, "KeyUserName"

    .line 4
    .line 5
    const-string v2, "KeyPassWord"

    .line 6
    .line 7
    const-string v3, ""

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2}, Lcom/ninja/engine/ZT;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/ST;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/ninja/engine/ST;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "xAdminToken0123"

    .line 18
    .line 19
    const/16 v3, 0xe10

    .line 20
    .line 21
    invoke-static {v2, v0, v3, v1}, Lcom/ninja/engine/IT;->OooOo00(Ljava/lang/String;Lcom/ninja/engine/ZT;ILcom/ninja/engine/LT;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final OooOOo0()V
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/ZT;

    .line 2
    .line 3
    const-string v1, "MyUsername"

    .line 4
    .line 5
    const-string v2, "MyPassword"

    .line 6
    .line 7
    const-string v3, "deviceUID"

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2}, Lcom/ninja/engine/ZT;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/QT;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/ninja/engine/QT;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/ninja/engine/IT;->OooOo(Lcom/ninja/engine/ZT;Lcom/ninja/engine/LT;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
