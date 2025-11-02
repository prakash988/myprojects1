/**
 * Slot Machine Config Periods Tab ViewModel
 *
 * @author Divya Sharma
 * @since 21-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachineConfigPeriodsTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBrowseViewOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodItemOTOModel'
	],

	stores: {
		slotMachinePeriodsGridStore: {
			type: 'bcGridStore',
			url: 'slotMachineConfig/readSlotMachinePeriodBrowseView.json',
			model: 'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodItemOTOModel',
			tContext: '{tContext}',
			remoteSort: false,
			sorters: [
				{
					property: SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodItemOTOModel.metadata.validSince.name,
					direction: 'ASC'
				}
			],
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			autoLoad: true,
			proxy: {
				extraParams: {
					competitionId: '{competitionId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	formulas: {
		periodCreationBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBrowseViewOTOModel.metadata.slotMachinePeriodCreationPermissionLevel.name
			),
		periodCopyingBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodBrowseViewOTOModel.metadata.slotMachinePeriodCopyingPermissionLevel.name
			)
	},

	data: {
		isPeriodTabHidden: true,
		changeTimestamp: null,
		periodBrowseViewData: null,
		selectedPeriodRecord: null
	}
});
