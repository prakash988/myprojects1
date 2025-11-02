/**
 * SlotMachine PrizeOverview SubTab
 *
 * @author Sreeraj Rajappan
 * @since 14-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prizeOverview.SlotMachinePrizeOverviewSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePrizeOverviewSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldSet',
		'SDSC.component.slotmachine.config.SlotMachineConfigImage',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTOModel',
		'SDSC.view.slotmachine.config.periods.prizeOverview.SlotMachinePrizeOverviewSubTabController',
		'SDSC.view.slotmachine.config.periods.prizeOverview.SlotMachinePrizeOverviewSubTabViewModel'
	],

	controller: 'sdscSlotMachinePrizeOverviewSubTabController',
	viewModel: { type: 'sdscSlotMachinePrizeOverviewSubTabViewModel' },

	title: SDSC.i18n.text.KEY189,
	listeners: {
		render: 'onRefresh'
	},
	modeHolder: true,
	bind: {
		mode: '{prizeOverviewMode}'
	},

	tbar: [
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			margin: '5 5 5 10',
			bind: {
				modeBehavior: '{prizeOverviewModificationModeBehavior}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCancel',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			markEditableFields: true,
			defaults: {
				xtype: 'fieldset',
				height: 100,
				width: 490,
				margin: '5 0 0 10',
				padding: '5 10 0 10'
			},
			items: (function () {
				var fPrizeOverviewOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTOModel.metadata;
				return [
					{
						title: SDSC.i18n.text.KEY165,
						items: [
							{
								xtype: 'sdscSlotMachineConfigImage',
								fieldLabel: SDSC.i18n.text.KEY177,
								metadata: fPrizeOverviewOTO.currentPrizeOverviewBackgroundImage,
								bind: {
									value: '{prizeOverviewData.' + fPrizeOverviewOTO.currentPrizeOverviewBackgroundImage.name + '}'
								},
								fileField: {
									allowBlank: false
								},
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								downloadAllowed: true,
								width: 466,
								labelWidth: 120
							}
						]
					},
					{
						title: SDSC.i18n.text.KEY189,
						checkboxToggle: true,
						collapsed: true,
						bind: {
							collapsed: '{!prizeOverviewData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTOModel.metadata.wonPrizeOverviewActive.name + '}'
						},
						checkbox: {
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							bind: {
								value: '{prizeOverviewData.' + fPrizeOverviewOTO.wonPrizeOverviewActive.name + '}'
							}
						},
						listeners: {
							expand: 'onFieldSetExpand',
							collapse: 'onFieldSetCollapse'
						},
						items: [
							{
								xtype: 'sdscSlotMachineConfigImage',
								fieldLabel: SDSC.i18n.text.KEY177,
								allowBlank: false,
								metadata: fPrizeOverviewOTO.wonPrizeOverviewBackgroundImage,
								bind: {
									value: '{prizeOverviewData.' + fPrizeOverviewOTO.wonPrizeOverviewBackgroundImage.name + '}'
								},
								fileField: {
									allowBlank: false
								},
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								downloadAllowed: true,
								width: 466,
								labelWidth: 120
							}
						]
					}
				];
			})()
		}
	]
});
