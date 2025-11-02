/**
 * Customer Contract Employee Certificate Browse Tab Controller
 *
 * @author adam.dressler
 * @since 08.03.2018
 */
Ext.define('PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerContractEmployeeCertificateBrowseTabController',

	requires: [
		'PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateBrowseViewOTOModel'
	],

	onRefresh: function () {
		var store = this.getViewModel().getStore('carModelBonusListStore');

		if (store) {
			store.reload();
		}
	},

	onCreateCertification: function () {
		var me = this,
			dlg = this.getView().getDetailDialog();

		dlg.addListener('datachanged', function () {
			me.onRefresh()
		});

		dlg.show()
	},

	onCertificateDetail: function () {
		var me = this,
			dlg = this.getView().getDetailDialog(),
			vm = this.getViewModel(),
			customerContractEmployeeCertificateId = vm.get('selectedCertificationRecord.customerContractEmployeeCertificateId');

		if (customerContractEmployeeCertificateId){
			dlg.addListener('datachanged', function () {
				me.onRefresh()
			});
			dlg.getViewModel().set('customerContractEmployeeCertificateId', customerContractEmployeeCertificateId);
			dlg.show()
		}
	},

	onCarModelBonusListStoreResponseData: function (store, data) {
		var vm = this.getViewModel(),
			/** @type {PSAFS.customer.contract.CustomerContractEmployeeCertificateBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateBrowseViewOTOModel.metadata.customerContractEmployeeCertificateListExportPermissionLevel.name,
			d.customerContractEmployeeCertificateCreationPermissionLevel
		);
	},

	modifyCustomerContractEmployeeCertificateIsUsed: function (customerContractEmployeeCertificateId, isUsed) {
		var vm = this.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/modifycustomerContractEmployeeCertificateIsUsed.json',
				params: {
					isUsed: isUsed,
					customerContractEmployeeCertificateId: customerContractEmployeeCertificateId,
					mandantContext: vm.get('mandantContext')
				},
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
	}
});