/**
 * promote action plan data sub tab
 *
 * @author priyanka.khatawate
 * @since 30-03-2020
 */
Ext.define('SDBP.view.planning.monetary.plan.PromoteActionPlanDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpPromoteActionPlanDataSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.component.planning.monetary.plan.PromoteActionApprovalList',
		'SDBP.component.planning.monetary.plan.PromoteActionPlanDocumentContainer',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel',
		'SDBP.view.planning.monetary.plan.PromoteActionPlanDataSubTabController',
		'SDBP.view.planning.monetary.plan.PromoteActionPlanDataSubTabViewModel'
	],


	viewModel: { type: 'sdbpPromoteActionPlanDataSubTabViewModel' },
	controller: /*  */ 'sdbpPromoteActionPlanDataSubTabController',

	title: SDBP.i18n.text.PLANUNG_FREIGABEN,
	modeHolder: true,
	bind: {
		mode: '{slaveTabMode}'
	},
	layout: {
		type: 'hbox'
	},


	listeners: {
		render: 'onRefresh'
	},
	dockedItems: [{
		xtype: 'toolbar',
		dock: 'top',
		items: [
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					modeBehavior: '{modificationModeBehavior}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onEditCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			})
		]
	}],
	scrollable: true,
	items: [
		{
			xtype: 'bcFormPanel',
			markEditableFields: true,
			bindToRecord: 'promoteActionPlanDataRecord',
			autoScroll: true,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			//margin: '5 0 0 10',
			width: '100%',
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'hbox'
					},
					style: { "background-color": "white" },
					padding: '5 0 5 15',
					items: [
						{
							xtype: 'bcKeyValueCombo',
							bind: {
								store: '{promoteActionVersionStateStore}',
								fieldLabel: '{versionStateFieldLabel}'
							},
							forceSelection: true,
							queryCaching: false,
							labelWidth: 180,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.promoteActionVersionState,
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox'
					},
					margin: '16 0 0 0',
					minWidth: 1200,
					maxWidth: 1800,
					defaults: {
						xtype: 'fieldset',
						height: 500,
						flex: 1,
						layout: {
							type: 'vbox'
						},
						//padding: '5 10 5 10'
					},
					items: [
						{
							title: SDBP.i18n.text.BUDGETPLANUNG,
							margin: '0 10 0 0',
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'vbox'
									},
									flex: 1,
									width: '100%',
									hidden: true,
									bind: {
										hidden: '{budgetSectionHidden}'
									},
									items: [
										{
											xtype: 'bcKeyValueCombo',
											margin: '10 0 0 0',
											reference: 'budgetSectionStateList',
											bind: {
												store: '{budgetSectionStateComboStore}',
												modeBehavior: '{budgetSectionStateModeBehavior}'
											},
											queryMode: 'local',
											forceSelection: true,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.budgetSectionState,
											fieldLabel: SDBP.i18n.text.STATUS
										},
										{
											xtype: 'bcNumberField',
											margin: '10 0 0 0',
											bind: {
												modeBehavior: '{simplePlanBudgetModeBehavior}'
											},
											fieldLabel: SDBP.i18n.text.BUDGET_IN_EURO,
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.simplePlanBudget
										},
										{
											xtype: 'bcNumberField',
											margin: '10 0 0 0',
											bind: {
												modeBehavior: '{simplePlanVolumeValueModeBehavior}'
											},
											fieldLabel: SDBP.i18n.text.VOLUMEN,
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.simplePlanVolumeValue
										},
										{
											xtype: 'sdbpPromoteActionPlanDocumentContainer',
											fileUploadField: {
												metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.budgetPlanDocument,
												fieldLabel: SDBP.i18n.text.PLANUNG,
												acceptedFileTypes: ['xls', 'xlsx', 'xlsm'],
												fileField: {
													listeners: {
														change: 'onBudgetDocumentChange'
													}
												},
												removeButton: {
													listeners: {
														click: 'onBudgetDocumentChange'
													}
												},
												bind: {
													behavior: '{budgetPlanDocumentBehavior}'
												},
												listeners: {
													download: 'onDocumentClick'
												}
											},
											changeByUserNameField: {
												metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.budgetPlanDocumentChangedByUserName
											},
											changeAtField: {
												metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.budgetPlanDocumentChangedAt
											}

										},
										BC.component.Button.createButtonExport({
											text: SDBP.i18n.text.EXCEL_VORLAGE,
											handler: 'onPromoteActionBudgetPlanTemplateExport',
											margin: '10 0 0 0',
											bind: {
												modeBehavior: '{budgetPlanTemplateGenerationPermission}'
											}
										}),
										{
											xtype: 'tbfill'
										},
										{
											xtype: 'sdbpPromoteActionApprovalList',
											listeners: {
												promoteActionApprovalStateModified: 'doModifyPromoteActionApprovalState'
											},
											bind: {
												approvalList: '{promoteActionPlanDataRecord.budgetSectionApprovalList}'
											}
										}


									]
								}, {
									xtype: 'box',
									hidden: true,
									bind: {
										hidden: '{noBudgetSectionMsgHidden}'
									},
									html: SDBP.i18n.text.BUDGET_IS_NOT_ACTIVE
								}

							]

						},
						{
							title: SDBP.i18n.text.AKTIONSBEDINGUNGEN,
							margin: '0 0 0 10',
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'vbox'
									},
									flex: 1,
									width: '100%',
									hidden: true,
									bind: {
										hidden: '{tocSectionHidden}'
									},
									items: [{
										xtype: 'bcKeyValueCombo',
										margin: '10 0 0 0',
										bind: {
											store: '{tocSectionStateComboStore}',
											modeBehavior: '{tocSectionStateModeBehavior}'
										},
										queryMode: 'local',
										forceSelection: true,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
										metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocSectionState,
										fieldLabel: SDBP.i18n.text.STATUS
									}, {
										xtype: 'sdbpPromoteActionPlanDocumentContainer',
										fileUploadField: {
											fieldLabel: SDBP.i18n.text.INTERN,
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocInternalDocument,
											fileField: {
												listeners: {
													change: 'onTocDocumentChange'
												}
											},
											removeButton: {
												listeners: {
													click: 'onTocDocumentChange'
												}
											},
											bind: {
												behavior: '{tocInternalDocumentBehavior}'
											},
											listeners: {
												download: 'onDocumentClick'
											}
										},
										changeByUserNameField: {
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocInternalDocumentChangedByUserName
										},
										changeAtField: {
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocInternalDocumentChangedAt
										}

									}, {
										xtype: 'sdbpPromoteActionPlanDocumentContainer',
										fileUploadField: {
											fieldLabel: SDBP.i18n.text.HANDEL,
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocDealerDocument,
											fileField: {
												listeners: {
													change: 'onTocDocumentChange'
												}
											},
											removeButton: {
												listeners: {
													click: 'onTocDocumentChange'
												}
											},
											bind: {
												behavior: '{tocDealerDocumentBehavior}'
											},
											listeners: {
												download: 'onDocumentClick'
											}
										},
										changeByUserNameField: {
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocDealerDocumentChangedByUserName
										},
										changeAtField: {
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocDealerDocumentChangedAt
										}

									}, {
										xtype: 'sdbpPromoteActionPlanDocumentContainer',
										fileUploadField: {
											fieldLabel: SDBP.i18n.text.view.planning.monetary.plan.PromoteActionPlanDataSubTab.label.TOC_CUSTOMER_DOCUMENT,
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocCustomerDocument,
											fileField: {
												listeners: {
													change: 'onTocDocumentChange'
												}
											},
											removeButton: {
												listeners: {
													click: 'onTocDocumentChange'
												}
											},
											bind: {
												behavior: '{tocCustomerDocumentBehavior}'
											},
											listeners: {
												download: 'onDocumentClick'
											}
										},
										changeByUserNameField: {
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocCustomerDocumentChangedByUserName
										},
										changeAtField: {
											metadata: SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataOTOModel.metadata.tocCustomerDocumentChangedAt
										}

									}, {
										xtype: 'tbfill'
									}, {
										xtype: 'sdbpPromoteActionApprovalList',
										listeners: {
											promoteActionApprovalStateModified: 'doModifyPromoteActionApprovalState'
										},
										bind: {
											approvalList: '{promoteActionPlanDataRecord.tocSectionApprovalList}'
										}
									}]
								},
								{
									xtype: 'box',
									hidden: true,
									bind: {
										hidden: '{noTocSectionMsgHidden}'
									},
									html: SDBP.i18n.text.TOC_IS_NOT_ACTIVE
								}
							]
						}
					]
				}
			]
		}]
});