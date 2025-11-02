/**
 * Customer category browseTab
 *
 * @author ilja.meleskevic
 * @since 15/08/2023
 */
Ext.define('SDBP.view.admin.customerCategory.browse.CustomerCategoryStructureBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpCustomerCategoryStructureBrowseTab',

	requires: [
		'BC.IconClassMap',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureBrowseViewOTOModel',
		'SDBP.modelGen.admin.customer.CustomerCategoryStructureItemOTOModel',
		'SDBP.view.admin.customerCategory.browse.CustomerCategoryStructureBrowseTabController',
		'SDBP.view.admin.customerCategory.browse.CustomerCategoryStructureBrowseTabViewModel'
	],

	viewModel: { type: 'sdbpCustomerCategoryStructureBrowseTabViewModel' },
	controller: /*  */ 'sdbpCustomerCategoryStructureBrowseTabController',

	listeners: {
		activate: 'onActivateRefresh',

	},

	title: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: SDBP.EnumMetadata.grid.CustomerCategoryStructureGridViewType.constants.DEFAULT.name,

			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
			},
			exportConfig: {
				permissionFieldName: SDBP.modelGen.admin.customer.CustomerCategoryStructureBrowseViewOTOModel.metadata.customerCategoryStructureExportPermissionLevel.name
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail',
			},

			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						disabled: false,
						bind: {
							disabled: '{!selectedRecord}'
						}
					})
				],
				prependButtons: true
			},

			columns: function () {
				const m = SDBP.modelGen.admin.customer.CustomerCategoryStructureItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.ACTIVE,
						tooltip: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.active.TOOLTIP,
						metadata: m.active,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.VERSION,
						tooltip: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.version.TOOLTIP,
						metadata: m.customerStructureVersion,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.STATUS,
						tooltip: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.status.TOOLTIP,
						metadata: m.customerCategoryStructureState,
						cellTooltip: true,
					}),

					getCol({
						text: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.VALIDSINCE,
						tooltip: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.validSince.TOOLTIP,
						metadata: m.validSince,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.VALIDUNTIL,
						tooltip: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.validUntil.TOOLTIP,
						metadata: m.validUntil,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.CREATEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.createdByUserName.TOOLTIP,
						metadata: m.createdByUserName,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.CREATEDAT,
						tooltip: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.createdAt.TOOLTIP,
						metadata: m.createdAt,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.CHANGEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.changedByUserName.TOOLTIP,
						metadata: m.changedByUserName,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.CHANGEDAT,
						tooltip: SDBP.i18n.text.view.customerCategory.browse.CustomerCategoryStructureBrowseTab.column.changedAt.TOOLTIP,
						metadata: m.changedAt,
						cellTooltip: true
					}),
				];
			},
		}
	]
});