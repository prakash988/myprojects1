/**
 * BaselineBudget BrowseTab
 *
 * @author rulda
 * @date 9/2/2021
 */
Ext.define('SDBP.view.planning.monetary.budget.BaselineBudgetBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpBaselineBudgetBrowseTab',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.budget.baseline.BaselineBudgetItemOTOModel',
		'SDBP.view.planning.monetary.budget.BaselineBudgetBrowseTabController',
		'SDBP.view.planning.monetary.budget.BaselineBudgetBrowseTabViewModel'
	],

	viewModel: { type: 'sdbpBaselineBudgetBrowseTabViewModel' },
	controller: /* */ 'sdbpBaselineBudgetBrowseTabController',

	title: SDBP.i18n.text.baselineBudget.tab.TITLE,

	listeners: {
		activate: 'onActivateRefresh',
	},

	bbar: [
		'->',
		BC.component.Button.createButtonNew({
			text: SDBP.i18n.text.NEUER_BUDGETRAHMEN,
			handler: 'onBtnNew',
			bind: {
				hidden: '{!createBaselineBudgetBehavior.visible}'
			}
		}),

		BC.component.Button.createButtonCopy({
			handler: 'onBtnCopy',
			text: SDBP.i18n.text.BASELINEBUDGETBROWSETAB_BTN_COPY_BUDGETRAHMEN_KOPIEREN,
			bind: {
				hidden: '{!createBaselineBudgetBehavior.visible}',
				disabled: '{!selectedRecord}'
			}
		}),
		BC.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			disabled: false,
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig:  'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail',
			},
			columns: function () {
				const meta = SDBP.modelGen.budget.baseline.BaselineBudgetItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.NAME_FORECAST,
						tooltip: SDBP.i18n.text.DER_NAME_UNTER_DEM_DER_ANWENDER_DAS_BUDGET_GESPEICHERT_HAT__N,
						metadata: meta.baselineBudgetName
					}),
					getCol({
						text: SDBP.i18n.text.MARKE,
						tooltip: SDBP.i18n.text.DIE_MARKE_DER_DAS_BUDGET_ZUGEORDNET_WIRD_,
						metadata: meta.carBrand,
						filter: {
							xtype: 'bcKeyValueCombo',
							store: {
								type: 'bcKeyValueStore',
								url: 'budget/getAvailableCarBrandListBudget.json',
								addEmptyValue: true
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.PLANUNGSJAHR,
						tooltip: SDBP.i18n.text.DAS_JAHR__FUR_DAS_DAS_BUDGET_DEFINIERT_WIRD_,
						metadata: meta.year,
						format: BC.utils.NumberUtils.formats.NONE,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							bind: {
								store: '{planningYearFilterStore}'
							},
							getSubmitValue: function () {
								if (this.getValue()) {
									return parseInt(this.getValue());
								}
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.VERSION,
						tooltip: SDBP.i18n.text.DIE_VERSIONSNUMMER_DES_BUDGET_,
						metadata: meta.versionNumber,
					}),
					getCol({
						text: SDBP.i18n.text.BEMERKUNG,
						tooltip: SDBP.i18n.text.EINE_BEMERKUNG_ZUM_BUDGET__DIE_VON_EINEM_ANWENDER_GESPEICHERT_WURDE,
						metadata: meta.description,
					}),
				]
			}
		}
	]
});