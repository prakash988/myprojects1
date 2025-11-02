/**
 * External System Configuration Detail
 *
 * @author mariia.myhulia
 * @since 28.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.external.dialog.ExternalSystemConfigurationDetail', {
    extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsExternalSystemConfigurationDetail',

    requires: [
        'BC.component.form.CheckBox',
        'BC.component.form.DisplayField',
        'BC.utils.BehaviorUtils',
        'Ext.layout.container.VBox',
        'PSAFS.component.Button',
        'PSAFS.i18n',
        'PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel',
        'PSAFS.view.admin.systemConfiguration.external.dialog.ExternalSystemConfigurationDetailController',
        'PSAFS.view.admin.systemConfiguration.external.dialog.ExternalSystemConfigurationDetailModel'
    ],


    viewModel: {
        type: 'psafsExternalSystemConfigurationDetailModel'
    },

    controller: 'psafsExternalSystemConfigurationDetailController',

    listeners: {
        render: 'onRefresh'
    },
    minHeight: 250,
    minWidth: 600,
    modal: true,
    modeHolder: true,
    bind: {
        mode: '{dialogMode}',
    },

    title: PSAFS.i18n.text.PSAFS.view.admin.systemConfiguration.external.dialog.ExternalSystemConfigurationDetail.TITLE,

    form: {
        bindToRecord: 'externalSystemDetail',
        buttons: [
            PSAFS.component.Button.createButtonClose({
                handler: function () {
                    this.up('bcFormDialogWindow').destroy();
                }
            })
        ],

        layout: {
            type: 'vbox'
        },

        fieldDefaults: {
            labelWidth: 220,
        },
        items: [
            {
                xtype: 'bcDisplayField',
                fieldLabel: PSAFS.i18n.text.MARKET,
                metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.market,
                permissionLevel: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.marketFieldPermissionLevel,
            },

            {
                xtype: 'bcDisplayField',
                fieldLabel: PSAFS.i18n.text.BRAND,
                metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.mandant,
                permissionLevel: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.mandantFieldPermissionLevel,
                renderer: 'getMandantName'
            },

            {
                xtype: 'bcDisplayField',
                fieldLabel: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALSYSTEMNAME,
                metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.externalSystemName,
            },
            {
                xtype: 'bcDisplayField',
                fieldLabel: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALMARKETCODE,
                metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.externalMarketCode,
            },
            {
                xtype: 'bcDisplayField',
                fieldLabel: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALMANDANTCODE,
                metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.externalMandantCode,
            },
            {
                xtype: 'bcDisplayField',
                fieldLabel: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALMANDANTSUBSIDIARYCODE,
                metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.externalMandantSubsidiaryCode,
            },
           {
                xtype: 'bcCheckBox',
               fieldLabel: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXTERNALSYSTEMSUPPORTED,
                metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.externalSystemSupported,
                modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
            },
            {
                xtype: 'bcCheckBox',
                fieldLabel: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.IMPORTSUPPORTED,
                metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.importSupported,
                modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
            },
           {
               xtype: 'bcCheckBox',
               fieldLabel: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXPORTSUPPORTED,
               metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.exportSupported,
               modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
            },
            {
                xtype: 'bcCheckBox',
                fieldLabel: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXPORTPROCESSINGSUPPORTED,
                metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.exportProcessingSupported,
                modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
            },
           {
                xtype: 'bcDisplayField',
               fieldLabel: PSAFS.i18n.text.component.grid.systemConfiguration.external.ExternalSystemConfigurationGrid.grid.column.EXPORTFILENAMEPATTERN,
               metadata: PSAFS.modelGen.admin.system.ExternalSystemConfigurationDetailOTOModel.metadata.exportFileNamePattern,
            },

        ]
    }
});