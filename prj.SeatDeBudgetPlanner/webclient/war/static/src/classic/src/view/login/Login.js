/**
 * Login
 *
 * @author vivek.gn
 * @since 7/29/2019
 */
Ext.define("SDBP.view.login.Login", {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdbpLogin',

	requires: [
		'BC.component.Button',
		'BC.component.form.ComboBox',
		'BC.component.form.FormPanel',
		'BC.component.form.LocalizedEnumCombo',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.view.login.LoginController',
		'SDBP.view.login.LoginViewModel'
	],

	viewModel: { type: 'sdbpLoginViewModel' },
	controller: /*  */ 'sdbpLoginController',

	title: SDBP.i18n.text.ROLLENAUSWAHL,

	padding: 0,

	autoShow: true,

	listeners: {
		afterrender: 'onAfterRender',
		show: 'onShow'
	},

	items: {
		xtype: 'bcFormPanel',
		reference: 'form',
		width: 450,
		items: [
			{
				xtype: 'container',
				layout: 'hbox',
				items: [
					{
						xtype: 'bcLocalizedEnumCombo',
						allowBlank: false,
						editable: false,
						forceSelection: true,
						queryMode: 'local',
						flex: 2,
						bind: {
							store: '{loginPossibilitiesStore}',
							value: {
								bindTo: '{currentUserRole}',
								lazy: false
							},
							readOnly: '{comboReadOnly}'
						},
					}, {
						xtype: 'bcLocalizedEnumCombo',
						allowBlank: false,
						editable: false,
						forceSelection: true,
						queryMode: 'local',
						flex: 1,
						//width: '100%',
						bind: {
							store: '{languageStore}',
							value: {
								bindTo: '{currentLanguage}',
								lazy: false
							}
						},
					}
				]
			}, {
				xtype: 'box',
				style: 'font-size: 11px; line-height: 15px;',
				margin: '10 0',
				//html: SDBP.i18n.text.login.DISCLAIMER
				bind: {
					html: '{disclaimer}'
				}
			}],
		buttons: [
			BC.component.Button.createButtonOk({
				formBind: true,
				text: SDBP.i18n.text.ZUSTIMMEN_UND_WEITER,
				listeners: {
					click: 'onLoginClick'
				}
			}),
			'->',
			BC.component.Button.createButtonCancel({
				//margin: '0 6 0 0',
				style: 'margin-right: 6px !important',
				listeners: {
					click: 'onClose'
				}
			}),
			{
				xtype: 'box',
				width: 2
			}
		]
	}

});
