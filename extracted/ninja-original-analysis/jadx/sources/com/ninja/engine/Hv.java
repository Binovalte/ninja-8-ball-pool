package com.ninja.engine;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class Hv extends OO0<InputStream> {
    public static final int OooOo = 2;
    public static final int OooOo0o = 1;
    public static final int OooOoO = 4;
    public static final int OooOoO0 = 3;
    public static final int OooOoOO = 5;
    public static final UriMatcher OooOoo0;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        OooOoo0 = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public Hv(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    public final InputStream OooO(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int iMatch = OooOoo0.match(uri);
        if (iMatch != 1) {
            if (iMatch == 3) {
                return OooOO0(contentResolver, uri);
            }
            if (iMatch != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uriLookupContact != null) {
            return OooOO0(contentResolver, uriLookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0
    @InterfaceC1485da
    public Class<InputStream> OooO00o() {
        return InputStream.class;
    }

    @Override // com.ninja.engine.OO0
    /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
    public void OooO0OO(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.ninja.engine.OO0
    /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
    public InputStream OooO0o0(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream inputStreamOooO = OooO(uri, contentResolver);
        if (inputStreamOooO != null) {
            return inputStreamOooO;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }

    public final InputStream OooOO0(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }
}
