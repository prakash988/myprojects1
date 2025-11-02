/**
 * Customer Care Form
 *
 * @author adam.dressler
 * @since 24.01.2018
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerCareForm', {
	extend: 'PSAFS.component.form.FormPanel',
	alias: 'widget.psafsCustomerCareForm',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.BooleanIconDisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.EnumMetadata',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerCareDataOTOModel',
		'PSAFS.view.customer.care.utils.CustomerCareFormController',
		'PSAFS.view.customer.care.utils.CustomerCareFormViewModel'
	],

	config: {
		/**
		 * @cfg (PSAFS.customer.CustomerCareDataOTO} customerCareData) data which are loaded into the form
		 */
		customerCareData: null
	},

	/** @param {PSAFS.customer.CustomerCareDataOTO} customerCareData */
	updateCustomerCareData: function (customerCareData) {
		var vm = this.getViewModel(),
			metadata = PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata;

		vm.set('customerCareData', null);
		vm.notify();
		vm.set('customerCareData', customerCareData);
		vm.set('customerCare.responsibleSalesAreaKamUserName', customerCareData.responsibleSalesAreaKamUserName);
		vm.getStore('customerCareTypeStore').setData(customerCareData.availableCustomerCareTypeList);

		vm.set('dealerId', Ext.isObject(customerCareData.dealer) ? customerCareData.dealer.id : customerCareData.dealer);
		vm.set('fieldDescriptorList', customerCareData.fieldDescriptorList);
		vm.set(metadata.mainDealerModificationPermissionLevel.name, customerCareData.mainDealerModificationPermissionLevel);
		vm.set(metadata.customerCareDataModificationPermissionLevel.name, customerCareData.customerCareDataModificationPermissionLevel);
		vm.set(metadata.customerClassificationModificationPermissionLevel.name, customerCareData.customerClassificationModificationPermissionLevel);
		vm.set(metadata.viewCustomerCareB2bDataPermissionLevel.name, customerCareData.viewCustomerCareB2bDataPermissionLevel);
		vm.set(metadata.preferredKamSalesAreaModificationPermissionLevel.name, customerCareData.preferredKamSalesAreaModificationPermissionLevel);
		vm.set(metadata.kamSalesAreaGenerationReportPermissionLevel.name, customerCareData.kamSalesAreaGenerationReportPermissionLevel);
		vm.set(metadata.customerCareTypeModificationPermissionLevel.name, customerCareData.customerCareTypeModificationPermissionLevel);
		vm.set('mandantDealer', customerCareData.mandantDealer);
		vm.set('preferredKamSalesArea', customerCareData.kamSalesArea);
	},

	listeners: {
		afterSwitchMode: function (mode) {
			this.getViewModel().set('CustomerCareFormMode', mode);
		}
	},

	markEditableFields: true,

	controller: 'psafsCustomerCareFormController',
	viewModel: {
		type: 'psafsCustomerCareFormViewModel'
	},

	layout: {
		type: 'hbox'
	},

	cls: 'topPaddingZero',

	bind: {
		fieldDescriptorList: '{fieldDescriptorList}'
	},

	flex: 1,

	items: [
		{
			xtype: 'fieldset',
			title: '<strong>' + PSAFS.i18n.text.customer.care.field.label.DEALERCARE + '</strong>',
			width: 500,
			height: 230,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				margin: '3 0 0 0',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			items: [
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALERNAME,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.mainDealer,
					minChars: 1,
					editable: true,
					forceSelection: true,
					hideTrigger: true,
					queryParam: 'query',
					bind: {
						store: '{mainDealerStore}',
						modeBehavior: '{mainDealerComboBehavior}'
					},
					listeners: {
						select: 'onMainDealerComboSelection'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.care.field.label.DEALER,
					minChars: 1,
					editable: true,
					forceSelection: true,
					hideTrigger: true,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.dealer,
					bind: {
						store: '{dealerStore}'
					},
					listeners: {
						select: 'onDealerSelection'
					}
				},
				{
					xtype: 'psafsFormDisplayField',
					fieldLabel: PSAFS.i18n.text.common.field.label.STREETANDNUMBER,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.dealerStreetAndNumber
				},
				{
					xtype: 'psafsFormDisplayField',
					fieldLabel: PSAFS.i18n.text.common.field.label.CITYANDZIP,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.dealerZipAndCity
				},
				{
					xtype: 'bcBooleanIconDisplayField',
					tooltip: true,
					trueCls: 'icon-boolean-column-checked icon-left',
					falseCls: 'icon-boolean-column-unchecked icon-left',
					fieldLabel: PSAFS.i18n.text.customer.field.label.ACTIVE,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.dealerActive
				},
				{
					xtype: 'psafsFormDisplayField',
					fieldLabel: PSAFS.i18n.text.dealer.field.label.USERCARDEALERTYPENAME,
					modeBehavior: undefined,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.usedCarDealerTypeName,
					bind: {
						behavior: '{usedCarDealerTypeBehavior}'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.contract.field.label.RESPONSIBLEUSERROLE,
					modeBehavior: undefined,
					metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.responsibleDealerPerson,
					allowBlank: false,
					disabled: true,
					minChars: 1,
					editable: true,
					forceSelection: true,
					hideTrigger: true,
					queryParam: 'query',
					bind: {
						store: '{responsibleDealerStore}',
						disabled: '{responsibleUserComboDisabled}'
					},
					listeners: {
						expand: function () {
							this.getStore().load();
						}
					}
				}
			]
		},
		{
			xtype: 'container',
			flex: 1,
			layout: 'vbox',
			margin: '0 0 0 20',
			defaults: {
				xtype: 'fieldset',
				width: 340,
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					labelWidth: 120
				}
			},
			items: [
				{
					title: '<strong>' + PSAFS.i18n.text.dealer.care.field.label.KEYACCOUNTMANAGER + '</strong>',
					height: 230,
					items: [
						{
							xtype: 'button',
							text: PSAFS.i18n.text.dealer.care.btn.label.GENERATEKAMSALESREPORT,
							highlight: true,
							iconCls: 'icon-pdf14',
							handler: 'onGenerateKAMSalesReport',
							bind: {
								modeBehavior: '{kamSalesAreaGenerationBehavior}'
							}
						},
						{
							xtype: 'container',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							height: 55,
							margin: '10 0 6 0',
							items: [
								{
									xtype: 'bcRadioGroup',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.kamSalesAreaType,
									dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
									margin: '0 0 15 0',
									columns: 1,
									flex: 1, //width issue fix for IE
									vertical: true,
									anchor: '100%',
									bind: {
										modeBehavior: '{preferredKamSalesAreaModificationBehavior}'
									},
									defaults: {
										defaultBindProperty: null,
										height: 15
									},
									listeners: {
										change: 'onKamSalesAreaTypeChange'
									},
									items: [
										{
											boxLabel: PSAFS.i18n.text.common.field.label.SALESAREATYPE_DEFAULT,
											inputValue: PSAFS.EnumMetadata.system.SalesAreaType.constants.DEFAULT.name,
											margin: '0 0 5 0',
											checked: true
										},
										{
											boxLabel: PSAFS.i18n.text.common.field.label.SALESAREATYPE_MANUALLY,
											inputValue: PSAFS.EnumMetadata.system.SalesAreaType.constants.MANUALLY.name
										}
									]
								},
								{
									xtype: 'fieldcontainer',
									layout: {
										type: 'vbox',
										align: 'stretch'
									},
									width: 75,
									height: 55,
									defaults: {
										width: 75,
										height: 12
									},
									items: [
										{
											xtype: 'psafsFormDisplayField',
											margin: '2 0 10 0',
											style: 'padding-left: 10px;',
											metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.kamSalesArea,
											renderer: 'keyValueRenderer'
										},
										{
											xtype: 'bcKeyValueCombo',
											metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.preferredKamSalesArea,
											modeBehavior: undefined,
											matchFieldWidth: false,
											allowBlank: false,
											hidden: true,
											disabled: true,
											minChars: 1,
											editable: true,
											forceSelection: true,
											hideTrigger: true,
											queryParam: 'query',
											validateBlank: true,
											listConfig: {
												width: 150
											},
											tpl: Ext.create('Ext.XTemplate',
												'<tpl for=".">',
												'<div class="x-boundlist-item" style="border-bottom:1px solid #f0f0f0;">',
												'<div>{text} &nbsp; {responsibleKamUserName}</div>',
												'</div>',
												'</tpl>'
											),
											bind: {
												store: '{salesAreaListStore}',
												disabled: '{preferredKamSalesAreaBehavior.disabled}',
												hidden: '{preferredKamSalesAreaBehavior.hidden}'
											},
											listeners: {
												select: 'onPreferredKamSalesAreaSelect'
											}
										}
									]
								}
							]
						},
						{
							xtype: 'psafsFormDisplayField',
							reference: 'kamDisplayField',
							fieldLabel: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
							metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.responsibleSalesAreaKamUserName
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERCARETYPE,
							metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerCareType,
							queryMode: 'local',
							hidden: true,
							disabled: true,
							editable: true,
							modeBehavior: null,
							bind: {
								store: '{customerCareTypeStore}',
								hidden: '{customerCareTypeBehavior.hidden}',
								disabled: '{customerCareTypeBehavior.disabled}'
							}
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CLASSIFICATION,
							metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.customerClassification,
							allowBlank: false,
							required: true,
							hidden: true,
							disabled: true,
							editable: false,
							forceSelection: true,
							queryParam: 'query',
							modeBehavior: null,
							bind: {
								hidden: '{customerClassificationBehavior.hidden}',
								disabled: '{customerClassificationBehavior.disabled}',
								store: '{customerClassification}'
							}
						}
					]
				},
				{
					title: '<strong>' + PSAFS.i18n.text.dealer.care.title.B2B_DEALER_CARE + '</strong>',
					defaults: {
						xtype: 'psafsFormDisplayField',
						labelWidth: 120
					},
					height: 200,
					items: [
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.DEALERSALESAREA,
							metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.dealerSalesArea,
							renderer: 'keyValueRenderer'
						},
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.B2B_USER,
							metadata: PSAFS.modelGen.customer.CustomerCareDataOTOModel.metadata.responsibleSalesAreaB2bUserName
						}
					]
				}
			]
		}
	],

	getCustomerCareITO: function () {
		return this.getController().createCustomerCareITO();
	}
});