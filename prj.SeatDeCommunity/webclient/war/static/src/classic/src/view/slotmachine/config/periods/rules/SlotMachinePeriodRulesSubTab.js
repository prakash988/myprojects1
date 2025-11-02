/**
 * Slot Machine Period Rules Sub Tab
 *
 * @author Divya Sharma
 * @since 27-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.rules.SlotMachinePeriodRulesSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePeriodRulesSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.FormPanel',
		'BC.component.form.NumberField',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRulesDefinitionDataITOModel',
		'SDSC.view.slotmachine.config.periods.rules.SlotMachinePeriodRulesSubTabController',
		'SDSC.view.slotmachine.config.periods.rules.SlotMachinePeriodRulesSubTabViewModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRulesDefinitionDataOTOModel'
	],


	controller: 'sdscSlotMachinePeriodRulesSubTabController',
	viewModel: { type: 'sdscSlotMachinePeriodRulesSubTabViewModel' },
	scrollable: true,
	title: SDSC.i18n.text.KEY108,

	listeners: {
		render: 'onRefresh'
	},
	modeHolder: true,
	bind: {
		mode: '{periodRulesMode}'
	},
	layout: 'vbox',

	tbar: [
		BC.component.Button.createButtonEdit({
			handler: 'onEdit',
			margin: '5 5 5 10',
			bind: {
				modeBehavior: '{periodRulesModificationModeBehavior}'
			}
		}),
		BC.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		BC.component.Button.createButtonCancel({
			handler: 'onCancel',
			margin: '5 5 5 10',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'periodRulesData',
			markEditableFields: true,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			defaults: {
				xtype: 'fieldset',
				margin: '0 8',
				padding: '0 10',

				defaults: {
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					xtype: 'bcNumberField',
					fieldStyle: 'text-align:right;',
					width: 410,
					labelWidth: 330,
					height: 22
				}
			},
			items: (function () {
				var fPeriodRulesITO = SDSC.modelGen.lottery.slotmachine.config.SlotMachineRulesDefinitionDataITOModel.metadata,
					mRulesDefinitionDataOOT = SDSC.modelGen.lottery.slotmachine.config.SlotMachineRulesDefinitionDataOTOModel.metadata;

				return [
					{
						title: SDSC.i18n.text.KEY109,
						items: [
							{
								metadata: fPeriodRulesITO.noPrizeCount,
								fieldLabel: SDSC.i18n.text.KEY116,
								bind: {
									minValue: '{periodRulesData.' + mRulesDefinitionDataOOT.minimalNoPrizeCount.name + '}'
								}
							},
							{
								metadata: fPeriodRulesITO.maximalWonPrizes,
								fieldLabel: SDSC.i18n.text.KEY207
							}
						]
					},
					{
						title: SDSC.i18n.text.KEY136,
						items: [
							{
								metadata: fPeriodRulesITO.maximalDrawsPerDay,
								fieldLabel: SDSC.i18n.text.maximal_Draws_PerDay
							},
							{
								metadata: fPeriodRulesITO.coinsPerAttempt,
								fieldLabel: SDSC.i18n.text.KEY132
							},
							{
								metadata: fPeriodRulesITO.minimalNoWinningDraws,
								fieldLabel: SDSC.i18n.text.KEY118
							},
							{
								metadata: fPeriodRulesITO.minimalCoinsForWin,
								fieldLabel: SDSC.i18n.text.KEY125
							}
						]
					}
				];
			})()
		}
	]
});
