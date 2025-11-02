/**
 * CustomerAddressBody
 *
 * @author Sreeraj Rajappan
 * @since 09-01-2018
 */
Ext.define('PSAFS.view.customer.address.CustomerAddressBody', {
	extend: 'PSAFS.component.form.FormPanel',
	alias: 'widget.psafsCustomerAddressBody',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerAddressDataOTOModel',
		'PSAFS.modelGen.customer.CustomerDvlaOTOModel',
		'PSAFS.view.customer.address.CustomerAddressBodyController',
		'PSAFS.view.customer.address.CustomerAddressBodyViewModel',
		'PSAFS.view.customer.care.utils.CustomerCareTypeModificationDialog'
	],

	controller: /*  */ 'psafsCustomerAddressBodyController',
	viewModel: { type: 'psafsCustomerAddressBodyViewModel' },

	/**
	 * @cfg {Boolean} googleMaps - if true map is shown; false = map is hidden
	 */
	googleMaps: false,

	width: 500,
	bindToRecord: 'customerAddressData', // 'customerAddressData' should always provide in its parent viewModel.
	markEditableFields: true,
	layout: {
		type: 'hbox'
	},

	bind: {
		fieldDescriptorList: '{customerAddressFieldDescriptorList}'
	},

	_customerCareTypeModificationDialog: null,

	getCustomerCareTypeModificationDialog: function () {
		let me = this,
			dlg = me._customerCareTypeModificationDialog;

		if (dlg != null && !dlg.destroyed && !dlg.destroying) {
			return dlg;
		}

		let parent = me.up('[isSlaveTab]') || me.up();
		dlg = parent.add({
			xtype: 'psafsCustomerCareTypeModificationDialog',
			listeners: {
				datachanged: function () {
					me.fireEvent('datachanged');
				}
			}
		});
		me._customerCareTypeModificationDialog = dlg;
		return dlg;
	},

	items: [
		{
			xtype: 'fieldset',
			minHeight: 360,
			title: '<strong>' + PSAFS.i18n.text.customer.title.ADDRESSDATA + '</strong>',
			margin: '0',
			layout: {
				type: 'hbox',
			},
			items: [
				{
					xtype: 'container',
					width: 450,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					defaults: {
						labelWidth: 170,
					},
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.FLEET_SALES_ID,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerCode,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledEnabledHidden,
							fieldStyle: 'font-weight: bold;'
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_NATIONAL_IDENT,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerNationalIdent,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerNationalIdentFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							fieldStyle: 'font-weight: bold;',
							reference: 'customerNationalIdentTextField',
							bindOn: 'both',
							regex: /^\S*$/,
							regexText: PSAFS.i18n.text.view.customer.address.CustomerAddressBody.CUSTOMER_NATIONAL_IDENT_VALIDATION,
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.customer.address.CustomerAddressBody.field.CUSTOMERVATIDENT,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerVatIdent,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerVatIdentFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CLIENT_TYPE,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerType,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerTypeFieldPermissionLevel,
							queryMode: 'local',
							bind: {
								store: '{customerTypeStore}'
							},
							listeners: {
								change: 'onClientTypeComboChange'
							}
						},
						{
							xtype: 'container',
							layout: 'hbox',
							items: [
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: PSAFS.i18n.text.customer.field.label.CLIENT_MANAGEMENT_LEVEL,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForCreateOnly,
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerCareType,
									permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerCareTypeModificationPermissionLevel,
									queryMode: 'local',
									labelWidth: 170,
									flex: 1,
									bind: {
										store: '{customerCareTypeStore}',
										selection: '{selectedCustomerCareType}'
									},
									listeners: {
										change: 'onCustomerCareTypeChange'
									}
								}, {
									xtype: 'button',
									iconCls: 'bc-button-refresh-icon',
									highlight: true,
									margin: '0 0 0 5',
									text: PSAFS.i18n.text.customer.button.text.CHANGECARETYPE,
									handler: 'onCustomerCareTypeButton',
									bind: {
										modeBehavior: '{customerCareTypeModificationButtonMb}',
									}
								}
							]
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERBUSINESSTYPE,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerBusinessType,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerBusinessTypeFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							editable: false,
							bind: {
								store: '{customerBusinessTypeStore}',
								selection: '{selectedCustomerBusinessType}',
								modeBehavior: '{customerBusinessTypeModeBehavior}',
							},
							listeners: {
								select: 'onCustomerBusinessTypeSelect'
							}

						},
						{
							xtype: 'fieldcontainer',
							layout: 'hbox',
							margin: '0',
							defaults: {
								margin: '3 0 0 0',
								bindOn: 'both',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
							},
							items: [
								{
									xtype: 'bcCheckBox',
									fieldLabel: PSAFS.i18n.text.customer.field.label.LEASER,
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.leaser,
									behavior: BC.utils.BehaviorUtils.behaviors.DISABLED,
									bind: {
										modeBehavior: '{leaserModeBehavior}'
									},
									labelWidth: 170,
									listeners: {
										change: 'onLeaserChange'
									}
								},
								{
									xtype: 'bcLocalizedEnumCombo',
									editable: false,
									enumName: PSAFS.EnumMetadata.customer.CustomerLeaserType.systemName,
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.leaserType,
									margin: '3 0 0 12',
									allowBlank: false,
									width: 100,
									bind: {
										modeBehavior: '{leaserTypeModeBehavior}'
									}
								},
								{
									xtype: 'bcTextField',
									fieldLabel: PSAFS.i18n.text.customer.field.label.TCOCODE,
									labelWidth: 50,
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.tcoCode,
									margin: '3 0 0 12',
									flex: 1,
									bind: {
										modeBehavior: '{tcoCodeModeBehavior}'
									}
								}
							]
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CLIENT_LEGAL_NAME,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerLegalName,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerLegalNameFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							reference: 'customerLegalNameField',
							fieldStyle: 'font-weight: bold;',
							listeners: {
								focusleave: 'copyNameOfCustomerIfEmpty'
							}
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_COMMERCIAL_NAME,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerCommercialName,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerCommercialNameFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							reference: 'customerCommercialNameField'
						},
						{
							xtype: 'fieldcontainer',
							layout: 'hbox',
							margin: '0',
							defaults: {
								margin: '3 0 0 0',
								bindOn: 'both',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
							},
							items: [
								{
									xtype: 'bcTextField',
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.street,
									permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.streetFieldPermissionLevel,
									fieldLabel: PSAFS.i18n.text.common.field.label.STREETANDNUMBER,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									allowBlank: false,
									flex: 1,
									listeners: {
										blur: 'reloadMap'
									},
									labelWidth: 170
								},
								{
									xtype: 'bcTextField',
									margin: '3 0 0 3',
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.streetNumber,
									permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.streetNumberFieldPermissionLevel,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									allowBlank: false,
									width: 80,
									listeners: {
										blur: 'reloadMap'
									}
								}
							]
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_ADDRESS_1,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerAddress1,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerAddress1FieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
						}, {
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMER_ADDRESS_2,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerAddress2,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerAddress2FieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
						},
						{
							xtype: 'fieldcontainer',
							layout: 'hbox',
							margin: '0',
							defaults: {
								margin: '3 0 0 0',
								bindOn: 'both',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
							},
							items: [
								{
									xtype: 'bcTextField',
									fieldLabel: PSAFS.i18n.text.common.field.label.CITYANDZIP,
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.zip,
									permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.zipFieldPermissionLevel,
									allowBlank: false,
									reference: 'zipField',
									labelWidth: 170,
									width: 250
								},
								{
									xtype: 'bcTextField',
									margin: '3 0 0 3',
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.city,
									permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.cityFieldPermissionLevel,
									allowBlank: false,
									flex: 1,
									listeners: {
										blur: 'reloadMap'
									}
								}
							]
						}, {
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.customer.field.label.COUNTRY,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.country,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.countryFieldPermissionLevel,
							editable: false,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							bind: {
								store: '{customerCountryStore}',
								selection: '{selectedCustomerCountry}'
							},
							allowBlank: false

						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.PROVINCE,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.province,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.provinceFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERORIGIN,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerOrigin,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							bind: {
								store: '{customerOriginListStore}',
								modeBehavior: '{customerOriginListModeBehavior}',
								selection: '{selectedCustomerOrigin}'
							},
							editable: false,
						}
					]
				},
				{
					xtype: 'container',
					width: 500,
					margin: '0 0 0 44',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					defaults: {
						labelWidth: 160,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
					},
					items: [
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.DUNS_NUMBER,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.dunsNumber,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.dunsNumberFieldPermissionLevel,
							regexText: 'Spaces!',
						},
						{
							xtype: 'fieldcontainer',
							labelStyle: 'vertical-align: top; padding-top: 5px',
							padding: '10 0 0 0',
							fieldLabel: PSAFS.i18n.text.customer.address.CustomerAddressBody.field.CUSTOMERDVLALIST,
							modeBehavior: null,
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							bind: {
								permissionLevel: '{customerDvlaFieldPermissionLevel}'
							},
							items: [
								{
									xtype: 'bcGridPanel',
									title: '',
									metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerDvlaList,
									scrollable: true,
									height: 180,
									style: {
										border: '1px solid LightGray'
									},
									dockedItems: [{
										xtype: 'toolbar',
										dock: 'top',
										items: [
											PSAFS.component.Button.createButtonNew({
												text: undefined,
												handler: 'onNewCustomerDvla',
												bind: {
													modeBehavior: '{customerDvlaModeBehavior}'
												}
											}),
											PSAFS.component.Button.createButtonDelete({
												text: undefined,
												handler: 'onRemoveCustomerDvla',
												disabled: true,
												bind: {
													modeBehavior: '{customerDvlaRemoveBtnModeBehaviour}',
													disabled: '{!customerDvlaGridSelection}'
												}
											})
										],
										bind: {
											hidden: '{addressSlaveTabMode === "view"}'
										}
									}],
									bind: {
										store: '{customerDvlaStore}',
										selection: '{customerDvlaGridSelection}'
									},

									columns: function () {
										const m = PSAFS.modelGen.customer.CustomerDvlaOTOModel.metadata,
											getCol = BC.utils.ClassicGridUtils.getColumnByType;

										return [
											getCol({
												metadata: m.dvlaCode,
												flex: 1,
												editor: {
													xtype: 'bcTextField',
													minLength: PSAFS.modelGen.customer.CustomerDvlaOTOModel.metadata.dvlaCode.minLength,
													maxLength: PSAFS.modelGen.customer.CustomerDvlaOTOModel.metadata.dvlaCode.maxLength
												}
											})
										]
									}
								}
							]
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.CCBCODE,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.ccbCode,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.ccbCodeFieldPermissionLevel,
							margin: '48 0 0 0'
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.phone,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.phoneFieldPermissionLevel,
							allowBlank: false,
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.common.field.label.FAX,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.fax,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.faxFieldPermissionLevel
						},
						{
							xtype: 'bcTextField',
							hidden: true,
							vtype: 'url',
							reference: 'wwwTextField',
							fieldLabel: PSAFS.i18n.text.customer.field.label.WEB_SITE,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.www,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.wwwFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
						},
						{
							xtype: 'bcDisplayField',
							hidden: true,
							fieldLabel: PSAFS.i18n.text.customer.field.label.WEB_SITE,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.www,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.wwwFieldPermissionLevel,
							renderer: 'urlRenderer',
							cls: 'display-field-bottom-border',
							height: 24,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
						},
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.email,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.emailFieldPermissionLevel,
							vtype: 'email'
						},
						{
							xtype: 'bcKeyValueCombo',
							fieldLabel: PSAFS.i18n.text.view.customer.address.CustomerAddressBody.field.LANGUAGE,
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.language,
							permissionLevel: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.languageFieldPermissionLevel,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							bind: {
								store: '{languageStore}',
							},
							editable: false,
						}
					]
				},


			]
		},
		{
			xtype: 'container',
			layout: 'fit',
			width: 552,
			height: 300,
			cls: 'mapContainerWithBorder',
			referenceHolder: true,
			reference: 'mapHolder',
			hidden: true
		}
	],

	getAddressDataITO: function () {
		return this.getController().createChangedCustomerAddressDataITO();
	}
});