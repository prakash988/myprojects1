/**
 * Protocol State Modification Dialog
 *
 * @author bretislav.kindl
 * @since 18-02-2022
 */
Ext.define('PSAFS.view.protocol.condition.detail.dialog.stateDialog.BaseConditionStateModificationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsBaseConditionStateModificationDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.protocol.condition.detail.dialog.stateDialog.BaseConditionStateModificationDialogController',
		'PSAFS.view.protocol.condition.detail.dialog.stateDialog.BaseConditionStateModificationDialogViewModel'
	],


	title: PSAFS.i18n.text.protocol.condition.detail.dialog.stateDialog.BaseConditionStateModificationDialog.TITLE,

	modal: true,
	width: 500,

	viewModel: { type: 'psafsBaseConditionStateModificationDialogViewModel' },
	controller: 'psafsBaseConditionStateModificationDialogController',

	form: {
		bindToRecord: 'stateRecord',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onStateModificationDialogOk',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function (btn) {
					btn.up('psafsBaseConditionStateModificationDialog').destroy();
				},
				modeBehavior: null
			})
		],
		defaults: {
			labelWidth: 130
		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.view.protocol.condition.detail.ProtocolBaseConditionDetailTab.label.STATE,
				allowBlank: false,
				dataType: 'BCnProtocolBaseConditionState',
				name: 'protocolBaseConditionState',
				defaultBindProperty: 'selection',
				forceSelection: true,
				queryCaching: false,
				bind: {
					store: '{stateStore}'
				}
			}
		]
	}
});