/**
 * CustomerPersonOtherPersonalDataSubTab
 *
 * @author Sreeraj Rajappan
 * @since 30-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonOtherPersonalDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerPersonOtherPersonalDataSubTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.RadioGroup', //required here. Component inserted to the view dynamically
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.EnumMetadata',
		'PSAFS.component.form.datefield.SmartDateField',
		'PSAFS.i18n',
		'PSAFS.view.common.component.EmailSupportTypeCombo',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel',
		'PSAFS.view.common.partner.CustomerPersonOtherPersonalDataSubTabController',
		'PSAFS.view.common.partner.CustomerPersonOtherPersonalDataSubTabViewModel'
	],

	viewModel: { type: 'psafsCustomerPersonOtherPersonalDataSubTabViewModel' },
	controller: 'psafsCustomerPersonOtherPersonalDataSubTabController',

	title: PSAFS.i18n.text.customer.title.GENERAL,

	layout: 'fit',

	modeHolder: true,
	bind: {
		mode: '{dialogMode}'
	},

	padding: 10,
	listeners: {
		activate: 'onSubTabActivate'
	},

	items: [
		{
			xtype: 'container',
			//padding: '10 0 10 0',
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
					defaults: {
						xtype: 'container',
						layout: 'vbox',
						defaults: {
							xtype: 'bcTextField',
							minWidth: 400,
							margin: '3 0 0 0',
							labelWidth: 110,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
						}
					},
					items: [
						{
							minWidth: 400,
							items: [
								{
									xtype: 'bcCheckBox',
									fieldLabel: PSAFS.i18n.text.customer.field.label.ACTIVE,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.isActive,
									bind: {
										modeBehavior: '{isActiveModeBehavior}'
									},
									listeners: {
										change: 'onIsActiveChange'
									}
								},
								{
									xtype: 'bcCheckBox',
									fieldLabel: PSAFS.i18n.text.customer.field.label.MAIN,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.isMain,
									bind: {
										modeBehavior: '{isMainModeBehavior}'
									}
								},
								{
									xtype: 'bcCheckBox',
									fieldLabel: PSAFS.i18n.text.customer.field.label.DRIVER,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.isDriver
								},
								{
									xtype: 'psafsSmartDateField',
									fieldLabel: PSAFS.i18n.text.common.field.label.BIRTHDAY,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.birthday
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.BUSINESSPHONE,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.businessPhone
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.PRIVATEPHONE,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.privatePhone
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.MOBILE,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.mobile
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.FAX,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.fax
								},
								{
									fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
									allowBlank: true,
									vtype: 'email',
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.email,
									listeners: {
										change: 'onEmailChange'
									}
								},
								{
									xtype: 'bcLocalizedEnumCombo',
									enumName: PSAFS.EnumMetadata.common.NoEmailReason.systemName,
									fieldLabel: PSAFS.i18n.text.common.field.label.NOEMAILREASON,
									forceSelection: true,
									editable: false,
									allowBlank: false,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.noEmailReason,
									reference: 'noEmailReasonCmp',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
									bind: {
										modeBehavior: '{noEmailReasonModeBehavior}'
									}
								},
								{
									xtype: 'psafsEmailSupportTypeCombo',
									fieldLabel: PSAFS.i18n.text.common.field.label.EMAILSUPPORTTYPE,
									reference: 'emailSupportTypeCmp',
									forceSelection: true,
									editable: false,
									allowBlank: false,
									disabled: true,
									queryMode: 'local',
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.emailSupportType,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
									bind: {
										store: '{emailSupportTypeStore}',
										modeBehavior: '{emailSupportTypeModeBehavior}'
									},
									listeners: {
										show: function(){
											this.getStore().setData(this.lookupViewModel().get('wizardData.customerAddress.availableEmailSupportTypeList'))
										}
									}
								}
							]
						},
						{
							margin: '0 0 0 15',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							flex: 1,
							items: [
								{
									xtype: 'bcTextArea',
									fieldLabel: PSAFS.i18n.text.common.field.label.COMMENT,
									metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.comment,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
									labelStyle: 'vertical-align: top;',
									height: 250
								}
							]
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					margin: '10 0 5 0',
					items: [
						{
							xtype: 'box',
							html: PSAFS.i18n.text.customer.person.field.label.GIVENCONSENT,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
							bind: {
								modeBehavior: '{consentTitleModeBehavior}'
							}
						},
						{
							xtype: 'container',
							reference: 'consentRadioGroupContainer'
						},
						{
							xtype: 'box',
							height: 50,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
							html: Ext.String.format('<p style="padding-right:5px;">{0}</p>', PSAFS.i18n.text.customer.person.msg.UNKNOWNCONSENT),
							bind: {
								modeBehavior: '{consentMessageModeBehavior}'
							}
						}
					]
				}
			]
		}
	]
});