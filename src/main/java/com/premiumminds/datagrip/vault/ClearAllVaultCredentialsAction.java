package com.premiumminds.datagrip.vault;

import com.intellij.openapi.actionSystem.ActionUpdateThread;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.ui.Messages;
import com.premiumminds.vault.client.Cache;
import org.jetbrains.annotations.NotNull;

public class ClearAllVaultCredentialsAction extends AnAction {

    @NotNull
    @Override
    public ActionUpdateThread getActionUpdateThread() {
        return ActionUpdateThread.BGT;
    }

    @Override
    public void actionPerformed(AnActionEvent event) {

        int result = Messages.showYesNoDialog(
                event.getProject(),
                "Are you sure you want to clear all cached Vault credentials?",
                "Clear Vault Credentials Cache",
                Messages.getWarningIcon()
        );

        if (result != Messages.YES) {
            return;
        }

        Cache.clear();

        Messages.showInfoMessage(
                event.getProject(),
                "Cached credential entries cleared.",
                "Vault Credentials Cache"
        );
    }
}
