/**
 * Slot Machine Period Rules Sub Tab Controller
 *
 * @author Divya Sharma
 * @since 27-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.rules.SlotMachinePeriodRulesSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePeriodRulesSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRulesDefinitionDataITOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			params = { slotMachinePeriodId: vm.get('slotMachinePeriodId') };

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/readSlotMachineRulesDefinitionData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					v.setLoading(false);
					/**
					 * @type{SDSC.lottery.slotmachine.config.SlotMachineRulesDefinitionDataOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						vm.set('periodRulesData', data);
					}
				}
			);
	},

	onSave: function () {

		if (!this.getView().child('form').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			itoMetadata = SDSC.modelGen.lottery.slotmachine.config.SlotMachineRulesDefinitionDataITOModel.metadata,
			periodRulesData = vm.get('periodRulesData'),
			params;

		v.setLoading(true);

		params = BC.utils.RecordUtils.getByTOMetadata(periodRulesData, itoMetadata);
		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/modifySlotMachineRulesDefinitionData.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('periodRulesMode', BC.utils.BehaviorUtils.modes.view);
				} else {
					me.manageErrorFromServer(result);
				}
				v.setLoading(false);
			})
			.done();

	},

	/**
	 * If the result of communication with server is not success server can send the localized msg and optionally a name of affected field
	 * then PL attempts to find this field and marks it as invalid + assigns the error msg to it
	 * @param {RequestResponse} result
	 */
	manageErrorFromServer: function (result) {
		if (result.affectedFieldName) {
			var field = this.getView().down('[isFormField][name=' + result.affectedFieldName + ']');
			if (field) {
				field.markInvalid(result.msg[0]);
			}
		}
	},

	onCancel: function () {
		this.getViewModel().set('periodRulesMode', BC.utils.BehaviorUtils.modes.view);
		this.getViewModel().set('periodRulesData', null);
	},

	onEdit: function () {
		this.getViewModel().set('periodRulesMode', BC.utils.BehaviorUtils.modes.edit);
	}
});