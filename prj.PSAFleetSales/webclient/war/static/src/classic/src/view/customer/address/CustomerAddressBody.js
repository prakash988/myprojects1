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
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerAddressDataOTOModel',
		'PSAFS.view.common.component.EmailSupportTypeCombo',
		'PSAFS.view.customer.address.CustomerAddressBodyController',
		'PSAFS.view.customer.address.CustomerAddressBodyViewModel'
	],

	controller: 'psafsCustomerAddressBodyController',
	viewModel: {
		type: 'psafsCustomerAddressBodyViewModel'
	},

	width: 440,
	bindToRecord: 'customerAddressData', // 'customerAddressData' should always provide in its parent viewModel.
	markEditableFields: true,
	layout: {
		type: 'hbox'
	},

	bind: {
		fieldDescriptorList: '{fieldDescriptorList}'
	},

	items: [
		{
			xtype: 'fieldset',
			width: 450,
			minHeight: 360,
			title: '<strong>' + PSAFS.i18n.text.customer.title.ADDRESSDATA + '</strong>',
			margin: '0',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				labelWidth: 110,
				margin: '3 0 0 0',
				bindOn: 'both',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			items: [
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.businessCustomerNumber,
					renderer: 'onBusinessCustomerNumberRender'
				},
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERNATIONALIDENT,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerNationalIdent,
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERTYPE,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerType,
					queryMode: 'local',
					bind: {
						store: '{customerTypeStore}',
						modeBehavior: '{customerTypeModeBehavior}'
					}
				},
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerName
				},
				{
					xtype: 'container',
					layout: 'hbox',
					margin: '0',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
					defaults: {
						margin: '3 0 0 0',
						bindOn: 'both',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					},
					items: [
						{
							xtype: 'box',
							width: 115,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
							html: PSAFS.i18n.text.common.field.label.STREETANDNUMBER + '<span style="color: #ff0000; padding-left: 2px;">*</span>'
						},
						{
							xtype: 'bcTextField',
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.street,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							allowBlank: false,
							flex: 1,
							// listeners: {
							// 	blur: 'reloadMap'
							// }
						},
						{
							xtype: 'bcTextField',
							margin: '3 0 0 3',
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.streetNumber,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							allowBlank: false,
							width: 80,
							// listeners: {
							// 	blur: 'reloadMap'
							// }
						}
					]
				},
				{
					xtype: 'container',
					layout: 'hbox',
					margin: '0',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
					defaults: {
						margin: '3 0 0 0',
						bindOn: 'both',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
					},
					items: [
						{
							xtype: 'box',
							width: 115,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
							html: PSAFS.i18n.text.common.field.label.CITYANDZIP + '<span style="color: #ff0000; padding-left: 2px;">*</span>'
						},
						{
							xtype: 'bcTextField',
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.zip,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							allowBlank: false,
							maskRe: /[0-9.]/,
							width: 80
						},
						{
							xtype: 'bcTextField',
							margin: '3 0 0 3',
							metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.city,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							allowBlank: false,
							flex: 1,
							// listeners: {
							// 	blur: 'reloadMap'
							// }
						}
					]
				},
				{
					xtype: 'bcKeyValueCombo',
					fieldLabel: PSAFS.i18n.text.customer.field.label.CUSTOMERORIGIN,
					editable: false,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					bind: {
						store: '{customerOriginGroupStore}',
						modeBehavior: '{customerOriginGroupModeBehavior}',
						selection: '{selectedCustomerGroup}'
					},
					allowBlank: false,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerOriginGroup,
					listeners: {
						change: 'onCustomerGroupChange'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					margin: '3 0 0 115',
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.customerOrigin,
					bind: {
						store: '{customerOriginListStore}',
						modeBehavior: '{customerOriginListModeBehavior}',
						selection: '{selectedCustomerOrigin}'
					},
					allowBlank: false,
					editable: false
				},
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.phone,
					allowBlank: false,
					bind: {
						modeBehavior: '{customerPhoneModeBehavior}'
					}
				},
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.common.field.label.FAX,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.fax,
					bind: {
						modeBehavior: '{customerFaxModeBehavior}'
					}
				},
				{
					xtype: 'bcTextField',
					hidden: true,
					vtype: 'url',
					reference: 'wwwTextField',
					fieldLabel: PSAFS.i18n.text.common.field.label.WWW,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.www,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
				},
				{
					xtype: 'bcDisplayField',
					hidden: true,
					fieldLabel: PSAFS.i18n.text.common.field.label.WWW,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.www,
					renderer: 'urlRenderer',
					cls: 'display-field-bottom-border',
					height: 24,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
				},
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.email,
					vtype: 'email',
					bind: {
						modeBehavior: '{customerEmailModeBehavior}'
					}
				},
				{
					xtype: 'bcLocalizedEnumCombo',
					enumName: PSAFS.EnumMetadata.common.NoEmailReason.systemName,
					fieldLabel: PSAFS.i18n.text.common.field.label.NOEMAILREASON,
					forceSelection: true,
					editable: false,
					allowBlank: false,
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.noEmailReason,
					bind: {
						modeBehavior: '{noEmailReasonModeBehavior}'
					}
				},
				{
					xtype: 'psafsEmailSupportTypeCombo',
					fieldLabel: PSAFS.i18n.text.common.field.label.EMAILSUPPORTTYPE,
					forceSelection: true,
					editable: false,
					allowBlank: false,
					queryMode: 'local',
					metadata: PSAFS.modelGen.customer.CustomerAddressDataOTOModel.metadata.emailSupportType,
					bind: {
						store: '{emailSupportTypeStore}',
						modeBehavior: '{emailSupportTypeModeBehavior}'
					}
				}
			]
		},
		// {
		// 	xtype: 'container',
		// 	layout: 'fit',
		// 	width: 552,
		// 	height: 300,
		// 	cls: 'mapContainerWithBorder',
		// 	referenceHolder: true,
		// 	reference: 'mapHolder'
		// }
	],

	getAddressDataITO: function () {
		return this.getController().createChangedCustomerAddressDataITO();
	}
});
