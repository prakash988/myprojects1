/**
 * Payment Term Lead Time Browse Tab
 *
 * @author bretislav.kindl
 * @since 14.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsPaymentTermLeadTimeBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeBrowseViewOTOModel',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeItemOTOModel',
		'PSAFS.view.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTabController',
		'PSAFS.view.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTabModel'
	],

	viewModel: { type: 'psafsPaymentTermLeadTimeBrowseTabModel' },
	controller: /*  */ 'psafsPaymentTermLeadTimeBrowseTabController',

	title: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onOpenNew',
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{paymentTermLeadTimeListCreationBehavior}'
						}
					}),
					BC.component.Button.createButtonDetail({
						handler: 'onOpenDetail',
						modeBehavior: undefined,
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onOpenDetail'
			},
			fit: 1,
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeBrowseViewOTOModel.metadata.paymentTermLeadTimeListExportPermissionLevel.name
			},
			columns: function () {
				const metaData = PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.paymentTermLeadTimeCode.TEXT,
						tooltip: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.paymentTermLeadTimeCode.TOOLTIP,
						metadata: metaData.paymentTermLeadTimeCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.leadTimeInDays.TEXT,
						tooltip: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.leadTimeInDays.TOOLTIP,
						metadata: metaData.leadTimeInDays,
						renderer: 'leadTimeInDaysRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.active.TEXT,
						tooltip: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.active.TEXT,
						metadata: metaData.active,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.marketCodes.TEXT,
						tooltip: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.marketCodes.TOOLTIP,
						metadata: metaData.marketCodes,
						filter: {
							xtype: 'bcKeyValueCombo',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							dataType: 'BCcDataId',
							bind: {
								store: '{availableFilterMarketListStore}'
							}
						},
						cellTooltip: true
					})
				]
			}
		}
	]
});