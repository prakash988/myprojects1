/**
 * Financial Approval Users Tab
 *
 * @author bretislav.kindl
 * @since 24.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.user.FinancialApprovalUsersBrowseTab', {
    extend: 'BC.view.panel.Tab',
    alias: 'widget.psafsFinancialApprovalUsersBrowseTab',

    requires: [
        'BC.component.form.BooleanCombo',
        'BC.component.form.KeyValueCombo',
        'BC.component.grid.BrowseGridPanel',
        'BC.utils.ClassicGridUtils',
        'PSAFS.IconClassMap',
        'PSAFS.component.Button',
        'PSAFS.component.grid.ColumnFactory',
        'PSAFS.i18n',
        'PSAFS.modelGen.admin.finance.user.FinancialApprovalUserBrowseViewOTOModel',
        'PSAFS.modelGen.admin.finance.user.FinancialApprovalUserItemOTOModel',
        'PSAFS.view.admin.financialApproval.user.FinancialApprovalUsersBrowseTabController',
        'PSAFS.view.admin.financialApproval.user.FinancialApprovalUsersBrowseTabViewModel',
        'PSAFS.view.admin.user.UserDetailDialog'
    ],


    viewModel: {        type: 'psafsFinancialApprovalUsersBrowseTabViewModel'    },
    controller: /*  */ 'psafsFinancialApprovalUsersBrowseTabController',

    lazyItems: [
        { xtype: "psafsUserDetailDialog", lazyConfigName: 'userDetailDialog' }
    ],

    title: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.TITLE,

    listeners: {
        activate: 'onActivateRefresh'
    },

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
                itemdblclick: 'onBtnDetail'
            },
            exportConfig: {
                permissionFieldName: PSAFS.modelGen.admin.finance.user.FinancialApprovalUserBrowseViewOTOModel.metadata.financialApprovalUserListExportPermissionLevel.name
            },
            pagingConfig: {
                buttons: [
                    PSAFS.component.Button.createButtonDetail({
                        handler: 'onBtnDetail',
                        bind: {
                            disabled: '{!selectedRecord}'
                        }
                    })
                ],
                prependButtons: true,
            },
            columns: function () {
                const metaData = PSAFS.modelGen.admin.finance.user.FinancialApprovalUserItemOTOModel.metadata,
                    getCol = BC.utils.ClassicGridUtils.getColumnByType;

                return [
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.MARKETNAME,
                        tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.marketName.TOOLTIP,
                        metadata: metaData.marketName,
                        filter: {
                            xtype: 'bcKeyValueCombo',
                            forceSelection: true,
                            bind: {
                                store: '{marketNameStore}'
                            }
                        }
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.ACTIVE,
                        tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.active.TOOLTIP,
                        metadata: metaData.active,
                        iconMapper: PSAFS.IconClassMap,
                        iconOnly: true,
                        filter: {
                            xtype: 'bcBooleanCombo',
                            iconMapper: PSAFS.IconClassMap,
                            addEmptyValue: true
                        }
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.USERNAME,
                        tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.username.TOOLTIP,
                        metadata: metaData.username
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.FIRSTNAME,
                        tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.firstName.TOOLTIP,
                        metadata: metaData.firstName
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.LASTNAME,
                        tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.lastName.TOOLTIP,
                        metadata: metaData.lastName
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.USERROLE,
                        tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.userRole.TOOLTIP,
                        metadata: metaData.userRole,
                        filter: {
                            xtype: 'bcKeyValueCombo',
                            forceSelection: true,
                            bind: {
                                store: '{userRoleStore}'
                            }
                        }
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.MANDANTNAMES,
                        tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.mandantNames.TOOLTIP,
                        metadata: metaData.mandantNames
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.EMAIL,
                        tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.email.TOOLTIP,
                        metadata: metaData.email
                    }),
                    getCol({
                        text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.PHONE,
                        tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.phone.TOOLTIP,
                        metadata: metaData.phone
                    }),
                    //PSAFS.component.grid.ColumnFactory.confidentialColumn(m.confidential),
                    getCol({
						text: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.label.CONFIDENTIAL,
						tooltip: PSAFS.i18n.text.view.admin.financialApprovalUsers.FinancialApprovalUsersBrowseTab.column.tooltip.CONFIDENTIAL,
                        metadata: metaData.confidentialDataAccessible,
                        cellTooltip: true,
                        iconMapper: PSAFS.IconClassMap,
                        iconOnly: true,
                        filter: {
                            xtype: 'bcBooleanCombo',
                            iconMapper: PSAFS.IconClassMap,
                            addEmptyValue: true
                        }
                    })
                ]
            }  //columns end

        }  // browseGrid end
    ]
});