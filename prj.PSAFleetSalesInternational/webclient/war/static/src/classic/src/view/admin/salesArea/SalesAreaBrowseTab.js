/**
 * SalesArea BrowseTab
 *
 * @author jaroslav.rulisek
 * @since 06-08-2021
 */
Ext.define('PSAFS.view.admin.salesArea.SalesAreaBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsSalesAreaBrowseTab',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.component.grid.filter.MandantColumnFilter',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.salesarea.SalesAreaBrowseViewOTOModel',
		'PSAFS.modelGen.admin.salesarea.SalesAreaItemOTOModel',
		'PSAFS.view.admin.salesArea.SalesAreaBrowseTabController',
		'PSAFS.view.admin.salesArea.SalesAreaBrowseTabViewModel',
		'PSAFS.view.admin.salesArea.SalesAreaDetailDialog'
	],

	viewModel: { type: 'psafsSalesAreaBrowseTabViewModel' },
	controller: /*  */ 'psafsSalesAreaBrowseTabController',

	bind: {
		title: '{title}'
	},

	lazyItems: [{ xtype: 'psafsSalesAreaDetailDialog', lazyConfigName: 'SalesAreaDetailDialog' }],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.SalesAreaGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.salesarea.SalesAreaBrowseViewOTOModel.metadata.salesAreaListExportPermissionLevel.name
			},
			flex: 1,
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onBtnNew',
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.admin.salesarea.SalesAreaBrowseViewOTOModel.metadata.salesAreaCreationPermissionLevel.name + '}'
						}
					}),
					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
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
				itemdblclick: 'onBtnDetail'
			},

			columns: function () {
				const m = PSAFS.modelGen.admin.salesarea.SalesAreaItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				/** @type {PSAFS.view.admin.salesArea.SalesAreaBrowseTabController} */
				const viewController = this.lookupController();

				return [
					getCol({
						text: PSAFS.i18n.text.MARKET,
						tooltip: PSAFS.i18n.text.MARKET,
						metadata: m.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							store: {
								type: 'bcKeyValueStore',
								url: 'salesArea/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.BRAND,
						tooltip: PSAFS.i18n.text.BRAND,
						metadata: m.mandant,
						filter: {
							xtype: 'bcMandantColumnFilter',
							storeLoadUrl: 'salesArea/readAvailableFilterMandantList.json'
						},
						cellTooltip: true
					}),
					getCol({
						text: viewController.getSalesAreaCodeText(),
						tooltip: viewController.getSalesAreaCodeText(),
						metadata: m.salesAreaCode,
						cellTooltip: true
					}),
					getCol({
						text: viewController.getSalesAreaNameText(),
						tooltip: viewController.getSalesAreaNameText(),
						metadata: m.salesAreaName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.RESPONSIBLEUSERNAME,
						tooltip: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.RESPONSIBLEUSERNAME_TOOLTIP,
						metadata: m.responsibleUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.ISDEFAULT,
						tooltip: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.ISDEFAULT_TOOLTIP,
						metadata: m.isDefault,
						cellTooltip: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: PSAFS.i18n.text.iew.admin.salesArea.SalesAreaBrowseTab.grid.column.REGIONCODE,
						tooltip: PSAFS.i18n.text.view.admin.salesArea.SalesAreaBrowseTab.grid.column.REGIONCODE_TOOLTIP,
						metadata: m.regionCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.iew.admin.salesArea.SalesAreaBrowseTab.grid.column.REGIONNAME,
						tooltip: PSAFS.i18n.text.view.admin.salesArea.SalesAreaBrowseTab.grid.column.REGIONNAME_TOOLTIP,
						metadata: m.regionName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.admin.salesArea.SalesAreaBrowseTab.grid.column.BUSINESSTYPE,
						tooltip: PSAFS.i18n.text.view.admin.salesArea.SalesAreaBrowseTab.grid.column.BUSINESSTYPE_TOOLTIP,
						metadata: m.businessType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.iew.admin.salesArea.SalesAreaBrowseTab.grid.column.VALIDUNTIL,
						tooltip: PSAFS.i18n.text.view.admin.salesArea.SalesAreaBrowseTab.grid.column.VALIDUNTIL_TOOLTIP,
						metadata: m.validUntil,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.DEALERSALESAREANAMES,
						tooltip: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.DEALERSALESAREANAMES_TOOLTIP,
						metadata: m.dealerSalesAreaNames,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.ZONEMANAGERSALESAREANAME,
						tooltip: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.ZONEMANAGERSALESAREANAME_TOOLTIP,
						metadata: m.zoneManagerSalesAreaName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.F2MLEASERSALESAREANAME,
						tooltip: PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.F2MLEASERSALESAREANAME_TOOLTIP,
						metadata: m.f2mLeaserSalesAreaName,
						cellTooltip: true
					}),
				]
			}
		}
	]
});