/**
 * Prize selection dialog
 *
 * @author simon.kohout
 * @since 10.08.2017
 */
Ext.define('SDSC.view.slotmachine.prize.PrizeSelectionDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdscPrizeSelectionDialog',

	requires: [
		'BC.component.FormDialogWindow',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDSC.component.common.SkinnablePanel',
		'SDSC.component.slotmachine.prize.PrizeParameterContainer',
		'SDSC.component.slotmachine.prize.PrizeSelectionContainer',
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeOTOModel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeParameterOTOModel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionDataOTOModel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionITOModel',
		'SDSC.view.slotmachine.prize.PrizeSelectionDialogController',
		'SDSC.view.slotmachine.prize.PrizeSelectionDialogViewModel'
	],


	controller: 'sdscPrizeSelectionDialogController',
	viewModel: { type: 'sdscPrizeSelectionDialogViewModel' },

	modal: true,
	resetOnShow: true,
	closeAction: 'hide',
	width: 450,
	minHeight: 200,

	bind: {
		title: '{title}',
		ui: '{dialogUi}'
	},

	listeners: {
		show: 'onPrizeSelectionDialogShow'
	},

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'confirmationDialog',
			title: SDSC.i18n.text.KEY84,
			modal: true,
			resetOnShow: true,
			closeAction: 'hide',
			maxHeight: 500,
			minWidth: 420,
			maxWidth: 800,
			bind: {
				ui: '{dialogUi}'
			},
			form: {
				scrollable: true,
				buttons: [{
					iconCls: 'fa fa-check',
					text: SDSC.i18n.text.KEY92,
					handler: 'onAcceptPrize',
					bind: {
						ui: '{buttonUi}'
					}
				}, '->', {
					iconCls: 'fa fa-times',
					text: SDSC.i18n.text.KEY89,
					handler: 'onDeclinePrize',
					bind: {
						ui: '{buttonUi}'
					}
				}],
				items: [
					{
						xtype: 'container',
						layout: {
							type: 'hbox',
							pack: 'center'
						},
						items: [{
							xtype: 'sdscSkinnablePanel',
							width: 260,
							height: 189,
							bind: {
								backgroundImageId: '{selectedPrizeData.' + SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeOTOModel.metadata.prizeImageId.name + '}'
							}
						}]
					}, {
						xtype: 'box',
						bind: {
							html: '{selectedPrizeData.' + SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeOTOModel.metadata.prizeName.name + '}'
						}
					}, {
						xtype: 'box',
						margin: '15 0 0 0',
						tpl: new Ext.XTemplate(
							'<table style="width:100%">',
							'<tpl for=".">',
							'<tr>',
							'<td><strong>',
							'{' + SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeParameterOTOModel.metadata.label.name + '}',
							'</strong></td>',
							'<td>',
							'{' + SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeParameterOTOModel.metadata.value.name + '}',
							'</td>',
							'</tr>',
							'</tpl>',
							'</table>'
						),
						bind: {
							data: '{filledParameterList}'
						}
					}]
			}
		}
	],

	form: {
		markEditableFields: true,
		trackResetOnLoad: false,

		buttons: [
			{
				iconCls: 'icon-button-ok',
				text: SDSC.i18n.text.KEY87,
				formBind: true,
				handler: 'onSelectPrize',
				bind: {
					ui: '{buttonUi}'
				}
			}],

		items: [{
			xtype: 'sdscPrizeSelectionContainer',
			name: SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionDataOTOModel.metadata.prizeList.name,
			simpleValue: true,
			imageWidth: 260,
			imageHeight: 189,
			allowBlank: false,
			bind: {
				prizeList: '{slotMachinePrizeSelectionData.' + SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionDataOTOModel.metadata.prizeList.name + '}',
				value: '{selectedPrizeData}',
				ui: '{prizeSelectionRadioUi}'
			},
			listeners: {
				change: 'onPrizeSelectionChange'
			}
		}, {
			xtype: 'box',
			margin: '25 0 10 0',
			bind: {
				html: '{slotMachinePrizeSelectionData.' + SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionDataOTOModel.metadata.prizeCategoryWinnerDescription.name + '}'
			}
		}, {
			xtype: 'sdscPrizeParameterContainer',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			maxHeight: 300,
			bindProperty: SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionITOModel.metadata.prizeParameterList.name,
			parameterTitle: SDSC.i18n.text.KEY85,
			fieldConfig: {
				labelWidth: 130
			},
			bind: {
				prizeParameterData: '{slotMachinePrizeParameterData}',
				ui: '{prizeParameterUi}'
			}
		}]
	}


});
