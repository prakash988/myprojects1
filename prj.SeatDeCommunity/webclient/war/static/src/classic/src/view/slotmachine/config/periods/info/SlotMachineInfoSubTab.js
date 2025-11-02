/**
 * Slot machine info sub tab
 *
 * @author adam.dressler
 * @since 09.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.info.SlotMachineInfoSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachineInfoSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.component.slotmachine.config.SlotMachineConfigImage',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel',
		'SDSC.view.slotmachine.config.periods.info.SlotMachineInfoSubTabController',
		'SDSC.view.slotmachine.config.periods.info.SlotMachineInfoSubTabViewModel'
	],

	controller: /*  */ 'sdscSlotMachineInfoSubTabController',
	viewModel: { type: 'sdscSlotMachineInfoSubTabViewModel' },

	title: SDSC.i18n.text.KEY175,

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{infoMode}'
	},

	tbar: [
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			margin: '5 5 5 10',
			bind: {
				modeBehavior: '{infoModificationModeBehavior}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCancel',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],


	// duplicate layout settings to improve scrollbars rendering
	layout: 'vbox',
	scrollable: true,

	items: [{
		xtype: 'bcFormPanel',
		markEditableFields: true,
		bindToRecord: 'infoData',

		layout: {
			type: 'hbox'
		},
		items: [
			{
				xtype: 'fieldset',
				title: SDSC.i18n.text.KEY197,
				height: 580,
				width: 450,
				margin: '0 8',
				padding: '0 10',
				defaults: {
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					labelWidth: 150,
					maxWidth: 430,
					fileField: {
						listeners: {
							change: 'validateButtonsGroups'
						}
					},
					removeButton: {
						handler: 'validateButtonsGroups'
					}
				},
				items: [
					{
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'winningSlotMachineImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY143,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.winningSlotMachineImage,

						// overrride "defaults" - no validation is needed
						fileField: { listeners: {} }
					},
					{
						xtype: 'container',
						height: 20,
						html: '<span style="font-weight: bold; border-bottom: 1px solid;">' + SDSC.i18n.text.KEY145 + '</span>'
					},
					{
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'startButtonDisabledImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY192,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.startButtonDisabledImage
					},
					{
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'startButtonPressedImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY103,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.startButtonPressedImage
					},
					{
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'startButtonEnabledImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY155,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.startButtonEnabledImage
					},
					{
						xtype: 'container',
						height: 20,
						html: '<span style="font-weight: bold; border-bottom: 1px solid;">' + SDSC.i18n.text.KEY150 + '</span>'
					},
					{
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'extraStartButtonDisabledImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY192,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.extraStartButtonDisabledImage
					},
					{
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'extraStartButtonPressedImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY103,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.extraStartButtonPressedImage
					},
					{
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'extraStartButtonEnabledImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY155,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.extraStartButtonEnabledImage
					},
					{
						xtype: 'container',
						height: 20,
						html: '<span style="font-weight: bold; border-bottom: 1px solid;">' + SDSC.i18n.text.KEY171 + '</span>'
					}, {
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'stopButtonDisabledImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY192,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.stopButtonDisabledImage
					},
					{
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'stopButtonPressedImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY103,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.stopButtonPressedImage
					},
					{
						xtype: 'sdscSlotMachineConfigImage',
						reference: 'stopButtonEnabledImage',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						downloadAllowed: true,
						fieldLabel: SDSC.i18n.text.KEY155,
						metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.stopButtonEnabledImage
					}
				]
			},
			{
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				width: 460,
				items:[
					{
						xtype: 'fieldset',
						title: SDSC.i18n.text.KEY167,
						margin: '0 8',
						padding: '0 10',
						width: 450,
						height: 580,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						maxHeight: 270,
						defaults: {
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							labelWidth: 110,
							maxWidth: 430
						},
						items: [
							{
								xtype: 'bcTextField',
								fieldLabel: SDSC.i18n.text.KEY170,
								metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.currentPrizeLabel
							},
							{
								xtype: 'bcTextField',
								fieldLabel: SDSC.i18n.text.KEY143,
								metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.winningSlotMachineImageLabel
							},
							{
								xtype: 'bcTextField',
								fieldLabel: SDSC.i18n.text.KEY191,
								metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.coinsPerAttemptLabel
							},
							{
								xtype: 'bcTextField',
								fieldLabel: SDSC.i18n.text.KEY172,
								metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.availableCoinsLabel
							},
							{
								xtype: 'bcTextField',
								fieldLabel: SDSC.i18n.text.KEY163,
								metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.availableExtraCoinsLabel
							}
						]
					},
					{
						xtype: 'fieldset',
						title: SDSC.i18n.text.KEY213,
						margin: '0 8',
						padding: '0 10',
						width: 450,
						height: 80,
						layout: {
							type: 'vbox',
							align: 'stretch'
						},
						defaults: {
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							labelWidth: 110,
							maxWidth: 430
						},
						items: [
							{
								xtype: 'bcTextField',
								fieldLabel: SDSC.i18n.text.KEY170,
								metadata: SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataOTOModel.metadata.currentPrizeText
							}
						]
					}
				]
			}
		]
	}
	]
});
