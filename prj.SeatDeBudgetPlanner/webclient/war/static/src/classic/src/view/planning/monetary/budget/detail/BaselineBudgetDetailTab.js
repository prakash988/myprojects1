/**
 * BaselineBudget Detail Tab
 *
 * @author rulda
 * @since 19/2/2020
 */
Ext.define('SDBP.view.planning.monetary.budget.detail.BaselineBudgetDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpBaselineBudgetDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FileUploadField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.view.planning.monetary.budget.detail.BaselineBudgetDetailAccordion',
		'SDBP.view.planning.monetary.budget.detail.BaselineBudgetDetailTabController',
		'SDBP.view.planning.monetary.budget.detail.BaselineBudgetDetailTabViewModel'
	],

	uses: [
		'SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel',
	],

	viewModel: { type: 'sdbpBaselineBudgetDetailTabViewModel' },
	controller: 'sdbpBaselineBudgetDetailTabController',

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
				modeBehavior: '{mbBtnEdit}',
			}
		}),
		BC.component.Button.createButtonNew({
			handler: 'onNewVersion',
			text: SDBP.i18n.text.BASELINEBUDGETDETAILTAB_BTN_NEWVERSION_NEUE_VERSION_ERSTELLEN,
			bind: {
				modeBehavior: '{mbBtnNewVersion}'
			}
		}),
		BC.component.Button.createButtonCopy({
			handler: 'onCopyVersion',
			text: SDBP.i18n.text.BASELINEBUDGETDETAILTAB_BTN_NEWVERSION_VERSION_KOPIEREN,
			bind: {
				modeBehavior: '{mbBtnCopyVersion}'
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
		render: 'onRender'
	},
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	items: [
		{
			xtype: 'bcFormPanel',
			markEditableFields: true,
			bindToRecord: 'baselineBudgetRecord',
			autoScroll: true,
			height: '100%',
			layout: {
				type: 'hbox'
			},
			items: [{
				xtype: 'container',
				flex: 1,
				minWidth: 440,
				items: [
					{
						xtype: 'fieldset',
						title: SDBP.i18n.text.BASELINEBUDGETDETAILTAB_SECTION_BUDGETZUORDNUNG,
						margin: '0 0 16 0',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'container',
								layout: {
									type: 'vbox'
								},
								flex: 1,
								defaults: {
									labelWidth: 160
								},
								items: [
									{
										xtype: 'bcKeyValueCombo',
										store: {
											type: 'bcKeyValueStore',
											url: 'budget/getAvailableCarBrandListBudget.json',
										},
										fieldLabel: SDBP.i18n.text.MARKE,
										editable: false,
										forceSelection: true,
										metadata: SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.carBrand,
										bind: {
											modeBehavior: '{ mbCarBrand }'
										},
									},
									{
										xtype: 'bcKeyValueCombo',
										fieldLabel: SDBP.i18n.text.PLANUNGSJAHR,
										editable: false,
										forceSelection: true,

										metadata: SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.planningYear,
										bind: {
											store: '{planningYearStore}',
											modeBehavior: '{ mbYear }'
										},
										margin: '5 0 0 0'
									},
								]
							}
						]
					},
					{
						xtype: 'fieldset',
						title: SDBP.i18n.text.BASELINEBUDGETDETAILTAB_SECTION_PLANUNGSGRUNDLAGE,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							labelWidth: 160
						},
						items: [
							{
								xtype: 'bcTextField',
								fieldLabel: SDBP.i18n.text.VERSION,
								metadata: SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.versionNumber,
								width: 100,
								readOnly: true
							}, {
								xtype: 'bcTextField',
								fieldLabel: SDBP.i18n.text.NAME_FORECAST,
								metadata: SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetName,
								bind: {
									modeBehavior: '{ mbName }'
								},
							}, {
								xtype: 'bcTextArea',
								height: 200,
								fieldLabel: SDBP.i18n.text.BEMERKUNG,
								metadata: SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.description,
								bind: {
									modeBehavior: '{ mbDescription }'
								},
							},
							{
								xtype: 'bcDisplayField',
								fieldLabel: SDBP.i18n.text.ERSTELLT_DURCH,
								metadata: SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.createdByUserName,
								renderer: 'createdTextRenderer'
							},
							{
								xtype: 'bcDisplayField',
								fieldLabel: SDBP.i18n.text.LETZTE_ANDERUNG_DURCH,
								metadata: SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.changedByUserName,
								renderer: 'changeTextRenderer'
							}
						]
					}
				]
			},
				{
					xtype: 'container',
					minWidth: 450,
					padding: '0 0 0 15',
					flex: 1,
					items: [
						{
							xtype: 'fieldset',
							title: SDBP.i18n.text.BASELINEBUDGETDETAILTAB_SECTION_UPE_UND_PENETRATION,
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'vbox',
									},
									items: [
										{
											xtype: 'bcFileUploadField',
											fieldLabel: SDBP.i18n.text.BASELINEBUDGETDETAIL_UPLOAD.DOKUMENT,
											metadata: SDBP.modelGen.budget.baseline.BaselineBudgetDetailOTOModel.metadata.baselineBudgetPlanDocument,
											margin: '0 0 10 0',
											downloadAllowed: true,
											maxWidth: 500,
											labelWidth: 260,
											fileField: {
												emptyText: BC.i18n.text.common.msg.noAttachedDocument.TEXT
											},
											bind: {
												value: '{baselineBudgetRecord.baselineBudgetPlanDocument}',
												modeBehavior: '{mbDocumentModification}'
											},
											listeners: {
												download: 'downloadDocument'
											}
										},
										BC.component.Button.createButtonExport({
											text: SDBP.i18n.text.EXCEL_VORLAGE,
											handler: 'onBaselineBudgetPlanTemplateExport',
											margin: '0 0 10 0',
											hidden: true,
											bind: {
												modeBehavior: '{mbTemplateGeneration}'
											}
										})
									]
								},
								{
									xtype: 'sdbpBaselineBudgetDetailAccordion',
									bind: {
										baselineBudgetPlanData: '{baselineBudgetPlanData}'
									}
								}
							]
						}
					]
				}
			]
		}
	]
});
