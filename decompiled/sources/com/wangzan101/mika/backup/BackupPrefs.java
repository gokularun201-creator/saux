package com.wangzan101.mika.backup;

import androidx.compose.material3.internal.TextFieldImplKt;
import com.wangzan101.mika.settings.KeyCipher;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.BooleanUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: compiled from: BackupPrefs.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002JN\u0010\u000e\u001a&\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u0013J>\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00062\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u0013JJ\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001028\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0018H\u0002R#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/backup/BackupPrefs;", "", "<init>", "()V", "encryptedKeys", "", "", "", "Lcom/wangzan101/mika/backup/BackupPrefs$EncryptedPrefKey;", "getEncryptedKeys", "()Ljava/util/Map;", "aliasFor", "fileName", "key", "transformForExport", "Lkotlin/Triple;", "", "xml", "cipherFor", "Lkotlin/Function1;", "Lcom/wangzan101/mika/settings/KeyCipher;", "transformForImport", "aliases", "transform", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "EncryptedPrefKey", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupPrefs {
    public static final BackupPrefs INSTANCE = new BackupPrefs();
    private static final Map<String, List<EncryptedPrefKey>> encryptedKeys = MapsKt.mapOf(TuplesKt.to("feature_flags.xml", CollectionsKt.listOf((Object[]) new EncryptedPrefKey[]{new EncryptedPrefKey.Exact("speech_doubao_credentials_encrypted", "mika-speech-keys"), new EncryptedPrefKey.Prefix("speech_bailian_key_encrypted_", "mika-speech-keys")})), TuplesKt.to("web_search.xml", CollectionsKt.listOf((Object[]) new EncryptedPrefKey[]{new EncryptedPrefKey.Prefix("api_key_encrypted_", "mika-web-search-key"), new EncryptedPrefKey.Exact("api_key_encrypted", "mika-web-search-key")})), TuplesKt.to("web_fetch.xml", CollectionsKt.listOf(new EncryptedPrefKey.Prefix("api_key_encrypted_", "mika-web-fetch-key"))), TuplesKt.to("mika_call_settings.xml", CollectionsKt.listOf(new EncryptedPrefKey.Exact("volc_credentials_v1", "mika-volc-realtime-calls"))), TuplesKt.to("mika_voice_model_accounts.xml", CollectionsKt.listOf(new EncryptedPrefKey.Prefix("voice_owned_", "mika-voice-model-accounts"))), TuplesKt.to("mika_call_voice_profiles.xml", CollectionsKt.listOf(new EncryptedPrefKey.Exact("encrypted_profiles_v1", "mika-call-voice-profiles"))), TuplesKt.to("mika_call_instructions.xml", CollectionsKt.listOf(new EncryptedPrefKey.Exact("encrypted_rules_v1", "mika-call-instructions"))), TuplesKt.to("mika_call_history.xml", CollectionsKt.listOf(new EncryptedPrefKey.Exact("encrypted_calls_v1", "mika-call-history"))), TuplesKt.to("task_recovery.xml", CollectionsKt.listOf(new EncryptedPrefKey.Exact("clip_backup", "mika-clip-backup"))));
    public static final int $stable = 8;

    private BackupPrefs() {
    }

    /* JADX INFO: compiled from: BackupPrefs.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\t\nJ\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/backup/BackupPrefs$EncryptedPrefKey;", "", "alias", "", "getAlias", "()Ljava/lang/String;", "matches", "", "key", "Exact", TextFieldImplKt.PrefixId, "Lcom/wangzan101/mika/backup/BackupPrefs$EncryptedPrefKey$Exact;", "Lcom/wangzan101/mika/backup/BackupPrefs$EncryptedPrefKey$Prefix;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface EncryptedPrefKey {
        String getAlias();

        boolean matches(String key);

        /* JADX INFO: compiled from: BackupPrefs.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/backup/BackupPrefs$EncryptedPrefKey$Exact;", "Lcom/wangzan101/mika/backup/BackupPrefs$EncryptedPrefKey;", "key", "", "alias", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getAlias", "matches", "", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Exact implements EncryptedPrefKey {
            public static final int $stable = 0;
            private final String alias;
            private final String key;

            public static /* synthetic */ Exact copy$default(Exact exact, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = exact.key;
                }
                if ((i & 2) != 0) {
                    str2 = exact.alias;
                }
                return exact.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKey() {
                return this.key;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAlias() {
                return this.alias;
            }

            public final Exact copy(String key, String alias) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(alias, "alias");
                return new Exact(key, alias);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Exact)) {
                    return false;
                }
                Exact exact = (Exact) other;
                return Intrinsics.areEqual(this.key, exact.key) && Intrinsics.areEqual(this.alias, exact.alias);
            }

            public int hashCode() {
                return (this.key.hashCode() * 31) + this.alias.hashCode();
            }

            public String toString() {
                return "Exact(key=" + this.key + ", alias=" + this.alias + ")";
            }

            public Exact(String key, String alias) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(alias, "alias");
                this.key = key;
                this.alias = alias;
            }

            @Override // com.wangzan101.mika.backup.BackupPrefs.EncryptedPrefKey
            public String getAlias() {
                return this.alias;
            }

            public final String getKey() {
                return this.key;
            }

            @Override // com.wangzan101.mika.backup.BackupPrefs.EncryptedPrefKey
            public boolean matches(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return Intrinsics.areEqual(key, this.key);
            }
        }

        /* JADX INFO: compiled from: BackupPrefs.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/backup/BackupPrefs$EncryptedPrefKey$Prefix;", "Lcom/wangzan101/mika/backup/BackupPrefs$EncryptedPrefKey;", "prefix", "", "alias", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrefix", "()Ljava/lang/String;", "getAlias", "matches", "", "key", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Prefix implements EncryptedPrefKey {
            public static final int $stable = 0;
            private final String alias;
            private final String prefix;

            public static /* synthetic */ Prefix copy$default(Prefix prefix, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = prefix.prefix;
                }
                if ((i & 2) != 0) {
                    str2 = prefix.alias;
                }
                return prefix.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPrefix() {
                return this.prefix;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAlias() {
                return this.alias;
            }

            public final Prefix copy(String prefix, String alias) {
                Intrinsics.checkNotNullParameter(prefix, "prefix");
                Intrinsics.checkNotNullParameter(alias, "alias");
                return new Prefix(prefix, alias);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Prefix)) {
                    return false;
                }
                Prefix prefix = (Prefix) other;
                return Intrinsics.areEqual(this.prefix, prefix.prefix) && Intrinsics.areEqual(this.alias, prefix.alias);
            }

            public int hashCode() {
                return (this.prefix.hashCode() * 31) + this.alias.hashCode();
            }

            public String toString() {
                return "Prefix(prefix=" + this.prefix + ", alias=" + this.alias + ")";
            }

            public Prefix(String prefix, String alias) {
                Intrinsics.checkNotNullParameter(prefix, "prefix");
                Intrinsics.checkNotNullParameter(alias, "alias");
                this.prefix = prefix;
                this.alias = alias;
            }

            @Override // com.wangzan101.mika.backup.BackupPrefs.EncryptedPrefKey
            public String getAlias() {
                return this.alias;
            }

            public final String getPrefix() {
                return this.prefix;
            }

            @Override // com.wangzan101.mika.backup.BackupPrefs.EncryptedPrefKey
            public boolean matches(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return StringsKt.startsWith$default(key, this.prefix, false, 2, (Object) null);
            }
        }
    }

    public final Map<String, List<EncryptedPrefKey>> getEncryptedKeys() {
        return encryptedKeys;
    }

    private final String aliasFor(String fileName, String key) {
        Object next;
        List<EncryptedPrefKey> list = encryptedKeys.get(fileName);
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((EncryptedPrefKey) next).matches(key));
        EncryptedPrefKey encryptedPrefKey = (EncryptedPrefKey) next;
        if (encryptedPrefKey != null) {
            return encryptedPrefKey.getAlias();
        }
        return null;
    }

    public final Triple<byte[], Map<String, String>, List<String>> transformForExport(byte[] xml, final String fileName, final Function1<? super String, ? extends KeyCipher> cipherFor) {
        Intrinsics.checkNotNullParameter(xml, "xml");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(cipherFor, "cipherFor");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final ArrayList arrayList = new ArrayList();
        return new Triple<>(transform(xml, new Function2() { // from class: com.wangzan101.mika.backup.BackupPrefs$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BackupPrefs.transformForExport$lambda$2(fileName, arrayList, linkedHashMap, cipherFor, (String) obj, (String) obj2);
            }
        }), linkedHashMap, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String transformForExport$lambda$2(String str, List list, Map map, Function1 function1, String key, String value) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String strAliasFor = INSTANCE.aliasFor(str, key);
        if (strAliasFor == null) {
            return value;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyCipher keyCipher = (KeyCipher) function1.invoke(strAliasFor);
            byte[] bArrDecode = Base64.getDecoder().decode(value);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            objM9749constructorimpl = Result.m9749constructorimpl(new String(keyCipher.decrypt(bArrDecode), Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str2 = (String) objM9749constructorimpl;
        if (str2 == null) {
            list.add(key);
            return null;
        }
        map.put(key, strAliasFor);
        return str2;
    }

    public final byte[] transformForImport(byte[] xml, String fileName, final Map<String, String> aliases, final Function1<? super String, ? extends KeyCipher> cipherFor) {
        Intrinsics.checkNotNullParameter(xml, "xml");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(cipherFor, "cipherFor");
        return transform(xml, new Function2() { // from class: com.wangzan101.mika.backup.BackupPrefs$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BackupPrefs.transformForImport$lambda$3(aliases, cipherFor, (String) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String transformForImport$lambda$3(Map map, Function1 function1, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String str = (String) map.get(key);
        if (str == null) {
            return value;
        }
        Base64.Encoder encoder = Base64.getEncoder();
        KeyCipher keyCipher = (KeyCipher) function1.invoke(str);
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return encoder.encodeToString(keyCipher.encrypt(bytes));
    }

    private final byte[] transform(byte[] xml, Function2<? super String, ? super String, String> transform) throws BackupException {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        try {
            Result.Companion companion = Result.INSTANCE;
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        documentBuilderFactoryNewInstance.setNamespaceAware(false);
        documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        try {
            Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new ByteArrayInputStream(xml));
            Element documentElement = document.getDocumentElement();
            if (documentElement == null || !Intrinsics.areEqual(documentElement.getTagName(), "map")) {
                throw new BackupException("SharedPreferences file has no <map> root");
            }
            NodeList childNodes = documentElement.getChildNodes();
            ArrayList arrayList = new ArrayList();
            int length = childNodes.getLength();
            for (int i = 0; i < length; i++) {
                Node nodeItem = childNodes.item(i);
                if (nodeItem.getNodeType() == 1 && Intrinsics.areEqual(nodeItem.getNodeName(), "string")) {
                    Intrinsics.checkNotNull(nodeItem, "null cannot be cast to non-null type org.w3c.dom.Element");
                    Element element = (Element) nodeItem;
                    String attribute = element.getAttribute("name");
                    String textContent = element.getTextContent();
                    if (textContent == null) {
                        textContent = "";
                    }
                    Intrinsics.checkNotNull(attribute);
                    String strInvoke = transform.invoke(attribute, textContent);
                    if (strInvoke == null) {
                        arrayList.add(nodeItem);
                    } else {
                        element.setTextContent(strInvoke);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                documentElement.removeChild((Node) it.next());
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                transformerNewTransformer.setOutputProperty("encoding", "UTF-8");
                transformerNewTransformer.setOutputProperty("omit-xml-declaration", BooleanUtils.NO);
                transformerNewTransformer.setOutputProperty("standalone", BooleanUtils.YES);
                transformerNewTransformer.setOutputProperty("indent", BooleanUtils.NO);
                transformerNewTransformer.transform(new DOMSource(document), new StreamResult(byteArrayOutputStream));
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Exception e) {
                throw new BackupException("Could not write SharedPreferences file: " + e.getMessage());
            }
        } catch (Exception e2) {
            throw new BackupException("SharedPreferences file is not valid XML: " + e2.getMessage());
        }
    }
}
