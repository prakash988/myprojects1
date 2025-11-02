/**
 * Protocol Base Condition Option Detail Dialog
 *
 * @author bretislav.kindl
 * @since 14.09.2022
 */
Ext.define('PSAFS.view.protocol.condition.option.detail.ProtocolBaseConditionOptionDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolBaseConditionOptionDetailDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.NumberField',
		'BC.utils.BehaviorUtils',
		'BC.utils.NumberUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionDetailOTOModel',
		'PSAFS.view.protocol.condition.option.detail.ProtocolBaseConditionOptionDetailDialogController',
		'PSAFS.view.protocol.condition.option.detail.ProtocolBaseConditionOptionDetailDialogViewModel'
	],

	viewModel: { type: 'psafsProtocolBaseConditionOptionDetailDialogViewModel' },
	controller: /*  */ 'psafsProtocolBaseConditionOptionDetailDialogController',

	listeners: {
		render: 'onRefresh',
	},

	/**
	 * @event datachanged
	 */

	title: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionDetailDialog.TITLE,

	modeHolder: true,
	bind: {
		mode: '{dialogMode}'
		//	title: '{dialogTitle}'
	},

	markEditableFields: true,
	modal: true,
	width: 600,

	form: {
		bindToRecord: 'baseConditionOptionRecord',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		bbar: [
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onEdit',
				bind: {
					permissionLevel: '{baseConditionOptionRecord.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionDetailOTOModel.metadata.protocolBaseConditionOptionModificationPermissionLevel.name + '}'
				}
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function () {
					this.up('bcFormDialogWindow').destroy();
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onDialogOk',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelEdit',
			}),
		],
		defaults: {
			labelWidth: 160
		},
		items: [
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionDetailDialog.CARMODELOPTIONCATEGORYNAME,
				metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionDetailOTOModel.metadata.carModelOptionCategoryName
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionDetailDialog.CARMODELOPTIONCODE,
				metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionDetailOTOModel.metadata.carModelOptionCode
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionDetailDialog.CARMODELOPTIONNAME,
				metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionDetailOTOModel.metadata.carModelOptionName
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionDetailDialog.CARMODELOPTIONTYPE,
				metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionDetailOTOModel.metadata.carModelOptionType
			},
			{
				xtype: 'bcNumberField',
				fieldLabel: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionDetailDialog.DISCOUNT,
				metadata: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionDetailOTOModel.metadata.discount,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
				bindOn: 'both'
			}
		]
	}
});