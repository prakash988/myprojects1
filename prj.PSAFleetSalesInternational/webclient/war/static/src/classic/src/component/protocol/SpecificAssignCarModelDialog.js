/**
 * Specific Assign Car Model Dialog
 *
 * @author priyanka.khatawate
 * @since 20-11-2020
 */
Ext.define('PSAFS.component.protocol.SpecificAssignCarModelDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsSpecificAssignCarModelDialog',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.protocol.SpecificAssignCarModelDialogController',
		'PSAFS.component.protocol.SpecificAssignCarModelDialogViewModel',
		'PSAFS.i18n'
	],

	viewModel: { type: 'psafsSpecificAssignCarModelDialogViewModel' },
	controller: 'psafsSpecificAssignCarModelDialogController',

	width: 500,
	height: 200,
	title: PSAFS.i18n.text.customer.contract.dialog.title.ASSIGN_CAR_MODEL,
	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	resetOnShow: true,

	listeners: {
		show: 'onAssignProtocolCarModelDlgShow'
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onAssignCarModel',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCarModelAssignDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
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
				xtype: 'checkbox',
				boxLabel: PSAFS.i18n.text.customer.contract.field.checkbox.label.ONLY_OPEN_CAR_MODELS,
				checked: true,
				bind: {
					value: '{onlyOpenCarModels}'
				},
				listeners: {
					change: 'onOnlyOpenCarModelCheckBoxChange'
				}
			},
			{
				xtype: 'checkbox',
				boxLabel: PSAFS.i18n.text.customer.contract.field.label.ONLY_SIGNIFICANT_CAR_MODELS,
				checked: true,
				bind: {
					value: '{onlySignificantCarModels}'
				},
				listeners: {
					change: 'onOnlySignificantCarModelCheckBoxChange'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				emptyText: PSAFS.i18n.text.customer.contract.dialog.text.ASSIGN_MODEL_EMPTY_TEXT,
				editable: true,
				hideTrigger: true,
				width: 390,
				minChars: 1,
				allowBlank: false,
				enableKeyEvents: true,
				forceSelection: true,
				queryParam: 'searchPattern',
				bind: {
					store: '{protocolCarModelStore}',
					selection: '{selectedProtocolCarModel}'
				},
			}
		]
	}
});