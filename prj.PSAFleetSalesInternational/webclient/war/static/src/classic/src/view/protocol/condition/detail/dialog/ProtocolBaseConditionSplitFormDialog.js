/**
 * Protocol Base Condition Split Form Dialog
 *
 * @author bretislav.kindl
 * @since 21.12.2022
 */
Ext.define('PSAFS.view.protocol.condition.detail.dialog.ProtocolBaseConditionSplitFormDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolBaseConditionSplitFormDialog',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.RadioGroup',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.protocol.condition.detail.dialog.ProtocolBaseConditionSplitFormDialog.splitBaseConditionDialog.TITLE,
	closable: false,
	constrain: true,
	modal: true,

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				text: PSAFS.i18n.text.protocol.condition.detail.dialog.ProtocolBaseConditionSplitFormDialog.button.CONTINUE,
				iconCls: 'fa fa-arrow-alt-right',
				handler: 'onSplitBaseConditionDialogOk',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onSplitBaseConditionDialogClose',
				modeBehavior: null
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'box',
				style: {
					color: '#787878'
				},
				html: PSAFS.i18n.text.protocol.condition.detail.dialog.ProtocolBaseConditionSplitFormDialog.splitBaseConditionDialog.TEXT
			},
			{
				xtype: 'bcRadioGroup',
				dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
				defaultBindProperty: null,
				allowBlank: false,
				margin: '8 0',
				columns: 1,
				flex: 1, //width issue fix for IE
				vertical: true,
				anchor: '100%',
				defaults: {
					defaultBindProperty: null,
					height: 30
				},
				bind: {
					value: '{splitBaseCondition}'
				},
				items: [
					{
						boxLabel: PSAFS.i18n.text.protocol.condition.detail.dialog.ProtocolBaseConditionSplitFormDialog.splitBaseConditionDialog.radioGroup.COPY_ALL_CONDITIONS.LABEL,
						inputValue: PSAFS.EnumMetadata.protocol.condition.ProtocolBaseConditionSplitType.constants.COPY_ALL_CONDITIONS.name
					},
					{
						boxLabel: PSAFS.i18n.text.protocol.condition.detail.dialog.ProtocolBaseConditionSplitFormDialog.splitBaseConditionDialog.radioGroup.COPY_PROTOCOL_BASE_CAR_MODEL_CONDITIONS.LABEL,
						inputValue: PSAFS.EnumMetadata.protocol.condition.ProtocolBaseConditionSplitType.constants.COPY_PROTOCOL_BASE_CAR_MODEL_CONDITIONS.name
					},
					{
						boxLabel: PSAFS.i18n.text.protocol.condition.detail.dialog.ProtocolBaseConditionSplitFormDialog.splitBaseConditionDialog.radioGroup.BASE_DATA_ONLY.LABEL,
						inputValue: PSAFS.EnumMetadata.protocol.condition.ProtocolBaseConditionSplitType.constants.BASE_DATA_ONLY.name
					}
				]
			}
		]
	}

});