/**
 * Stock Planning Parameter SubTab
 *
 * @author Vivek.gn
 * @since 19-05-2021
 */
Ext.define('SDBP.view.admin.parameter.stock.StockPlanningParameterSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpStockPlanningParameterSubTab',

	requires: [
		'BC.IconClassMap',
		'BC.component.Button',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'SDBP.i18n',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.StockPlanningParameterBrowseViewOTOModel',
		'SDBP.EnumMetadata',
		'SDBP.component.admin.parameter.AffectedCarsGridColumn',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.StockPlanningParameterBrowseViewOTOModel',
		'SDBP.modelGen.admin.planning.StockPlanningParameterItemOTOModel',
		'SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialog',
		'SDBP.view.admin.parameter.stock.StockPlanningParameterSubTabController',
		'SDBP.view.admin.parameter.stock.StockPlanningParameterSubTabViewModel'
	],

	uses: [
		'SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialog'
	],

	viewModel: { type: 'sdbpStockPlanningParameterSubTabViewModel' },
	controller: /*  */ 'sdbpStockPlanningParameterSubTabController',

	/**
	 * @method getStockPlanningDetailDialog
	 * @return {SDBP.view.admin.parameter.stock.StockPlanningDetailDialog}
	 * @template
	 */


	/**
	 * @private
	 */
	stockPlanningDetailDialogConfig: {
		xtype: 'sdbpStockPlanningDetailDialog',
		//lazyConfigName: 'stockPlanningDetailDialog',
		listeners: {
			datachanged: 'onRefresh'
		}
	},

	/**
	 * @private
	 */
	stockPlanningDetailDialog: null,

	/**
	 * @returns {SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialog}
	 */
	getStockPlanningDetailDialog: function () {
		if (!this.stockPlanningDetailDialog || this.stockPlanningDetailDialog.isDestroyed) {
			this.stockPlanningDetailDialog = this.add(this.stockPlanningDetailDialogConfig);
		}
		return this.stockPlanningDetailDialog;
	},

	listeners: {
		activate: 'onActivateRefresh'
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			maskTargetSelector: '[isSlaveTab]',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onOpenDetail'
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onOpenNew',
						hidden: true,
						bind: {
							permissionLevel: '{stockPlanningParameterCreationPermissionLevel}'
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
			exportConfig: {
				permissionFieldName: SDBP.modelGen.admin.planning.StockPlanningParameterBrowseViewOTOModel.metadata.stockPlanningParameterListExportPermissionLevel.name
			},
			columns: function () {
				let oto = SDBP.modelGen.admin.planning.StockPlanningParameterItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.ID,
						tooltip: SDBP.i18n.text.ID,
						metadata: oto.stockPlanningParameterCode
					}),
					getCol({
						text: SDBP.i18n.text.VERKAUFSKATEGORIE,
						tooltip: SDBP.i18n.text.VERKAUFSKATEGORIE,
						metadata: oto.customerCategoryCodes,
						cellTooltip: true,
						flex: 3,
						minWidth: 250,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{getAvailableCustomerCategoryCodeListStore}'
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.CARLINE,
						tooltip: SDBP.i18n.text.CARLINE,
						metadata: oto.carModelCodes,
						cellTooltip: true,
						flex: 2,
						minWidth: 150,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{getAvailableCarModelCodeListStore}'
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.STANDZEIT_HLB,
						tooltip: SDBP.i18n.text.STANDZEIT_HLB,
						metadata: oto.stockInDays
					}),
					getCol({
						text: SDBP.i18n.text.GULTIG_AB_ANKUNFT_HLB,
						tooltip: SDBP.i18n.text.GULTIG_AB_ANKUNFT_HLB,
						metadata: oto.validSince
					}),
					getCol({
						text: SDBP.i18n.text.GULTIG_BIS_ANKUNFT_HLB,
						tooltip: SDBP.i18n.text.GULTIG_BIS_ANKUNFT_HLB,
						metadata: oto.validUntil
					}),
					getCol({
						text: SDBP.i18n.text.ERSTELLT_AM,
						tooltip: SDBP.i18n.text.ERSTELLT_AM,
						metadata: oto.createdAt
					}),
					getCol({
						text: SDBP.i18n.text.ERSTELLT_VON,
						tooltip: SDBP.i18n.text.ERSTELLT_VON,
						metadata: oto.createdByUserName
					}),
					getCol({
						text: SDBP.i18n.text.GEANDERT_AM,
						tooltip: SDBP.i18n.text.GEANDERT_AM,
						metadata: oto.changedAt
					}),
					getCol({
						text: SDBP.i18n.text.GEANDERT_VON,
						tooltip: SDBP.i18n.text.GEANDERT_VON,
						metadata: oto.changedByUserName
					}),
					getCol({
						text: SDBP.i18n.text.AKTIV,
						tooltip: SDBP.i18n.text.AKTIV,
						metadata: oto.active,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.AKTUELL,
						tooltip: SDBP.i18n.text.AKTUELL,
						metadata: oto.inEffect,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					{
						xtype: 'sdbpAffectedCarGridColumn',
						planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.STOCK
					}
				]
			}
		}
	]
});
