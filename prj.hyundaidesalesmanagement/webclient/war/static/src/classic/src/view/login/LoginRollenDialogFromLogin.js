/**
 * HDSM implementation of Rollenauswahl dialog opened from LoginDialog (does not have separate controller and viewmodel)
 *
 * @author juraj.mosko
 * @since 11.02.2019
 */
Ext.define('HDSM.view.login.LoginRollenDialogFromLogin', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.hdsmLoginRollenDialogFromLogin',

	requires: [
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'BC.component.form.ComboBox',
		'HDSM.i18n'
	],

	cls: 'white-background-hyundai',
	ui: 'dialog-window-ui',

	useDefaultPadding: true,

	width: 300,

	title: HDSM.i18n.text.ROLLE_AUSWAHLEN,
	closable: false,
	autoShow: true,

	defaultContext: 'none',

	layout: { type: 'hbox', align: 'middle' },

	listeners: {
		beforerender: 'onBeforeRender'
	},

	items: [
		{
			xtype: 'container',
			flex: 1,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			padding: '10 10 0 10',
			items: [
				{
					xtype: 'bcComboBox',
					flex: 1,
					name: 'benutzerRolle',
					displayField: 'rolle',
					defaultBindProperty: 'selection',
					queryMode: 'local',
					bind: {
						store: '{rollenStore}',
						selection: '{benutzerRolleSelection}'
					},
					listeners: {
						render: combo => {
							const ctrl = combo.lookupController();
							ctrl.setRollenComboDefaultValue(combo);

							combo.getPicker().addCls('neutralComboCls').addCls('white-background-hyundai');
							combo.focus(true);
						},
						specialkey: 'onSpecialKeyRollen'
					},
					required: true,
					forceSelection: false,
					editable: false,
					reference: 'benutzerRolle'
				}
			]
		}
	],

	bbar: ['->', {
		xtype: 'button',
		width: 90,
		text: "OK",
		disabled: true,
		bind: {
			disabled: '{!benutzerRolleSelection}'
		},
		handler: 'onRolleSelection'
	}]
});
