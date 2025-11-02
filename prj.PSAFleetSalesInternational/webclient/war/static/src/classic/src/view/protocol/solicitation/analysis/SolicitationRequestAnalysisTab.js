/**
 * Solicitation Request Analysis Tab
 *
 * @author ilja.meleskevic
 * @since 15/11/2023
 */
Ext.define('PSAFS.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsSolicitationRequestAnalysisTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.tree.ExpandableTreePanel',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.common.CellValueOTOModel',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel',
		'PSAFS.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController',
		'PSAFS.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabViewModel'
	],

	viewModel: { type: 'psafsSolicitationRequestAnalysisTabViewModel' },
	controller: /*  */ 'psafsSolicitationRequestAnalysisTabController',

	listeners: {
		render: 'onRefresh'
	},
	layout: 'fit',

	title: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.TITLE,


	bind: {
		mode: '{tabMode}',
	},
	bbar: [
		'->',
		PSAFS.component.Button.createButtonRefresh({
			handler: 'onRefresh',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
		PSAFS.component.Button.createButtonClose({
			handler: 'onTabClose',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
	],

	modeHolder: true,

	dockedItems: [
		{
			dock: 'top',
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'table',
						columns: 2,
					},

					items: [
						{
							xtype: 'bcFormPanel',
							markEditableFields: true,
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							width: 700,
							items: [
								{
									xtype: 'fieldset',
									reference: 'fieldSet',
									title: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.fieldset.TITLE,
									bindToRecord: 'protocolSolicitationAnalysisData',
									layout: {
										type: 'vbox',
										// align: 'stretch'
									},
									defaults: {
										labelWidth: 150,
										editable: false,
										forceSelection: true,
										queryCaching: true,
										defaultBindProperty: 'selection',
									},
									fieldDefaults: {
										width: 450
									},

									items: [
										{
											xtype: 'bcKeyValueCombo',
											reference: 'marketCombo',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.fieldset.market.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel.metadata.market,
											allowBlank: false,
											listeners: {
												change: 'onMarketChange'
											},
											bind: {
												store: '{marketStore}',
												behavior: '{marketBehavior}',
											},
										},
										{
											xtype: 'bcKeyValueCombo',
											reference: 'mandantCombo',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.fieldset.mandant.LABEL1,
											metadata: PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel.metadata.mandant,
											allowBlank: false,
											behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
											listeners: {
												change: 'onMandantChange'
											},
											bind: {
												store: '{mandantStore}',
												behavior: '{mandantBehavior}'
											}
										},
										{
											xtype: 'bcKeyValueCombo',
											reference: 'scoringGroupCombo',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.fieldset.scoringGroup.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel.metadata.scoringGroup,
											allowBlank: false,
											queryCaching: false,
											behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
											listeners: {
												change: 'onScoringGroupChange'
											},
											bind: {
												store: '{scoringGroupStore}',
												behavior: '{scoringGroupBehavior}'
											}
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.fieldset.carModelSetName.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel.metadata.carModelSetName,
											bind: {
												value: '{protocolSolicitationAnalysisData.carModelSetName}'
											}
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.fieldset.currentBaseConditionsActiveInDays.LABEL,
											metadata: PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisFilterOTOModel.metadata.currentBaseConditionsActiveInDays,
											bind: {
												value: '{protocolSolicitationAnalysisData.currentBaseConditionsActiveInDays}'
											},
											width: 650,
											renderer: 'currentBaseConditionsActiveInDaysRenderer'
										},
										PSAFS.component.Button.createButtonRefresh({
											text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.fieldset.button.TEXT,
											reference: 'analyseButton',
											formBind: true,
											formLine: true,
											margin: '0 0 0 560',
											handler: 'onAnalyse',
										}),
									]
								},
							]
						},
						{
							xtype: 'container',

							layout: {
								type: 'vbox',
								align: 'start'
							},

							items: [
								{
									xtype: 'bcDisplayField',

									bind: {
										value: '{warningMessageText}'
									},
									minHeight: 120,
									padding: '20 0 0 0',
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox',
										// align: 'start'
									},
									minHeight: 40,
									defaults: {
										margin: '0 0 0 10',
										formLine: true,
									},
									bind: {
										hidden: '{drillDownDetail}'
									},
									items: [
										{
											xtype: 'button',
											text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.button.scoringGroupChangeRequestCancellation.TEXT,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly,
											bind: {
												permissionLevel: '{protocolSolicitationAnalysisData.scoringGroupChangeRequestCancellationPermissionLevel}'
											},
											handler: 'onChangeRequestCancellation'
										},
										{
											xtype: 'button',
											reference: 'changeRequestExecutionButton',
											text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.button.scoringGroupChangeRequestExecution.TEXT,
											disabled: true,
											bind: {
												permissionLevel: '{protocolSolicitationAnalysisData.scoringGroupChangeRequestExecutionPermissionLevel}'
											},
											handler: 'onChangeRequestExecution'
										},
										{
											xtype: 'button',
											text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.button.scoringGroupChangeRequestCreation.TEXT,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
											disabled: true,
											bind: {
												permissionLevel: '{protocolSolicitationAnalysisData.scoringGroupChangeRequestCreationPermissionLevel}'
											},
											handler: 'onChangeRequestCreation'
										},
										{
											xtype: 'button',
											text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.button.scoringGroupChangeRequestViewing.TEXT,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
											disabled: true,
											bind: {
												permissionLevel: '{protocolSolicitationAnalysisData.scoringGroupChangeRequestViewingPermissionLevel}'
											},
											handler: 'onChangeRequestViewing'
										},
										{
											xtype: 'button',
											text: PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTabController.button.DRILL_DOWN.onTabClose.TEXT,
											bind: {
												permissionLevel: '{protocolSolicitationAnalysisData.protocolSolicitationAnalysisTreeDataViewingPermissionLevel}'
											},
											handler: 'onOpenDrillDown'
										}
									]
								}
							]
						},
						{
							xtype: 'box',
							hidden: true,
							rowSpan: 2,
							bind: {
								hidden: '{!gridHidden}'
							},
							margin: '0 0 0 15',
							html: '<h4>' + PSAFS.i18n.text.view.protocol.solicitation.analysis.SolicitationRequestAnalysisTab.RECALCULATION_REQUIRED + '</h4>'
						},
					]
				},
			],
		}
	],

	browseGridConfig: {
		xtype: 'bcBrowseGridPanel',
		gridConfig: 'later',
		hidden: true,
		bind: {
			store: '{gridStore}',
			selection: '{selectedRecord}',
			gridConfig: '{gridConfig}',
			hidden: '{gridHidden}'
		},
		plugins: [{
			ptype: 'bcCellEditingPlugin',
			clicksToEdit: 1,
			getObjectRecordValue: function (recordValue, editorValue) {
				recordValue[PSAFS.modelGen.common.CellValueOTOModel.metadata.value.name] = editorValue;
				return recordValue;
			},
			beforeEdit: function (cell) {
				if (BC.utils.BehaviorUtils.isEnabled(cell.originalValue.modificationPermissionLevel)) {
					cell.value = cell.originalValue.value;
					cell.column.getEditor().setMinValue(cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.minValue.name]);
					cell.column.getEditor().setMaxValue(cell.record.get(cell.column.dataIndex)[PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.maxValue.name]);
				} else {
					return false;
				}
			},
			validateEdit: function (cell) {
				if (cell.originalValue.value === cell.value || cell.value === null) {
					cell.cancel = true;
					return false;
				} else {
					return true;
				}
			},
			listeners: {
				edit: 'onCellEdit',
			},
		}],

		exportConfig: {
			permissionFieldName: PSAFS.modelGen.protocol.solicitation.analysis.ProtocolSolicitationAnalysisCarModelBrowseViewOTOModel.metadata.protocolSolicitationAnalysisCarModelListExportPermissionLevel.name
		},

		listeners: {
			beforegridreconfigure: 'onBeforeGridReconfigure',

		},
		flex: 1,
		enableLocking: true,
		enableColumnMove: false,
		border: true,
		columnLines: true,
		rowLines: true,
		defaultListenerScope: true,
		columns: [],
		onCellEdit: function (plugin, cell) {
			this.lookupController().processCellEdit(cell);
		},
	},

	treePanelConfig: {
		xtype: 'psafsExpandableTreePanel',
		displayField: 'itemName',
		padding: 10,
		columnLines: true,
		rowLines: true,
		flex: 0.6,
		bodyBorder: true,
		border: true,
		bind: {
			store: '{treeGridStore}',
			selection: '{treeGreedSelectedRecord}',
			hidden: '{gridHidden}'
		},
		listeners: {
			beforeitemexpand: 'onBeforeItemExpand'
		},
		columns: []
	}

});