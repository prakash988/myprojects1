/**
 * Financial Approval Email Notification - BrowseTab
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsFinancialApprovalEmailNotificationBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'PSAFS.component.Button',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationBrowseViewOTOModel',
		'PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationItemOTOModel',
		'PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel',
		'PSAFS.view.admin.financialApproval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTabController',
		'PSAFS.view.admin.financialApproval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTabViewModel'
	],


	viewModel: { type: 'psafsFinancialApprovalEmailNotificationBrowseTabViewModel' },
	controller: /*  */ 'psafsFinancialApprovalEmailNotificationBrowseTabController',

	title: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.FinancialApprovalEmailNotificationGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onItemdblclick',
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationBrowseViewOTOModel.metadata.financialApprovalEmailNotificationListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onNewClick',
						bind: {
							permissionLevel: '{financialApprovalEmailNotificationCreationPermissionLevel}'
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
				const metaData = PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.EMAIL,
						metadata: metaData.email,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.AUTHORIZATIONGROUPNAME,
						metadata: metaData.authorizationGroupName,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							store: {
								type: 'bcKeyValueStore',
								url: 'admin/financialApproval/emailNotification/readAvailableFilterFinancialApprovalAuthorizationGroupList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.MARKETNAME,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							store: {
								type: 'bcKeyValueStore',
								url: 'admin/financialApproval/emailNotification/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.MANDANTCODE,
						metadata: metaData.mandantName,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'admin/financialApproval/emailNotification/readAvailableFilterMandantList.json'
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.CUSTOMERCATEGORYNAME,
						metadata: metaData.customerCategoryName,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							store: {
								type: 'bcKeyValueStore',
								url: 'admin/financialApproval/emailNotification/readAvailableFilterFinancialApprovalCustomerCategoryNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.CARSEGMENTNAME,
						metadata: metaData.carSegmentName,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							store: {
								type: 'bcKeyValueStore',
								url: 'admin/financialApproval/emailNotification/readAvailableFilterFinancialApprovalCarSegmentNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.BUYBACK,
						metadata: metaData.buyback,
						// filter: {
						// 	listConfig: {
						// 		minWidth: 120
						// 	}
						// },
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.F2M,
						metadata: metaData.f2m,
						// filter: {
						// 	listConfig: {
						// 		minWidth: 120
						// 	}
						// },
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.financialApproval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.CONFIDENTIAL,
						metadata: metaData.confidential,
						cellTooltip: true
					}),

					getCol({
						text: PSAFS.i18n.text.view.finance.approval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTab.column.COMMENT,
						metadata: metaData.comment,
						cellTooltip: true,
						minWidth: 100,
						flex: 1
					}),
				]
			}
		}  // browseGrid end
	],
});