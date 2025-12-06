package com.yourcompany.angularplugin;

import com.intellij.ide.util.projectWizard.ModuleBuilder;
import com.intellij.ide.util.projectWizard.ModuleWizardStep;
import com.intellij.ide.util.projectWizard.WizardContext;
import com.intellij.openapi.module.ModuleType;
import com.intellij.openapi.options.ConfigurationException;
import com.intellij.openapi.roots.ModifiableRootModel;
import com.intellij.openapi.util.io.FileUtil;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.*;
import java.util.Properties;

public class AngularModuleBuilder extends ModuleBuilder {

    private String angularVersion = "16.0.0";
    private boolean includeRouting = true;
    private String styleFormat = "css";
    private boolean enableTesting = true;

    @Override
    public void setupRootModel(@NotNull ModifiableRootModel modifiableRootModel) throws ConfigurationException {
        super.setupRootModel(modifiableRootModel);
        
        VirtualFile moduleDir = modifiableRootModel.getModule().getModuleFile().getParent();
        if (moduleDir != null) {
            createAngularProjectStructure(moduleDir);
        }
    }

    @Nullable
    @Override
    public ModuleWizardStep getCustomOptionsStep(WizardContext context, Disposable parentDisposable) {
        return new AngularSettingsStep(this);
    }

    @Override
    public ModuleType<?> getModuleType() {
        return new AngularModuleType();
    }

    private void createAngularProjectStructure(VirtualFile root) {
        try {
            // Create package.json
            createPackageJson(root);
            
            // Create angular.json
            createAngularJson(root);
            
            // Create tsconfig.json
            createTsConfig(root);
            
            // Create source structure
            createSourceStructure(root);
            
        } catch (IOException e) {
            throw new RuntimeException("Failed to create Angular project structure", e);
        }
    }

    private void createPackageJson(VirtualFile root) throws IOException {
        String packageJson = String.format(
            "{\n" +
            "  \"name\": \"%s\",\n" +
            "  \"version\": \"0.0.0\",\n" +
            "  \"scripts\": {\n" +
            "    \"ng\": \"ng\",\n" +
            "    \"start\": \"ng serve\",\n" +
            "    \"build\": \"ng build\",\n" +
            "    \"test\": \"ng test\",\n" +
            "    \"lint\": \"ng lint\",\n" +
            "    \"e2e\": \"ng e2e\"\n" +
            "  },\n" +
            "  \"private\": true,\n" +
            "  \"dependencies\": {\n" +
            "    \"@angular/animations\": \"^%s\",\n" +
            "    \"@angular/common\": \"^%s\",\n" +
            "    \"@angular/compiler\": \"^%s\",\n" +
            "    \"@angular/core\": \"^%s\",\n" +
            "    \"@angular/forms\": \"^%s\",\n" +
            "    \"@angular/platform-browser\": \"^%s\",\n" +
            "    \"@angular/platform-browser-dynamic\": \"^%s\",\n" +
            "    \"@angular/router\": \"^%s\",\n" +
            "    \"rxjs\": \"~7.8.0\",\n" +
            "    \"tslib\": \"^2.3.0\",\n" +
            "    \"zone.js\": \"~0.13.0\"\n" +
            "  },\n" +
            "  \"devDependencies\": {\n" +
            "    \"@angular-devkit/build-angular\": \"^%s\",\n" +
            "    \"@angular/cli\": \"^%s\",\n" +
            "    \"@angular/compiler-cli\": \"^%s\",\n" +
            "    \"@types/jasmine\": \"~4.3.0\",\n" +
            "    \"@types/node\": \"^18.7.0\",\n" +
            "    \"jasmine-core\": \"~4.5.0\",\n" +
            "    \"karma\": \"~6.4.0\",\n" +
            "    \"karma-chrome-headless\": \"~3.1.0\",\n" +
            "    \"karma-coverage\": \"~2.2.0\",\n" +

AngularBuilder, [06.12.2025 11:21]
"    \"karma-jasmine\": \"~5.1.0\",\n" +
            "    \"karma-jasmine-html-reporter\": \"~2.0.0\",\n" +
            "    \"typescript\": \"~5.1.0\"\n" +
            "  }\n" +
            "}",
            getModuleName(),
            angularVersion, angularVersion, angularVersion, angularVersion,
            angularVersion, angularVersion, angularVersion, angularVersion,
            angularVersion, angularVersion, angularVersion
        );
        
        writeFile(root, "package.json", packageJson);
    }

