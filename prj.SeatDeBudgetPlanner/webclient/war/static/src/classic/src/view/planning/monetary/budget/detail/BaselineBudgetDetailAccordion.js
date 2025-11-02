/**
 * Customer accordion
 *
 * @author jaroslav.rulisek
 * @since 06.04.2021
 */
Ext.define('SDBP.view.planning.monetary.budget.detail.BaselineBudgetDetailAccordion', {
	extend: 'Ext.Container',
	alias: 'widget.sdbpBaselineBudgetDetailAccordion',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.data.GridStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.layout.container.Accordion',
		'SDBP.i18n'
	],
	uses: [
		'SDBP.modelGen.budget.baseline.BaselineBudgetCarModelItemOTOModel'
	],

	config: {
		baselineBudgetPlanData: undefined
	},
	cls: 'customer-accordion',
	title: SDBP.i18n.text.BASELINEBUDGETDETAIL_UPE_UND_PENETRATION,
	flex: 1,
	defaults: {
		collapsed: true,
		header:{
			height: 26
		},
		listeners: {
			beforeexpand:
				function (item) {
					const disableNextExpand = item.up('sdbpBaselineBudgetDetailAccordion').lookupViewModel().get('disableNextExpand');
					if(disableNextExpand){
						item.up('sdbpBaselineBudgetDetailAccordion').lookupViewModel().set('disableNextExpand', false);
						return false;
					}else{
						item.up("container").onAccordionExpand(item);
					}
				},

			beforecollapse:
				function (item) {
					item.up('sdbpBaselineBudgetDetailAccordion').lookupViewModel().set('disableNextExpand', true);
					item.setUi('default');
				}
		},
	},

	layout: {
		// layout-specific configs go here
		type: 'accordion',
		animate: true,
		multi: true,
		itemCls: [Ext.baseCSSPrefix + 'box-customer-accordion-item'],
	},
	margin: '0 0 10 0',

	updateBaselineBudgetPlanData: function (data) {
		if (data != null) {
			this.prepareAccordion(data);
		}
	},

	onAccordionExpand: function (item) {
		const isEmpty = item.items.items.length === 0;

		if (isEmpty) {
			const items = item.config.data.items,
				grid = this.createGrid(items);
			item.add(grid);
		}
		item.setUi('bbDetailCustomerGrid');
	},

	/** @param {SDBP.budget.baseline.BaselineBudgetCustomerCategoryItemOTO[]} list */
	prepareAccordion: function (list) {
		this.removeAll(false);

		if (Ext.isArray(list) && list.length > 0) {
			for (let i = 0; i < list.length; i++) {
				const category = list[i];
				const item = {
					title: category.customerCategoryName,
					data: { items: category.carModelItemList },
				};
				this.add(item);
			}
		}
	},

	createGrid: function (data) {
		return {
			xtype: 'bcGridPanel',
			cls: 'baselineBudgetDetailCustomerGrid',
			// reference: 'baselineBudgetDetailCustomerGrid',
			store: {
				type: 'bcGridStore',
				model: 'SDBP.modelGen.budget.baseline.BaselineBudgetCarModelItemOTOModel',
				remoteFilter: false,
				remoteSort: false,
				data: data,
			},
			border: true,
			margin: '0 0 0 0',
			flex: 1,
			enableColumnMove: false,
			columns: function () {
				const meta = SDBP.modelGen.budget.baseline.BaselineBudgetCarModelItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.BASELINEBUDGETDETAIL_CUSTOMERCATEGORY_COLUMN_MODELL,
						metadata: meta.carModelName,
						menuDisabled: true
					}),
					{
						text: SDBP.i18n.text.BASELINEBUDGETDETAIL_CUSTOMERCATEGORY_COLUMN_EUR_BETRAGE_NETO,
						menuDisabled: true,
						columns: [
							getCol({
								text: SDBP.i18n.text.BASELINEBUDGETDETAIL_CUSTOMERCATEGORY_COLUMN_DS_UPE,
								metadata: meta.upe,
								menuDisabled: true,
								format: BC.utils.NumberUtils.formats.DECIMAL_EURO,
								width: 130
							}),
							getCol({
								text: SDBP.i18n.text.BASELINEBUDGETDETAIL_CUSTOMERCATEGORY_COLUMN_DS_BUDGET_TACTICALS,
								metadata: meta.budget,
								menuDisabled: true,
								format: BC.utils.NumberUtils.formats.DECIMAL_EURO,
								width: 130
							})
						]
					},
					{
						text: SDBP.i18n.text.BASELINEBUDGETDETAIL_CUSTOMERCATEGORY_COLUMN_PENETRATION_FS_AG,
						menuDisabled: true,
						columns: [
							getCol({
								text: SDBP.i18n.text.BASELINEBUDGETDETAIL_CUSTOMERCATEGORY_COLUMN_LEASING,
								metadata: meta.leasingRate,
								menuDisabled: true,
								format: '0,000.0 %',
								width: 110
							}),
							getCol({
								text: SDBP.i18n.text.BASELINEBUDGETDETAIL_CUSTOMERCATEGORY_COLUMN_FINANZIERUNG,
								metadata: meta.financingRate,
								menuDisabled: true,
								format: '0,000.0 %',
								width: 110
							}),
							getCol({
								text: SDBP.i18n.text.BASELINEBUDGETDETAIL_CUSTOMERCATEGORY_COLUMN_DIENSTLEISTUNG,
								metadata: meta.serviceRate,
								menuDisabled: true,
								format: '0,000.0 %',
								width: 110
							}),
							getCol({
								text: SDBP.i18n.text.BASELINEBUDGETDETAIL_CUSTOMERCATEGORY_COLUMN_WARTUNG,
								metadata: meta.maintenanceRate,
								menuDisabled: true,
								format: '0,000.0 %',
								width: 110
							})
						]
					}
				]
			}
		}

	},
});