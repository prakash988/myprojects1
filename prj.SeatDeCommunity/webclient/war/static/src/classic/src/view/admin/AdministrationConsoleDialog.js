/**
 * Administration console dialog
 *
 * @author simon.kohout
 * @since 22.05.2017
 */
Ext.define('SDSC.view.admin.AdministrationConsoleDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdscAdministrationConsoleDialog',

	requires: [
		'BC.component.Button',
		'SDSC.component.admin.AdministrationConsoleActionContainer',
		'SDSC.i18n',
		'SDSC.view.admin.AdministrationConsoleController',
		'SDSC.view.admin.AdministrationConsoleViewModel'
	],

	controller: 'sdscAdministrationConsoleController',
	viewModel: { type: 'sdscAdministrationConsoleViewModel' },

	modal: true,
	closable: true,
	closeAction: 'hide',
	width: 250,
	minHeight: 200,
	title: SDSC.i18n.text.KEY79,

	form: {
		bindToRecord: 'administrationConsoleRecord',
		buttons: [
			BC.component.Button.createButtonOk({
				handler: 'onAdministrationConsoleDialogPerform',
				bind: {
					behavior: '{administrationConsoleActionsPerformBehavior}'
				}
			})],

		items: [
			{
				xtype: 'sdscAdministrationConsoleActionContainer',
				bind: {
					administrationConsoleActionList: '{administrationConsoleRecord.actionList}'
				}
			}
		]
	},


	listeners: {
		show: 'onAdministrationConsoleDialogShow'
	}
});
