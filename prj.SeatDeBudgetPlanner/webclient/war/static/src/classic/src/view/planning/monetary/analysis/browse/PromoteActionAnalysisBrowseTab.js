/**
 * Promote Action Analysis BrowseTab
 *
 * @author petr.darbujan
 * @since 28.03.2023
 */
Ext.define('SDBP.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpPromoteActionAnalysisBrowseTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.ComboBox',
		'BC.component.form.FormPanel',
		'BC.component.form.MonthYearField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.feature.RecordSummaryFeature',
		'BC.component.multiselector.MultiSelectorField',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.form.field.Tag',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.selection.CheckboxModel',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel',
		'SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisItemOTOModel',
		'SDBP.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTabController',
		'SDBP.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTabViewModel'
	],

	uses: [
		'BC.component.form.KeyValueCombo'
	],


	viewModel: { type: 'sdbpPromoteActionAnalysisBrowseTabViewModel' },
	controller: /*  */ 'sdbpPromoteActionAnalysisBrowseTabController',

	listeners: {
		render: 'onRender'
	},

	bind: {
		title: '{tabTitle}'
	},

	initComponent: function () {
		this.getDefaultButtons().shift();  //It removes the Refresh button

		this.callParent(arguments);
	},

	tbar: [
		{
			xtype: 'bcFormPanel',
			width: '100%',
			bodyPadding: 2,
			layout: {
				type: 'hbox'
			},
			height: 156,
			fieldDefaults: {
				labelAlign: 'top'
			},
			defaults: {
				margin: '0 0 8 8',
				flex: 2
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					bind: {
						behavior: '{comboboxListContainerBehaviour}'
					},
					items: [
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: SDBP.i18n.text.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.planningSheetAId.LABEL,
							metadata: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.planningSheetAId,
							queryCaching: false,
							allowBlank: false,
							bind: {
								behavior: '{planningSheetABehavior}',
								store: '{availablePlanningSheetsAStore}',
								selection: '{planningSheetA}'
							},
							listeners: {
								select: 'onPlanningSheetASelect'
							}
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: SDBP.i18n.text.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.planningSheetAId.LABEL1,
							metadata: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.planningSheetBId,
							queryCaching: false,
							allowBlank: false,
							bind: {
								behavior: '{planningSheetBBehavior}',
								store: '{availablePlanningSheetsBStore}',
								selection: '{planningSheetB}'
							}
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							reference: 'baselineBudgetListContainer'
						}
					]
				},
				{
					xtype: 'bcMultiSelectorField',
					fieldLabel: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.filterField.CARMODELIDLIST,
					metadata: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.carModelIdList,
					bind: {
						behavior: '{carModelBehavior}',
						value: '{carModelIdList}'
					},
					multiSelector: {
						reloadSearchStoreOnPopupExpand: true,
						search: {
							bind: {
								store: '{availableCarModelsStore}',
							}
						},
						height: 126,
					},
				},
				{
					xtype: 'tagfield',
					fieldLabel: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.filterField.PROMOTEACTIONIDLIST,
					name: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.promoteActionIdList.name,
					valueField: 'id',
					queryMode: 'remote',
					bind: {
						behavior: '{promoteActionBehavior}',
						store: '{availablePromoteActionsStore}',
						value: '{promoteActionIdList}'
					},
					queryCaching: false,
					forceSelection: false,
					required: false,
					selectOnFocus: false,
					flex: 6
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					flex: null,
					width: 110,
					items: [
						{
							xtype: 'bcMonthYearField',
							fieldLabel: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.filterField.VALIDSINCE,
							metadata: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.validSince,
							bind: {
								value: '{validSince}'
							},
							listeners: {
								select: 'onValidMothSelect'
							}
						},
						{
							xtype: 'bcMonthYearField',
							fieldLabel: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.filterField.VALIDUNTIL,
							metadata: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.validUntil,
							bind: {
								value: '{validUntil}'
							},
							listeners: {
								select: 'onValidMothSelect'
							}
						}
					]
				},
				{
					xtype: 'bcMultiSelectorField',
					fieldLabel: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.filterField.CARMODELIDLIST1,
					metadata: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.customerCategoryIdList,
					bind: {
						behavior: '{fieldWhereYearIsRequiredBehavior}',
						value: '{customerCategoryIdList}'
					},
					multiSelector: {
						reloadSearchStoreOnPopupExpand: true,
						search: {
							bind: {
								store: '{availableCustomerCategoriesStore}',
							}
						},
						height: 126,
					},
					listeners: {
						change: 'onValidCustomerCategorySelect'
					}
				},
				{
					xtype: 'bcMultiSelectorField',
					fieldLabel: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.filterField.PROMOTEACTIONTYPEGROUPIDLIST,
					metadata: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.promoteActionTypeGroupIdList,
					bind: {
						behavior: '{typeFieldsBehavior}',
						value: '{promoteActionTypeGroupIdList}'
					},
					multiSelector: {
						reloadSearchStoreOnPopupExpand: true,
						search: {
							bind: {
								store: '{availablePromoteActionTypeGroupsStore}',
							}
						},
						height: 126,
					},
				},
				{
					xtype: 'bcMultiSelectorField',
					fieldLabel: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.filterField.DATASOURCETYPELIST,
					metadata: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.dataSourceTypeList,
					bind: {
						behavior: '{typeFieldsBehavior}',
						value: '{dataSourceTypeList}'
					},
					multiSelector: {
						reloadSearchStoreOnPopupExpand: true,
						search: {
							bind: {
								store: '{availableDataSourceTypesStore}'
							}
						},
						height: 126,
					},
					listeners: {
						change: 'onDataSourceTypeListChange'
					}
				},
				{
					xtype: 'bcCheckBox',
					fieldLabel: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.filterField.SELECTEDITEMS,
					metadata: SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisFilterITOModel.metadata.showOnlySelectedItems,
					bind: {
						value: '{showOnlySelectedItems}'
					},
					width: 170,
					flex: null
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					flex: null,
					width: 180,
					margin: '0 10',
					defaults: {
						formLine: true
					},
					items: [
						BC.component.Button.createButtonRefresh({
							handler: 'onRefresh',
							text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.button.RECALCULATE,
							margin: '0 0 4 0',
							formBind: true
						}),
						BC.component.Button.createButtonExport({
							handler: 'onExport',
							text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.button.EXPORT_EXCEL,
							formBind: true
						}),
					]
				}
			]
		}
	],
	items: [
		{
			xtype: 'bcGridPanel',
			features: [{
				ftype: 'bcRecordSummaryFeature'
			}],
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			selModel: {
				type: 'checkboxmodel'
			},
			enableColumnHide: false,
			enableColumnMove: false,
			enableColumnResize: false,
			sortableColumns: false,

			height: 500,
			border: 1,
			columns: function () {
				const m = SDBP.modelGen.planning.monetary.action.analysis.PromoteActionAnalysisItemOTOModel.metadata,
					subColumnDefaults = {
						summaryType: 'record',
						style: { 'text-align': 'right' },
						tooltip: true,
						cellTooltip: true,
						flex: 1,
						minWidth: 80
					},
					getCol = function (columnConfig) {
						const column = {};
						Ext.apply(column, columnConfig, subColumnDefaults);
						return BC.utils.ClassicGridUtils.getColumnByType(column);
					},
					promoteActionAnalysisType = this.lookupViewModel().get('promoteActionAnalysisType'),
					isOverview = promoteActionAnalysisType === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.OVERALL_OVERVIEW.name,
					isPromoteAction = promoteActionAnalysisType === SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.PROMOTE_ACTION.name;


				return [
					BC.utils.ClassicGridUtils.getColumnByType({
						text: '',
						metadata: m.isSelected,
						cellTooltip: true,
						width: 30
					}),
					{
						text: '',
						flex: 2,
						columns: [
							BC.utils.ClassicGridUtils.getColumnByType({
								text: '',
								metadata: m.itemName,
								summaryRenderer: function () {
									return SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.summaryRow.TOTAL;
								},
								cellTooltip: true,
								width: 250
							}),
							BC.utils.ClassicGridUtils.getColumnByType({
								text: '',
								metadata: m.itemCode,
								cellTooltip: true,
								width: 110,
								hidden: (isPromoteAction) ? false : true,
							})
						]
					},
					{
						//Groupe: UNITS
						text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.columnGroup.UNITS,
						flex: 4,
						minWidth: 320,
						columns: [
							getCol({
								text: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDUNITS_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDUNITS,
								tooltip: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDUNITS_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDUNITS,
								metadata: m.plannedUnits,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer',
								tdCls: Ext.baseCSSPrefix + 'grid-cell-special-left'  //it produces the vertical line on the left
							}),
							getCol({
								text: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTUNITS_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTUNITS,
								tooltip: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTUNITS_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTUNITS,
								metadata: m.forecastUnits,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer'
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.ACTUALUNITS,
								tooltip: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.ACTUALUNITS,
								metadata: m.actualUnits,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer',
								hidden: (isOverview) ? true : false
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.DELTAUNITS,
								tooltip: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.DELTAUNITS,
								metadata: m.deltaUnits,
								renderer: 'deltaUnitRenderer',
								summaryRenderer: 'deltaUnitRenderer',
								tdCls: Ext.baseCSSPrefix + 'grid-cell-special'  //it produces the vertical line on the right
							}),
						]
					},
					{
						//Group: UPE
						text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.columnGroup.UPE + ' in €',
						flex: 3,
						minWidth: 240,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDUPE_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDUPE,
								tooltip: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDUPE_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDUPE,
								metadata: m.plannedUpe,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer'
							}),
							getCol({
								text: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTUPE_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTUPE,
								tooltip: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTUPE_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTUPE,
								metadata: m.forecastUpe,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer'
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.DELTAUPE,
								tooltip: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.DELTAUPE,
								metadata: m.deltaUpe,
								renderer: 'deltaUnitRenderer',
								summaryRenderer: 'deltaUnitRenderer',
								tdCls: Ext.baseCSSPrefix + 'grid-cell-special'  //it produces the vertical line on the right
							}),
						]
					},
					{
						//Group: AMOUNT PER UNIT
						text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.columnGroup.PER_UNIT + ' in €',
						flex: 4,
						minWidth: 320,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDAMOUNTPERUNIT_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDAMOUNTPERUNIT,
								tooltip: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDAMOUNTPERUNIT_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDAMOUNTPERUNIT,
								metadata: m.plannedAmountPerUnit,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer'
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTAMOUNTPERUNIT,
								tooltip: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTAMOUNTPERUNIT,
								metadata: m.forecastAmountPerUnit,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer',
								hidden: (isOverview) ? true : false
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.ACTUALAMOUNTPERUNIT_FOR_OVERVIEW,
								tooltip: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.ACTUALAMOUNTPERUNIT_FOR_OVERVIEW,
								metadata: m.actualAmountPerUnit,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer',
								hidden: (isOverview) ? false : true
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.DELTAAMOUNTPERUNIT,
								tooltip: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.DELTAAMOUNTPERUNIT,
								metadata: m.deltaAmountPerUnit,
								renderer: 'deltaUnitRenderer',
								summaryRenderer: 'deltaUnitRenderer',
								tdCls: Ext.baseCSSPrefix + 'grid-cell-special'  //it produces the vertical line on the right
							}),
						]
					},
					{
						//Group: AMOUNT
						text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.columnGroup.PRICE_TOTAL + ' in €',
						flex: 6,
						minWidth: 400,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDAMOUNT_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDAMOUNT,
								tooltip: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDAMOUNT_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.PLANNEDAMOUNT,
								metadata: m.plannedAmount,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer'
							}),
							getCol({
								text: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTAMOUNT_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTAMOUNT,
								tooltip: (isOverview)
									? SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTAMOUNT_FOR_OVERVIEW
									: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.FORECASTAMOUNT,
								metadata: m.forecastAmount,
								format: BC.utils.NumberUtils.formats.INTEGER,
								summaryRenderer: 'numberRenderer'
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.ACTUALAMOUNT,
								tooltip: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.ACTUALAMOUNT,
								metadata: m.actualAmount,
								format: BC.utils.NumberUtils.formats.INTEGER,
								hidden: (isOverview) ? true : false,
								summaryRenderer: 'numberRenderer'
							}),
							getCol({
								text: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.DELTA_AMOUNT,
								tooltip: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.column.DELTA_AMOUNT,
								metadata: m.deltaAmount,
								renderer: 'deltaUnitRenderer',
								summaryRenderer: 'deltaUnitRenderer'
							}),
						]
					}
				]
			},
			bbar: [
				{
					xtype: 'box',
					html: SDBP.i18n.text.view.planning.monetary.analysis.browse.PromoteActionAnalysisBrowseTab.grid.HINT_ABOUT_TOTAL_PRICE_CALCULATION
				}
			]
		}
	]
});