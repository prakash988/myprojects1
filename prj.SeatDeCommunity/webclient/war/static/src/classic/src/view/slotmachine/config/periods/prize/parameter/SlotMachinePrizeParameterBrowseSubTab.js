/**
 * Slot Machine Prize Parameter Browse Sub Tab
 *
 * @author Divya Sharma
 * @since 08-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePrizeParameterBrowseSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterItemOTOModel',
		'SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterBrowseSubTabController',
		'SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterBrowseSubTabViewModel',
		'SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterDetailSubTab'
	],

	controller: 'sdscSlotMachinePrizeParameterBrowseSubTabController',
	viewModel: { type: 'sdscSlotMachinePrizeParameterBrowseSubTabViewModel' },
	layout: 'fit',

	title: SDSC.i18n.text.KEY200,
	listeners: {
		render: 'onRender'
	},

	items: [
		{
			xtype: 'container',
			scrollable: true,
			hidden: true,
			bind: {
				hidden: '{!isPrizeParameterHidden}'
			},
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						BC.component.Button.createButtonNew({
							text: SDSC.i18n.text.KEY214,
							bind: {
								behavior: '{prizeParameterCreationBehavior}'
							},
							margin: '11 5 5 20',
							maxWidth: 150,
							handler: 'onNewParameterButtonClick'
						})]
				}, {
					xtype: 'bcGridPanel',
					flex: 1,
					margin: '20',
					gridConfig: null,
					bind: {
						store: '{slotMachinePrizeParameterGridStore}',
						selection: '{selectedPrizeParameterRecord}'
					},
					listeners: {
						celldblclick: 'onPrizeParameterDetail'
					},
					columns: function () {

						var fPrizeCategoryParameterItemOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							getCol({
								text: SDSC.i18n.text.KEY176,
								metadata: fPrizeCategoryParameterItemOTO.parameterName,
								flex: 1
							}),
							getCol({
								text: SDSC.i18n.text.KEY162,
								metadata: fPrizeCategoryParameterItemOTO.isMandatory,
								renderer: function (val) {
									return val ? '<span class="fa fa-check" ></span>' : '<span class="fa fa-times" ></span>'
								}
							}),
							getCol({
								text: SDSC.i18n.text.KEY157,
								metadata: fPrizeCategoryParameterItemOTO.parameterType
							})
						]
					}
				}
			]
		}
	],
	getPrizeParameterDetailConfig: function () {
		return {
			xtype: 'sdscSlotMachinePrizeParameterDetailSubTab',
			hidden: true,
			bind: {
				hidden: '{isPrizeParameterHidden}'
			}
		};
	}
});
