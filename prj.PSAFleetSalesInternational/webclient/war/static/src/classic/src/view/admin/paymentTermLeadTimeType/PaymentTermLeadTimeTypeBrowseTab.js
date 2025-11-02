/**
 * Payment Term Lead Time Type Browse Tab
 *
 * @author bretislav.kindl
 * @since 04.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsPaymentTermLeadTimeTypeBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.grid.column.Widget',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeBrowseViewOTOModel',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeItemOTOModel',
		'PSAFS.view.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeBrowseTabController',
		'PSAFS.view.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeBrowseTabModel'
	],

	uses: [
		'BC.utils.ClassicGridUtils',
	],

	viewModel: { type: 'psafsPaymentTermLeadTimeTypeBrowseTabModel' },
	controller: /*  */ 'psafsPaymentTermLeadTimeTypeBrowseTabController',

	title: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.TITLE1,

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
							behavior: '{paymentTermLeadTimeTypeListCreationBehavior}'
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
				permissionFieldName: PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeBrowseViewOTOModel.metadata.paymentTermLeadTimeTypeListExportPermissionLevel.name
			},
			columns: function () {
				const metaData = PSAFS.modelGen.admin.paymentterm.PaymentTermLeadTimeTypeItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.paymentTermLeadTimeTypeCode.TEXT,
						tooltip: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.paymentTermLeadTimeTypeCode.TOOLTIP,
						metadata: metaData.paymentTermLeadTimeTypeCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.paymentTermLeadTimeTypeName.TEXT,
						tooltip: PSAFS.i18n.text.admin.paymentTermLeadTime.PaymentTermLeadTimeBrowseTab.column.paymentTermLeadTimeTypeName.TOOLTIP,
						metadata: metaData.paymentTermLeadTimeTypeName,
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
					}),
					getCol({
						text: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeBrowseTab.column.localizedPaymentTermLeadTimeTypeName.TEXT,
						tooltip: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeBrowseTab.column.localizedPaymentTermLeadTimeTypeName.TOOLTIP,
						metadata: metaData.localizedPaymentTermLeadTimeTypeName,
						cellTooltip: true
					}),
					{
						xtype: 'widgetcolumn',
						formLine: true,
						width: 40,
						widget: {
							xtype: 'container',
							bind: {
								hidden: '{!record}'  //This binding must be here otherwise button's binding will not work
							},
							items: [
								PSAFS.component.Button.createButton({
									iconCls: 'fa fa-globe',
									tooltip: PSAFS.i18n.text.admin.paymentTermLeadTimeType.PaymentTermLeadTimeTypeBrowseTab.column.btn.localization.TOOLTIP,
									actionButtonName: 'localizationButton',
									formLine: true,
									listeners: {
										buffer: 1,
										click: 'onLocalizationBtnClick'
									},
									bind: {
										permissionLevel: '{record.localizationViewingPermissionLevel}'
									}
								})
							]
						}
					},
				]
			}
		}
	]
});