    private void createAngularJson(VirtualFile root) throws IOException {
        String angularJson = String.format(
            "{\n" +
            "  \"$schema\": \"./node_modules/@angular/cli/lib/config/schema.json\",\n" +
            "  \"version\": 1,\n" +
            "  \"newProjectRoot\": \"projects\",\n" +
            "  \"projects\": {\n" +
            "    \"%s\": {\n" +
            "      \"projectType\": \"application\",\n" +
            "      \"schematics\": {},\n" +
            "      \"root\": \"\",\n" +
            "      \"sourceRoot\": \"src\",\n" +
            "      \"prefix\": \"app\",\n" +
            "      \"architect\": {\n" +
            "        \"build\": {\n" +
            "          \"builder\": \"@angular-devkit/build-angular:browser\",\n" +
            "          \"options\": {\n" +
            "            \"outputPath\": \"dist/%s\",\n" +
            "            \"index\": \"src/index.html\",\n" +
            "            \"main\": \"src/main.ts\",\n" +
            "            \"polyfills\": [\"zone.js\"],\n" +
            "            \"tsConfig\": \"tsconfig.app.json\",\n" +
            "            \"styles\": [\"src/styles.%s\"],\n" +
            "            \"scripts\": []\n" +
            "          }\n" +
            "        },\n" +
            "        \"serve\": {\n" +
            "          \"builder\": \"@angular-devkit/build-angular:dev-server\",\n" +
            "          \"options\": {\n" +
            "            \"port\": 4200\n" +
            "          }\n" +
            "        }\n" +
            "      }\n" +
            "    }\n" +
            "  }\n" +
            "}",
            getModuleName(), getModuleName(), styleFormat
        );
        
        writeFile(root, "angular.json", angularJson);
    }

    private void createTsConfig(VirtualFile root) throws IOException {
        String tsConfig = 
            "{\n" +
            "  \"compileOnSave\": false,\n" +
            "  \"compilerOptions\": {\n" +
            "    \"baseUrl\": \"./\",\n" +
            "    \"outDir\": \"./dist/out-tsc\",\n" +
            "    \"forceConsistentCasingInFileNames\": true,\n" +
            "    \"strict\": true,\n" +
            "    \"noImplicitOverride\": true,\n" +
            "    \"noPropertyAccessFromIndexSignature\": true,\n" +
            "    \"noImplicitReturns\": true,\n" +
            "    \"noFallthroughCasesInSwitch\": true,\n" +
            "    \"sourceMap\": true,\n" +
            "    \"declaration\": false,\n" +
            "    \"downlevelIteration\": true,\n" +
            "    \"experimentalDecorators\": true,\n" +
            "    \"moduleResolution\": \"node\",\n" +
            "    \"importHelpers\": true,\n" +
            "    \"target\": \"ES2022\",\n" +
            "    \"module\": \"ES2022\",\n" +
            "    \"useDefineForClassFields\": false,\n" +
            "    \"lib\": [\"ES2022\", \"dom\"]\n" +
            "  }\n" +
            "}";
        
        writeFile(root, "tsconfig.json", tsConfig);
    }

    private void createSourceStructure(VirtualFile root) throws IOException {
        // Create src directory
        VirtualFile srcDir = createDirectory(root, "src");
        VirtualFile appDir = createDirectory(srcDir, "app");

AngularBuilder, [06.12.2025 11:21]
// Create main.ts
        String mainTs = 
            "import { platformBrowserDynamic } from '@angular/platform-browser-dynamic';\n" +
            "import { AppModule } from './app/app.module';\n\n" +
            "platformBrowserDynamic().bootstrapModule(AppModule)\n" +
            "  .catch(err => console.error(err));";
        writeFile(srcDir, "main.ts", mainTs);
        
        // Create app.module.ts
        String appModule = 
            "import { NgModule } from '@angular/core';\n" +
            "import { BrowserModule } from '@angular/platform-browser';\n" +
            "import { AppComponent } from './app.component';\n\n" +
            "@NgModule({\n" +
            "  declarations: [\n" +
            "    AppComponent\n" +
            "  ],\n" +
            "  imports: [\n" +
            "    BrowserModule\n" +
            "  ],\n" +
            "  providers: [],\n" +
            "  bootstrap: [AppComponent]\n" +
            "})\n" +
            "export class AppModule { }";
        writeFile(appDir, "app.module.ts", appModule);
        
        // Create app.component.ts
        String appComponent = 
            "import { Component } from '@angular/core';\n\n" +
            "@Component({\n" +
            "  selector: 'app-root',\n" +
            "  templateUrl: './app.component.html',\n" +
            "  styleUrls: ['./app.component." + styleFormat + "']\n" +
            "})\n" +
            "export class AppComponent {\n" +
            "  title = '" + getModuleName() + "';\n" +
            "}";
        writeFile(appDir, "app.component.ts", appComponent);
        
        // Create app.component.html
        String appHtml = 
            "<div class=\"container\">\n" +
            "  <h1>Welcome to {{ title }}!</h1>\n" +
            "  <p>This is your new Angular project.</p>\n" +
            "</div>";
        writeFile(appDir, "app.component.html", appHtml);
        
        // Create styles file
        String styles = 
            "/* Global styles */\n" +
            "body {\n" +
            "  font-family: Arial, sans-serif;\n" +
            "  margin: 0;\n" +
            "  padding: 20px;\n" +
            "}\n\n" +
            ".container {\n" +
            "  max-width: 800px;\n" +
            "  margin: 0 auto;\n" +
            "}";
        writeFile(srcDir, "styles." + styleFormat, styles);
        
        // Create app.component styles
        String componentStyles = 
            "h1 {\n" +
            "  color: #1976d2;\n" +
            "}";
        writeFile(appDir, "app.component." + styleFormat, componentStyles);
        
        // Create index.html
        String indexHtml = 
            "<!doctype html>\n" +
            "<html lang=\"en\">\n" +
            "<head>\n" +
            "  <meta charset=\"utf-8\">\n" +
            "  <title>" + getModuleName() + "</title>\n" +
            "  <base href=\"/\">\n" +
            "  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n" +
            "  <link rel=\"icon\" type=\"image/x-icon\" href=\"favicon.ico\">\n" +
            "</head>\n" +
            "<body>\n" +
            "  <app-root></app-root>\n" +
            "</body>\n" +
            "</html>";
        writeFile(srcDir, "index.html", indexHtml);
    }

