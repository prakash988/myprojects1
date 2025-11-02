/**
 * Restriction DetailDialog
 *
 * @author Sreeraj Rajappan
 * @since 13-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.restriction.RestrictionDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdscRestrictionDetailDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.i18n',
		'BC.i18n.Localizator',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils'
	],

	width: 600,
	closable: false,
	constrain: true,
	modal: true,
	resetOnShow: true,

	modeHolder: true,
	autoForceMode: true,
	bind: {
		mode: '{restrictionDialogMode}'
	},

	validateOnShow: true,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'restrictionDetailData',
		markEditableFields: true,
		trackResetOnLoad: false,
		buttons: [
			BC.component.Button.createButtonDelete({
				handler: 'onDelete',
				hidden: true,
				bind: {
					modeBehavior: '{restrictionDeleteModeBehavior}'
				}
			}),
			'->',
			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				hidden: true,
				bind: {
					modeBehavior: '{restrictionModificationModeBehavior}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bodyStyle: 'background-color: #f1f1f1;',
		defaults: {
			xtype: 'bcKeyValueCombo',
			editable: false,
			labelWidth: 120,
			align: 'left',
			margin: '0 0 5 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		items: [
			{
				fieldLabel: SDSC.i18n.text.KEY149,
				metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel.metadata.salesman,
				editable: true,
				forceSelection: true,
				hideTrigger: true,
				minChars: 3,
				queryParam: 'likeString',
				bind: {
					store: '{salesmanComboStore}'
				}
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: SDSC.i18n.text.KEY215,
				enumName: SDSC.EnumMetadata.competition.LotteryRestrictionMode.systemName,
				metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel.metadata.restrictionMode,
				defaultBindProperty: 'selection'
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				fieldLabel: SDSC.i18n.text.KEY147,
				enumName: SDSC.EnumMetadata.competition.LotteryRestrictionType.systemName,
				metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel.metadata.restrictionType,
				defaultBindProperty: 'selection',
				listeners: {
					change: 'onRestrictionTypeSelect'
				}
			},
			{
				fieldLabel: SDSC.i18n.text.KEY196,
				metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel.metadata.slotMachinePeriod,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
				allowBlank: false,
				bind: {
					store: '{restrictionPeriodListStore}',
					modeBehavior: '{restrictionPeriodListModeBehavior}'
				},
				listeners: {
					select: 'onPeriodSelect'
				}
			},
			{
				fieldLabel: SDSC.i18n.text.KEY131,
				metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel.metadata.prizeCategory,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
				allowBlank: false,
				bind: {
					store: '{restrictionPrizeCategoryListStore}',
					modeBehavior: '{restrictionPrizeCategoryListModeBehavior}'
				}
			}
		]
	}
});
