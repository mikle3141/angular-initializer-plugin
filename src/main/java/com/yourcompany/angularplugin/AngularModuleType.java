package com.yourcompany.angularplugin;

import com.intellij.ide.util.projectWizard.ModuleBuilder;
import com.intellij.openapi.module.ModuleType;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public class AngularModuleType extends ModuleType<AngularModuleBuilder> {
    
    private static final String ID = "ANGULAR_MODULE_TYPE";

    public AngularModuleType() {
        super(ID);
    }

    @NotNull
    @Override
    public AngularModuleBuilder createModuleBuilder() {
        return new AngularModuleBuilder();
    }

    @NotNull
    @Override
    public String getName() {
        return "Angular";
    }

    @NotNull
    @Override
    public String getDescription() {
        return "Angular project with TypeScript";
    }

    @Override
    public Icon getNodeIcon(boolean isOpened) {
        // You can provide an icon here
        return super.getNodeIcon(isOpened);
    }
}