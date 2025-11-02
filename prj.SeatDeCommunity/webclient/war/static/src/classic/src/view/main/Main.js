/**
 * This class is the main view for the application. It is specified in app.js as the "mainView"
 * property. That setting automatically applies the "viewport" plugin causing this view to become
 * the body element (i.e., the viewport).
 *
 * @author jan.milota
 * @since 22.11.2016
 */
Ext.define('SDSC.view.main.Main', {
	extend: 'Ext.container.Container',
	alias: 'widget.sdrmMain',

	requires: [
		'Ext.layout.container.VBox',
		'Ext.plugin.Viewport',
		'SDSC.component.main.MainHeaderContainer',
		'SDSC.component.main.MainTabPanel',
		'SDSC.component.main.MainToolbar',
		'SDSC.i18n',
		'SDSC.view.main.MainController',
		'SDSC.view.main.MainViewModel'
	],

	uses: [
		'BC.component.Button',
		'BC.component.FormDialogWindow',
		'BC.component.form.DateField',
		'BC.component.form.KeyValueCombo',
		'BC.utils.DateUtils',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'SDSC.view.admin.AdministrationConsoleDialog'
	],

	plugins: ['viewport'],

	controller: 'sdscMainController',
	viewModel: { type: 'sdscMainViewModel' },

	style: 'background-color: #fff;',

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	_profitTaxationAdminDialog: null,

	lazyItems: [
		{
			xtype: 'sdscAdministrationConsoleDialog',
			lazyConfigName: 'adminConsole'
		},
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'dailyReportFilterDialog',
			title: SDSC.i18n.text.KEY97,
			resetOnShow: true,
			closeAction: 'hide',
			modal: true,
			layout: 'fit',
			width: 350,
			height: 200,

			listeners: {
				afterrender: function (dialog) {
					var endDateField = dialog.getForm().down('[name=endDate]'),
						startDateField = dialog.getForm().down('[name=startDate]');

					BC.utils.DateUtils.createDateFieldValidationDependency(startDateField, endDateField);
				}
			},

			form: {
				buttons: [
					'->',
					BC.component.Button.createButtonReport({
						handler: 'onGenerateDailyReport',
						formBind: true
					}),
					BC.component.Button.createButtonCancel({
						handler: function () {
							this.up('bcFormDialogWindow').hide();
						}
					})
				],
				defaults: {
					xtype: 'bcDateField',
					labelWidth: 120,
					allowBlank: false
				},
				items: [
					{
						fieldLabel: SDSC.i18n.text.KEY95,
						name: 'startDate'
					},
					{
						fieldLabel: SDSC.i18n.text.KEY101,
						name: 'endDate'
					}
				]
			}
		}
	],

	getProfitTaxationAdminDialog: function () {

		var me = this;

		if (me._profitTaxationAdminDialog && !me._profitTaxationAdminDialog.destroyed) {
			return me._profitTaxationAdminDialog;
		}

		me._profitTaxationAdminDialog = me.add({
			xtype: 'bcFormDialogWindow',
			closeAction: 'destroy',
			modal: true,
			layout: 'fit',
			title: SDSC.i18n.text.KEY222,
			form: {
				buttons: [
					'->',
					BC.component.Button.createButtonReport({
						handler: 'onGenerateProfitTaxationAdminReport',
						formBind: true
					}),
					BC.component.Button.createButtonCancel({
						handler: function () {
							this.up('bcFormDialogWindow').close();
						}
					})
				],
				items: [
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: SDSC.i18n.text.KEY149,
						name: 'salesman',
						editable: true,
						labelWidth: 80,
						width: 500,
						forceSelection: true,
						hideTrigger: true,
						allowBlank: false,
						minChars: 3,
						queryParam: 'likeString',
						bind: {
							store: '{salesmanComboStore}'
						}
					}
				]
			}

		});


		return me._profitTaxationAdminDialog;
	},


	items: [
		{ xtype: 'sdscMainHeaderContainer' },
		{ xtype: 'sdscMainToolbar' },
		SDSC.component.main.MainTabPanel
		// { xtype: 'sdscMarquee' }
	],

	bind: {
		keyMap: '{keyMap}'
	},
	listeners: {
		render: 'onRender'
	}
});
