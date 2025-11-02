/**
 * Email Notification Configuration Browse Tab
 *
 * @author ilja.meleskevic
 * @since 16.06.2023
 */
Ext.define('PSAFS.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsEmailNotificationConfigurationBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.email.EmailNotificationConfigurationBrowseViewOTOModel',
		'PSAFS.modelGen.admin.email.EmailNotificationConfigurationItemOTOModel',
		'PSAFS.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTabController',
		'PSAFS.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTabViewModel'
	],

	viewModel: { type: 'psafsEmailNotificationConfigurationBrowseTabViewModel' },
	controller: 'psafsEmailNotificationConfigurationBrowseTabController',

	title: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.EmailNotificationConfigurationGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onItemdblclick',
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.email.EmailNotificationConfigurationBrowseViewOTOModel.metadata.emailNotificationConfigurationListExportPermissionLevel.name
			},

			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onNewClick',
						disabled: true,
						bind: {
							permissionLevel: '{emailNotificationConfigurationCreationPermissionLevel}'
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
				const m = PSAFS.modelGen.admin.email.EmailNotificationConfigurationItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.MARKETNAME,
						tooltip: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.MARKETNAME_TOOLTIP,
						metadata: m.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							forceSelection: true,
							editable: false,
							bind: {
								store: '{marketNameStore}'
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.USERNAME,
						tooltip: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.userName.TOOLTIP,
						metadata: m.userName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.EMAIL,
						tooltip: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.email.TOOLTIP,
						metadata: m.email,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.CUSTOMERPAYMENTTERMAPPROVALCREATION,
						tooltip: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.customerPaymentTermApprovalCreation.TOOLTIP,
						metadata: m.customerPaymentTermApprovalCreation,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.CUSTOMERPAYMENTTERMAPPROVALCANCELLATION,
						tooltip: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.customerPaymentTermApprovalCancellation.TOOLTIP,
						metadata: m.customerPaymentTermApprovalCancellation,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.CUSTOMERPAYMENTTERMEXPIRATION,
						tooltip: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.customerPaymentTermExpiration.TOOLTIP,
						metadata: m.customerPaymentTermExpiration,

						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.CUSTOMERPAYMENTTERMINVALIDVAT,
						tooltip: PSAFS.i18n.text.view.admin.email.notificationConfiguration.browse.EmailNotificationConfigurationBrowseTab.column.customerPaymentTermInvalidVat.TOOLTIP,
						metadata: m.customerPaymentTermInvalidVat,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							forceSelection: true,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						cellTooltip: true
					})
				]
			} // columns end
		}  // browseGrid end
	]
});