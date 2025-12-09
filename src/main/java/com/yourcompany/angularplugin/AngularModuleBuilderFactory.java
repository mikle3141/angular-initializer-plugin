package com.yourcompany.angularplugin;

import com.intellij.ide.util.projectWizard.ModuleBuilder;
import com.intellij.ide.util.projectWizard.WizardContext;
import com.intellij.platform.ProjectTemplate;
import com.intellij.platform.templates.BuilderBasedTemplate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

public class AngularModuleBuilderFactory {
    
    @NotNull
    public ProjectTemplate[] createTemplates(@Nullable String group, @NotNull WizardContext context) {
        return new ProjectTemplate[]{
            new BuilderBasedTemplate(new AngularModuleBuilder()) {
                @NotNull
                @Override
                public String getName() {
                    return "Angular";
                }

                @Nullable
                @Override
                public String getDescription() {
                    return "Create a new Angular project with TypeScript";
                }

                @Nullable
                @Override
                public Icon getIcon() {
                    return null;
                }
            }
        };
    }
}