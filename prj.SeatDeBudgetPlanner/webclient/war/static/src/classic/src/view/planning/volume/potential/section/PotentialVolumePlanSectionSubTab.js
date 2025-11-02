/**
 * Potential Volume Plan Section Sub Tab
 *
 * @author solan
 * @since 13-Oct-21
 */
Ext.define('SDBP.view.planning.volume.potential.section.PotentialVolumePlanSectionSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpPotentialVolumePlanSectionSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.DateField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.component.multiselector.MultiSelectorField',
		'BC.model.PrimitiveValueModel',
		'BC.modelGen.KeyValueOTOModel',
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDBP.EnumMetadata',
		'SDBP.component.MultiSelectorTreeSearch',
		'SDBP.component.RadioGroup',
		'SDBP.i18n',
		'SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionsOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel',
		'SDBP.view.planning.volume.potential.PotentialVolumePlanGridPanel',
		'SDBP.view.planning.volume.potential.section.PotentialVolumePlanSectionSubTabController',
		'SDBP.view.planning.volume.potential.section.PotentialVolumePlanSectionSubTabViewModel'
	],


	viewModel: {
		type: 'sdbpPotentialVolumePlanSectionSubTabViewModel'
	},
	controller: 'sdbpPotentialVolumePlanSectionSubTabController',

	modeHolder: true,
	bind: {
		title: '{tabTitle}',
		mode: '{slaveTabMode}',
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
					modeBehavior: '{potentialVolumePlanSectionModificationModeBehavior}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onEditCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			BC.component.Button.createButtonNew({
				text: SDBP.i18n.text.view.planning.volume.potential.total.button.NEWSECTION,
				handler: 'onCreateSection',
				bind: {
					modeBehavior: '{sectionCreatingModeBehavior}',
				}

			}),
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				bind: {
					modeBehavior: '{potentialVolumePlanSectionDeletionModeBehavior}',
				}
			}),
			{
				xtype: 'button',
				iconCls: 'btn-icon-sync',
				text: SDBP.i18n.text.NEU_BERECHNEN,
				handler: 'onCalculate',
				bind: {
					modeBehavior: '{calculationModeBehavior}',
				}
			}
		],
	}],

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	margin: 0,
	padding: 0,

	items: [
		{
			xtype: 'container',
			autoScroll: true,
			padding: 0,
			margin: '5 10 0 10',
			height: '100%',
			layout: {
				type: 'hbox'
			},
			items: [
				{
					xtype: 'container',
					width: 680,
					padding: '0 20 0 0',
					items: [
						{
							xtype: 'sdbpPotentialVolumePlanGridPanel',
							autoScroll: true,
							//maxHeight: 850,
							bind: {
								store: '{carModelListStore}',
							},
							viewModel: {
								data: {
									hiddenColumns: true,
								}
							}
						}
					]
				},
				{
					xtype: 'bcFormPanel',
					markEditableFields: true,
					bindToRecord: 'sectionData',
					reference: 'sectionDataFormPanel',
					bodyStyle: { "background-color": "white" },
					fieldDefaults: {
						labelWidth: 180,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						margin: '0 0 12 0'
						//margin: '10 0 0 0'
					},
					layout: {
						type: 'vbox',
					},
					items: [
						{
							xtype: 'fieldset',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							// padding: '5 10 10 10',
							// margin: '0 0 15 0',
							items: [
								{
									xtype: 'bcTextField',
									metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel.metadata.planningSectionName,
									fieldLabel: SDBP.i18n.text.NAME,
								},
								{
									xtype: 'sdbpRadioGroup',
									dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
									metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel.metadata.planningSectionType,
									margin: '20 0 20 0',
									fieldLabel: SDBP.i18n.text.view.planning.PlanningTab.PotentialVolumePlanSectionSubTab.TYPE,
									bind: {
										availableData: '{sectionData.availablePlanningSectionTypeList}',
										radioValue: '{sectionData.planningSectionType.id}',
									},
									defaults: {
										defaultBindProperty: null,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									},
									listeners: {
										change: 'onRadioChange'
									},
									labelStyle: 'vertical-align: top; padding-top: 5px;',
									labelWidth: 176,
									columns: 1
								}, {
									xtype: 'container',
									layout: {
										type: 'hbox',
									},
									bind: {
										hidden: '{importerArrivalDateHidden}'
									},
									hidden: true,
									items: [
										{
											xtype: 'bcKeyValueCombo',
											defaultBindProperty: null,
											fieldLabel: SDBP.i18n.text.view.planning.volume.potential.section.field.IMPORTERARRIVALDATE,
											metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.comparisonOperator,
											forceSelection: true,
											editable: false,
											margin: '0 5 15 0',
											width: 330,
											bind: {
												store: '{importerArrivalComboStore}',
												value: '{importerArrivalDateCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.comparisonOperator.name + '}'
											}
										},
										{
											xtype: 'bcDateField',
											flex: 1,
											labelWidth: 0,
											defaultBindProperty: null,
											metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.date,
											bind: {
												value: '{importerArrivalDateCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.date.name + '}',
												maxValue: '{importerArrivalDateCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.maxValue.name + '}',
												minValue: '{importerArrivalDateCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.minValue.name + '}'
											},
										}
									]
								}, {
									xtype: 'container',
									layout: {
										type: 'hbox',
									},
									bind: {
										hidden: '{stockArrivalDateHidden}'
									},
									hidden: true,
									items: [
										{
											xtype: 'bcKeyValueCombo',
											defaultBindProperty: null,
											fieldLabel: SDBP.i18n.text.view.planning.volume.potential.section.field.STOCKARRIVALDATE,
											metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.comparisonOperator,
											forceSelection: true,
											editable: false,
											margin: '0 5 15 0',
											width: 330,
											bind: {
												store: '{stockArrivalComboStore}',
												value: '{stockArrivalDateCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.comparisonOperator.name + '}'
											},
										},
										{
											xtype: 'bcDateField',
											flex: 1,
											labelWidth: 0,
											defaultBindProperty: null,
											metadata: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.date,
											bind: {
												value: '{stockArrivalDateCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.date.name + '}',
												maxValue: '{stockArrivalDateCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.maxValue.name + '}',
												minValue: '{stockArrivalDateCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDateConditionOTOModel.metadata.minValue.name + '}'
											},
										}
									]
								}, {
									xtype: 'container',
									layout: {
										type: 'hbox',
									},
									items: [
										{
											xtype: 'container',
											defaultBindProperty: null,
											layout: {
												type: 'vbox',
												align: 'stretch'
											},
											bind: {
												hidden: '{nadinActionMultiSelectorHidden}'
											},
											hidden: true,
											width: 330,
											margin: '5 5 0 0',
											items: [
												{
													xtype: 'container',
													layout: {
														type: 'hbox',
													},
													items: [
														{
															xtype: 'bcLocalizedEnumCombo',
															fieldLabel: SDBP.i18n.text.AKTIONSKENNZEICHEN_NADIN1,
															enumName: SDBP.EnumMetadata.common.ConditionAssignmentType.systemName,
															defaultBindProperty: null,
															editable: false,
															width: '100%',
															listeners: { select: 'onSelectConditionAssigmentNadin' },
															bind: {
																selection: '{sectionData.planningSectionConditions.nadinActionCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.assignmentType.name + '}'
															},
														},
													]
												},
												{
													xtype: 'bcMultiSelectorField',
													metadata: [SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel.metadata.planningSectionConditions,
														SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionsOTOModel.metadata.nadinActionCondition,
														SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.conditionItemList],
													defaultBindProperty: null,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
													flex: 1,

													multiSelector: {
														reloadSearchStoreOnPopupExpand: true,
														valueField: 'text',
														displayField: 'text',

														selectToolConfig: {
															modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled,
															bind: {
																behavior: '{nadinMultiSelectorBehavior}',
															},
														},

														bind: {
															store: '{nadinActionListStore}',
														},

														search: {
															field: BC.model.PrimitiveValueModel.metadata.text.name,
															bind: {
																store: '{nadinActionListSearchStore}',
															}
														},
														height: 150,
													},
												},
											]
										},
										{
											xtype: 'container',
											layout: {
												type: 'vbox',
												align: 'stretch'
											},
											bind: {
												hidden: '{customerCategoryMultiSelectorHidden}'
											},
											hidden: true,
											width: 330,
											margin: '5 0 0 5',
											items: [
												{
													xtype: 'container',
													layout: {
														type: 'hbox',
													},
													items: [
														{
															xtype: 'bcLocalizedEnumCombo',
															fieldLabel: SDBP.i18n.text.VERKAUFSKATEGORIE,
															enumName: SDBP.EnumMetadata.common.ConditionAssignmentType.systemName,
															defaultBindProperty: null,
															editable: false,
															width: '100%',
															listeners: { select: 'onSelectConditionAssigmentCustomer' },
															bind: {
																selection: '{sectionData.planningSectionConditions.customerCategoryCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.assignmentType.name + '}'
															},
														},
													]
												},
												{
													xtype: 'bcMultiSelectorField',

													metadata: [SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel.metadata.planningSectionConditions,
														SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionsOTOModel.metadata.customerCategoryCondition,
														SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.conditionItemList],
													defaultBindProperty: null,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
													flex: 1,

													multiSelector: {
														reloadSearchStoreOnPopupExpand: true,
														reference: 'customerCategoryMultiSelector',
														fieldName: 'text',
														selectToolConfig: {
															modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled,
															bind: {
																behavior: '{customerMultiSelectorBehavior}',
															},
															handler: function () {
																this.lookupController().onShowSearchCustomerCategory(this.multiSelector);
															}
														},

														bind: {
															store: '{customerCategoryStore}',
														},

														/** @param {SDBP.modelGen.planning.monetary.action.AvailableCustomerCategoryItemOTOModel} searchRec */
														convertSearchRecord: function (searchRec) {
															let data = {
																id: searchRec.getId(),
																text: searchRec.get('customerCategoryName')
															};
															return this.getStore().getModel().create(data);
														},

														search: {
															xtype: 'sdbpMultiSelectorTreeSearch',
															field: SDBP.modelGen.customer.CustomerCategorySelectableTreeItemOTOModel.metadata.customerCategoryName.name,
															defaultBindProperty: null,
															width: 370,
															bind: {
																store: '{customerCategorySearchStore}',
															}
														},
														height: 150,
													},
												},
											]
										},
									]
								},
								{
									xtype: 'container',
									margin: '20 0 0 0',
									layout: {
										type: 'hbox',
									},
									items: [
										{
											xtype: 'container',
											layout: {
												type: 'vbox',
												align: 'stretch'
											},
											defaultBindProperty: null,
											bind: {
												hidden: '{sellingDealerMultiSelectorHidden}'
											},
											hidden: true,
											width: 330,
											margin: '5 5 0 0',
											items: [
												{
													xtype: 'container',
													layout: {
														type: 'hbox',
													},
													items: [
														{
															xtype: 'bcLocalizedEnumCombo',
															fieldLabel: SDBP.i18n.text.view.planning.volume.potential.section.PotentialVolumePlanSectionSubTab.fieldLabel.VERKAUFENDERHANDLER,
															enumName: SDBP.EnumMetadata.common.ConditionAssignmentType.systemName,
															defaultBindProperty: null,
															editable: false,
															width: '100%',
															listeners: { select: 'onSelectConditionSellingDealer' },
															bind: {
																selection: '{sectionData.planningSectionConditions.sellingDealerCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.assignmentType.name + '}'
															},
														}
													]
												},
												{
													xtype: 'bcMultiSelectorField',
													metadata: [SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel.metadata.planningSectionConditions,
														SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionsOTOModel.metadata.sellingDealerCondition,
														SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.conditionItemList],

													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
													flex: 1,

													multiSelector: {
														reloadSearchStoreOnPopupExpand: true,
														selectToolConfig: {
															modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled,
															bind: {
																behavior: '{sellingDealerMultiSelectorBehavior}',
															},

														},
														search: {
															field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
															bind: {
																store: '{sellingDealerSearchStore}',
															}
														},
														height: 150,
													},
												},
											]
										},
										{
											xtype: 'container',
											layout: {
												type: 'vbox',
												align: 'stretch'
											},
											bind: {
												hidden: '{supplierDealerMultiSelectorHidden}'
											},
											hidden: true,
											width: 330,
											margin: '5 0 0 5',
											items: [
												{
													xtype: 'container',
													layout: {
														type: 'hbox',
													},
													items: [
														{
															xtype: 'bcLocalizedEnumCombo',
															fieldLabel: SDBP.i18n.text.view.planning.volume.potential.section.PotentialVolumePlanSectionSubTab.fieldLabel.BELIEFERNDERHANDLER,
															enumName: SDBP.EnumMetadata.common.ConditionAssignmentType.systemName,
															defaultBindProperty: null,
															editable: false,
															width: '100%',
															listeners: { select: 'onSelectConditionSupplierDealer' },
															bind: {
																selection: '{sectionData.planningSectionConditions.supplierDealerCondition.' + SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.assignmentType.name + '}'
															},
														},
													]
												},
												{
													xtype: 'bcMultiSelectorField',
													metadata: [SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionDataOTOModel.metadata.planningSectionConditions,
														SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionsOTOModel.metadata.supplierDealerCondition,
														SDBP.modelGen.planning.volume.potential.PotentialVolumePlanningSectionConditionOTOModel.metadata.conditionItemList],

													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForAll,
													flex: 1,

													multiSelector: {
														reloadSearchStoreOnPopupExpand: true,
														selectToolConfig: {
															modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenDisabledDisabled,
															bind: {
																behavior: '{supplierDealerMultiSelectorBehavior}'
															}
														},

														search: {
															field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
															bind: {
																store: '{supplierDealerSearchStore}',
															}
														},
														height: 150,
													},
												},
											]
										},
									]
								},

							]
						}
					]
				}
			]
		}

	],
});