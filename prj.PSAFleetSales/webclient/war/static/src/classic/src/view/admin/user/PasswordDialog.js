/**
 * Password dialog
 *
 * @author adam.dressler
 * @since 15.12.2017
 */
Ext.define('PSAFS.view.admin.user.PasswordDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsPasswordDialog',

	requires: [
		'BC.component.form.PasswordCreateField',
		'BC.component.form.TextField',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.admin.dialog.title.CHANGEPASSWORD,
	useDefaultPadding: false,

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: true,
		useDefaultPadding: false,

		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onSavePassword',
				formBind: true,
				bind: {
					disabled: '{validLoginData}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onCancelPassword'
			})
		],


		items: [
			{
				xtype: 'bcPasswordCreateField',
				passwordField: {
					bindOn: 'both',
					name: 'password',
					fieldLabel: PSAFS.i18n.text.admin.field.label.PASSWORD,
					bind: {
						value: '{name}',
						fieldLabel: '{loginFieldLabel}'
					},
				},
				passwordConfirmationField: {
					bindOn: 'both',
					fieldLabel: PSAFS.i18n.text.admin.field.label.PASSWORDCONFIRM,
					name: 'pass-cfrm',
					hideEmptyLabel: true,
					bind: {
						value: '{password}'
					},
				}
			}
			]
	}
});