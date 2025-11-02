/**
 * TODO - add description
 *
 * @author User
 * @since 17-09-2019
 */
Ext.define('PSAFS.view.customCarModelDialog.CustomCarModelDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomCarModelDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.MessageUtils'
	],

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			carModelBody = v.down('psafsCarModelBody'),
			mode = vm.get('customCarModelDialogMode');

		if (!carModelBody.isFormValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var carModelOTO = carModelBody.createCarModelOTO(),
			carModelITO = carModelBody.createCarModelITO();

		v.fireEvent('save', mode, carModelOTO, carModelITO);

		v.destroy();
	},

	onCancel: function () {
		var me = this,
			v = me.getView(),
			vm = this.getViewModel();

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (btn) {
			if (btn === 'yes') {
				v.destroy();
			}
		});
	},

	/**
	 *
	 * @param {String | null} customerContractConditionCarModelId
	 * @param {String | null} customerContractId
	 * @param {String | null} customerContractPeriodId
	 * @param {String | null} customerContractConditionId
	 */
	readCarModelData: function (customerContractConditionCarModelId, customerContractId, customerContractPeriodId, customerContractConditionId) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = (customerContractConditionCarModelId) ? 'customer/readCustomerContractCarModelDetail.json' : 'customer/readCarModelDetailForNew.json',
			params;

		if (customerContractConditionCarModelId) {
			params = {
				customerContractId: customerContractId,
				customerContractPeriodId: customerContractPeriodId,
				customerContractConditionCarModelId: customerContractConditionCarModelId
			}
		} else {
			params = {
				customerContractId: customerContractId,
				customerContractPeriodId: customerContractPeriodId,
				customerContractConditionId: customerContractConditionId
			}
		}


		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.admin.CarModelDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					v.down('psafsCarModelBody').setCarModelDetail(data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	}
});