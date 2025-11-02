/**
 * Slot machine period preview sub tab view model
 *
 * @author simon.kohout
 * @since 26.10.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.preview.SlotMachinePeriodPreviewSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePeriodPreviewSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePreviewDataOTOModel'
	],

	stores: {
		slotMachineImageStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'slotMachineConfig/readAvailablePreviewSlotMachineImageList.json',
			proxy: {
				extraParams: {
					slotMachinePeriodId: '{slotMachinePeriodId}'
				}
			}
		}
	},

	formulas: {
		slotMachinePreviewFormBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(SDSC.modelGen.lottery.slotmachine.config.SlotMachinePreviewDataOTOModel.metadata.slotMachinePreviewModificationPermissionLevel.name, 'slotMachinePreviewData')
	},

	data: {
		slotMachinePreviewData: null
	}
});