.class public Lcom/ninja/engine/oOooOoo0$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOooOoo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# instance fields
.field public final OooO00o:Ljava/security/Signature;

.field public final OooO0O0:Ljavax/crypto/Cipher;

.field public final OooO0OO:Ljavax/crypto/Mac;


# direct methods
.method public constructor <init>(Ljava/security/Signature;)V
    .locals 0
    .param p1    # Ljava/security/Signature;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO00o:Ljava/security/Signature;

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO0O0:Ljavax/crypto/Cipher;

    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO0OO:Ljavax/crypto/Mac;

    return-void
.end method

.method public constructor <init>(Ljavax/crypto/Cipher;)V
    .locals 0
    .param p1    # Ljavax/crypto/Cipher;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO0O0:Ljavax/crypto/Cipher;

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO00o:Ljava/security/Signature;

    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO0OO:Ljavax/crypto/Mac;

    return-void
.end method

.method public constructor <init>(Ljavax/crypto/Mac;)V
    .locals 0
    .param p1    # Ljavax/crypto/Mac;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO0OO:Ljavax/crypto/Mac;

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO0O0:Ljavax/crypto/Cipher;

    iput-object p1, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO00o:Ljava/security/Signature;

    return-void
.end method


# virtual methods
.method public OooO00o()Ljavax/crypto/Cipher;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO0O0:Ljavax/crypto/Cipher;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()Ljavax/crypto/Mac;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO0OO:Ljavax/crypto/Mac;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Ljava/security/Signature;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOooOoo0$OooO0o0;->OooO00o:Ljava/security/Signature;

    .line 2
    .line 3
    return-object v0
.end method
