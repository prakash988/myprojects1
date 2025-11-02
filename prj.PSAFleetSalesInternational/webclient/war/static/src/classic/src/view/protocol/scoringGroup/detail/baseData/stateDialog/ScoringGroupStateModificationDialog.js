/**
 * State Modification Dialog view
 *
 * @author ilja.meleskevic
 * @since 20/09/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.baseData.stateDialog.ScoringGroupStateModificationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsScoringGroupStateModificationDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.protocol.scoringGroup.detail.baseData.stateDialog.ScoringGroupStateModificationDialogController',
		'PSAFS.view.protocol.scoringGroup.detail.baseData.stateDialog.ScoringGroupStateModificationDialogViewModel'
	],


	title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.stateDialog.ScoringGroupStateModificationDialog.TITLE,

	modal: true,
	width: 500,

	viewModel: { type: 'psafsScoringGroupStateModificationDialogViewModel' },
	controller: 'psafsScoringGroupStateModificationDialogController',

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
					btn.up('psafsScoringGroupStateModificationDialog').destroy();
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
				fieldLabel: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.stateDialog.ScoringGroupStateModificationDialog.label.STATE,
				allowBlank: false,
				dataType: 'BCnScoringGroupState',
				name: 'scoringGroupState',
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