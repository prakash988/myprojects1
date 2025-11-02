/**
 * Slot Machine Config Periods Tab
 *
 * @author Divya Sharma
 * @since 21-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdscSlotMachineConfigPeriodsTab',

	requires: [
		'BC.component.Button',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodItemOTOModel',
		'SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsDetail',
		'SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsTabController',
		'SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsTabViewModel'
	],

	uses: [
		'SDSC.view.slotmachine.config.periods.SlotMachinePeriodCopyDialog'
	],
	controller: /*  */ 'sdscSlotMachineConfigPeriodsTabController',
	viewModel: { type: 'sdscSlotMachineConfigPeriodsTabViewModel' },

	title: SDSC.i18n.text.KEY129,

	layout: 'fit',

	listeners: {
		render: 'onRender'
	},
	items: [
		{
			xtype: 'container',
			hidden: true,
			bind: {
				hidden: '{!isPeriodTabHidden}'
			},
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
							text: SDSC.i18n.text.KEY107,
							bind: {
								behavior: '{periodCreationBehavior}'
							},
							margin: '5 5 5 12',
							handler: 'onNewButtonClick'
						}),
						{
							xtype: 'button',
							text: SDSC.i18n.text.KEY211,
							bind: {
								behavior: '{periodCopyingBehavior}'
							},
							handler: 'onCopyButtonClick',
							iconCls: 'fa fa-clone'
						}
					]
				},
				{
					xtype: 'bcGridPanel',
					gridConfig: null,
					flex: 1,
					bind: {
						store: '{slotMachinePeriodsGridStore}',
						selection: '{selectedPeriodRecord}'
					},
					listeners: {
						celldblclick: 'onPeriodDetail'
					},
					columns: function () {

						var fReportItemOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							getCol({
								text: SDSC.i18n.text.KEY199,
								metadata: fReportItemOTO.periodName,
								flex: 1
							}),
							getCol({
								text: SDSC.i18n.text.KEY110,
								metadata: fReportItemOTO.validSince
							}),
							getCol({
								text: SDSC.i18n.text.KEY124,
								metadata: fReportItemOTO.validUntil
							}),
							getCol({
								text: SDSC.i18n.text.KEY115,
								metadata: fReportItemOTO.topLine,
								cellTooltip: true
							}),
							getCol({
								text: SDSC.i18n.text.KEY135,
								metadata: fReportItemOTO.description,
								cellTooltip: true,
								flex: 2
							}),
							getCol({
								text: SDSC.i18n.text.KEY164,
								metadata: fReportItemOTO.slotMachineMode
							}),
							getCol({
								text: SDSC.i18n.text.KEY127,
								metadata: fReportItemOTO.state
							})
						]
					}
				}
			]
		}
	],

	/**
	 * @private
	 */
	_copyingDialog: null,

	copyingDialogConfig: {
		xtype: 'sdscSlotMachinePeriodCopyDialog',
		listeners: {
			afterperiodcopy: 'onPeriodCopying'
		}
	},

	getCopyingDialog: function () {
		if (this._copyingDialog && !this._copyingDialog.isDestroyed) {
			return this._copyingDialog;
		}

		this._copyingDialog = this.add(this.copyingDialogConfig);
		return this._copyingDialog;

	},

	getPeriodsDetailConfig: function () {
		return {
			xtype: 'sdscSlotMachineConfigPeriodsDetail',
			hidden: true,
			bind: {
				hidden: '{isPeriodTabHidden}'
			}
			// listeners: {
			// 	datachanged: 'onPeriodDetailChanged'
			// }
		};
	}
});
