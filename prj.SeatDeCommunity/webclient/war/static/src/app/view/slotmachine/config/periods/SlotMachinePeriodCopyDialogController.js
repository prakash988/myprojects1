/**
 * Slot machine period copy dialog controller
 *
 * @author simon.kohout
 * @since 06.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.SlotMachinePeriodCopyDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSlotMachinePeriodCopyDialogController',

	uses: [
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.CopiedSlotMachinePeriodITOModel'
	],

	onOpen: function (competitionId) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		vm.set('competitionId', competitionId);
		v.show();
	},

	onCopyPeriod: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**@type { SDSC.lottery.slotmachine.config.CopiedSlotMachinePeriodITO}*/
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('copiedSlotMachinePeriod'), SDSC.modelGen.lottery.slotmachine.config.CopiedSlotMachinePeriodITOModel.metadata);

		params.competitionId = vm.get('competitionId');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: "slotMachineConfig/copySlotMachinePeriod.json",
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					v.fireEvent('afterperiodcopy', result.data.id);
					v.destroy();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onCompetitionSelect: function (combo, newValue) {
		if (combo.hasFocus) {
			var me = this,
				vm = me.getViewModel(),
				store = vm.get('slotMachinePeriodStore');

			vm.set('selectedCompetitionId', newValue);
			vm.set('copiedSlotMachinePeriod.' + SDSC.modelGen.lottery.slotmachine.config.CopiedSlotMachinePeriodITOModel.metadata.slotMachinePeriodId.name, null);
			vm.set('periodComboDisabled', false);

			if (store) {
				vm.notify();
				store.reload();
			}
		}

	},

	onClose: function () {
		this.getView().destroy();
	}
});