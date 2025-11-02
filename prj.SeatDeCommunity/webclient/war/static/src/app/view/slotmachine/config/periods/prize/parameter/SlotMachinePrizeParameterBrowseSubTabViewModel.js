/**
 * Slot Machine Prize Parameter Browse Sub Tab ViewModel
 *
 * @author Divya Sharma
 * @since 08-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.parameter.SlotMachinePrizeParameterBrowseSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePrizeParameterBrowseSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterBrowseViewOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterItemOTOModel'
	],

	stores: {
		slotMachinePrizeParameterGridStore: {
			type: 'bcGridStore',
			url: 'slotMachineConfig/readSlotMachinePrizeParameterBrowseView.json',
			model: 'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterItemOTOModel',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			remoteSort: false,
			autoLoad: true,
			proxy: {
				extraParams: {
					slotMachinePrizeCategoryId: '{slotMachinePrizeCategoryId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	formulas: {
		prizeParameterCreationBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeParameterBrowseViewOTOModel.metadata.slotMachinePrizeParameterCreationPermissionLevel.name
			)
	},

	data: {
		isPrizeParameterHidden: true,
		prizeParameterBrowseViewData: null,
		selectedPrizeParameterRecord: null,
		changeTimestamp: null
	}
});