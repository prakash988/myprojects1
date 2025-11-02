/**
 *SlotMachine Prize Category Browse SubTab ViewModel
 *
 * @author Divya Sharma
 * @since 13-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.SlotMachinePrizeCategoryBrowseSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePrizeCategoryBrowseSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBrowseViewOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryItemOTOModel'
	],

	stores: {
		slotMachinePrizeCategoryGridStore: {
			type: 'bcGridStore',
			url: 'slotMachineConfig/readSlotMachinePrizeCategoryBrowseView.json',
			model: 'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryItemOTOModel',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			remoteSort: false,
			autoLoad: true,
			proxy: {
				extraParams: {
					slotMachinePeriodId: '{slotMachinePeriodId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		}
	},

	formulas: {
		periodCategoryCreationBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategoryBrowseViewOTOModel.metadata.slotMachinePrizeCategoryCreationPermissionLevel.name
			)
	},

	data: {
		isPrizeCategoryTabHidden: true,
		prizeCategoryBrowseViewData: null,
		selectedPrizeCategoryRecord: null,
		changeTimestamp: null
	}
});