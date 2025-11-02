/**
 * Administration console dialog
 *
 * @author priyanka.khatawate
 * @since 05.06.2019
 */
Ext.define('SDSC.view.admin.AdministrationConsoleDialog', {
    extend: 'BC.component.DialogWindow',
    alias: 'widget.sdscAdministrationConsoleDialog',

    requires: [
		'BC.Button',
		'BC.form.FormPanel',
		'SDSC.i18n',
		'SDSC.view.admin.AdministrationConsoleActionContainer',
		'SDSC.view.admin.AdministrationConsoleController',
		'SDSC.view.admin.AdministrationConsoleViewModel'
	],

    controller: 'sdscAdministrationConsoleController',
    viewModel: {type: 'sdscAdministrationConsoleViewModel'},

    modal: true,
    closable: true,
    closeAction: 'hide',
    width: 400,
    minHeight: 300,

    title: SDSC.i18n.text.KEY79,
    buttons: [
        BC.Button.createButtonOk({
            handler: 'onAdministrationConsoleDialogPerform',
            ui: 'action round',
            bind: {
                behavior: '{administrationConsoleActionsPerformBehavior}'
            }
        })],

    items: [{
        xtype:'bcFormPanel',
        bindToRecord: 'administrationConsoleRecord',
        items:[
            {
                xtype: 'sdscAdministrationConsoleActionContainer',
                bind: {
                    administrationConsoleActionList: '{administrationConsoleRecord.actionList}'
                }
            }
        ]
    }],


    listeners: {
        show: 'onAdministrationConsoleDialogShow'
    }
});
