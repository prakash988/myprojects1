/**
 * TODO - add description
 *
 * @author jaroslav.rulisek
 * @since 20.04.2021
 */
Ext.define('SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisGrid', {
	extend: 'BC.component.grid.GridPanel',
	alias: 'widget.sdbpBudgetAnalysisGrid',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.store.KeyValueStore',
		'Ext.container.Container',
		'Ext.grid.column.Check',
		'Ext.grid.column.Widget',
		'Ext.layout.container.HBox',
		'SDBP.i18n'
	],

	uses: [
		'BC.utils.ClassicGridUtils',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisPromoteActionItemOTOModel'
	],
	itemId: 'actionList',
	config: {
		data: null
	},


	border: true,
	margin: '0 0 10 0',
	maxHeight: 400,
	enableColumnMove: false,
	columns: function () {
		const meta = SDBP.modelGen.budget.analysis.BudgetAnalysisPromoteActionItemOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [
			getCol({
				text: SDBP.i18n.text.NAME_FORDERAKTION,
				tooltip: SDBP.i18n.text.NAME_FORDERAKTION,
				cellTooltip: true,
				metadata: meta.promoteActionName,
				menuDisabled: true,
				minWidth: 120,
				flex: 2,
				renderer: 'promoteActionNameRenderer'
			}),
			getCol({
				text: SDBP.i18n.text.BudgetAnalysisDetailTab.grid.PROMOTEACTIONCODE_TITLE,
				tooltip: SDBP.i18n.text.BudgetAnalysisDetailTab.grid.PROMOTEACTIONCODE_TITLE,
				cellTooltip: true,
				metadata: meta.promoteActionCode,
				menuDisabled: true,
				width: 100
			}),
			getCol({
				text: SDBP.i18n.text.budgetnAnalzyisDetail.tab.grid.PROMOTEACTIONTYPENAME,
				tooltip: SDBP.i18n.text.budgetnAnalzyisDetail.tab.grid.PROMOTEACTIONTYPENAME,
				cellTooltip: true,
				metadata: meta.promoteActionTypeBudgetGroupName,
				menuDisabled: true,
				width: 100
			}),
			{
				xtype: 'widgetcolumn',
				text: SDBP.i18n.text.VERSION,
				tooltip: SDBP.i18n.text.budgetnAnalzyisDetail.tab.grid.PROMOTEACTIONTYPENAME,
				cellTooltip: true,
				formLine: true,
				width: 70,
				widget: {
					xtype: 'container',
					bind: {
						hidden: '{!record}'  //This binding must be here otherwise button's binding will not work
					},
					layout: 'hbox',
					items: [
						{
							xtype: 'bcDisplayField',
							bind: {
								value: '{record.promoteActionVersion}',
								hidden: '{promoteActionVersionSelectionTypeHidden}'
							},
							renderer: function (val, cmp) {
								let value = val;

								if (val) {
									if (val.text) {
										value = val.text
									} else {
										value = cmp.value.text;
									}
								}

								return value;
							}
						},
						{
							xtype: 'bcKeyValueCombo',
							width: 50,
							bind: {
								value: '{record.promoteActionVersion}',
								disabled: '{promoteActionVersionSelectionTypeDisabled}',
								hidden: '{!promoteActionVersionSelectionTypeHidden}',
								store: {
									type: 'bcKeyValueStore',
									tContext: '{tContext}',
									url: 'budget/getAvailablePromoteActionVersionList.json',
									proxy: {
										extraParams: {
											promoteActionId: '{record.promoteActionId}',
											validSince: '{detailData.validSince}',
											validUntil: '{detailData.validUntil}'
										}
									}
								}
							},
							listeners: {
								select: 'onBudgetAnalysisGridVersionSelect'
							}
						}
					]
				}
			},
			getCol({
				text: SDBP.i18n.text.GULTIG_VON,
				tooltip: SDBP.i18n.text.GULTIG_VON,
				cellTooltip: true,
				metadata: meta.validSince,
				menuDisabled: true,
				width: 80
			}),
			getCol({
				text: SDBP.i18n.text.GULTIG_BIS,
				tooltip: SDBP.i18n.text.GULTIG_BIS,
				cellTooltip: true,
				metadata: meta.validUntil,
				menuDisabled: true,
				width: 70
			}),
			getCol({
				text: SDBP.i18n.text.budgetnAnalzyisDetail.tab.grid.DATASOURCETYPE,
				tooltip: SDBP.i18n.text.budgetnAnalzyisDetail.tab.grid.DATASOURCETYPE,
				cellTooltip: true,
				metadata: meta.dataSourceType,
				menuDisabled: true,
				width: 100
			}),
			getCol({
				text: SDBP.i18n.text.budgetnAnalzyisDetail.tab.grid.VOLUMEBASISVERSION,
				tooltip: SDBP.i18n.text.budgetnAnalzyisDetail.tab.grid.VOLUMEBASISVERSION,
				cellTooltip: true,
				metadata: meta.volumeBasisVersion,
				menuDisabled: true,
				cellTooltipRenderer: function (recordValue, record) {
					return record.get(meta.volumeBasisVersionTooltip.name);
				},
				minWidth: 120,
				flex: 1
			}),
			getCol({
				xtype: 'checkcolumn',
				text: SDBP.i18n.text.AUSWAHL,
				tooltip: SDBP.i18n.text.AUSWAHL,
				cellTooltip: true,
				metadata: meta.selected,
				menuDisabled: true,
				width: 70,
				listeners: {
					checkchange: 'onBudgetAnalysisGridCheckChange'
				}
			})
		]
	}
});
