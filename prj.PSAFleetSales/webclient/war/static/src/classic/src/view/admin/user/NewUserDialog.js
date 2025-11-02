/**
 * New user dialog
 *
 * @author adam.dressler
 * @since 19.12.2017
 */
Ext.define('PSAFS.view.admin.user.NewUserDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsNewUserDialog',

	requires: [
		'BC.component.form.PasswordCreateField',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.NewUserITOModel'
	],

	useDefaultPadding: false,

	title: PSAFS.i18n.text.admin.user.title.CREATEUSER,

	form: {
		xtype: 'bcFormPanel',
		// useDefaultPadding: false,
		bindToRecord: 'newUserRecord',
		markEditableFields: true,
		trackResetOnLoad: true,
		defaults: {
			labelWidth: 110
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onSaveNewUser',
				formBind: true,
				bind: {
					disabled: '{validLoginData}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onCancelNewUser'
			})
		],

		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.FIRSTNAME,
				metadata: PSAFS.modelGen.admin.NewUserITOModel.metadata.firstName
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.LASTNAME,
				metadata: PSAFS.modelGen.admin.NewUserITOModel.metadata.lastName
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.admin.user.field.label.LOGINNAME,
				metadata: PSAFS.modelGen.admin.NewUserITOModel.metadata.loginName
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
				metadata: PSAFS.modelGen.admin.NewUserITOModel.metadata.email,
				vtype: 'email'
			},
			{
				xtype: 'bcPasswordCreateField',
				passwordField: {
					fieldLabel: PSAFS.i18n.text.admin.field.label.PASSWORD,
					metadata: PSAFS.modelGen.admin.NewUserITOModel.metadata.password,
					labelWidth: 110
				},
				passwordConfirmationField: {
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.admin.field.label.PASSWORDCONFIRM,
					name: 'confirm',
					labelWidth: 110
				}
			}
		]
	}
});