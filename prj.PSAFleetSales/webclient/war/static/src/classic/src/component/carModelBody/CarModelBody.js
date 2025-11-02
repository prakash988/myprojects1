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
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.component.form.panel.MultiSelector',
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

	updateCarModelDetail: function (data) {
		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			var metaData = PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata,
				vm = this.getViewModel(),
				/** @type{PSAFS.admin.CarModelAttributeOTO} data */
				carDesignAttribute = data.carDesign,
				carEngineAttribute = data.carEngine,
				carGearBoxAttribute = data.carGearBox,
				carCountryAttribute = data.carCountry,
				carCustomerSegmentAttribute = data.carCustomerSegment,
				carModelYearAttribute = data.carModelYear,
				carFuelAttribute = data.carFuel;

			vm.set('carModelDetailData', data);
			var selectedCarModelYearAttrArray = carModelYearAttribute.valueList,
				selectedCarModelYearAttr = [];

			for (var i = 0; i < selectedCarModelYearAttrArray.length; i++) {
				selectedCarModelYearAttr.push({ text: selectedCarModelYearAttrArray[i] });
			}

			vm.getStore('selectedCarBodiesStore').loadRawData(data.carBody.valueList);
			vm.getStore('selectedCarDesignsStore').loadRawData(carDesignAttribute.valueList);
			vm.getStore('selectedCarEngineStore').loadRawData(carEngineAttribute.valueList);
			vm.getStore('selectedCarGearBoxStore').loadRawData(carGearBoxAttribute.valueList);
			vm.getStore('selectedCarCountryStore').loadRawData(carCountryAttribute.valueList);
			vm.getStore('selectedCarCustomerSegmentStore').loadRawData(carCustomerSegmentAttribute.valueList);
			vm.getStore('selectedCarModelYearStore').loadRawData(selectedCarModelYearAttr);
			vm.getStore('selectedCarFuelStore').loadRawData(carFuelAttribute.valueList);

			vm.set('selectedCarBodyAttrType', data.carBody.carModelAttributeAssignmentType);
			vm.set('selectedCarDesignAttrType', data.carDesign.carModelAttributeAssignmentType);
			vm.set('selectedCarEngineAttrType', data.carEngine.carModelAttributeAssignmentType);
			vm.set('selectedCarGearBoxAttrType', data.carGearBox.carModelAttributeAssignmentType);
			vm.set('selectedCarCountryAttrType', data.carCountry.carModelAttributeAssignmentType);
			vm.set('selectedCarCustomerSegmentAttrType', data.carCustomerSegment.carModelAttributeAssignmentType);
			vm.set('selectedCarModelYearAttrType', data.carModelYear.carModelAttributeAssignmentType);
			vm.set('selectedCarFuelAttrType', data.carFuel.carModelAttributeAssignmentType);
			vm.set('carModelType', data.carModelType);

			vm.set('selectedCarUtilizationAttrType', data.carUtilization);
			if (data.carUtilization) {
				vm.set('carUtilizationDisabled', false);
				this.lookupReference('carUtilizationAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			} else {
				vm.set('carUtilizationDisabled', true);
				this.lookupReference('carUtilizationAttrContainer').addCls('highlight-background-neutral');
			}

			if (data.carBody.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
				vm.set('carBodyDisabled', true);
				this.lookupReference('carBodyAttrContainer').addCls('highlight-background-neutral');
			} else {
				this.lookupReference('carBodyAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			}

			if (data.carDesign.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
				vm.set('carDesignDisabled', true);
				this.lookupReference('carDesignAttrContainer').addCls('highlight-background-neutral');
			} else {
				this.lookupReference('carDesignAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			}

			if (data.carEngine.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
				vm.set('carEngineDisabled', true);
				this.lookupReference('carEngineAttrContainer').addCls('highlight-background-neutral');
			} else {
				this.lookupReference('carEngineAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			}

			if (data.carGearBox.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
				vm.set('carGearBoxDisabled', true);
				this.lookupReference('carGearBoxAttrContainer').addCls('highlight-background-neutral');
			} else {
				this.lookupReference('carGearBoxAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			}

			if (data.carCountry.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
				vm.set('carCountryDisabled', true);
				this.lookupReference('carCountryAttrContainer').addCls('highlight-background-neutral');
			} else {
				this.lookupReference('carCountryAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			}

			if (data.carCustomerSegment.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
				vm.set('carCustomerSegmentDisabled', true);
				this.lookupReference('carCustomerSegmentAttrContainer').addCls('highlight-background-neutral');
			} else {
				this.lookupReference('carCustomerSegmentAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			}

			if (data.carModelYear.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
				vm.set('carModelYearDisabled', true);
				this.lookupReference('carModelYearAttrContainer').addCls('highlight-background-neutral');
			} else {
				this.lookupReference('carModelYearAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			}

			if (data.carFuel.carModelAttributeAssignmentType.id === PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.constants.IGNORE.name) {
				vm.set('carFuelDisabled', true);
				this.lookupReference('carFuelAttrContainer').addCls('highlight-background-neutral');
			} else {
				this.lookupReference('carFuelAttrContainer').addCls(PSAFS.utils.MandantUtils.getMandantUI('highlight-background-', BC.userContext));
			}

			vm.set(metaData.affectedLcdvCodesReportGenerationPermissionLevel.name, data.affectedLcdvCodesReportGenerationPermissionLevel);

			if (data.stateFieldViewingPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
				vm.set('stateFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			} else {
				vm.set('stateFieldModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll);
			}

			if (data.significantFieldViewingPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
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
						},
						flex: 1
					},
					items: [
						{
							minWidth: 430,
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
											xtype: 'bcPrimitiveValueCombobox',
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.YEAR,
											labelWidth: 60,
											width: 175,
											triggerAction: 'all',
											forceSelection: true,
											editable: false,
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.year,
											bind: {
												store: '{yearComboStore}'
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
									minChars: 3,
									allowBlank: false,
									queryParam: 'query',
									forceSelection: true,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carLine,
									disabled: false,
									bind: {
										store: '{carLineStore}',
										disabled: '{carModelDetailData.carModelId}',
										selection: '{selectedCarLine}'
									},
									listeners: {
										select: 'onCarLineSelect'
									}
								},
								{
									xtype: 'bcTextField',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_NAME,
									metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelName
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
											metadata: PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.active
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
								listeners: {
									render: function(){
										var dlg = this.up('psafsCustomCarModelDialog');

										if (!dlg) {

											// manually set height only in subtab
											this.setHeight(10)
										}
									}
								}
							},
							items: [
								{
									xtype: 'box',
									bind: {
										html: '{carModelTypeText}'
									},
									height: 20,
									listeners: {
										render: function(){}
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
											width: 300,
											labelWidth: 160,
											allowBlank: false,
											editable: false,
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
									reference: 'carBodyAttrContainer',
									items: [
										{
											xtype: 'bcLocalizedEnumCombo',
											labelWidth: 160,
											width: 300,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_BODY,
											enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
											defaultBindProperty: null,
											bind: {
												modeBehavior: '{formElementsModeBehaviour}',
												selection: '{selectedCarBodyAttrType}'
											},
											listeners: {
												select: 'onCarBodyAttributeAssignmentTypeSelect'
											}
										},
										{
											xtype: 'psafsMultiSelector',
											margin: '0 0 0 15',
											width: 428,
											fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											selectToolConfig: PSAFS.component.Button.createButtonChoose({
												handler: function () {
													this.lookupController().onShowSearchCarBody(this);
												},
												bind: {
													hidden: '{isViewMode}'
												}
											}),
											search: {
												field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												bind: {
													store: '{availableCarBodiesStore}'
												}
											},
											bind: {
												store: '{selectedCarBodiesStore}',
												modeBehavior: '{carBodyAttrModeBehaviour}'
											}
										}
									]
								},
								{
									reference: 'carDesignAttrContainer',
									items: [
										{
											xtype: 'bcLocalizedEnumCombo',
											labelWidth: 160,
											width: 300,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_DESIGN,
											enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
											defaultBindProperty: null,
											bind: {
												modeBehavior: '{formElementsModeBehaviour}',
												selection: '{selectedCarDesignAttrType}'
											},
											listeners: {
												select: 'onCarDesignAttributeAssignmentTypeSelect'
											}
										},
										{
											xtype: 'psafsMultiSelector',
											margin: '0 0 0 15',
											width: 428,
											fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											selectToolConfig: PSAFS.component.Button.createButtonChoose({
												handler: function () {
													this.lookupController().onShowSearchCarDesign(this);
												},
												bind: {
													hidden: '{isViewMode}'
												}
											}),
											search: {
												field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												bind: {
													store: '{availableCarDesignsStore}'
												}
											},
											bind: {
												store: '{selectedCarDesignsStore}',
												modeBehavior: '{carDesignAttrModeBehaviour}'
											}
										}
									]
								},
								{
									reference: 'carEngineAttrContainer',
									items: [
										{
											xtype: 'bcLocalizedEnumCombo',
											labelWidth: 160,
											width: 300,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_ENGINE,
											enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
											defaultBindProperty: null,
											bind: {
												modeBehavior: '{formElementsModeBehaviour}',
												selection: '{selectedCarEngineAttrType}'
											},
											listeners: {
												select: 'onCarEngineAttributeAssignmentTypeSelect'
											}
										},
										{
											xtype: 'psafsMultiSelector',
											margin: '0 0 0 15',
											width: 428,
											fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											selectToolConfig: PSAFS.component.Button.createButtonChoose({
												handler: function () {
													this.lookupController().onShowSearchCarEngine(this);
												},
												bind: {
													hidden: '{isViewMode}'
												}
											}),
											search: {
												field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												bind: {
													store: '{availableCarEngineStore}'
												}
											},
											bind: {
												store: '{selectedCarEngineStore}',
												modeBehavior: '{carEngineAttrModeBehaviour}'
											}
										}
									]
								},
								{
									reference: 'carGearBoxAttrContainer',
									items: [
										{
											xtype: 'bcLocalizedEnumCombo',
											labelWidth: 160,
											width: 300,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.GEAR_BOX,
											enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
											defaultBindProperty: null,
											bind: {
												modeBehavior: '{formElementsModeBehaviour}',
												selection: '{selectedCarGearBoxAttrType}'
											},
											listeners: {
												select: 'onCarGearBoxAttributeAssignmentTypeSelect'
											}
										},
										{
											xtype: 'psafsMultiSelector',
											margin: '0 0 0 15',
											width: 428,
											fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											selectToolConfig: PSAFS.component.Button.createButtonChoose({
												handler: function () {
													this.lookupController().onShowSearchCarGearBox(this);
												},
												bind: {
													hidden: '{isViewMode}'
												}
											}),
											search: {
												field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												bind: {
													store: '{availableCarGearBoxStore}'
												}
											},
											bind: {
												store: '{selectedCarGearBoxStore}',
												modeBehavior: '{carGearBoxAttrModeBehaviour}'
											}
										}
									]
								},
								{
									reference: 'carCountryAttrContainer',
									items: [
										{
											xtype: 'bcLocalizedEnumCombo',
											labelWidth: 160,
											width: 300,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_COUNTRY,
											enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
											defaultBindProperty: null,
											bind: {
												modeBehavior: '{formElementsModeBehaviour}',
												selection: '{selectedCarCountryAttrType}'
											},
											listeners: {
												select: 'onCarCountryAttributeAssignmentTypeSelect'
											}
										},
										{
											xtype: 'psafsMultiSelector',
											margin: '0 0 0 15',
											width: 428,
											fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											selectToolConfig: PSAFS.component.Button.createButtonChoose({
												handler: function () {
													this.lookupController().onShowSearchCarCountry(this);
												},
												bind: {
													hidden: '{isViewMode}'
												}
											}),
											search: {
												field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												bind: {
													store: '{availableCarCountryStore}'
												}
											},
											bind: {
												store: '{selectedCarCountryStore}',
												modeBehavior: '{carCountryAttrModeBehaviour}'
											}
										}
									]
								},
								{
									reference: 'carCustomerSegmentAttrContainer',
									items: [
										{
											xtype: 'bcLocalizedEnumCombo',
											labelWidth: 160,
											width: 300,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_CUSTOMER_SEGMENT,
											enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
											defaultBindProperty: null,
											bind: {
												modeBehavior: '{formElementsModeBehaviour}',
												selection: '{selectedCarCustomerSegmentAttrType}'
											},
											listeners: {
												select: 'onCarCustomerSegmentAttributeAssignmentTypeSelect'
											}
										},
										{
											xtype: 'psafsMultiSelector',
											margin: '0 0 0 15',
											width: 428,
											fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											selectToolConfig: PSAFS.component.Button.createButtonChoose({
												handler: function () {
													this.lookupController().onShowSearchCarCustomerSegment(this);
												},
												bind: {
													hidden: '{isViewMode}'
												}
											}),
											search: {
												field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												bind: {
													store: '{availableCarCustomerSegmentStore}'
												}
											},
											bind: {
												store: '{selectedCarCustomerSegmentStore}',
												modeBehavior: '{carCustomerSegmentAttrModeBehaviour}'
											}
										}
									]
								},
								{
									reference: 'carModelYearAttrContainer',
									items: [
										{
											xtype: 'bcLocalizedEnumCombo',
											labelWidth: 160,
											width: 300,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_YEAR1,
											enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
											defaultBindProperty: null,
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
													width: 318,
													header: false,
													fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
													modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
													selectToolConfig: PSAFS.component.Button.createButtonChoose({
														handler: function () {
															this.lookupController().onShowSearchCarModelYear(this);
														},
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
									reference: 'carFuelAttrContainer',
									items: [
										{
											xtype: 'bcLocalizedEnumCombo',
											labelWidth: 160,
											width: 300,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											fieldLabel: PSAFS.i18n.text.admin.model.field.label.CAR_FUEL,
											enumName: PSAFS.EnumMetadata.admin.CarModelAttributeAssignmentType.systemName,
											defaultBindProperty: null,
											bind: {
												modeBehavior: '{formElementsModeBehaviour}',
												selection: '{selectedCarFuelAttrType}'
											},
											listeners: {
												select: 'onCarFuelAttributeAssignmentTypeSelect'
											}
										},
										{
											xtype: 'psafsMultiSelector',
											margin: '0 0 0 15',
											width: 428,
											fieldName: BC.modelGen.KeyValueOTOModel.metadata.text.name,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
											selectToolConfig: PSAFS.component.Button.createButtonChoose({
												handler: function () {
													this.lookupController().onShowSearchCarFuel(this);
												},
												bind: {
													hidden: '{isViewMode}'
												}
											}),
											search: {
												field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
												bind: {
													store: '{availableCarFuelStore}'
												}
											},
											bind: {
												store: '{selectedCarFuelStore}',
												modeBehavior: '{carFuelAttrModeBehaviour}'
											}
										}
									]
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
									xtype: 'bcTextArea',
									width: '98%',
									height: 300,
									//minWidth: 250,
									labelAlign: 'top',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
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