/**
 * Slot Machine Config Prize Category Browse Sub Tab view
 *
 * @author Divya Sharma
 * @since 21-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachinePrizeCategoryBrowseSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryItemOTOModel',
		'SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryBrowseSubTabController',
		'SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryBrowseSubTabViewModel',
		'SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryDetailSubTab'
	],

	controller: 'sdscSlotMachinePrizeCategoryBrowseSubTabController',
	viewModel: { type: 'sdscSlotMachinePrizeCategoryBrowseSubTabViewModel' },
	layout: 'fit',
	title: SDSC.i18n.text.KEY131,

	items: [
		{
			xtype: 'container',
			scrollable: true,
			hidden: true,
			bind: {
				hidden: '{!isPrizeCategoryTabHidden}'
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
							text: SDSC.i18n.text.KEY106,
							bind: {
								behavior: '{periodCategoryCreationBehavior}'
							},
							margin: '11 5 5 20',
							handler: 'onNewCategoryButtonClick'
						})
					]
				}, {
					xtype: 'bcGridPanel',
					flex: 1,
					margin: '20',
					gridConfig: null,
					bind: {
						store: '{slotMachinePrizeCategoryGridStore}',
						selection: '{selectedPrizeCategoryRecord}'
					},
					listeners: {
						celldblclick: 'onPrizeCategoryDetail'
					},
					columns: function () {

						var fPrizeCategoryItemOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							getCol({
								text: SDSC.i18n.text.KEY126,
								metadata: fPrizeCategoryItemOTO.prizeCategoryName,
								flex: 1
							}),
							getCol({
								text: SDSC.i18n.text.KEY134,
								metadata: fPrizeCategoryItemOTO.extraDraw,
								renderer: function (val) {
									return val ? '<span class="fa fa-check" ></span>' : '<span class="fa fa-times" ></span>'
								}
							}),
							getCol({
								text: SDSC.i18n.text.KEY178,
								metadata: fPrizeCategoryItemOTO.prizeTotalCount
							}),
							getCol({
								text: SDSC.i18n.text.KEY137,
								metadata: fPrizeCategoryItemOTO.prizeCategoryDescription,
								flex: 2
							})
						]
					}
				}
			]
		}
	],
	getPrizeCategoryDetailConfig: function () {
		return {
			xtype: 'sdscSlotMachinePrizeCategoryDetailSubTab',
			hidden: true,
			bind: {
				hidden: '{isPrizeCategoryTabHidden}'
			}
		};
	}
});
