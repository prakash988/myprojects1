/**
 * Slot Machine Prize Category Settings Sub Tab
 *
 * @author Divya Sharma
 * @since 31-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.settings.SlotMachinePrizeCategorySettingsSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePrizeCategorySettingsSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.component.form.NumberField',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.component.form.TextArea',
		'SDSC.component.slotmachine.config.SlotMachineConfigImage',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategorySettingsDataOTOModel',
		'SDSC.view.slotmachine.config.periods.prize.settings.SlotMachinePrizeCategorySettingsSubTabController',
		'SDSC.view.slotmachine.config.periods.prize.settings.SlotMachinePrizeCategorySettingsSubTabViewModel'
	],

	controller: 'sdscSlotMachinePrizeCategorySettingsSubTabController',
	viewModel: { type: 'sdscSlotMachinePrizeCategorySettingsSubTabViewModel' },
	scrollable: true,
	title: SDSC.i18n.text.KEY187,

	listeners: {
		activate: 'onRefresh'
	},
	layout: {
		type: 'vbox'
	},
	modeHolder: true,
	bind: {
		mode: '{prizeCategorySettingsMode}'
	},

	tbar: [
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			margin: '5 5 5 0',
			bind: {
				modeBehavior: '{prizeCategorySettingsModificationModeBehavior}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			margin: '5 5 5 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCancel',
			margin: '5 5 5 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'prizeCategorySettingsData',
			padding: '0 10 10 10',
			markEditableFields: true,
			fieldDefaults: {
				labelWidth: 150
			},

			items: (function () {
				var fPrizeCategorySettingsOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategorySettingsDataOTOModel.metadata;
				return [
					{
						xtype: 'fieldset',
						title: SDSC.i18n.text.KEY200,
						padding: '0 10',
						width: 950,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'bcTextField',
								fieldLabel: SDSC.i18n.text.KEY154,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								metadata: fPrizeCategorySettingsOTO.prizeWinnerTitle,
								margin: '0 0 10 0',
								flex: 1
							},
							{
								xtype: 'sdscTextArea',
								fieldLabel: SDSC.i18n.text.KEY146,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								width: 850,
								height: 150,
								metadata: fPrizeCategorySettingsOTO.prizeWinnerDescription
							},
							{
								xtype: 'sdscSlotMachineConfigImage',
								fieldLabel: SDSC.i18n.text.KEY161,
								metadata: fPrizeCategorySettingsOTO.prizeImage,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								downloadAllowed: true,
								width: 446
							}
						]
					},
					{
						xtype: 'fieldset',
						title: SDSC.i18n.text.KEY189,
						padding: '0 10',
						width: 950,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						items: [
							{
								xtype: 'fieldcontainer',
								defaults: {
									xtype: 'bcNumberField',
									fieldStyle: 'text-align:right;',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
								},
								width: 300,
								fieldLabel: SDSC.i18n.text.KEY180,
								layout: 'hbox',
								items: [
									{
										metadata: fPrizeCategorySettingsOTO.x,
										width: 50
									},
									{
										xtype: 'box',
										width: 20,
										padding: '10 10 10 10',
										html: '/'
									},
									{
										metadata: fPrizeCategorySettingsOTO.y,
										width: 50
									}
								]
							},
							{
								xtype: 'sdscSlotMachineConfigImage',
								fieldLabel: SDSC.i18n.text.KEY190,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								metadata: fPrizeCategorySettingsOTO.wonPrizeCategoryImage,
								downloadAllowed: true,
								width: 446
							},
							{
								xtype: 'sdscSlotMachineConfigImage',
								fieldLabel: SDSC.i18n.text.KEY186,
								metadata: fPrizeCategorySettingsOTO.prizeCategoryImage,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								downloadAllowed: true,
								width: 446
							}
						]
					}
				];
			})()
		}
	]
});
