/**
 * Sales Analysis Detail Tab
 *
 * @author bretislav.kindl
 * @since 09.05.2022
 */
Ext.define('PSAFS.view.sales.detail.SalesAnalysisDetailTab', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsSalesAnalysisDetailTab',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.sales.SaleCarModelOptionItemOTOModel',
		'PSAFS.view.sales.detail.SalesAnalysisDetailTabController',
		'PSAFS.view.sales.detail.SalesAnalysisDetailTabModel'
	],


	viewModel: {
		type: 'psafsSalesAnalysisDetailTabModel'
	},

	controller: 'psafsSalesAnalysisDetailTabController',

	minWidth: 1200,
	maxWidth: 2000,
	maxHeight: 700,
	modal: true,
	title: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.TITLE,
	validateOnShow: true,

	resizable: true,

	layout: 'fit',

	listeners: {
		resize: function (component, x, y) {
			const grid = component.down('bcGridPanel');
			grid.setSize(x - 5, '100%');
		},
		render: 'onRefresh',
		beforeShow: function (component) {
			const parent = component.up(),
				parentWidth = parent.getWidth() - 40;
			let width;
			if (component.getMaxWidth() < parentWidth) {
				width = component.getMaxWidth();
			} else if (component.getMinWidth() < parentWidth) {
				width = parentWidth;
			} else {
				width = component.getMinWidth();
			}
			component.setWidth(width);
		}
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonClose({
			handler: 'onClose'
		})
	],

	items: [
		{
			xtype: 'bcGridPanel',
			sortable: false,
			sortableColumns: false,
			enableColumnMove: false,
			scrollable: true,
			bind: {
				store: '{gridStore}',
				// selection: '{carModelHistoryGridSelectedRecord}'
			},
			columns: function () {
				const metaData = PSAFS.modelGen.sales.SaleCarModelOptionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CARMODELOPTIONTYPE,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CARMODELOPTIONTYPE_TOOLTIP,
						metadata: metaData.carModelOptionType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CARMODELOPTIONCODE,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CARMODELOPTIONCODE_TOOLTIP,
						metadata: metaData.carModelOptionCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CARMODELOPTIONNAME,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CARMODELOPTIONNAME_TOOLTIP,
						metadata: metaData.carModelOptionName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CATALOGUEPRICE,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CATALOGUEPRICE_TOOLTIP,
						metadata: metaData.cataloguePrice,
						renderer: 'priceRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CATALOGUEPRICEINCLUDINGVAT,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.CATALOGUEPRICEINCLUDINGVAT_TOOLTIP,
						metadata: metaData.cataloguePriceIncludingVat,
						renderer: 'priceRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.INVOICEAMOUNT,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.INVOICEAMOUNT_TOOLTIP,
						metadata: metaData.invoiceAmount,
						renderer: 'priceRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.INVOICEAMOUNTINCLUDINGVAT,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.INVOICEAMOUNTINCLUDINGVAT_TOOLTIP,
						metadata: metaData.invoiceAmountIncludingVat,
						renderer: 'priceRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.DISCOUNT,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.DISCOUNT_TOOLTIP,
						metadata: metaData.discount,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.DISCOUNTAMOUNT,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.DISCOUNTAMOUNT_TOOLTIP,
						metadata: metaData.discountAmount,
						renderer: 'priceRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.DISCOUNTAMOUNTINCLUDINGVAT,
						tooltip: PSAFS.i18n.text.sales.detail.SalesAnalysisDetailTab.column.DISCOUNTAMOUNTINCLUDINGVAT_TOOLTIP,
						metadata: metaData.discountAmountIncludingVat,
						renderer: 'priceRenderer',
						cellTooltip: true
					})
				]
			}
		}
	]
});