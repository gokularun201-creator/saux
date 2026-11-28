package org.apache.commons.compress.utils;

import java.io.File;
import java.nio.file.Path;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.file.PathUtils;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class FileNameUtils {
    @Deprecated
    public static String getBaseName(Path path) {
        return PathUtils.getBaseName(path);
    }

    @Deprecated
    public static String getBaseName(String str) {
        if (str == null) {
            return null;
        }
        return FilenameUtils.removeExtension(new File(str).getName());
    }

    @Deprecated
    public static String getExtension(Path path) {
        return PathUtils.getExtension(path);
    }

    @Deprecated
    public static String getExtension(String str) {
        return FilenameUtils.getExtension(str);
    }
}
