/**
 * SlotMachineRestriction SubTab
 *
 * @author Sreeraj Rajappan
 * @since 10-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.restriction.SlotMachineRestrictionTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachineRestrictionTab',

	requires: [
		'BC.component.Button',
		'BC.component.grid.GridPanel',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionItemOTOModel',
		'SDSC.view.slotmachine.config.restriction.RestrictionDetailDialog',
		'SDSC.view.slotmachine.config.restriction.SlotMachineRestrictionTabController',
		'SDSC.view.slotmachine.config.restriction.SlotMachineRestrictionTabViewModel'
	],

	controller: 'sdscSlotMachineRestrictionTabController',
	viewModel: { type: 'sdscSlotMachineRestrictionTabViewModel' },

	layout: 'fit',
	title: SDSC.i18n.text.KEY141,

	listeners: {
		render: 'onRender'
	},

	lazyItems: [{
		xtype: 'sdscRestrictionDetailDialog',
		lazyConfigName: 'restrictionDialog'
	}],

	items: [
		{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			defaults: {
				margin: '20'
			},
			items: [
				{
					xtype: 'container',
					padding: '5 5 0 5',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					margin: 0,
					defaults: {
						margin: '5 5'
					},
					items: [
						BC.component.Button.createButtonNew({
							text: SDSC.i18n.text.KEY212,
							bind: {
								behavior: '{restrictionCreationBehavior}'
							},
							margin: '5 5 5 12',
							handler: 'onNewButtonClick'
						})
					]
				},
				{
					xtype: 'bcGridPanel',
					gridConfig: null,
					style: 'border: 1px solid #ddddde',
					flex: 1,
					bind: {
						store: '{slotMachineRestrictionGridStore}'
					},
					listeners: {
						celldblclick: 'onRestrictionDetail',
						select: 'onRestrictionSelect'
					},
					columns: function () {

						var fRestrictionBrowseViewItemOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							getCol({
								text: SDSC.i18n.text.KEY206,
								metadata: fRestrictionBrowseViewItemOTO.firstName,
								flex: 1
							}),
							getCol({
								text: SDSC.i18n.text.KEY206,
								metadata: fRestrictionBrowseViewItemOTO.lastName,
								flex: 1
							}),
							getCol({
								text: SDSC.i18n.text.KEY215,
								metadata: fRestrictionBrowseViewItemOTO.restrictionMode,
								flex: 1
							}),
							getCol({
								text: SDSC.i18n.text.KEY147,
								metadata: fRestrictionBrowseViewItemOTO.restrictionType,
								flex: 1
							}),
							getCol({
								text: SDSC.i18n.text.KEY196,
								metadata: fRestrictionBrowseViewItemOTO.slotMachinePeriodTitle,
								flex: 1
							}),
							getCol({
								text: SDSC.i18n.text.KEY131,
								metadata: fRestrictionBrowseViewItemOTO.prizeCategoryName,
								flex: 1
							})
						]
					}
				}
			]
		}
	]
});
