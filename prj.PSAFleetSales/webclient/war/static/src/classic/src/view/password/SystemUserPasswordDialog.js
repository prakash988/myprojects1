/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 24.11.2017
 */
Ext.define('PSAFS.view.password.SystemUserPasswordDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsSystemUserPasswordDialog',

	requires: [
		'BC.component.form.PasswordCreateField',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.password.SystemUserPasswordDialogController'
	],

	useDefaultPadding: true,
	modal: true,

	title: PSAFS.i18n.text.system.dialog.title.CHANGEPASSWORD,
	controller: 'psafsSystemUserPasswordDialogController',

	width: 350,

	defaultContext: 'mandant',

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: true,

		bbar: [
			'->',
			PSAFS.component.Button.createButtonSave({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				formBind: true,
				handler: 'onSaveButtonClick'
			}),
			PSAFS.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onCancelButtonClick'
			})
		],

		flex: 1,
		items: [
			{
				xtype: 'bcTextField',
				allowBlank: false,
				inputType: 'password',
				labelWidth: 160,
				fieldLabel: PSAFS.i18n.text.system.field.label.OLDPASSWORD,
				name: 'originalPassword'
			},
			{
				xtype: 'bcPasswordCreateField',
				passwordField: {
					fieldLabel: PSAFS.i18n.text.system.field.label.NEWPASSWORD,
					name: 'newPassword',
					labelWidth: 160
				},
				passwordConfirmationField: {
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.system.field.label.NEWPASSWORDCONFIRMATION,
					name: 'pass-cfrm',
					labelWidth: 160
				}
			}
		]
	}
});