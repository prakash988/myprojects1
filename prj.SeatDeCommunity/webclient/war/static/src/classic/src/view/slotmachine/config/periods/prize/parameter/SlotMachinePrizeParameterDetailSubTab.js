/**
 * Slot Machine Prize Parameter Detail Sub Tab
 *
 * @author Divya Sharma
 * @since 08-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterDetailSubTab', {
	extend: 'Ext.panel.Panel',
	alias: 'widget.sdscSlotMachinePrizeParameterDetailSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.CheckBox',
		'BC.component.form.FormPanel',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextField',
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'SDSC.component.slotmachine.config.SlotMachineOptionBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTOModel',
		'SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterDetailSubTabController',
		'SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterDetailSubTabViewModel'
	],

	controller: 'sdscSlotMachinePrizeParameterDetailSubTabController',
	viewModel: { type: 'sdscSlotMachinePrizeParameterDetailSubTabViewModel' },
	scrollable: true,
	layout: {
		type: 'vbox'
	},
	modeHolder: true,
	bind: {
		mode: '{prizeParameterDetailMode}'
	},

	listeners: {
		render: 'onRefresh',
		aftersetmode: 'onAfterSetMode'
	},

	items: [
		{
			xtype: 'bcFormPanel',
			markEditableFields: true,
			padding: '0 10 10 10',
			flex: 1,
			dockedItems: [
				{
					xtype: 'toolbar',
					dock: 'top',
					items: [
						BC.component.Button.createButtonEdit({
							handler: 'onEdit',
							margin: '5 5 5 0',
							bind: {
								modeBehavior: '{parameterDetailModificationButtonModeBehavior}'
							}
						}),
						BC.component.Button.createButtonSave({
							handler: 'onSave',
							formBind: true,
							margin: '5 5 5 0',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
						}),
						BC.component.Button.createButtonClose({
							handler: 'onClose',
							margin: '5 5 5 0',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
						}),
						BC.component.Button.createButtonDelete({
							handler: 'onDelete',
							margin: '5 5 5 0',
							bind: {
								modeBehavior: '{parameterDetailDeleteButtonModeBehavior}'
							}
						}),
						BC.component.Button.createButtonCancel({
							handler: 'onCancel',
							margin: '5 5 5 0',
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
						})
					]
				}
			],
			defaults: {
				margin: '10 40 0 0',
				labelWidth: 100
			},
			layout: {
				type: 'hbox'
			},
			minHeight: 200,
			items: (function () {

				var fPrizeParameterDetailDataOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterDetailOTOModel.metadata;

				return [
					{
						xtype: 'container',
						width: 850,
						items: [
							{
								xtype: 'container',
								layout: 'hbox',
								flex: 1,
								width: 850,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								items: [
									{
										xtype: 'bcTextField',
										fieldLabel: SDSC.i18n.text.KEY176,
										metadata: fPrizeParameterDetailDataOTO.parameterName,
										bind: {
											value: '{prizeParameterDetailData.' + fPrizeParameterDetailDataOTO.parameterName.name + '}'
										},
										flex: 1
									},
									{
										xtype: 'bcCheckBox',
										boxLabel: SDSC.i18n.text.KEY162,
										width: 100,
										padding: '0 10 0 30',
										bind: {
											value: '{prizeParameterDetailData.' + fPrizeParameterDetailDataOTO.isMandatory.name + '}'
										}
									}
								]
							},
							{
								xtype: 'bcRadioGroup',
								dataPropertyName: BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
								fieldLabel: SDSC.i18n.text.KEY157,
								columns: 1,
								vertical: true,
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								margin: '5 0 5 0',
								bind: {
									value: '{prizeParameterDetailData.' + fPrizeParameterDetailDataOTO.parameterType.name + '}'
								},
								listeners: {
									change: 'onParameterTypeChange'
								},
								defaults: {
									defaultBindProperty: null,
									height: 18
								},
								items: [
									{
										boxLabel: SDSC.i18n.text.KEY168,
										inputValue: SDSC.EnumMetadata.competition.LotteryPrizeParameterType.constants.EDIT.name
									},
									{
										boxLabel: SDSC.i18n.text.KEY188,
										inputValue: SDSC.EnumMetadata.competition.LotteryPrizeParameterType.constants.OPTION.name
									}
								]
							}
						]
					},
					{
						xtype: 'sdscSlotMachineOptionBox',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
						hidden: true,
						bind: {
							hidden: '{rightSidePanelHidden}',
							value: '{prizeParameterDetailData.parameterOptionList}'
						}
					}
				];
			})()
		}
	]
});
