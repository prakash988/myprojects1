/**
 * Slot machine configuration view model
 *
 * @author simon.kohout
 * @since 12.09.2017
 */
Ext.define('SDSC.view.slotmachine.config.SlotMachineConfigurationViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachineConfigurationViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'SDSC.i18n'
	],

	formulas: {
		configurationName: {
			bind: '{slotMachineConfigData}',
			/**@param {SDSC.lottery.slotmachine.config.SlotMachineConfigurationViewOTO} data */
			get: function (data) {
				var title = '<h1>' + SDSC.i18n.text.KEY142;
				if (data) {
					title = title + ' "' + data.competitionName + '"';
				}
				title = title + '</h1>';

				return title;
			}
		}
	},

	data: {
		slotMachineConfigData: undefined,
		/* HPTASK simon.kohout 13.09.2017 09:58 */
		competitionId: 'D:DSC_COMPETITION.COMPETITION_ID:49'
	}
});