/**
 * Split Customer contract period controller
 *
 * @author Vivek
 * @since 09-10-2019
 */
Ext.define('PSAFS.view.admin.customerContractPeriodSplit.CustomerContractPeriodSplitController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerContractPeriodSplitController',

	requires: [
		'BC.i18n',
		'BC.utils.TaskUtils',
		'PSAFS.i18n'
	],

	onRender: function () {
		this.getContractPeriodCount();
	},

	onContractPeriodSplitCancelClick: function () {
		this.getView().destroy();
	},

	getContractPeriodCount: function () {
		var me = this,
			vm = me.getViewModel(),
			params = {
				userContext: BC.userContext,
				mandantContext: BC.User.mandantContext,
				customerContractTypeId: vm.get('contractTypeSelection') ? vm.get('contractTypeSelection').getId() : null
			};
		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readCustomerContractPeriodsToSplitCount.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: BC.userContext
				}
			})
			.then(function (result) {
				if (result.success) {
					vm.set('contractPeriodCount', result.data['periodCount']);
				}
			})
			.done();
	},

	onContractPeriodSplitOkClick: function () {
		var me = this,
			vm = me.getViewModel(),
			params = {
				customerContractTypeId: vm.get('contractTypeSelection') ? vm.get('contractTypeSelection').getId() : null,
				customerContractPeriodSplitStrategyType: vm.get('contractPeriodSplitStrategySelection').getData(),
				carModelMapping: vm.get('CarModelMappingText'),
				mandantContext: BC.User.mandantContext
			};
		BC.utils.TaskUtils.runAsyncTaskProcess({
			statusInterval: 3000,
			refreshType: 'wait',
			requestConfig: {
				url: 'admin/readSplitCustomerContractPeriodsAsyncProcess.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			},
			finishCallbackFn: function (result, success) {
				if (success) {
					Ext.Msg.alert(BC.i18n.text.common.dlg.info.TITLE, PSAFS.i18n.text.admin.msg.SPLITCUSTOMERCONTRACTCONDITIONSUCCESSMSG);
					me.getContractPeriodCount();
				}
			}
		});
	}
});