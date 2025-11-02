/**
 * Slot machine configuration controller
 *
 * @author simon.kohout
 * @since 13.09.2017
 */
Ext.define('SDSC.view.slotmachine.config.SlotMachineConfigurationController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSlotMachineConfigurationController',

	uses: [
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			v = this.getView();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/readSlotMachineConfigurationView.json',
				params: BC.utils.RequestUtils.encodeRequestParams({
					competitionId: vm.get('competitionId')
				}),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {

					/**
					 * @type{SDSC.lottery.slotmachine.config.SlotMachineConfigurationViewOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						vm.set('slotMachineConfigData', data);
					}
					v.setLoading(false);
				}
			)
	}
});