    private VirtualFile createDirectory(VirtualFile parent, String name) throws IOException {
        VirtualFile dir = parent.createChildDirectory(this, name);
        return dir;
    }

    private void writeFile(VirtualFile parent, String fileName, String content) throws IOException {
        VirtualFile file = parent.createChildData(this, fileName);
        try (OutputStream os = file.getOutputStream(this)) {
            os.write(content.getBytes());
        }
    }

    // Getters and setters for configuration

AngularBuilder, [06.12.2025 11:22]
package com.yourcompany.angularplugin;

import com.intellij.ide.util.projectWizard.ModuleBuilder;
import com.intellij.ide.util.projectWizard.ModuleWizardStep;
import com.intellij.openapi.options.ConfigurationException;

import javax.swing.*;
import java.awt.*;

public class AngularSettingsStep extends ModuleWizardStep {
    private final AngularModuleBuilder builder;
    
    private JPanel panel;
    private JComboBox<String> angularVersionCombo;
    private JComboBox<String> styleFormatCombo;
    private JCheckBox includeRoutingCheckbox;
    private JCheckBox enableTestingCheckbox;

    public AngularSettingsStep(AngularModuleBuilder builder) {
        this.builder = builder;
        initializePanel();
    }

    private void initializePanel() {
        panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Angular Version
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Angular Version:"), gbc);
        
        gbc.gridx = 1;
        angularVersionCombo = new JComboBox<>(new String[]{"16.0.0", "15.0.0", "14.0.0"});
        angularVersionCombo.setSelectedItem(builder.getAngularVersion());
        panel.add(angularVersionCombo, gbc);

        // Style Format
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Style Format:"), gbc);
        
        gbc.gridx = 1;
        styleFormatCombo = new JComboBox<>(new String[]{"css", "scss", "sass", "less"});
        styleFormatCombo.setSelectedItem(builder.getStyleFormat());
        panel.add(styleFormatCombo, gbc);

        // Include Routing
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        includeRoutingCheckbox = new JCheckBox("Include Angular Routing", builder.isIncludeRouting());
        panel.add(includeRoutingCheckbox, gbc);

        // Enable Testing
        gbc.gridx = 0; gbc.gridy = 3;
        enableTestingCheckbox = new JCheckBox("Enable Testing Framework", builder.isEnableTesting());
        panel.add(enableTestingCheckbox, gbc);
    }

    @Override
    public JComponent getComponent() {
        return panel;
    }

    @Override
    public void updateDataModel() {
        builder.setAngularVersion((String) angularVersionCombo.getSelectedItem());
        builder.setStyleFormat((String) styleFormatCombo.getSelectedItem());
        builder.setIncludeRouting(includeRoutingCheckbox.isSelected());
        builder.setEnableTesting(enableTestingCheckbox.isSelected());
    }

    @Override
    public boolean validate() throws ConfigurationException {
        String version = (String) angularVersionCombo.getSelectedItem();
        if (version == null || version.trim().isEmpty()) {
            throw new ConfigurationException("Please select Angular version");
        }
        return true;
    }
}