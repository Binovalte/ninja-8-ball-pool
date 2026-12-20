.class public final Lcom/ninja/engine/oOO0ooOO$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOO0ooOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0o0"
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/String;

.field public final OooO0O0:J

.field public final OooO0OO:[J

.field public final OooO0Oo:[Ljava/io/File;

.field public final synthetic OooO0o0:Lcom/ninja/engine/oOO0ooOO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOO0ooOO;Ljava/lang/String;J[Ljava/io/File;[J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO0o0:Lcom/ninja/engine/oOO0ooOO;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO00o:Ljava/lang/String;

    iput-wide p3, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO0O0:J

    iput-object p5, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO0Oo:[Ljava/io/File;

    iput-object p6, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO0OO:[J

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oOO0ooOO;Ljava/lang/String;J[Ljava/io/File;[JLcom/ninja/engine/oOO0ooOO$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct/range {p0 .. p6}, Lcom/ninja/engine/oOO0ooOO$OooO0o0;-><init>(Lcom/ninja/engine/oOO0ooOO;Ljava/lang/String;J[Ljava/io/File;[J)V

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oOO0ooOO$OooO0OO;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO0o0:Lcom/ninja/engine/oOO0ooOO;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO00o:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO0O0:J

    .line 6
    .line 7
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/oOO0ooOO;->OooO0O0(Lcom/ninja/engine/oOO0ooOO;Ljava/lang/String;J)Lcom/ninja/engine/oOO0ooOO$OooO0OO;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public OooO0O0(I)Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO0Oo:[Ljava/io/File;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public OooO0OO(I)J
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO0OO:[J

    .line 2
    .line 3
    aget-wide v1, v0, p1

    .line 4
    .line 5
    return-wide v1
.end method

.method public OooO0Oo(I)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/FileInputStream;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oOO0ooOO$OooO0o0;->OooO0Oo:[Ljava/io/File;

    .line 4
    .line 5
    aget-object p1, v1, p1

    .line 6
    .line 7
    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lcom/ninja/engine/oOO0ooOO;->OooO0OO(Ljava/io/InputStream;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
