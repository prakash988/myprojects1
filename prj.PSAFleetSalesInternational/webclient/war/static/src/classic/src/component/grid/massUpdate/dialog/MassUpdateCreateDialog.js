/**
 * Mass Update Create Dialog
 *
 * @author ilja.meleskevic
 * @since 30/04/2024
 */
Ext.define('PSAFS.component.grid.massUpdate.dialog.MassUpdateCreateDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsMassUpdateCreateDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	width: 600,
	height: 300,
	title: PSAFS.i18n.text.component.grid.massUpdate.dialog.MassUpdateCreateDialog.TITLE,
	closable: true,
	constrain: true,
	modal: true,
	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	resetOnShow: true,

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonCancel({
				handler: function () {
					this.up('bcFormDialogWindow').destroy()
				}
			}),
			PSAFS.component.Button.createButtonNext({
				handler: 'onNext',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			}),
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		defaults: {
			margin: '5 0 0 0',
			labelWidth: 140
		},
		items: [
			{
				xtype: 'box',
				bind: {
					html: '{massUpdateDialogText}'
				}
			},
			{
				xtype: 'box',
				style: 'border-top: 1px solid lightgrey;',
				margin: '10 0 10 0'
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.component.grid.massUpdate.dialog.MassUpdateCreateDialog.FIELDLABEL,
				allowBlank: false,
				queryMode: 'local',
				queryCaching: true,
				bind: {
					store: '{protocolMassModificationStore}',
					selection: '{selectedMassUpdateActionType}'
				},
				labelWidth: 300,
			}
		]
	}
});