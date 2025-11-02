/**
 * UserDialog
 *
 * @author Sreeraj Rajappan
 * @since 20-12-2017
 */
Ext.define('PSAFS.view.common.user.CustomerUserDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerUserDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerUserDetailOTOModel',
		'PSAFS.view.common.user.UserDialogController',
		'PSAFS.view.common.user.UserDialogViewModel'
	],

	viewModel: { type: 'psafsUserDialogViewModel' },
	controller: 'psafsUserDialogController',

	width: 560,
	closable: false,
	constrain: true,
	modal: true,

	title: PSAFS.i18n.text.contact.dialog.title.CONTACTCREATION,

	modeHolder: true,
	autoForceMode: true,
	bind: {
		mode: '{dialogMode}'
	},

	validateOnShow: true,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'dialogRecord',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		buttons: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onUserDialogItemDelete',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				bind: {
					modeBehavior: '{deleteBtnModeBehavior}'
				}
			}),
			{
				xtype: 'button',
				highlight: true,
				iconCls: 'fa fa-envelope',
				handler: 'onUserPasswordSend',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				text: PSAFS.i18n.text.customer.user.btn.label.SENDPASSWORD,
				bind: {
					modeBehavior: '{passwordBtnModeBehavior}'
				}
			},
			PSAFS.component.Button.createButtonEdit({
				handler: 'onUserDialogEdit',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{editBtnModeBehavior}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onUserDialogSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onUserDialogCancel',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onUserDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],

		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		defaults: {
			xtype: 'fieldset',
			layout: {
				type: 'vbox',
				align: 'stretch'
			}
		},

		items: [
			{
				xtype: 'box',
				bind: {
					html: '{infoForNewCustomerUser}'
				}
			},
			{
				defaults: {
					xtype: 'bcTextField',
					margin: '5 0 2 0',
					labelWidth: 85,
					height: 20,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				},
				items: [
					{
						fieldLabel: PSAFS.i18n.text.common.field.label.JOB,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.jobName
					},
					{
						xtype: 'bcKeyValueCombo',
						editable: true,
						hideTrigger: true,
						forceSelection: true,
						queryParam: 'query',
						minChars: 3,
						fieldLabel: PSAFS.i18n.text.common.field.label.SALUTATION,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.salutation,
						bind: {
							store: '{salutationListStore}'
						}
					},
					{
						fieldLabel: PSAFS.i18n.text.common.field.label.FIRSTNAME,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.firstName,
						bindOn: 'both'
					},
					{
						fieldLabel: PSAFS.i18n.text.common.field.label.LASTNAME,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.lastName,
						bindOn: 'both'
					},
					{
						xtype: 'fieldcontainer',
						fieldLabel: PSAFS.i18n.text.common.field.label.STREETANDNUMBER,
						layout: 'hbox',
						height: 27,
						margin: '3 0 0 0',
						defaults: {
							xtype: 'bcTextField',
							labelWidth: 85,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
						},
						items: [
							{
								width: 265,
								metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.street
							},
							{
								width: 156,
								margin: '2 0 2 3',
								metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.streetNumber
							}
						]
					},
					{
						fieldLabel: PSAFS.i18n.text.common.field.label.CITY,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.city,
						bindOn: 'both',
						margin: '2 0 2 0'
					},
					{
						fieldLabel: PSAFS.i18n.text.common.field.label.ZIP,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.zip,
						bindOn: 'both'
					},
					{
						fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
						vtype: 'email',
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.email,
						bindOn: 'both'
					},
					{
						fieldLabel: PSAFS.i18n.text.common.field.label.BUSINESSPHONE,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.businessPhone
					},
					{
						fieldLabel: PSAFS.i18n.text.common.field.label.FAX,
						allowBlank: false,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.fax,
						bindOn: 'both'
					},
					{
						xtype: 'bcCheckBox',
						fieldLabel: PSAFS.i18n.text.admin.user.field.label.ISACTIVE,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.isActive
					}
				]
			},
			{
				margin: '5 0 2 0',
				defaults: {
					xtype: 'bcDisplayField',
					margin: '5 0 0 0',
					labelWidth: 140,
					sidePadding: 0,
					height: 20,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
				},
				items: [
					{
						fieldLabel: PSAFS.i18n.text.customer.user.field.label.PASSWORDSENTAT,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.passwordSentAt
					},
					{
						fieldLabel: PSAFS.i18n.text.customer.user.field.label.FIRSTLOGINDATE,
						metadata: PSAFS.modelGen.customer.CustomerUserDetailOTOModel.metadata.firstLoginDate
					}
				]
			}
		]
	}
});