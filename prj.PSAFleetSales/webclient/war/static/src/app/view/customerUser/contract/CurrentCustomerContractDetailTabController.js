/**
 * Current Customer Contract Detail Controller
 *
 * @author adam.dressler
 * @since 07.03.2018
 */
Ext.define('PSAFS.view.customerUser.contract.CurrentCustomerContractDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCurrentCustomerContractDetailTabController',

	requires: [
		'BC.utils.DateUtils',
		'BC.utils.DateUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.contract.CurrentCustomerContractDetailOTOModel'
	],

	onRefresh: function () {
		var view = this.getView(),
			metadata = PSAFS.modelGen.customer.contract.CurrentCustomerContractDetailOTOModel.metadata,
			vm = this.getViewModel();

		view.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCurrentCustomerContractDetail.json',
				tContext: vm.get('tContext'),
				viewModel: vm.get,
				params: { mandantContext: vm.get('mandantContext') },
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/** @type{PSAFS.customer.contract.CurrentCustomerContractDetailOTO} data */
				var data = result.data;

				if (result.success && data) {
					vm.set('contractState', data.contractState.id);
					vm.set('currentCustomerContractDetail', data);
					vm.set(metadata.currentCustomerContractAppendixAReportGenerationPermissionLevel.name, data.currentCustomerContractAppendixAReportGenerationPermissionLevel);
					vm.set(metadata.customerContractEmployeeCertificateCreationPermissionLevel.name, data.customerContractEmployeeCertificateCreationPermissionLevel);
					vm.getStore('CarModelBonusListStore').setData(data.carModelBonusList);
					vm.set('validitySinceUntil', PSAFS.i18n.text.customer.contract.field.label.VALIDITY + ' '
						+ BC.utils.DateUtils.formatDate(data.validSince) + ' '
						+ PSAFS.i18n.text.common.date.field.label.TO + ' '
						+ BC.utils.DateUtils.formatDate(data.validUntil))
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onGenerateCustomerContractAppendixAReport: function () {
		var vm = this.getViewModel();

		BC.utils.ResourceUtils.generateAndDownloadDocument({
			tContext: vm.get('tContext'),
			context: { mandantContext: vm.get('mandantContext') },
			requestConfig: {
				url: 'customer/generateCurrentCustomerContractAppendixAReport.json',
				params: {
					mandantContext: vm.get('mandantContext')
				}
			}
		}, true);
	},

	onCreateCertification: function () {
		var me = this,
			dlg = this.getView().getDetailDialog();

		dlg.addListener('saveCertificate', function () {
			me.onRefresh()
		});

		dlg.show()
	}
});