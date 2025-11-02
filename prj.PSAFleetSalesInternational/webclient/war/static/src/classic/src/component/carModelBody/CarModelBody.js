/**
 * CarModel Body
 *
 * @author User
 * @since 05-09-2019
 */
Ext.define('PSAFS.component.carModelBody.CarModelBody', {
	extend: 'Ext.Container',
	alias: 'widget.psafsCarModelBody',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.CheckBox',
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.field.Text',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.carModelBody.CarModelBodyController',
		'PSAFS.component.carModelBody.CarModelBodyViewModel',
		'PSAFS.component.carModelBody.carModelAttributeContainer.CarModelAttributeContainer',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.component.form.panel.MultiSelector',
		'PSAFS.component.plugin.OriginTypeLogoPlugin',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelDetailOTOModel',
		'PSAFS.utils.MandantUtils'
	],
	layout: 'fit',
	modeHolder: true,
	viewModel: { type: 'psafsCarModelBodyViewModel' },
	controller: 'psafsCarModelBodyController',

	config: {
		carModelDetail: null,
		mode: null
	},

	createCarModelITO: function () {
		return this.getController().createCarModelITO();
	},

	createCarModelOTO: function () {
		return this.getController().createCarModelOTO();
	},

	isFormValid: function () {
		return this.getController().isFormValid();
	},

	/**
	 *
	 * @param {PSAFS.admin.CarModelDetailOTO} data
	 */
	updateCarModelDetail: function (data) {
		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			var metaData = PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata,
				vm = this.getViewModel();

			vm.set('carModelDetailData', data);

			vm.set('carModelId', data.carModelId);
			vm.set('originType', data.originType);
			if (data.market) {
				vm.set('marketId', data.market.id);
			}
			if (data.mandant) {
				vm.set('mandantId', data.mandant.id);
			}


			var selectedCarModelYearAttrArray = data.carModelYear ? data.carModelYear.valueList : [],
				selectedCarModelYearAttr = [];

			for (var i = 0; i < selectedCarModelYearAttrArray.length; i++) {
				selectedCarModelYearAttr.push({ text: selectedCarModelYearAttrArray[i] });
			}

			if (data.carModelYear) {
				vm.getStore('selectedCarModelYearStore').loadRawData(selectedCarModelYearAttr);
				vm.set('selectedCarModelYearAttrType', data.carModelYear.carModelAttributeAssignmentType);
				if (data.carModelYear.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
					vm.set('carModelYearDisabled', true);
					this.lookupReference('carModelYearAttrContainer').addCls('highlight-background-neutral');
				} else {
					this.lookupReference('carModelYearAttrContainer').addCls('highlight-background-psa');
				}
			} else {
				this.lookupReference('carModelYearAttrContainer').setHidden(true);
			}

			vm.set('carModelType', data.carModelType);

			vm.set('selectedCarUtilizationAttrType', data.carUtilization);
			if (data.carUtilization) {
				vm.set('carUtilizationDisabled', false);
				this.lookupReference('carUtilizationAttrContainer').addCls('highlight-background-psa');
			} else {
				vm.set('carUtilizationDisabled', true);
				this.lookupReference('carUtilizationAttrContainer').addCls('highlight-background-neutral');
			}

			vm.set(metaData.defaultCarModelVersionModificationPermissionLevel.name, data.defaultCarModelVersionModificationPermissionLevel);
			vm.set(metaData.marketFieldPermissionLevel.name, data.marketFieldPermissionLevel);
			vm.set(metaData.mandantFieldPermissionLevel.name, data.mandantFieldPermissionLevel);
			vm.set(metaData.yearFieldPermissionLevel.name, data.yearFieldPermissionLevel);
			vm.set(metaData.carModelNameFieldPermissionLevel.name, data.carModelNameFieldPermissionLevel);
			vm.set(metaData.activeFieldPermissionLevel.name, data.activeFieldPermissionLevel);
			vm.set(metaData.carLineFieldPermissionLevel.name, data.carLineFieldPermissionLevel);
			vm.set(metaData.carUtilizationFieldPermissionLevel.name, data.carUtilizationFieldPermissionLevel);

			if (data.stateFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
				vm.set('stateFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			} else {
				vm.set('stateFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
			}

			if (data.significantFieldPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
				vm.set('significantFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			} else {
				vm.set('significantFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
			}
			vm.notify();
		}, this);
	},

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'addYearDialog',
			width: 250,
			height: 150,
			title: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_YEAR1,

			closable: false,
			constrain: true,
			modal: true,
			modeHolder: true,
			autoForceMode: true,
			validateOnShow: true,
			resetOnShow: true,

			form: {
				xtype: 'bcFormPanel',
				margin: 0,
				padding: 0,
				markEditableFields: true,
				trackResetOnLoad: true,
				bbar: [
					'->',
					PSAFS.component.Button.createButtonOk({
						handler: 'onSaveNewYearField',
						formBind: true,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					}),
					PSAFS.component.Button.createButtonClose({
						handler: 'onCloseDialog',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				],

				layout: {
					type: 'vbox',
					align: 'stretch'
				},

				defaults: {
					margin: '5 0 0 0',
					labelWidth: 85
				},
				items: [
					{
						xtype: 'textfield',
						name: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelYear.name,
						allowBlank: false,
						maxLength: 2,
						minLength: 2,
						regex: new RegExp('^[A-Za-z0-9][*0-9]$'),
						bind: {
							value: '{newCarModelYear}'
						}
					}
				]
			}
		}
	],

	items: [
		{
			xtype: 'bcFormPanel',
			cls: PSAFS.utils.MandantUtils.getMandantUI('header-container-', BC.userContext),
			bindToRecord: 'carModelDetailData',
			markEditableFields: true,
			padding: '0',
			bodyPadding: 8,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			autoScroll: true,
			items: [
				{
					xtype: 'psafsHeaderContainer',
					height: 140,
					padding: '0',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					bind: {
						height: '{headerHeight}'
					},
					autoScroll: true,
					plugins: [
						{
							ptype: 'psafsOriginTypeLogoPlugin',
							bindToRecordName: 'carModelDetailData'
						}
					],
					defaults: {
						xtype: 'container',
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							width: 350,
							labelWidth: 160,
							labelStyle: 'line-height: 14px;'
						}
					},
					items: [
						{
							flex: 4,
							minWidth: 450,
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									// margin: '0 0 5 0',
									defaults: {
										labelWidth: 160,
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
									},
									items: [
										{
											xtype: 'psafsFormDisplayField',
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_CODE,
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelCode,
											minWidth: 275,
											flex: 1
										},
										{
											xtype: 'bcKeyValueCombo',
											labelWidth: 70,
											width: 175,
											padding: '0 0 0 2px',
											triggerAction: 'all',
											forceSelection: true,
											editable: false,
											fieldLabel: PSAFS.i18n.text.MARKET,
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.market,
											bind: {
												store: '{marketStore}',
												modeBehavior: '{marketFieldModeBehavior}'
											},
											listeners: {
												select: 'onMarketSelect'
											}
										},
										{
											xtype: 'bcKeyValueCombo',
											labelWidth: 70,
											width: 175,
											padding: '0 0 0 2px',
											triggerAction: 'all',
											forceSelection: true,
											editable: false,
											margin: '0 18 0 18',
											fieldLabel: PSAFS.i18n.text.BRAND,
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.mandant,
											bind: {
												store: '{mandantStore}',
												selection: '{mandantSelection}',
												modeBehavior: '{mandantFieldModeBehavior}'
											},
											listeners: {
												select: 'onMandantSelect'
											}
										},
										{
											xtype: 'bcPrimitiveValueCombobox',
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.YEAR,
											labelWidth: 50,
											width: 150,
											padding: '0 0 0 2px',
											triggerAction: 'all',
											forceSelection: true,
											editable: false,
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.year,
											bind: {
												store: '{yearComboStore}',
												permissionLevel: '{' + PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.yearFieldPermissionLevel.name + '}'
											},
											listeners: {
												select: 'onYearSelect'
											}
										}
									]
								},
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_LINE,
									editable: true,
									hideTrigger: true,
									width: '100%',
									minChars: 2,
									allowBlank: false,
									queryParam: 'query',
									queryCaching: false,
									forceSelection: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carLine,
									disabled: false,
									bind: {
										store: '{carLineStore}',
										selection: '{selectedCarLine}',
										modeBehavior: '{carLineFieldMB}'
									},
									listeners: {
										select: 'onCarLineSelect'
									}
								},
								{
									xtype: 'bcTextField',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_NAME,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelName,
									bind: {
										permissionLevel: '{' + PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelNameFieldPermissionLevel.name + '}'
									}
								},
								{
									xtype: 'bcLocalizedEnumCombo',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.STATE,
									editable: true,
									hideTrigger: true,
									width: '100%',
									minChars: 3,
									allowBlank: false,
									queryParam: 'query',
									enumName: PSAFS.EnumMetadata.car.CarModelAttributeState.systemName,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.state,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									bind: {
										modeBehavior: '{stateFieldModeBehavior}'
									}
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									flex: 1,
									height: 20,
									defaults: {
										labelStyle: 'line-height: 20px;',
										height: 20
									},
									margin: '0 0 0 165',
									items: [
										{
											xtype: 'bcCheckBox',
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											boxLabel: PSAFS.i18n.text.admin.model.field.label.IS_ACTIVE,
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.active,
											bind: {
												permissionLevel: '{' + PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.activeFieldPermissionLevel.name + '}'
											}
										},
										{
											xtype: 'bcCheckBox',
											margin: '0 0 0 50',
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
											boxLabel: PSAFS.i18n.text.admin.model.field.label.IS_USED,
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.used
										},
										{
											xtype: 'bcCheckBox',
											margin: '0 0 0 50',
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
											boxLabel: PSAFS.i18n.text.admin.model.field.label.SIGNIFICANT1,
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.significant,
											bind: {
												modeBehavior: '{significantFieldModeBehavior}'
											}
										}
									]
								}
							]
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'right'
							},
							minWidth: 350,
							defaults: {
								xtype: 'bcDisplayField',
								width: 300,
								labelWidth: 140,
								// listeners: {
								// 	render: function(){
								// 		var dlg = this.up('psafsCustomCarModelDialog');
								//
								// 		if (!dlg) {
								//
								// 			// manually set height only in subtab
								// 			this.setHeight(12)
								// 		}
								// 	}
								// }
							},
							items: [
								{
									xtype: 'box',
									bind: {
										html: '{carModelTypeText}'
									},
									height: 20,
									listeners: {
										render: function () {
										}
									}
								},
								{
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CREATED_BY,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.createdByUserName
								},
								{
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CREATED_AT,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.createdAt
								},
								{
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CHANGED_BY,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.changedByUserName
								},
								{
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CHANGED_AT,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.changedAt
								}
							]
						}
					]
				},
				{
					xtype: 'container',
					height: 2,
					width: '100%',
					style: {
						backgroundColor: '#cccccc'
					},
					bind: {
						style: {
							backgroundColor: '{separatorColor}'
						}
					}
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					//autoScroll: true,
					//width: 1050,
					items: [
						{
							xtype: 'container',
							flex: 2,
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							//maxHeight: 630,
							//minWidth: 920,
							//scrollable: true,
							defaults: {
								xtype: 'container',
								margin: '3 0',
								padding: '8',
								layout: {
									type: 'hbox'
								}
							},
							items: [
								{
									margin: '5 0 3 0',
									reference: 'carUtilizationAttrContainer',
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_UTILIZATION,
											width: 345,
											labelWidth: 160,
											allowBlank: false,
											editable: false,
											queryCaching: false,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carUtilization,
											defaultBindProperty: null,
											bind: {
												store: '{availableCarUtilizationStore}',
												modeBehavior: '{carUtilizationMB}',
												selection: '{selectedCarUtilizationAttrType}'
											}
										}
									]
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL,
									tooltip: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL1,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.commercialCarModel
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL_VERSION,
									tooltip: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL_VERSION1,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.commercialCarModelVersion
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.LOGISTIC_CAR_MODEL_VERSION,
									tooltip: PSAFS.i18n.text.admin.model.field.tooltip.LOGISTIC_CAR_MODEL_VERSION,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.logisticCarModelVersion
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_SERIE,
									tooltip: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carSerie
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_SPECIAL_SERIE,
									tooltip: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carSpecialSerie
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_BODY,
									tooltip: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carBody
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_DESIGN,
									tooltip: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carDesign
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_ENGINE,
									tooltip: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carEngine
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.GEAR_BOX,
									tooltip: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carGearBox
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_COUNTRY,
									tooltip: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carCountry
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_CUSTOMER_SEGMENT,
									tooltip: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carCustomerSegment
								},
								{
									reference: 'carModelYearAttrContainer',
									items: [
										{
											xtype: 'bcLocalizedEnumCombo',
											labelWidth: 160,
											width: 345,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_YEAR1,
											enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
											defaultBindProperty: null,
											queryCaching: false,
											bind: {
												modeBehavior: '{formElementsModeBehaviour}',
												selection: '{selectedCarModelYearAttrType}'
											},
											listeners: {
												select: 'onCarModelYearAttributeAssignmentTypeSelect'
											}
										},
										{
											xtype: 'container',
											layout: {
												type: 'hbox',
												align: 'bottom'
											},
											items: [
												{
													xtype: 'psafsMultiSelector',
													margin: '0 0 0 15',
													width: 335,
													header: false,
													fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
													selectToolConfig: PSAFS.component.Button.createButtonChoose({
														handler: function () {
															this.lookupController().onShowSearchCarModelYear(this);
														},
														formLine: true,
														hidden: true
													}),
													search: {
														field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
														bind: {
															store: '{availableCarModelYearStore}'
														}
													},
													bind: {
														store: '{selectedCarModelYearStore}',
														width: '{yearMultiSelectorWidth}',
														selection: '{selectedYearAttr}',
														modeBehavior: '{carModelYearAttrModeBehaviour}'
													}
												},
												PSAFS.component.Button.createButtonNew({
													text: '',
													height: 24,
													width: 24,
													padding: '4',
													margin: '0 0 0 8',
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
													bind: {
														modeBehavior: '{carModelYearAttrBtnModeBehaviour}'
													},
													handler: 'onAddYearField'
												}),
												PSAFS.component.Button.createButtonDelete({
													text: '',
													padding: '4',
													height: 24,
													width: 24,
													margin: '0 0 0 3',
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
													bind: {
														modeBehavior: '{carModelYearAttrBtnModeBehaviour}'
													},
													handler: 'onDeleteYearField'
												})
											]
										}
									]
								},
								{
									xtype: 'psafsCarModelAttributeContainer',
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_FUEL,
									tooltip: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carFuel
								}
							]

						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox'
							},
							flex: 1,
							//minWidth: 250,
							margin: '17 0 0 15',
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'hbox',
										align: 'stretch'
									},
									width: '98%',
									items: [
										{
											xtype: 'bcDisplayField',
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.defaultCarModelVersionCode,
											labelWidth: 180,
											minWidth: 250,
											flex: 1,
											fieldLabel: PSAFS.i18n.text.component.carModelBody.CarModelBody.label.DEFAULTLCDVCODE,
											bind: {
												fieldLabel: '{defaultCarModelVersionCodeLabel}'
											}
										},
										PSAFS.component.Button.createButtonEdit({
											handler: 'onLcdvVersionEdit',
											text: null,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
											formLine: true,
											bind: {
												modeBehavior: '{defaultCarModelVersionModificationBehaviour}'
											}
										}),
									]
								},
								{
									xtype: 'bcTextArea',
									width: '98%',
									height: 300,
									//minWidth: 250,
									labelAlign: 'top',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									fieldLabel: PSAFS.i18n.text.admin.model.field.textarea.label.DESCRIPTION,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.description
								},
								PSAFS.component.Button.createButtonEdit({
									text: PSAFS.i18n.text.admin.model.field.button.text.TEST_MODEL_DEFINITION,
									iconCls: '',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
									bind: {
										modeBehavior: '{testModelDefinitionBtnMB}'
									},
									handler: 'onTestModelDefinition'
								})
							]
						}
					]
				}
			]
		}
	]
});