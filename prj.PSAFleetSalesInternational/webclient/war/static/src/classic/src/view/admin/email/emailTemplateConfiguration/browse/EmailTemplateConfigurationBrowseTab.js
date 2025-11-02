/**
 * Financial Approval Email Configuration Browse Tab
 *
 * @author bretislav.kindl
 * @since 29.09.2022
 */
Ext.define('PSAFS.view.admin.email.emailTemplateConfiguration.browse.EmailTemplateConfigurationBrowseTab', {
    extend: 'BC.view.panel.Tab',
    alias: 'widget.psafsEmailTemplateConfigurationBrowseTab',

    requires: [
        'BC.component.form.KeyValueCombo',
        'BC.component.grid.BrowseGridPanel',
        'BC.utils.ClassicGridUtils',
        'PSAFS.component.Button',
        'PSAFS.component.grid.ColumnFactory',
        'PSAFS.i18n',
        'PSAFS.modelGen.admin.email.EmailTemplateConfigurationBrowseViewOTOModel',
        'PSAFS.modelGen.admin.email.EmailTemplateConfigurationItemOTOModel',
        'PSAFS.view.admin.email.emailTemplateConfiguration.browse.EmailTemplateConfigurationBrowseTabController',
        'PSAFS.view.admin.email.emailTemplateConfiguration.browse.EmailTemplateConfigurationBrowseTabViewModel'
    ],


    viewModel: {
        type: 'psafsEmailTemplateConfigurationBrowseTabModel'
    },

    controller: 'psafsEmailTemplateConfigurationBrowseTabController',

    title: PSAFS.i18n.text.view.admin.email.emailTemplateConfiguration.browse.EmailTemplateConfigurationBrowseTab.TITLE,

    items: [
        {
            xtype: 'bcBrowseGridPanel',
            gridConfig: 'later',
            bind: {
                store: '{gridStore}',
                selection: '{selectedRecord}',
                gridConfig: '{gridConfig}'
            },
            flex: 1,
            listeners: {
                itemdblclick: 'onItemdblclick',
            },
            exportConfig: {
                permissionFieldName: PSAFS.modelGen.admin.email.EmailTemplateConfigurationBrowseViewOTOModel.metadata.emailTemplateConfigurationListExportPermissionLevel.name
            },
            pagingConfig: {
                buttons: [
                    PSAFS.component.Button.createButtonNew({
                        handler: 'onNewClick',
                        bind: {
                            permissionLevel: '{emailTemplateConfigurationCreationPermissionLevel}'
                        }
                    }),
                    PSAFS.component.Button.createButtonDetail({
                        handler: 'onDetailClick',
                        bind: {
                            disabled: '{!selectedRecord}'
                        }
                    })
                ],
                prependButtons: true,
            },
            columns: function () {
                const metaData = PSAFS.modelGen.admin.email.EmailTemplateConfigurationItemOTOModel.metadata,
                    getCol = BC.utils.ClassicGridUtils.getColumnByType;

                return [
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.MARKETNAME,
                        tooltip: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.marketName.TOOLTIP,
                        metadata: metaData.marketName,
                        filter: {
                            xtype: 'bcKeyValueCombo',
                            forceSelection: true,
                            bind: {
                                store: '{marketNameStore}'
                            }
                        },
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.LANGUAGENAME,
                        tooltip: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.languageName.TOOLTIP,
                        metadata: metaData.languageName,
                        filter: {
                            xtype: 'bcKeyValueCombo',
                            forceSelection: true,
                            bind: {
                                store: '{languageNameStore}'
                            }
                        },
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.FINANCIALAPPROVALEMAILTYPE,
                        tooltip: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.financialApprovalEmailType.TOOLTIP,
                        metadata: metaData.emailTemplateType,
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.SUBJECT,
                        tooltip: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.subject.TOOLTIP,
                        metadata: metaData.subject,
                        cellTooltip: true
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.BODY,
                        tooltip: PSAFS.i18n.text.view.admin.financialApproval.emailConfiguration.browse.FinancialApprovalEmailConfigurationBrowseTab.column.body.TOOLTIP,
                        metadata: metaData.body,
                        cellTooltip: true
                    }),
                    PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
                    PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
                    PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
                    PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
                ]
            }  //columns end
        }  // browseGrid end
    ]
});