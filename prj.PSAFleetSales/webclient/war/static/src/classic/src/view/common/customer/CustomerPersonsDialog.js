/**
 * CustomerPersonsDialog
 *
 * @author Sreeraj Rajappan
 * @since 21-02-2018
 */
Ext.define('PSAFS.view.common.customer.CustomerPersonsDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerPersonsDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.common.customer.CustomerPersonsDialogController',
		'PSAFS.view.common.customer.CustomerPersonsDialogViewModel'
	],

	viewModel: { type: 'psafsCustomerPersonsDialogViewModel' },
	controller: 'psafsCustomerPersonsDialogController',

	width: 420,
	height: 150,
	modal: true,
	validateOnShow: true,
	modeHolder: true,
	resetOnShow: false,
	bind: {
		mode: '{customerPersonsDialogMode}'
	},

	title: PSAFS.i18n.text.customer.selection.btn.label.ADDCUSTOMERPERSONINDIVIDUALLY,

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonSave({
				handler: 'onSaveDialog',
				text: PSAFS.i18n.text.customer.selection.btn.label.TAKEOVER,
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCloseDialog'
			})
		],
		items: [{
			xtype: 'bcKeyValueCombo',
			width: '100%',
			editable: true,
			hideTrigger: true,
			minChars: 3,
			labelStyle: 'text-align: left; padding-top: 2px !important;',
			queryParam: 'query',
			forceSelection: true,
			allowBlank: false,
			bind: {
				store: '{customerPersonComboStore}',
				selection: '{selectedCustomerPerson}'
			}
		}]
	}
});