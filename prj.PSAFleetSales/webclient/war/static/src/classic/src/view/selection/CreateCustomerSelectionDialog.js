/**
 * CreateCustomerSelectionDialog
 *
 * @author Sreeraj Rajappan
 * @since 19-02-2018
 */
Ext.define('PSAFS.view.selection.CreateCustomerSelectionDialog', {
    extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCreateCustomerSelectionDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.TextField',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.selection.CreateCustomerSelectionDialogController',
		'PSAFS.view.selection.CreateCustomerSelectionDialogViewModel'
	],

	viewModel: {type: 'psafsCreateCustomerSelectionDialogViewModel'},
	controller: 'psafsCreateCustomerSelectionDialogController',

	width: 420,
	height: 150,
	modal: true,
	validateOnShow: true,
	modeHolder: true,
	bind: {
    	mode: '{dialogMode}'
	},

	title: PSAFS.i18n.text.customer.selection.dlg.title.SELECTION,
	listeners: {
    	show: 'onDialogShow'
	},

	form: {
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonSave({
				handler: 'onSaveDialog',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCloseDialog'
			})
		],
		items: [{
			xtype: 'bcTextField',
			labelWidth: 120,
			allowBlank: false,
			style: {
				width: '100%'
			},
			fieldLabel: PSAFS.i18n.text.customer.selection.field.label.SELECTIONNAME,
			bindOn: 'both',
			bind: {
				value: '{customerSelectionName}'
			}
		}]
	}
});