/**
 * Login view
 *
 * @author Sreeraj Rajappan
 * @since 15-11-2018
 */
Ext.define('SDSC.view.login.Login', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscLogin',

	requires: [
		'BC.Button',
		'BC.field.ComboBox',
		'BC.form.FormPanel',
		'SDSC.i18n',
		'SDSC.modelGen.session.UserLoginPossibilityOTOModel',
		'SDSC.view.login.LoginController',
		'SDSC.view.login.LoginViewModel'
	],

	viewModel: { type: 'sdscLoginViewModel' },
	controller: /*  */ 'sdscLoginController',

	title: SDSC.i18n.text.KEY35,
	autoShow: true,

	listeners: {
		afterrender: 'onAfterRender',
		show: 'onShow'
	},

	items: {
		xtype: 'bcFormPanel',
		reference: 'form',
		width: 500,
		items: [
			{
				xtype: 'bcComboBox',
				allowBlank: false,
				editable: false,
				forceSelection: true,
				queryMode: 'local',
				valueField: null,
				textField: SDSC.modelGen.session.UserLoginPossibilityOTOModel.metadata.text.name,
				bind: {
					store: '{loginPossibilitiesStore}',
					selection: {
						bindTo: '{currentUserRole}',
						lazy: false
					},
					readOnly: '{comboReadOnly}'
				}
			}, {
				xtype: 'component',
				margin: '20 0 0 0',
				cls: 'disclaimer',
				html: SDSC.i18n.text.WICHTIGER_HINWEIS_
			},
			{
				xtype: 'component',
				margin: '10 0 0 0',
				cls: 'disclaimer',
				html: SDSC.i18n.text.DISCLAIMER
			}, {
				xtype: 'component',
				margin: '5 0 0 0',
				cls: 'disclaimer',
				html: SDSC.i18n.text.ANTITRUST_NOTICE
			}
		],
		buttons: [
			BC.Button.createButtonOk({
				text: SDSC.i18n.text.ZUSTIMMEN_UND_WEITER,
				ui: 'action round',
				handler: 'onLoginClick',
				formBind: true,
				disabled: true,
				margin: '0 10 0 0',
				bind: {
					disabled: '{!currentUserRole}'
				}
			}),
			BC.Button.createButtonCancel({
				ui: 'action round grey',
				handler: function (button) {
					button.up('bcDialogWindow').destroy();
				}
			})

		]
	}
});
