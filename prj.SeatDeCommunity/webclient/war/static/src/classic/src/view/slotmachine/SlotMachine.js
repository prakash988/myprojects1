/**
 * Slot machine
 *
 * @author simon.kohout
 * @since 02.08.2017
 */
Ext.define('SDSC.view.slotmachine.SlotMachine', {
	extend: 'Ext.panel.Panel',
	alias: 'widget.sdscSlotMachine',

	requires: [
		'BC.component.form.DisplayField',
		'Ext.container.Container',
		'Ext.layout.container.Absolute',
		'Ext.layout.container.Center',
		'Ext.layout.container.HBox',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'Ext.toolbar.Fill',
		'SDSC.component.common.SkinnableButton',
		'SDSC.component.common.SkinnablePanel',
		'SDSC.component.slotmachine.Drum',
		'SDSC.component.slotmachine.Lever',
		'SDSC.component.slotmachine.PrizeCarousel',
		'SDSC.component.slotmachine.SlotMachinePanel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachineDataOTOModel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachineGameResultDataOTOModel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachineInfoPanelOTOModel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachineOTOModel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachineOverviewPanelOTOModel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachinePanelOTOModel',
		'SDSC.view.slotmachine.SlotMachineController',
		'SDSC.view.slotmachine.SlotMachineViewModel'
	],

	uses: [
		'SDSC.view.slotmachine.prize.PrizeSelectionDialog'
	],


	controller: 'sdscSlotMachineController',
	viewModel: { type: 'sdscSlotMachineViewModel' },

	listeners: {
		render: 'onRefresh'
	},

	layout: 'center',
	scrollable: true,
	flex: 1,

	lazyItems: [
		{
			xtype: 'sdscPrizeSelectionDialog',
			lazyConfigName: 'prizeSelectionDialog',
			listeners: {
				dataChanged: 'onDataChanged'
			}
		}
	],

	items: function () {
		var mSlotMachineInfoPanelOTOModel = SDSC.modelGen.lottery.slotmachine.SlotMachineInfoPanelOTOModel.metadata,
			mSlotMachineDataOTOModel = SDSC.modelGen.lottery.slotmachine.SlotMachineDataOTOModel.metadata,
			mSlotMachineGameResultDataOTOModel = SDSC.modelGen.lottery.slotmachine.SlotMachineGameResultDataOTOModel.metadata,
			mSlotMachineOTOModel = SDSC.modelGen.lottery.slotmachine.SlotMachineOTOModel.metadata,
			mSlotMachinePanelOTOModel = SDSC.modelGen.lottery.slotmachine.SlotMachinePanelOTOModel.metadata,
			mSlotMachineOverviewPanelOTOModel = SDSC.modelGen.lottery.slotmachine.SlotMachineOverviewPanelOTOModel.metadata,
			defaultTextStyle = {};


		return [{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 1200,
			items: [{
				/* Area for free button positions */
				xtype: 'sdscSkinnablePanel',
				layout: 'absolute',
				height: 600,
				items: [{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					height: 600,
					x: 0,
					y: 0,
					items: [
						/* Slot machine info */
						{
							xtype: 'container',
							flex: 1,
							margin: '0 0 0 32',
							cls: 'slotMachinePanel',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'box',
									margin: '15 0 0 0',
									bind: {
										html: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.topLine.name + '}',
										ui: '{topLineUi}'
									}
								}, {
									xtype: 'box',
									margin: '25 0 0 0',
									cls: 'slot-machine-title',
									bind: {
										html: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.title.name + '}'
									}
								}, {
									xtype: 'box',
									margin: '40 0 0 0',
									cls: 'slot-machine-description',
									bind: {
										html: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.description.name + '}'
									}
								}, {
									xtype: 'container',
									margin: '25 0 0 0',
									layout: {
										type: 'vbox',
										align: 'stretch'
									},
									defaults: {
										xtype: 'bcDisplayField',
										height: 16,
										labelWidth: 160
									},
									items: [
										{
											bind: {
												fieldLabel: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.currentPrizeLabel.name + '}',
												value: '{slotMachineData.' + mSlotMachineDataOTOModel.currentPrize.name + '}',
												ui: '{slotMachineInfoFieldUi}'
											}
										},
										{
											renderer: 'imageFieldRenderer',
											bind: {
												fieldLabel: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.winningImageLabel.name + '}',
												value: '{slotMachineData.' + mSlotMachineDataOTOModel.winningImageId.name + '}',
												ui: '{slotMachineInfoFieldUi}'
											}
										}, {
											bind: {
												fieldLabel: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.coinsPerAttemptLabel.name + '}',
												value: '{slotMachineData.' + mSlotMachineDataOTOModel.coinsPerAttempt.name + '}',
												ui: '{slotMachineInfoFieldUi}'
											}
										}, {
											bind: {
												fieldLabel: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.availableCoinCountLabel.name + '}',
												value: '{slotMachineData.' + mSlotMachineDataOTOModel.availableCoinCount.name + '}',
												ui: '{slotMachineInfoFieldUi}'
											}
										}, {
											bind: {
												fieldLabel: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.availableExtraCoinsLabel.name + '}',
												value: '{slotMachineData.' + mSlotMachineDataOTOModel.availableExtraCoinsCount.name + '}',
												ui: '{slotMachineInfoFieldUi}'
											}
										}
									]
								}

							]
						}, {
							xtype: 'sdscSkinnablePanel',
							layout: {
								type: 'absolute'
							},
							width: 695,
							items: [{
								xtype: 'sdscSlotMachinePanel',
								width: 316,
								height: 150,
								padding: '32 15 0 31',
								defaults: {
									xtype: 'sdscDrum',
									margin: '0 0 0 0',
									minHeight: 85,
									maxHeight: 85,
									drumHeight: 85,
									drumWidth: 65
								},
								items: [{
									delay: 155,
									bind: {
										imageIdList: '{slotMachine.imageIdList}',
										resultIndex: '{slotMachineGameResult.' + mSlotMachineGameResultDataOTOModel.firstDrumResult.name + '}'
									}
								}, {
									margin: '0 23 0 23',
									delay: 170,
									bind: {
										imageIdList: '{slotMachine.imageIdList}',
										resultIndex: '{slotMachineGameResult.' + mSlotMachineGameResultDataOTOModel.secondDrumResult.name + '}'
									}
								}, {
									delay: 155,
									bind: {
										imageIdList: '{slotMachine.imageIdList}',
										resultIndex: '{slotMachineGameResult.' + mSlotMachineGameResultDataOTOModel.thirdDrumResult.name + '}'
									}
								}],
								bind: {
									run: '{slotMachineRun}',
									drumStopping: '{slotMachineSlowing}',
									skinConfig: '{slotMachine}',
									slotMachineStartDelay: '{slotMachine.' + mSlotMachineOTOModel.slotMachineStartDelay.name + '}'
								},
								listeners: {
									slotMachineStop: 'onSlotMachineStop'
								}
							}, {
								xtype: 'sdscLever',
								width: 35,
								height: 150,
								bind: {
									skinConfig: '{slotMachinePanel.' + mSlotMachinePanelOTOModel.lever.name + '}',
									animationRunning: '{slotMachineRun}'
								}
							}],
							bind: {
								backgroundImageId: '{slotMachinePanel.' + mSlotMachinePanelOTOModel.slotMachineBackgroundImageId.name + '}'
							}
						}


					]
				}, {
					xtype: 'sdscSkinnableButton',
					handler: 'startSlotMachine',
					bind: {
						skinConfig: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.startButton.name + '}',
						behavior: '{playSlotMachineBehavior}',
						pressed: '{slotMachineRun && !freeGame}'
					}
				}, {
					xtype: 'sdscSkinnableButton',
					handler: 'startFreeSlotMachine',
					bind: {
						skinConfig: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.extraStartButton.name + '}',
						behavior: '{playFreeSlotMachineBehavior}',
						pressed: '{slotMachineRun && freeGame}'
					}
				}, {
					xtype: 'sdscSkinnableButton',
					handler: 'stopSlotMachine',
					bind: {
						skinConfig: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.stopButton.name + '}',
						disabled: '{slotMachineSlowing || !slotMachineRun}',
						pressed: '{slotMachineSlowing}'
					}
				}],
				bind: {
					backgroundColor: '{slotMachineInfoPanel.' + mSlotMachineInfoPanelOTOModel.backgroundColor.name + '}'
				}
			},
				/* Prizes */
				{
					xtype: 'container',
					layout: 'absolute',
					height: 400,
					items: [
						{
							xtype: 'container',
							anchor: '100% 100%',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							items: [
								{ xtype: 'tbfill' },
								{
									xtype: 'sdscPrizeCarousel',
									infoFieldStyle: Ext.applyIf({
										fontSize: '18px',
										color: 'black'
									}, defaultTextStyle),
									menuAlign: 'center',
									width: 695,
									bind: {
										prizeData: '{slotMachinePrizeOverviewPanel}'
									}
								}
							]
						},
						{
							xtype: 'container',
							anchor: '42.1% 100%',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							items: [
								{
									xtype: 'sdscSkinnablePanel',
									flex: 1,
									cls: 'slotMachinePanel',
									layout: {
										type: 'vbox',
										align: 'stretch'
									},
									items: [{
										xtype: 'box',
										margin: '30 0 50 30',
										style: Ext.applyIf({
											fontSize: '36px'
										}, defaultTextStyle),
										bind: {
											html: '{slotMachineOverviewPanel.' + mSlotMachineOverviewPanelOTOModel.title.name + '}'
										}
									}, {
										xtype: 'container',
										layout: {
											type: 'table',
											columns: 3
										},
										margin: '0 0 0 20',
										defaults: {
											xtype: 'sdscSkinnablePanel',
											width: 105,
											height: 65
										},
										items: [{
											bind: {
												backgroundImageId: '{slotMachineOverviewPanel.' + mSlotMachineOverviewPanelOTOModel.overviewPuzzleImageId1.name + '}'
											}
										}, {
											bind: {
												backgroundImageId: '{slotMachineOverviewPanel.' + mSlotMachineOverviewPanelOTOModel.overviewPuzzleImageId2.name + '}'
											}
										}, {
											bind: {
												backgroundImageId: '{slotMachineOverviewPanel.' + mSlotMachineOverviewPanelOTOModel.overviewPuzzleImageId3.name + '}'
											}
										}, {
											bind: {
												backgroundImageId: '{slotMachineOverviewPanel.' + mSlotMachineOverviewPanelOTOModel.overviewPuzzleImageId4.name + '}'
											}
										}, {
											bind: {
												backgroundImageId: '{slotMachineOverviewPanel.' + mSlotMachineOverviewPanelOTOModel.overviewPuzzleImageId5.name + '}'
											}
										}, {
											bind: {
												backgroundImageId: '{slotMachineOverviewPanel.' + mSlotMachineOverviewPanelOTOModel.overviewPuzzleImageId6.name + '}'
											}
										}]
									}],
									bind: {
										backgroundImageId: '{slotMachineOverviewPanel.' + mSlotMachineOverviewPanelOTOModel.backgroundImageId.name + '}'
										//backgroundColor: '{slotMachineOverviewPanel.' + mSlotMachineOverviewPanelOTOModel.backgroundColor.name + '}'
									}
								}
							]
						}
					]
				}
			]
		}]
	}()
});