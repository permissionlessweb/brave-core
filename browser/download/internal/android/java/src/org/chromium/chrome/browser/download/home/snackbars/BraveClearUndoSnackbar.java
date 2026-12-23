/* Copyright (c) 2026 The Brave Authors. All rights reserved.
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this file,
 * You can obtain one at https://mozilla.org/MPL/2.0/. */

package org.chromium.chrome.browser.download.home.snackbars;

import static org.chromium.build.NullUtil.assumeNonNull;

import android.content.Context;

import org.chromium.base.Callback;
import org.chromium.base.ContextUtils;
import org.chromium.build.annotations.NullMarked;
import org.chromium.chrome.browser.download.internal.R;
import org.chromium.chrome.browser.ui.messages.snackbar.Snackbar;
import org.chromium.chrome.browser.ui.messages.snackbar.SnackbarManager;
import org.chromium.chrome.browser.ui.messages.snackbar.SnackbarManager.SnackbarController;
import org.chromium.components.offline_items_collection.OfflineItem;

import java.util.Collection;

/** The "Cleared" snackbar with Undo that follows clearing downloads from the list. */
@NullMarked
public final class BraveClearUndoSnackbar {
    private BraveClearUndoSnackbar() {}

    /**
     * Shows a snackbar for an undoable clear from the list action on {@code itemsCleared}.
     *
     * @param view The manager that shows the snackbar.
     * @param controller The controller that reports the result and dismisses the snackbar.
     * @param itemsCleared The items that were cleared.
     * @param callback Notified when the snackbar is finished showing. The value is {@code false}
     *     when the user chose to undo.
     */
    public static void show(
            SnackbarManager view,
            SnackbarController controller,
            Collection<OfflineItem> itemsCleared,
            Callback<Boolean> callback) {
        assert !itemsCleared.isEmpty();

        Context context = ContextUtils.getApplicationContext();
        Snackbar snackbar =
                Snackbar.make(
                        assumeNonNull(UndoUiUtils.getTitleFor(itemsCleared)),
                        controller,
                        Snackbar.TYPE_ACTION,
                        Snackbar.UMA_UNKNOWN);
        snackbar.setAction(context.getString(R.string.undo), callback);
        snackbar.setTemplateText(
                context.getString(
                        itemsCleared.size() == 1
                                ? R.string.download_cleared_single_message
                                : R.string.download_cleared_multiple_message));
        view.showSnackbar(snackbar);
    }
}
