package com.wangzan101.mika.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.wangzan101.mika.R;
import kotlin.jvm.internal.Intrinsics;

/**
 * Prominent in-app disclosure dialogs required for Google Play User Data and
 * AccessibilityService policies before routing to system settings or requesting
 * sensitive runtime permissions.
 */
public final class PermissionDisclosure {
    private PermissionDisclosure() {
    }

    public static void showAccessibilityDisclosure(Context context, final Runnable onAccept) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        String title = context.getString(R.string.app_name) + " Accessibility Disclosure";
        String message = context.getString(R.string.a11y_service_description)
                + "\n\nNo screen content is collected or sold; data is only sent to the AI model provider you configure when you start a task.";
        showPermissionDisclosure(context, title, message, onAccept);
    }

    public static void showPermissionDisclosure(Context context, String title, String message, final Runnable onAccept) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        new AlertDialog.Builder(context)
                .setTitle(title)
                .setMessage(message)
                .setNegativeButton(android.R.string.cancel, null)
                .setPositiveButton("Continue", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        onAccept.run();
                    }
                })
                .show();
    }
}
