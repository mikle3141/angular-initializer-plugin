package com.yourcompany.angularplugin;

import com.intellij.ide.util.projectWizard.ModuleWizardStep;
import com.intellij.openapi.options.ConfigurationException;
import org.jetbrains.annotations.NotNull;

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
