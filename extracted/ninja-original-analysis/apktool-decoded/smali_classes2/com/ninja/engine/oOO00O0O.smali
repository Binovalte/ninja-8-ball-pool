.class public final Lcom/ninja/engine/oOO00O0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0OOOo;


# annotations
.annotation build Lcom/ninja/engine/oOoOo0oo;
.end annotation


# static fields
.field public static final OooO00o:Lcom/ninja/engine/oOO00O0O;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO00O0O;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oOO00O0O;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oOO00O0O;->OooO00o:Lcom/ninja/engine/oOO00O0O;

    .line 7
    .line 8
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


# virtual methods
.method public OooO00o(Ljava/nio/file/Path;Ljava/nio/file/Path;Z)Lcom/ninja/engine/oO0OOo0;
    .locals 4
    .param p1    # Ljava/nio/file/Path;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/nio/file/Path;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "target"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/ninja/engine/O0OO0;->OooO00o:Lcom/ninja/engine/O0OO0;

    .line 12
    .line 13
    invoke-virtual {v0, p3}, Lcom/ninja/engine/O0OO0;->OooO00o(Z)[Ljava/nio/file/LinkOption;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    array-length v0, p3

    .line 18
    invoke-static {p3, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, [Ljava/nio/file/LinkOption;

    .line 23
    .line 24
    array-length v1, v0

    .line 25
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, [Ljava/nio/file/LinkOption;

    .line 30
    .line 31
    invoke-static {p1, v0}, Lcom/ninja/engine/oOO00;->OooO00o(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    new-array v1, v0, [Ljava/nio/file/LinkOption;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-static {}, Lcom/ninja/engine/oOO00O00;->OooO00o()Ljava/nio/file/LinkOption;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    aput-object v3, v1, v2

    .line 46
    .line 47
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, [Ljava/nio/file/LinkOption;

    .line 52
    .line 53
    invoke-static {p2, v0}, Lcom/ninja/engine/oOO00;->OooO00o(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    :cond_0
    array-length v0, p3

    .line 60
    invoke-static {p3, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, [Ljava/nio/file/CopyOption;

    .line 65
    .line 66
    array-length v0, p3

    .line 67
    invoke-static {p3, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    check-cast p3, [Ljava/nio/file/CopyOption;

    .line 72
    .line 73
    invoke-static {p1, p2, p3}, Lcom/ninja/engine/oOO00O0;->OooO00o(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    const-string p2, "copy(...)"

    .line 78
    .line 79
    invoke-static {p1, p2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    sget-object p1, Lcom/ninja/engine/oO0OOo0;->OooOOoo:Lcom/ninja/engine/oO0OOo0;

    .line 83
    .line 84
    return-object p1
.end method
