/**
 * Slot machine period copy dialog view model
 *
 * @author simon.kohout
 * @since 06.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.SlotMachinePeriodCopyDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePeriodCopyDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore'
	],

	stores: {
		competitionStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'slotMachineConfig/readAvailableSlotMachineCopyCompetitionList.json'
		},
		slotMachinePeriodStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'slotMachineConfig/readAvailableSlotMachineCopyPeriodList.json',
			proxy: {
				extraParams: {
					competitionId: '{selectedCompetitionId}'
				}
			}
		}
	},

	data: {
		competitionId: null,
		selectedCompetitionId: null,
		copiedSlotMachinePeriod: null,
		periodComboDisabled: true
	}
});