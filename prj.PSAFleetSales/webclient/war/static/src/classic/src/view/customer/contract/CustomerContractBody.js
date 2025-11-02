/**
 * Customer Contract Body
 *
 * @author petr.darbujan
 * @since 12.04.2018
 */
Ext.define('PSAFS.view.customer.contract.CustomerContractBody', {
	extend: 'Ext.Container',
	alias: 'widget.psafsCustomerContractBody',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.i18n',
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.ResourceUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.form.field.Checkbox',
		'Ext.grid.column.Action',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.util.Format',
		'PSAFS.component.Button',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel',
		'PSAFS.view.customCarModelDialog.CustomCarModelDialog',
		'PSAFS.view.customer.contract.CustomerContractBodyCarModelCellEditing',
		'PSAFS.view.customer.contract.CustomerContractBodyController',
		'PSAFS.view.customer.contract.CustomerContractBodyViewModel',
		'PSAFS.view.customer.contract.CustomerContractSpecialBonusFieldSet'
	],

	uses: [
		'PSAFS.view.customer.contract.CustomerContractBodyPeriodSplitDialog'
	],

	viewModel: { type: 'psafsCustomerContractBodyViewModel' },
	controller: /*  */ 'psafsCustomerContractBodyController',

	listeners: {
		refresh: 'onRefresh',
		aftersetmode: 'onAfterSetMode'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	/**
	 * @event carbonuslist
	 * @param {Date} validSince
	 * @param {Date} validUntil
	 * Fires when user clicked on totalPaidApplicationCount link
	 */

	autoScroll: true,
	getCustomCarModelDialog: function () {
		return {
			xtype: 'psafsCustomCarModelDialog',
			listeners: {
				save: 'onCustomCarModelDialogSave'
			}
		}
	},
	lazyItems: [
		{
			xtype: 'psafsCustomerContractBodyPeriodSplitDialog',
			lazyConfigName: 'periodSplitDialog',
			listeners: {
				dialogsave: 'onCustomerContractBodyPeriodSplitDialogSave'
			}
		},
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'assignCarModelDialog',
			width: 500,
			height: 200,
			title: PSAFS.i18n.text.customer.contract.dialog.title.ASSIGN_CAR_MODEL,
			closable: false,
			constrain: true,
			modal: true,
			modeHolder: true,
			autoForceMode: true,
			validateOnShow: true,
			resetOnShow: true,

			listeners: {
				show: 'onAssignCarModelDlgShow'
			},

			form: {
				xtype: 'bcFormPanel',
				margin: 0,
				padding: 0,
				markEditableFields: true,
				trackResetOnLoad: true,
				bbar: [
					'->',
					PSAFS.component.Button.createButtonOk({
						handler: 'onAssignCarModel',
						formBind: true,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					}),
					PSAFS.component.Button.createButtonClose({
						handler: 'onCarModelAssignDialogClose',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				],

				layout: {
					type: 'vbox',
					align: 'stretch'
				},

				defaults: {
					margin: '5 0 0 0',
					labelWidth: 140
				},
				items: [
					{
						xtype: 'checkbox',
						boxLabel: PSAFS.i18n.text.customer.contract.field.checkbox.label.ONLY_OPEN_CAR_MODELS,
						checked: true,
						bind: {
							value: '{onlyOpenCarModels}'
						},
						listeners: {
							change: 'onOnlyOpenCarModelCheckBoxChange'
						}
					},
					{
						xtype: 'checkbox',
						//boxLabel: PSAFS.i18n.text.customer.contract.field.checkbox.label.ONLY_SIGNIFICANT_CAR_MODELS,
						boxLabel: PSAFS.i18n.text.customer.contract.field.label.ONLY_SIGNIFICANT_CAR_MODELS,
						checked: true,
						bind: {
							value: '{onlySignificantCarModels}'
						},
						listeners: {
							change: 'onOnlySignificantCarModelCheckBoxChange'
						}
					},
					{
						xtype: 'bcKeyValueCombo',
						reference: 'carModelCombo',
						emptyText: PSAFS.i18n.text.customer.contract.dialog.text.ASSIGN_MODEL_EMPTY_TEXT,
						editable: true,
						hideTrigger: true,
						width: 390,
						minChars: 1,
						allowBlank: false,
						enableKeyEvents: true,
						queryParam: 'query',
						bind: {
							store: '{carModelStore}',
							selection: '{selectedCarModel}'
						}
					}
				]
			}
		}
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'contractDetail',
			markEditableFields: true,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},

			items: [
				{
					xtype: 'container',  //1st column
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'fieldset',
							width: 460,
							title: PSAFS.i18n.text.customer.contract.detail.title.CONTRACTDETAIL,
							style: {
								fontWeight: 'bold'
							},
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							defaults: {
								labelWidth: 125,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
							},
							items: [
								{
									xtype: 'fieldcontainer',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.VALIDITY,
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									items: [
										{
											xtype: 'bcDateField',
											metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.validSince,
											reference: 'validSince',
											bind: {
												modeBehavior: '{mbValidSince}'
											},
											isChanged: false,
											listeners: {
												change: function (cmp) {
													if (cmp.hasFocus || (cmp.picker && cmp.picker.hasFocus)) {
														cmp.isChanged = true;
														cmp.lookupViewModel().getStore('contractTypeStore').reset();
													}
												},
												blur: 'onValidSinceBlur'
											},
											width: 140
										},
										{
											xtype: 'bcDateField',
											fieldLabel: PSAFS.i18n.text.common.date.field.label.TO,
											metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.validUntil,
											reference: 'validUntil',
											bind: {
												minValue: '{untilDateMinValue}',
												maxValue: '{untilDateMaxValue}',
												modeBehavior: '{mbValidUntil}'
											},
											labelWidth: 26,
											margin: '0 0 0 7',
											flex: 1,
											listeners: {
												change: function (cmp) {
													if (cmp.hasFocus || (cmp.picker && cmp.picker.hasFocus)) {
														cmp.isChanged = true;
													}
												},
												blur: 'onValidUntilBlur'
											}
										}
									]
								},
								{
									xtype: 'bcKeyValueCombo',
									metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractType,
									reference: 'contractType',
									fieldLabel: PSAFS.i18n.keys.customer.field.label.CONTRACTTYPE,
									defaultBindProperty: 'selection',
									forceSelection: true,
									editable: false,
									bindOn: 'both',
									bind: {
										modeBehavior: '{mbContractType}',
										store: '{contractTypeStore}'
									},
									listeners: {
										select: 'onContractTypeSelect'
									}
								},
								{
									xtype: 'psafsFormDisplayField',
									metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractUsageType,
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.CONTRACTUSAGETYPE
								},
								{
									xtype: 'fieldcontainer',
									fieldLabel: PSAFS.i18n.text.common.field.label.STATE,
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									items: [
										{
											xtype: 'bcKeyValueCombo',
											reference: 'contractState',
											metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractState,
											bind: {
												store: '{contractStateStore}',
												behavior: '{contractStateBehavior}'
											},
											defaultBindProperty: 'selection',
											modeBehavior: BC.utils.BehaviorUtils.behaviors.disabledForViewOnly,
											flex: 1,
											listeners: {
												change: 'onContractStateChange',
												select: 'onContractStateSelect'
											}
										},
										{
											xtype: 'psafsFormDisplayField',
											width: 60,
											hideEmptyLabel: true,
											isFormField: false,
											tooltip: true,
											bind: {
												value: '{contractStatusInfo}'
											}
										}
									]

								},
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.RESPONSIBLEUSERROLE,
									metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.responsibleUserRole,
									reference: 'responsibleUserRole',
									defaultBindProperty: 'selection',
									modeBehavior: null,
									bind: {
										behavior: '{responsibleUserRoleBehavior}',
										store: '{responsibleUserRoleStore}'
									},
									queryMode: 'local'
								},
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.CONTRACTEXTENSIONTYPE,
									metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractExtensionType,
									bind: {
										modeBehavior: '{mbContractExtensionType}',
										store: '{contractExtensionTypeStore}'
									},
									queryMode: 'local'
								},
								{
									xtype: 'bcTextArea',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.COMMENT,
									metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.comment,
									labelStyle: 'vertical-align: top;',
									bind: {
										modeBehavior: '{mbComment}'
									},
									readableMode: true,
									height: 82
								},
								{
									xtype: 'bcTextArea',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.COMMENTINTERN,
									metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.internalComment,
									labelStyle: 'vertical-align: top;',
									bind: {
										modeBehavior: '{mbInternalComment}'
									},
									readableMode: true,
									height: 82
								},
								{
									xtype: 'fieldcontainer',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.CERTIFICATE,
									layout: 'hbox',
									height: 24,
									items: [
										{
											xtype: 'bcCheckBox',
											metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.certificateSubsidiaries,
											boxLabel: PSAFS.i18n.text.customer.contract.field.label.CERTIFICATESUBSIDIARIES,
											bind: {
												modeBehavior: '{mbCertificateSubsidiaries}'
											}
										},
										{
											xtype: 'bcCheckBox',
											margin: '2 0 0 15',
											metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.certificateEmployee,
											boxLabel: PSAFS.i18n.text.customer.contract.field.label.CERTIFICATEEMPLOYEE,
											bind: {
												modeBehavior: '{mbCertificateEmployee}'
											}
										}
									]
								}, {
									xtype: 'bcCheckBox',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.APPENDIXA,
									metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.appendixA,
									boxLabel: PSAFS.i18n.text.customer.contract.field.label.APPENDIXADESCRIPTION,
									bind: {
										modeBehavior: '{mbAppendixA}'
									},
									height: 24
								}

							]
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.customer.contract.detail.title.EMPLOYEECERTIFICATE,
							bind: {
								hidden: '{employeeCertificateContainerHidden}'
							},
							style: {
								fontWeight: 'bold'
							},
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							defaults: {
								labelWidth: 115,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
							},
							items: [
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.GENERATEDEMPLOYEECERTIFICATECOUNT,
									metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.generatedEmployeeCertificateCount
								},
								{
									xtype: 'bcNumberField',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.MAXIMALEMPLOYEECERTIFIACTECOUNT,
									metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.maximalEmployeeCertificateCount,
									bind: {
										modeBehavior: '{maximalEmployeeCertificateCountModeBehavior}'
									},
									maxWidth: 200


								}
							]
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.customer.contract.detail.title.ADVERTISINGSUBSIDY,
							bind: {
								visible: '{advertisingSubsidyContainerVisible}'
							},
							items: [
								{
									xtype: 'container',
									margin: '0 0 4 0',
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									items: [
										{
											xtype: 'bcCheckBox',
											boxLabel: PSAFS.i18n.text.customer.contract.field.labe.ADVERTISINGSUBSIDY,
											metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidy,
											bind: {
												behavior: '{wkzAdvertisingSubsidyFieldsBehavior}'
											},
											listeners: {
												change: 'onAdvertisingSubsidyCheckBoxChange'
											}
										},
										{
											xtype: 'bcTextField',
											fieldLabel: PSAFS.i18n.text.customer.contract.field.labe.DEALERNUMBERCUSTOMER,
											metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.dealerNumberForCustomer,
											reference: 'dealerNumberForCustomer',
											bind: {
												behavior: '{wkzFieldsBehavior}'
											},
											allowBlank: false,
											maskRe: new RegExp('[0-9]'),
											maxLength: 6,
											margin: Ext.isGecko ? '0 0 0 35' : '0 0 0 42',
											labelWidth: 140,
											//: 1,
											width: 256,
											listeners: {
												render: function (textField) {
													// Note: The textField component doesn't allow binding for the "minLength" property
													textField.minLength = (this.lookupViewModel().get('mandantContext') === 'P') ? 6 : 4
												}
											}
										}
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'vbox',
										align: 'stretch'
									},
									items: [
										{
											xtype: 'container',
											layout: {
												type: 'hbox',
												align: 'stretch'
											},
											items: [
												{
													xtype: 'bcRadioGroup',
													metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyType,
													dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
													hideEmptyLabel: true,
													columns: 1,
													defaults: {
														height: 20
													},
													items: [
														{
															boxLabel: PSAFS.i18n.text.common.field.label.INPERCENTAGE,
															inputValue: PSAFS.EnumMetadata.customer.CustomerContractAdvertisingSubsidyType.constants.PERCENTAGE.name,
															defaultBindProperty: null,
															bind: {
																behavior: '{wkzFieldsBehavior}'
															}
														},
														{
															boxLabel: PSAFS.i18n.text.common.field.label.INEURO,
															inputValue: PSAFS.EnumMetadata.customer.CustomerContractAdvertisingSubsidyType.constants.EURO.name,
															defaultBindProperty: null,
															bind: {
																behavior: '{wkzFieldsBehavior}'
															},
															listeners: {
																change: 'onCustomerContractAdvertisingSubsidyTypeChange'
															}
														}
													]
												},
												{
													xtype: 'bcRadioGroup',
													hideEmptyLabel: true,
													modeBehavior: BC.utils.BehaviorUtils.behaviors.disabledForViewOnly,
													margin: '0 12 0 100',
													metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType,
													dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
													listeners: {
														change: 'onAdvertisingSubsidyTypeChange'
													},
													columns: 1,
													defaults: {
														height: 20,
														width: 120
													},
													items: [
														{
															boxLabel: PSAFS.i18n.text.customer.contract.field.label.ALLCARMODELS,
															name: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType.name,
															inputValue: PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.ALL_CAR_MODELS.name,
															defaultBindProperty: null,
															bind: {
																behavior: '{wkzFieldsBehavior}'
															},
															checked: true
														}, {
															boxLabel: PSAFS.i18n.text.customer.contract.field.label.SINGLECARMODEL,
															name: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType.name,
															inputValue: PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.SINGLE_CAR_MODEL.name,
															defaultBindProperty: null,
															bind: {
																behavior: '{wkzFieldsBehavior}'
															}
														},
														{
															boxLabel: PSAFS.i18n.text.customer.contract.field.label.APPLICATION_DEPENDENT_STEPS,
															name: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.advertisingSubsidyAssignmentType.name,
															inputValue: PSAFS.EnumMetadata.customer.contract.CustomerContractAdvertisingSubsidyAssignmentType.constants.APPLICATION_DEPENDENT_STEPS.name,
															defaultBindProperty: null,
															bind: {
																behavior: '{wkzFieldsBehavior}'
															}
														}
													]
												},
												{
													xtype: 'bcNumberField',
													metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.globalAdvertisingSubsidy,
													bind: {
														behavior: '{wkzGlobalAdvertisingSubsidyBehavior}'
													},
													margin: '0 0 0 5',
													allowBlank: false,
													maxHeight: 20,
													width: 80,
													//flex: 1,
													hideEmptyLabel: true,
													minValue: 0,
													// Flag which indicates whether field has been edited.
													startEditing: false,
													listeners: {
														change: 'onGlobalAdvertisingSubsidyChange'
													}
												},
												{
													xtype: 'box',
													bind: {
														html: '{advertisingSubsidyTypeDescription}'
													},
													width: 25,
													margin: '5 0 0 5'
												}

											]
										},
										{
											xtype: 'bcGridPanel',
											viewConfig: {
												overflowX: 'hidden'
											},
											plugins: [{
												ptype: 'bcCellEditingPlugin',
												clicksToEdit: 1,
												listeners: {
													beforeedit: 'onBeforeWKZCellEdit',
													edit: 'onWKZCellEdit',
													validateedit: 'onValidateWKZCellEdit'
												}
											}],
											enableColLock: false,
											enableColumnMove: false,
											enableColumnResize: false,
											border: true,
											margin: '5 0 0 0',
											minHeight: 130,
											width: 200,
											tbar: [
												PSAFS.component.Button.createButtonNew({
													text: null,
													tooltip: BC.i18n.text.common.btn.neu.LABEL,
													handler: 'onNewStepWKZ',
													formLine: true,
													modeBehavior: null,
													bind: {
														behavior: '{wkzNewStepButtonBehavior}'
													}
												}),
												PSAFS.component.Button.createButtonDelete({
													text: null,
													tooltip: BC.i18n.text.common.btn.remove.LABEL,
													handler: 'onDeleteStepWKZ',
													formLine: true,
													modeBehavior: null,
													bind: {
														behavior: '{wkzDeleteStepButtonBehavior}'
													}
												})
											],
											bind: {
												store: '{advertisingSubsidyListStore}',
												selection: '{wkzGridSelection}',
												behavior: '{wkzGridBehavior}'
											},
											columns: function () {
												var m = PSAFS.modelGen.customer.contract.CustomerContractAdvertisingSubsidyOTOModel.metadata,
													getCol = function (col) {
														var column = BC.utils.ClassicGridUtils.getColumnByType(
															Ext.apply({}, col, {
																menuDisabled: true,
																sortable: false,
																align: 'center',
																flex: 1,
																renderer: 'wkzColumnRenderer',
																editor: {
																	xtype: 'bcNumberField',
																	height: 22,
																	fieldStyle: 'text-align:right;'
																}
															}));
														column.editor.metadata = column.metadata;
														return column;
													};

												return [
													getCol({
														text: PSAFS.i18n.text.customer.contract.grid.APPLICATION_FROM,
														metadata: m.applicationFrom,
														renderer: 'wkzApplicationFromRenderer'
													}),
													getCol({
														text: PSAFS.i18n.text.customer.contract.grid.APPLICATION_TO,
														metadata: m.applicationTo
													}),
													getCol({
														metadata: m.advertisingSubsidy,
														bind: {
															text: '{wkzAdvertisingSubsidyColumnText}'
														}

													})
												]
											}
										}
										//advertisingSubsidyGridPanel
									]
								}
							]
						},
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.customer.contract.detail.title.FORMULARS,
							bind: {
								modeBehavior: '{reportsFieldSetModeBehavior}'
							},
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							defaults: {
								hidden: true,
								maxWidth: 370,
								textAlign: 'left',
								margin: '5 0 0 0'
							},
							items: [
								PSAFS.component.Button.createButtonPdf({
									text: PSAFS.i18n.text.customer.contract.detail.btn.label.APPENDIX1,
									handler: 'onAppendix1ReportClick',
									bind: {
										behavior: '{appendix1ReportBehavior}'
									}
								}),
								PSAFS.component.Button.createButtonPdf({
									text: PSAFS.i18n.keys.customer.contract.btn.label.APPENDIXA,
									handler: 'onAppendixAReportClick',
									bind: {
										behavior: '{appendixAReportBehavior}'
									}
								}),
								PSAFS.component.Button.createButtonPdf({
									text: PSAFS.i18n.keys.customer.contract.detail.btn.label.APENDIXB,
									handler: 'onAppendixBReportClick',
									bind: {
										behavior: '{appendixBReportBehavior}'
									}
								}),
								PSAFS.component.Button.createButtonPdf({
									text: PSAFS.i18n.keys.customer.contract.detail.btn.label.REPORTBTNLABEL,
									handler: 'onReportClick',
									bind: {
										behavior: '{reportBehavior}'
									}
								}),
								PSAFS.component.Button.createButtonPdf({
									text: PSAFS.i18n.keys.customer.contract.detail.btn.label.BONUSREPORTBTNLABEL,
									handler: 'onBonusReportClick',
									bind: {
										behavior: '{bonusReportBehavior}'
									}
								}),
								PSAFS.component.Button.createButtonPdf({
									text: PSAFS.i18n.text.customer.contract.detail.btn.label.FLEETCERTIFICATE,
									margin: '5 0 5 0',
									handler: 'onFleetCertificateReportClick',
									bind: {
										behavior: '{fleetCertificateReportBehavior}'
									}
								})
							]
						}
					]
				},
				//  2nd column   -----------------------------------------------------------------------------------------
				{
					xtype: 'fieldset',  // 2nd column
					title: PSAFS.i18n.keys.customer.contract.detail.title.CONTRACTBONUS,
					hidden: true,
					bind: {
						hidden: '{conditionInfoBoxHidden}'
					},
					margin: '0 0 0 15',
					width: 800,
					items: [
						{
							xtype: 'box',
							reference: 'conditionInfoBox'
						}
					]
				},
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.keys.customer.contract.detail.title.CONTRACTBONUS,
					reference: 'customerContractBonus',
					bind: {
						mode: '{customerContractBonusMode}',
						hidden: '{!conditionInfoBoxHidden}'
					},
					modeHolder: true,
					margin: '0 0 0 15',
					width: 800,
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'bcKeyValueCombo',
									metadata: PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel.contractPeriod,
									bind: {
										value: '{contractPeriod}',
										store: '{contractPeriodStore}'
									},
									defaultBindProperty: null,
									ifFormField: false,  //TODO PDA: finish metadata
									labelWidth: 246,
									flex: 1,
									fieldLabel: PSAFS.i18n.keys.customer.contract.field.label.CONTRACTPERIOD,
									allowBlank: true,
									keyDataType: 'String',
									queryMode: 'local',

									listeners: {
										select: 'onContractPeriodSelect'

									}
								},

								PSAFS.component.Button.createButtonEdit({
									handler: 'onPeriodEdit',
									text: null,
									tooltip: PSAFS.i18n.text.customer.contract.btn.tooltip.EDIT_CONTRACT_PERIOD,
									formLine: true,
									margin: '0 0 0 10',
									height: 24,
									//hidden: true,
									bind: {
										modeBehavior: '{periodEditButtonModeBehavior}'
									}
								}),
								PSAFS.component.Button.createButton({
									iconCls: 'icon-button-split',
									tooltip: PSAFS.i18n.text.customer.contract.btn.tooltip.SPLIT_CONTRACT_PERIOD,
									handler: 'onPeriodSplit',
									bind: {
										modeBehavior: '{periodSplittingButtonModeBehavior}'
									},
									text: null,
									formLine: true,
									margin: '0 0 0 10',
									height: 24
								}),
								{
									xtype: 'component',
									html: PSAFS.i18n.text.admin.model.detail.title.MODEL + ':',
									formLine: true,
									margin: '8 0 0 10',
									height: 16,
									bind: {
										modeBehavior: '{carModelLabelModeBehavior}'
									}
								},
								PSAFS.component.Button.createButtonNew({
									text: null,
									tooltip: PSAFS.i18n.text.customer.contract.btn.tooltip.ADDCARMODEL,
									handler: 'onCustomCarModelAdd',
									iconCls: 'fa fa-plus-square',
									formLine: true,
									margin: '0 0 0 10',
									height: 24,
									bind: {
										modeBehavior: '{carModelAddingModeBehavior}'
									}
								}),
								PSAFS.component.Button.createButtonNew({
									text: null,
									tooltip: PSAFS.i18n.text.customer.contract.btn.tooltip.ASSIGN_CAR_MODEL,
									handler: 'onAssignCarModelBtnClick',
									formLine: true,
									margin: '0 0 0 10',
									height: 24,
									bind: {
										modeBehavior: '{carModelAssignButtonModeBehavior}'
									}
								}),
								PSAFS.component.Button.createButtonDelete({
									text: null,
									tooltip: PSAFS.i18n.text.customer.contract.btn.tooltip.REMOVECARMODEL,
									handler: 'onCarModelRemovalBtnClick',
									formLine: true,
									margin: '0 0 0 10',
									height: 24,
									modeBehavior: null,
									bind: {
										behavior: '{carModelRemovalButtonBehavior}'
									}
								})
							]
						},
						{
							xtype: 'bcTextField',
							metadata: PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.businessCustomerNumber,
							fieldLabel: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
							bind: {
								modeBehavior: '{businessCustomerNumberModeBehavior}'
							},
							maxWidth: 400,
							labelWidth: 230,
							margin: '10 0 0 0',
							allowBlank: false
						},
						{
							xtype: 'psafsCustomerContractSpecialBonusFieldSet',
							title: PSAFS.i18n.text.customer.contract.detail.title.DEFAULTSPECIALBONUS,
							margin: '15 0 15 0 0',
							bind: {
								modeBehavior: '{specialBonusContainerModeBehavior}',
								store: '{specialBonusStore}'
							}
						},
						{
							xtype: 'bcGridPanel',
							reference: 'carModelGrid',
							//cls: 'highligtedGrid',
							viewConfig: {
								overflowX: 'hidden'
							},
							plugins: [{
								ptype: 'psafsCustomerContractBodyCarModelCellEditing'

							}],
							bind: {
								selection: '{selectedCarModel}',
								store: '{carModelBonusListStore}'
							},
							border: true,
							margin: '5 0 0 0',
							height: 400,
							flex: 1,
							columns: function () {
								var m = PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata,
									getCol = function (col) {
										var column = BC.utils.ClassicGridUtils.getColumnByType(
											Ext.apply({}, col, {
												menuDisabled: true,
												sortable: true,
												width: 80
											}));
										if (column.editor && !column.editor.metadata) {
											column.editor.metadata = column.metadata;
										}
										return column;
									};

								return [
									getCol({
										text: PSAFS.i18n.text.customer.contract.grid.CARMODELNAME,
										metadata: m.carModelName,
										renderer: 'carModelNameRenderer',
										editor: {
											xtype: 'bcTextField'
										},
										cellTooltipRenderer: function (value, record) {
											var tooltip = record.get(m.carModelNameTooltip.name);
											return Ext.util.Format.nl2br(tooltip);
										},
										cellTooltip: true,
										width: 220
									}),
									getCol({
										xtype: 'actioncolumn',
										metadata: m.carModelAffectedLcdvCodesReportGenerationPermissionLevel,
										sortable: false,
										menuDisabled: true,
										hideable: false,
										text: PSAFS.i18n.text.LCDV,
										tooltip: PSAFS.i18n.text.LCDV_CODES_HERUNTERLADEN,
										filter: null,
										width: 50,
										style: 'width:100%; text-align: center !important',
										hidden: true,
										bind: {
											visible: '{contractBonus.affectedLcdvCodesReportGenerationSupported}'
										},
										items: [{
											handler: function (grid, rowIndex) {
												var customerContractConditionCarModelId = grid.getStore().getAt(rowIndex).get('customerContractConditionCarModelId'),
													vm = grid.lookupViewModel();

												if (customerContractConditionCarModelId) {
													return BC.utils.ResourceUtils.generateAndDownloadDocument({
														refreshType: 'wait',
														context: { mandantContext: this.lookupViewModel().get('mandantContext') },
														requestConfig: {
															url: 'customer/readCustomerContractCarModelAffectedLcdvCodesReport.json',
															params: {
																customerContractId: vm.get('customerContractId'),
																customerContractPeriodId: vm.get('customerContractPeriodId'),
																customerContractConditionCarModelId: customerContractConditionCarModelId
															}
														}
													}, true);
												}
											},
											isActionDisabled: function (tableView, rowIndex, colIndex, item, record) {
												if (record.data.carModelAffectedLcdvCodesReportGenerationPermissionLevel != 'ENABLED') {
													item.iconCls = '';
													return true;
												}
												item.iconCls = 'x-fa fa-file-excel-o center-content';
												return false;
											}
										}]
									}),
									getCol({
										metadata: m.carModelComment,
										text: PSAFS.i18n.text.common.text.REFERENCE + '</br>"' + PSAFS.i18n.text.customer.contract.grid.CARMODELCOMMENT + '"',
										renderer: 'carModelCommentRenderer',
										width: 90,
										cellTooltipRenderer: function (value) {
											return Ext.util.Format.nl2br(value);
										},
										editor: {
											xtype: 'bcTextArea',
											minWidth: 200,
											growMax: 70,
											grow: true
										}
									}),
									getCol({
										metadata: m.carCount,
										text: PSAFS.i18n.text.customer.contract.grid.CARCOUNT,
										renderer: 'carCountRenderer',
										editor: {
											xtype: 'bcNumberField',
											minValue: 0
										},
										align: 'center'
									}),
									getCol({
										metadata: m.discount,
										text: PSAFS.i18n.text.customer.contract.grid.DISCOUNT + '</br>' + PSAFS.i18n.text.common.grid.INPERCENTAGE,
										renderer: 'carDiscountRenderer',
										editor: {
											xtype: 'bcNumberField',
											minValue: 0,
											maxValue: 99.9
										},
										format: BC.utils.ComponentConstants.numberFormat.decimal,
										align: 'center'
									}),
									getCol({
										metadata: m.bonus,
										bind: {
											text: '{bonusColumnTitle}'
										},
										renderer: 'carBonusRenderer',
										format: BC.utils.ComponentConstants.numberFormat.decimal,
										align: 'center',
										editor: {
											xtype: 'bcNumberField',
											minValue: 0,
											maxValue: 99.9
										}
									}),
									getCol({
										metadata: m.actionBonus,
										text: PSAFS.i18n.keys.customer.contract.grid.ACTION_BONUS,
										renderer: 'carActionBonusCommentRenderer',
										editor: {
											xtype: 'bcNumberField',
											minValue: 0,
											maxValue: 99.9
										},
										format: BC.utils.ComponentConstants.numberFormat.decimal,
										bind: {
											visible: '{contractBonus.actionBonusSupported}'
										},
										width: 90,
										align: 'center'
									}),
									getCol({
										metadata: m.bonusComment,

										text: PSAFS.i18n.text.common.text.REFERENCE + '</br>"' + PSAFS.i18n.text.customer.contract.grid.BONUSCOMMENT + '"',
										renderer: 'carBonusCommentRenderer',
										cellTooltip: true,
										bind: {
											visible: '{contractBonus.bonusCommentSupported}'
										},
										editor: {
											xtype: 'bcTextArea',
											minWidth: 130,
											growMax: 70,
											grow: true
										}
									}),
									getCol({
										metadata: m.advertisingSubsidy,
										text: PSAFS.i18n.text.customer.contract.grid.ADVERTISING_SUBSIDY,
										renderer: 'carAdvertisingSubsidyRenderer',
										format: BC.utils.ComponentConstants.numberFormat.decimal,
										bind: {
											text: PSAFS.i18n.text.customer.contract.grid.ADVERTISING_SUBSIDY + '<br>in ' + '{advertisingSubsidyTypeDescription}',
											visible: '{advertisingSubsidyColumnVisible}'
										},
										align: 'center',
										editor: {
											xtype: 'bcNumberField'
										}
									}),
									getCol({
										metadata: m.actionCode,
										text: PSAFS.i18n.keys.customer.contract.grid.ACTIONCODE,
										renderer: 'carActionCodeCommentRenderer',
										bind: {
											visible: '{contractBonus.actionCodeSupported}'
										},
										width: 90,
										editor: {
											xtype: 'bcTextField'
										}
									})
								];
							},
							listeners: {
								carcountchanged: 'onCarCountChanged'
							}
						},

						{
							xtype: 'container', //Conditions - footer
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							margin: '4 0 4 0',
							flex: 1,
							items: [
								{
									xtype: 'bcNumberField',
									fieldLabel: PSAFS.i18n.text.customer.contract.field.label.TOTALCARCOUNT,
									metadata: [
										PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractBonus,
										PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel.metadata.totalCarCount

									],
									labelWidth: 295,
									maxWidth: 370,
									fieldStyle: 'text-align:center;',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
									bind: {
										value: '{contractBonus.totalCarCount}'
									},
									defaultBindProperty: null  //It is independent on form.bindToRecord
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.customer.contract.TOTALPAIDAPPLICATIONCOUNT,
									metadata: [PSAFS.modelGen.customer.contract.CustomerContractDetailOTOModel.metadata.contractBonus,
										PSAFS.modelGen.customer.contract.CustomerContractBonusOTOModel.metadata.totalPaidApplicationCount],
									renderer: 'totalPaidApplicationCountRenderer',
									bind: {
										value: '{contractBonus.totalPaidApplicationCount}'
									},
									isFormField: false,
									labelWidth: 170,
									flex: 1,
									fieldStyle: 'text-align:right;',
									margin: '0 0 0 100'
								}
							]
						}

					]
				}

			]
		}
	],

	/**
	 * @return {PSAFS.customer.contract.NewCustomerContractITO}
	 */
	getNewCustomerContractITO: function () {
		return this.getController().createNewCustomerContractITO();
	},

	/**
	 * @return {PSAFS.customer.contract.ChangedCustomerContractITO}
	 */
	createChangedCustomerContractITO: function () {
		return this.getController().createChangedCustomerContractITO();
	},

	/**
	 *
	 * @param {String} columnName
	 * @param {number} stepIndex (WKZ stuffe)
	 * @return {Ext.grid.column.Column}
	 */
	getDynamicAdvertisingSubsidyColumnConfig: function (columnName, stepIndex) {
		var columnMetadata = Ext.clone(PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusOTOModel.metadata.advertisingSubsidy);
		columnMetadata.name = columnName;

		return BC.utils.ClassicGridUtils.getColumnByType({
			metadata: columnMetadata,
			text: PSAFS.i18n.text.customer.contract.grid.ADVERTISING_SUBSIDY + ' ' + stepIndex + 1,
			renderer: 'carAdvertisingSubsidyRenderer',
			format: BC.utils.ComponentConstants.numberFormat.decimal,
			bind: {
				text: PSAFS.i18n.text.customer.contract.grid.ADVERTISING_SUBSIDY + ' ' + (stepIndex + 1) + '<br>in ' + '{advertisingSubsidyTypeDescription}',
				visible: '{advertisingSubsidyStepColumnVisible}'
			},
			align: 'center',
			menuDisabled: true,
			sortable: false,
			width: 80,

			editor: {
				xtype: 'bcNumberField',
				metadata: columnMetadata
			},
			isAdvertisingSubsidy: true
		});
	},

	isValid: function () {

		if (!this.down('form').isValid()) {
			return false;
		}

		var validationErrors = this.getController().validateCarModelBonusListErrors();
		if (validationErrors === false) {
			return true;
		}

		BC.utils.MessageUtils.showMsgBox({
			type: BC.utils.MessageUtils.types.ERROR,
			msg: validationErrors
		});
		return false;
	}
});
