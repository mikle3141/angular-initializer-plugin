package com.yourcompany.angularplugin;

import com.intellij.ide.util.projectWizard.ModuleBuilder;
import com.intellij.ide.util.projectWizard.ProjectTemplate;
import com.intellij.ide.util.projectWizard.ProjectTemplateFactory;
import com.intellij.ide.util.projectWizard.WizardContext;
import com.intellij.openapi.extensions.ExtensionPointName;
import com.intellij.platform.ProjectTemplate;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AngularModuleBuilderFactory extends ProjectTemplateFactory {
    
    @NotNull
    @Override
    public ProjectTemplate[] createTemplates(@Nullable String group, WizardContext context) {
        return new ProjectTemplate[]{
            new ProjectTemplate() {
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

                @NotNull
                @Override
                public ModuleBuilder createModuleBuilder() {
                    return new AngularModuleBuilder();
                }
            }
        };
    }
}