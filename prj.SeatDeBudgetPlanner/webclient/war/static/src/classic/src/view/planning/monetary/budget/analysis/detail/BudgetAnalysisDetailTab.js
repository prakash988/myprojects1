/**
 * BudgetAnalysis Detail Tab
 *
 * @author rulda
 * @since 9/4/2021
 */


Ext.define('SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpBudgetAnalysisDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.MonthYearField',
		'BC.component.form.NumberField',
		'BC.component.form.TextField',
		'BC.component.multiselector.MultiSelector',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.data.proxy.Memory',
		'Ext.form.CheckboxGroup',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.form.Label',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.EnumMetadata',
		'SDBP.component.MultiSelectorTreeSearch',
		'SDBP.i18n',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisVolumeBasisVersionOTOModel',
		'SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisChart',
		'SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTabController',
		'SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisDetailTabViewModel',
		'SDBP.view.planning.monetary.budget.analysis.detail.BudgetAnalysisGrid',
		'SDBP.view.planning.monetary.budget.analysis.detail.PromoteActionBrowseGridDialog',
		'SDBP.view.planning.monetary.budget.analysis.detail.checkParamsKeyValueStore'
	],

	uses: [
		'BC.i18n',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel',
		'SDBP.modelGen.budget.analysis.BudgetAnalysisPromoteActionItemOTOModel',
		'SDBP.modelGen.car.CarModelSelectableTreeItemOTOModel',
		'SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel'
	],


	viewModel: { type: 'sdbpBudgetAnalysisDetailTabViewModel' },
	controller: 'sdbpBudgetAnalysisDetailTabController',

	lazyItems: [{
		xtype: 'sdbpPromoteActionBrowseGridDialog',
		lazyConfigName: 'promoteActionBrowseGridDialog'
	}],

	bbar: [
		'->',
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly

		}),

		BC.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			modeBehavior: null,
			bind: {
				modeBehavior: '{mbBtnEdit}'
			}
		}),
		BC.component.Button.createButtonCopy({
			handler: 'onBtnCopy',
			hidden: true,
			bind: {
				behavior: '{behaviorBtnCopy}'
			}
		}),
		BC.component.Button.createButtonDelete({
			handler: 'onDelete',
			bind: {
				modeBehavior: '{mbBtnDelete}'
			}
		})
	],

	modeHolder: true,
	bind: {
		mode: '{tabMode}',
		title: '{tabTitle}'
	},
	listeners: {
		render: 'onRender',
		activate: 'onActivate',
		beforedestroy: 'onBeforedestroy'
	},
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	/** @private */

	items: function () {
		let labelWidth1 = 140,
			labelWidth2 = 145,
			labelWidth3 = 160;

		return [
			{
				xtype: 'bcFormPanel',
				reference: 'rootForm',
				markEditableFields: true,
				bindToRecord: 'detailData',
				autoScroll: true,
				height: '100%',
				layout: {
					type: 'hbox'
				},
				items: [
					{
						xtype: 'container',
						flex: 1,
						minWidth: 700,
						items: [
							{
								xtype: 'fieldset',
								title: SDBP.i18n.text.BudgetAnalysisDetailTab.fieldset.BASISDATEN,
								margin: '0 0 16 0',
								layout: {
									type: 'vbox',
								},
								defaults: {
									labelWidth: labelWidth1,
								},
								items: [
									{
										xtype: 'bcDisplayField',
										height: 22,
										fieldLabel: SDBP.i18n.text.planning.monetary.budget.analysis.detail.tab.label.BUDGETANALYSISTYPE,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
										metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisType
									},
									{
										xtype: 'bcDisplayField',
										height: 22,
										fieldLabel: SDBP.i18n.text.NAME,
										metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisName,
										bind: {
											modeBehavior: '{ mbFieldsView }'
										}
									},
									{
										xtype: 'bcTextField',
										fieldLabel: SDBP.i18n.text.NAME,
										width: '100%',
										metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.budgetAnalysisName,
										bind: {
											modeBehavior: '{ mbFieldsEdit }'
										},
									},
									{
										xtype: 'container',
										layout: {
											type: 'hbox',
										},
										defaults: {
											flex: 1,
										},
										width: '100%',

										items: [
											{
												xtype: 'container',
												padding: '0 10 0 0',
												layout: {
													type: 'vbox',
													align: 'stretch'
												},
												defaults: {
													width: '100%',
													labelWidth: labelWidth1,
													editable: false,
													//forceSelection: true,
												},
												items: [
													{
														xtype: 'bcDisplayField',
														height: 22,
														fieldLabel: SDBP.i18n.text.MARKE,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.carBrand,
														bind: {
															modeBehavior: '{ mbFieldsView }'
														}
													},
													{
														xtype: 'bcKeyValueCombo',
														store: {
															type: 'bcKeyValueStore',
															url: 'budget/getAvailableCarBrandListAnalysis.json'
														},
														fieldLabel: SDBP.i18n.text.MARKE,
														labelWidth: labelWidth1,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.carBrand,
														defaultBindProperty: 'selection',
														listeners: { select: 'onSelectCarBrand' },
														bind: {
															modeBehavior: '{ mbFieldsEdit }',
														},
													},
													{
														xtype: 'bcDisplayField',
														height: 22,
														fieldLabel: SDBP.i18n.text.BudgetAnalysisDetailTab.VISIBILITYTYPE_LABEL,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.visibilityType,
														bind: {
															modeBehavior: '{ mbFieldsView }'
														}
													},
													{
														xtype: 'bcLocalizedEnumCombo',
														fieldLabel: SDBP.i18n.text.BudgetAnalysisDetailTab.VISIBILITYTYPE_LABEL,
														width: '100%',
														enumName: SDBP.EnumMetadata.budget.BudgetAnalysisVisibilityType.systemName,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.visibilityType,
														defaultBindProperty: 'selection',
														bind: {
															modeBehavior: '{ mbFieldsEdit }'
														},
													}
												]
											},
											{
												xtype: 'container',
												layout: {
													type: 'vbox',
													align: 'stretch'
												},
												defaults: {
													width: '100%',
													labelWidth: labelWidth2,
												},
												items: [
													{
														xtype: 'bcDisplayField',
														height: 22,
														fieldLabel: SDBP.i18n.text.PLANUNGSJAHR,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.planningYear,
														bind: {
															modeBehavior: '{ mbFieldsView }'
														},
													},
													{
														xtype: 'bcKeyValueCombo',
														fieldLabel: SDBP.i18n.text.PLANUNGSJAHR,
														editable: false,
														//forceSelection: true,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.planningYear,
														defaultBindProperty: 'selection',
														listeners: { select: 'onSelectPlanningYear' },
														bind: {
															store: {
																type: 'bcKeyValueStore',
																tContext: '{tContext}',
																url: 'budget/getAvailableAnalysePlanningYear.json'
															},
															modeBehavior: '{ mbFieldsEdit }',
														},
													},
													{
														xtype: 'container',
														layout: {
															type: 'hbox'
														},
														defaults: {
															xtype: 'bcMonthYearField',
															labelWidth: labelWidth2
														},

														items: [
															{
																xtype: 'bcDisplayField',
																height: 22,
																fieldLabel: SDBP.i18n.text.AUSWERTUNGSZEITRAUM,
																defaultBindProperty: null,
																modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
																bind: {
																	value: '{dateRange}',
																}
															},
															{
																fieldLabel: SDBP.i18n.text.AUSWERTUNGSZEITRAUM,
																width: 240,
																metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.validSince,
																listeners: { change: 'onChangeValidSince' },
																bind: {
																	minValue: '{validSinceMinDate}',
																	maxValue: '{validSinceMaxDate}',
																	modeBehavior: '{ mbFieldsEdit }'
																},
															},
															{
																xtype: 'container',
																margin: 5,
																html: '-',
																bind: {
																	modeBehavior: '{ mbFieldsEdit }'
																}
															},
															{
																flex: 1,
																labelWidth: 0,
																metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.validUntil,
																listeners: { change: 'onChangeValidUntil' },
																bind: {
																	minValue: '{validUntilMinDate}',
																	maxValue: '{validUntilMaxDate}',
																	modeBehavior: '{ mbFieldsEdit }'
																},
															}
														]
													}
												]
											}
										]
									},
									{
										xtype: 'checkboxgroup',
										fieldLabel: SDBP.i18n.text.planning.monetary.budget.analysis.detail.tab.label.PROMOTEACTIONTYPEBUDGETGROUPLIST,
										layout: {
											type: 'hbox',
											align: 'stretch'
										},
										maxWidth: 680,
										flex: 1,
										height: 26,
										defaults: {
											padding: '0 8 0 0'
										},
										metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.promoteActionTypeBudgetGroupList,
										scrollable: 'x',
										reference: 'promoteActionTypeBudgetGroupListContainer',
										listeners: {
											change: 'onPromoteActionCheckboxGroupChange'
										},
										bind: {
											modeBehavior: '{promoteActionTypeBudgetGroupListModeBehaviour}'
										}
									}
								]
							},
							{
								xtype: 'fieldset',
								title: SDBP.i18n.text.DEFINITION_DER_VERGLEICHS_ANALYSE,
								//padding: '5 5',
								flex: 1,
								margin: '0 0 16 0',
								defaults: {
									xtype: 'container',
									flex: 1,
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
								},
								items: [
									{
										layout: {
											type: 'hbox',
											align: 'stretch'
										},
										defaults: {
											xtype: 'container',
											flex: 1,
											padding: 5,
											border: false
										},
										items: [
											{
												width: labelWidth1,
												flex: 0,
											},
											{
												cls: 'group-a-main',
												margin: '0 10 0 0',
												xtype: 'container',
												layout: 'vbox',
												defaults: {
													xtype: 'container',
													width: '100%'
												},
												items: [
													{
														style: 'text-align:center;background-color: none;font-size:18px;font-weight:bold;',
														html: 'A'
													},
													{
														style: 'text-align:center;background-color: none;font-size:11px;font-weight:bold;',
														html: SDBP.i18n.text.VERGLEICHEN_VON_BR____GRUNER_BALKEN_
													}
												]
											},
											{
												cls: 'group-b-main',
												xtype: 'container',
												layout: 'vbox',
												defaults: {
													xtype: 'container',
													width: '100%'
												},
												items: [
													{
														style: 'text-align:center;background-color: none;font-size:18px;font-weight:bold;',
														html: 'B'
													},
													{
														style: 'text-align:center;background-color: none;font-size:11px;font-weight:bold;',
														html: SDBP.i18n.text.VERGLEICHEN_MIT_BR___ROT_BEI_UBERSCHREITUNG_VON_A_
													}
												]
											}
										]
									},
									{
										style: 'background-color: #F2F2F2',
										margin: '10 0',
										defaults: {
											xtype: 'container',
											flex: 1,
											padding: 5,
										},
										items: [
											{
												xtype: 'label',
												flex: 0,
												width: labelWidth1,
												bind: {
													html: '{sourceMonetaryBasisTypeLabel}'
												}
											},
											{
												cls: 'group-a-supporting',
												margin: '0 10 0 0',
												defaults: {
													labelWidth: 0,
													width: '100%',
													margin: 0,
													editable: false
												},
												items: [
													{
														xtype: 'bcKeyValueCombo',
														margin: '0 0 5 0',
														emptyText: SDBP.i18n.text.BITTE_WAHLEN_SIE_HIER_EINEN_VOLUMENPLANUNG_AUS,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceMonetaryBasisType,
														listeners: { select: 'onSelectSourceMonetaryBasisType' },
														defaultBindProperty: 'selection',
														bind: {
															behavior: '{generalFilterBehavior}',
															store: '{monetaryBasisTypeStore}'
														},
													},
													{
														xtype: 'bcKeyValueCombo',
														emptyText: SDBP.i18n.text.BITTE_WAHLEN_SIE_HIER_EINEN_BUDGETRAHMEN_AUS,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceBaselineBudget,
														queryCaching: false,
														allowBlank: false,
														listeners: { select: 'invalidateChart' },
														defaultBindProperty: 'selection',
														bind: {
															store: '{baselineBudgetStore}',
															behavior: '{sourceBaselineBudgetBehavior}'
														}
													},
													{
														xtype: 'component',
														html: SDBP.i18n.text.BITTE_WAHLEN_SIE_UNTEN_DIE_FORDERAKTIONEN_AUS__DIE_SIE_IN_DEN_VERGLEICH_EINBEZIEHEN_MOCHTEN,
														bind: {
															hidden: '{sourceBaselineBudgetTextHidden}',
														}
													},
													{
														xtype: 'bcNumberField',
														margin: '5 0 0 0',
														editable: true,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourcePenetrationPercentage,
														allowBlank: false,
														listeners: { change: 'invalidateChart' },
														bind: {
															value: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourcePenetrationPercentage.name + '}',
															behavior: '{sourcePenetrationPercentageFieldBehaviour}'
														}
													}
												]
											},
											{
												cls: 'group-b-supporting',
												defaults: {
													labelWidth: 0,
													width: '100%',
													margin: 0,
													editable: false
												},
												items: [
													{
														xtype: 'bcKeyValueCombo',
														margin: '0 0 5 0',
														emptyText: SDBP.i18n.text.BITTE_WAHLEN_SIE_HIER_EINEN_VOLUMENPLANUNG_AUS,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetMonetaryBasisType,
														listeners: { select: 'onSelectTargetMonetaryBasisType' },
														defaultBindProperty: 'selection',
														bind: {
															behavior: '{generalFilterBehavior}',
															store: '{monetaryBasisTypeStore}'
														}
													},
													{
														xtype: 'bcKeyValueCombo',
														emptyText: SDBP.i18n.text.BITTE_WAHLEN_SIE_HIER_EINEN_BUDGETRAHMEN_AUS,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetBaselineBudget,
														queryCaching: false,
														allowBlank: false,
														listeners: { select: 'invalidateChart' },
														defaultBindProperty: 'selection',
														bind: {
															store: '{baselineBudgetStore}',
															behavior: '{targetBaselineBudgetBehavior}'
														}
													},
													{
														xtype: 'component',
														html: SDBP.i18n.text.BITTE_WAHLEN_SIE_UNTEN_DIE_FORDERAKTIONEN_AUS__DIE_SIE_IN_DEN_VERGLEICH_EINBEZIEHEN_MOCHTEN,
														bind: {
															hidden: '{targetBaselineBudgetTextHidden}'
														}
													},
													{
														xtype: 'bcNumberField',
														margin: '5 0 0 0',
														editable: true,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetPenetrationPercentage,
														allowBlank: false,
														listeners: { change: 'invalidateChart' },
														bind: {
															value: '{detailData.' + SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetPenetrationPercentage.name + '}',
															behavior: '{targetPenetrationPercentageFieldBehaviour}'
														}
													},
												]
											},
										]
									},
									{
										style: 'background-color: #F2F2F2',
										defaults: {
											xtype: 'container',
											flex: 1,
											padding: 5,
										},
										items: [{
											xtype: 'label',
											width: labelWidth1,
											flex: 0,
											bind: {
												html: '{targetMonetaryBasisTypeLabel}'
											}
										},
											{
												cls: 'group-a-supporting',
												margin: '0 10 0 0',
												defaults: {
													labelWidth: 0,
													width: '100%',
													margin: 0,
													defaultBindProperty: 'selection',
													editable: false,
												},
												items: [
													{
														xtype: 'bcKeyValueCombo',
														margin: '0 0 5 0',
														emptyText: SDBP.i18n.text.BITTE_WAHLEN_SIE_HIER_EINEN_VOLUMENPLANUNG_AUS,
														//enumName: SDBP.EnumMetadata.planning.ForecastPeriodType.systemName,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceVolumeBasisVersion,
														queryCaching: false,
														tooltipField: SDBP.modelGen.budget.analysis.BudgetAnalysisVolumeBasisVersionOTOModel.metadata.tooltip.name,
														listeners: { select: 'onSelectSourceVolumeBasisVersion' },
														disabled: true,
														allowBlank: false,
														bind: {
															store: '{volumeBasisVersionStore}',
															behavior: '{volumenBasisSourceRequiredBehavior}'
														},
													},
													{
														xtype: 'bcKeyValueCombo',
														emptyText: SDBP.i18n.text.BITTE_WAHLEN_SIE_AUS_ZWISCHEN_AK___AE___WS_,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.sourceDataSourceType,
														queryCaching: false,
														allowBlank: false,
														listeners: { select: 'onSelectSourceDataSourceType' },
														bind: {
															store: '{sourceDataSourceTypeStore}',
															behavior: '{sourceDataSourceBehavior}'
														},
													},
													{
														xtype: 'component',
														padding: '10 0',
														html: 'test123',
														bind: {
															hidden: '{sourceColumnEmptyBoxHidden}',
															html: '{sourceColumnEmptyBoxHtml}'
														}
													}
												]
											},
											{
												cls: 'group-b-supporting',
												defaults: {
													labelWidth: 0,
													width: '100%',
													margin: 0,
													defaultBindProperty: 'selection',
													editable: false
												},
												items: [
													{
														xtype: 'bcKeyValueCombo',
														margin: '0 0 5 0',
														emptyText: SDBP.i18n.text.BITTE_WAHLEN_SIE_HIER_EINEN_VOLUMENPLANUNG_AUS,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetVolumeBasisVersion,
														queryCaching: false,
														tooltipField: SDBP.modelGen.budget.analysis.BudgetAnalysisVolumeBasisVersionOTOModel.metadata.tooltip.name,
														listeners: { select: 'onSelectTargetVolumeBasisVersion' },
														disabled: true,
														allowBlank: false,
														bind: {
															store: '{volumeBasisVersionStore}',
															behavior: '{volumenBasisTargetRequiredBehavior}'
														},
													},
													{
														xtype: 'bcKeyValueCombo',
														emptyText: SDBP.i18n.text.BITTE_WAHLEN_SIE_AUS_ZWISCHEN__AK___AE___WS_,
														metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.targetDataSourceType,
														queryCaching: false,
														allowBlank: false,
														listeners: { select: 'onSelectTargetDataSourceType' },
														bind: {
															store: '{targetDataSourceTypeStore}',
															behavior: '{targetDataSourceBehavior}'
														},
													},
													{
														xtype: 'component',
														padding: '10 0',
														bind: {
															hidden: '{targetColumnEmptyBoxHidden}',
															html: '{targetColumnEmptyBoxHtml}'
														}
													}
												]
											},
										]
									}
								]
							},
							{
								xtype: 'fieldset',
								title: SDBP.i18n.text.AUSWAHL_DER_FORDERAKTIONEN,
								flex: 1,
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								items: [
									{
										xtype: 'container',
										layout: {
											type: 'hbox',
											align: 'middle'
										},
										items: [
											{
												xtype: 'button',
												text: SDBP.i18n.text.LISTE_BEARBEITEN,
												handler: 'showPromoteActionDialog',
												bind: { behavior: '{browseGridDialogBehavior}' }

											},
											{
												xtype: 'bcLocalizedEnumCombo',
												margin: '0 0 10 5',
												fieldLabel: SDBP.i18n.text.PLANUNGSVERSION,
												enumName: SDBP.EnumMetadata.budget.BudgetAnalysisPromoteActionVersionSelectionType.systemName,
												metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.promoteActionVersionSelectionType,
												defaultBindProperty: 'selection',
												editable: false,
												listeners: { select: 'onSelectPromoteActionVersionSelectionType' },
												modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
											},
										]
									},
									{
										xtype: 'sdbpBudgetAnalysisGrid',
										margin: '10 0 0 0',
										bind: {
											store: {
												type: 'bcGridStore',
												model: 'SDBP.modelGen.budget.analysis.BudgetAnalysisPromoteActionItemOTOModel',
												proxy: { type: 'memory' }
												//, data: '{detailData.promoteActionList}'
											},
										},
									},
								]
							}
						]
					},
					{
						xtype: 'container',
						padding: '0 0 0 16',
						flex: 1,
						minWidth: 450,
						items: [
							{
								xtype: 'fieldset',
								title: SDBP.i18n.text.ANALYSE_ERGEBNISSE,
								margin: '0 0 16 0',
								style: {
									paddingBottom: '5px'
								},
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								items: [
									{
										xtype: 'container',
										minWidth: 404,
										defaults: {
											labelWidth: labelWidth3,
											defaultBindProperty: 'selection',
											editable: false,
											width: 402,
											margin: '0 0 10 0'
										},
										items: [
											{
												xtype: 'bcKeyValueCombo',
												fieldLabel: SDBP.i18n.text.KPI,
												metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.kpiType,
												listeners: { select: 'invalidateChart' },
												bind: {
													behavior: '{generalFilterBehavior}',
													store: {
														type: 'bcKeyValueStore',
														tContext: '{tContext}',
														url: 'budget/getAvailableBudgetAnalysisKpiTypeList.json',
														proxy: {
															extraParams: {
																budgetAnalysisType: '{detailData.budgetAnalysisType.id}'
															}
														}
													}
												},
											},
											{
												xtype: 'bcKeyValueCombo',
												fieldLabel: SDBP.i18n.text.BALKEN_ZEIGEN,
												metadata: SDBP.modelGen.budget.analysis.BudgetAnalysisDetailOTOModel.metadata.groupingType,
												queryCaching: false,
												listeners: { select: 'onSelectGroupingType' },
												bind: {
													behavior: '{generalFilterBehavior}',
													store: {
														type: 'checkParamsKeyValueStore',
														tContext: '{tContext}',
														url: 'budget/getAvailableBudgetAnalysisGroupingTypeList.json',
													}
												},
											},
											{
												xtype: 'fieldcontainer',
												fieldLabel: SDBP.i18n.text.EINBEZOGENE_CARLINES,
												labelStyle: 'vertical-align: top; padding-top: 9px;',
												bind: {
													behavior: '{carModelBehavior}'
												},
												items: [
													{
														xtype: 'bcMultiSelector',
														fieldName: 'text',
														emptyText: BC.i18n.text.common.msg.noDataAvailableInGrid.TEXT,
														flex: 1,
														cls: 'multiselector',
														maxHeight: 187,
														border: true,
														selectToolConfig: BC.component.Button.createButtonChoose({
															bind: {
																behavior: '{carModelBehavior}'
															},
															handler: function () {
																this.lookupController().onCarModelShowSearch(this);
															}
														}),
														convertSearchRecord: function (searchRec) {
															let data = {
																id: searchRec.getId(),
																text: searchRec.get('carModelName')
															};
															return this.getStore().getModel().create(data);
														},

														bind: {
															store: '{carModelStore}'
														},
														search: {
															xtype: 'sdbpMultiSelectorTreeSearch',
															field: SDBP.modelGen.car.CarModelSelectableTreeItemOTOModel.metadata.carModelName.name, // BCiTreeNodeOTO.getName()
															width: 300,
															bind: {
																store: '{carModelSearchStore}'
															},
															listeners: {
																hide: 'onCustomerCategoryHide'
															}
														}

													}
												]
											},
											{
												xtype: 'fieldcontainer',
												fieldLabel: SDBP.i18n.text.EINBEZOGENE_VERTRIEBSKANALE,
												labelStyle: 'vertical-align: top; padding-top: 9px;',
												bind: {
													behavior: '{customerCategoryBehavior}'
												},
												items: [
													{
														xtype: 'bcMultiSelector',
														fieldName: 'text',
														emptyText: BC.i18n.text.common.msg.noDataAvailableInGrid.TEXT,
														flex: 1,
														cls: 'multiselector',
														maxHeight: 187,
														allowBlank: false,
														border: true,
														selectToolConfig: BC.component.Button.createButtonChoose({
															//modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
															bind: {
																behavior: '{customerCategoryBehavior}'
															},
															handler: function () {
																this.lookupController().onShowSearchCustomerCategory(this);
															}
														}),
														convertSearchRecord: function (searchRec) {
															/** @type SDBP.modelGen.planning.monetary.action.AvailableCustomerCategoryItemOTOModel */
															let data = {
																id: searchRec.getId(),
																text: searchRec.get('customerCategoryName')
															};
															return this.getStore().getModel().create(data);
														},
														search: {
															xtype: 'sdbpMultiSelectorTreeSearch',
															field: SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel.metadata.customerCategoryName.name, // BCiTreeNodeOTO.getName()
															width: 370,
															height: 400,
															bind: {
																store: '{customerCategorySearchStore}'
															},
															listeners: {
																hide: 'onCustomerCategoryHide'
															}
														},
														bind: {
															store: '{customerCategoryStore}'
															//behavior: '{customerCategoryBehavior}'
														}
													}
												]
											},
											{
												xtype: 'container',
												margin: '0 0 10 0',
												items: [
													{
														xtype: 'button',
														width: 150,
														text: SDBP.i18n.text.FILTER_ANWENDEN,
														reference: 'filterButton',
														handler: 'getCalculateData',
														formBind: true,
														iconCls: 'icon-filter',

														style: {
															marginLeft: (labelWidth3 + 5) + 'px',
														},
														bind: {
															behavior: '{calculationBehavior}',
														}
													},
												]
											}

										]
									},
									{
										xtype: 'sdbpBudgetAnalysisChart',
										name: 'partChart',
										bind: {
											store: '{chartStore}',
											height: '{chartHeight}',
											hidden: '{chartData == null}'
										}
									},
									{
										xtype: 'sdbpBudgetAnalysisChart',
										name: 'sumChart',
										height: 72,
										bind: {
											store: '{chartStore2}',
											hidden: '{chartData == null}'
										}
									}
								]
							},
							{
								xtype: 'fieldset',
								defaults: {
									labelWidth: 190
								},
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								items: [
									{
										xtype: 'bcDisplayField',
										height: 22,
										fieldLabel: SDBP.i18n.text.ERSTELLT_DURCH,
										bind: {
											value: '{createdText}'
										}
									},
									{
										xtype: 'bcDisplayField',
										height: 22,
										fieldLabel: SDBP.i18n.text.LETZTE_ANDERUNG_DURCH,
										bind: {
											value: '{changeText}'
										}
									}
								]
							}
						]
					}
				]
			}
		]
	}()
});
