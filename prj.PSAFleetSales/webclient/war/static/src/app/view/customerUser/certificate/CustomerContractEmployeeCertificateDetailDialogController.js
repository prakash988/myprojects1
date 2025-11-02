/**
 * Customer Contract Employee Certificate Detail Dialog Controller
 *
 * @author adam.dressler
 * @since 08.03.2018
 */
Ext.define('PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateDetailDialogController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerContractEmployeeCertificateDetailDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.contract.ChangedCustomerContractEmployeeCertificateITOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel',
		'PSAFS.modelGen.customer.contract.NewCustomerContractEmployeeCertificateITOModel'
	],

	onCertificateDialogShow: function () {
		var view = this.getView(),
			vm = this.getViewModel(),
			customerContractEmployeeCertificateId = vm.get('customerContractEmployeeCertificateId'),
			url = customerContractEmployeeCertificateId ? 'customer/readCustomerContractEmployeeCertificateDetail.json' : 'customer/readNewCustomerContractEmployeeCertificate.json',
			dlgMode = customerContractEmployeeCertificateId ? BC.utils.BehaviorUtils.modes.view : BC.utils.BehaviorUtils.modes.create;

		view.getForm().reset();
		vm.set('employeeCertificateDialogMode', dlgMode);

		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: {
					customerContractEmployeeCertificateId: customerContractEmployeeCertificateId,
					mandantContext: vm.get('mandantContext')
				},
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/** @type {PSAFS.customer.contract.CustomerContractEmployeeCertificateDetailOTO/PSAFS.customer.contract.NewCustomerContractEmployeeCertificateForModificationOTO}  */
				var data = result.data,
					metadata = PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata;

				if (result.success && result.data) {

					vm.set('employeeCertificate', data);
					vm.set(metadata.customerContractEmployeeCertificateDeletionPermissionLevel.name, data.customerContractEmployeeCertificateDeletionPermissionLevel);
					vm.set(metadata.customerContractEmployeeCertificateModificationPermissionLevel.name, data.customerContractEmployeeCertificateModificationPermissionLevel);
					vm.set('currentCertificateInfo', Ext.String.format(
						PSAFS.i18n.text.customer.contract.employeececertificate.text.CURRENT_CERTIFICATE_INFO,
						data.currentEmployCertificateCount,
						data.maximalEmployCertificateCount
					));
					var employeeCertificationAccountStoreList = [];

					var availableEmployCertificateCount = data.maximalEmployCertificateCount - data.currentEmployCertificateCount;
					for (var i = 1; i <= availableEmployCertificateCount; i++) {
						employeeCertificationAccountStoreList.push({ id: i, text: i });
					}

					vm.getStore('employeeCertificationAccountStore').setData(employeeCertificationAccountStoreList);
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onCertificateDialogEdit: function () {
		this.getViewModel().set('employeeCertificateDialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCertificateDialogCancel: function () {
		var me = this,
			mode = this.getViewModel().get('employeeCertificateDialogMode');

		if (mode === BC.utils.BehaviorUtils.modes.edit) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.getViewModel().set('employeeCertificateDialogMode', BC.utils.BehaviorUtils.modes.view);
						me.onCertificateDialogShow();
					}
				}, {
					mandantContext: me.getViewModel().get('mandantContext')
				}
			);
		} else {
			this.getView().hide();
		}
	},

	onCertificateDialogClose: function () {
		var view = this.getView();

		if (view.hasListener('saveCertificate') && this.savedNewcertificate) {
			view.fireEvent('saveCertificate');
		}

		this.getViewModel().set('customerContractEmployeeCertificateId', null);
		this.getView().hide();
	},

	createChangedCustomerContractEmployeeCertificateITO: function () {
		var record = this.getViewModel().get('employeeCertificate'),
			/** @type PSAFS.customer.contract.ChangedCustomerContractEmployeeCertificateITO */
			ito = BC.utils.RecordUtils.getByTOMetadata(record, PSAFS.modelGen.customer.contract.ChangedCustomerContractEmployeeCertificateITOModel.metadata);

		return ito;
	},

	createNewCustomerContractEmployeeCertificateITO: function () {
		var record = this.getViewModel().get('employeeCertificate'),
			/** @type PSAFS.customer.contract.NewCustomerContractEmployeeCertificateITO */
			ito = BC.utils.RecordUtils.getByTOMetadata(record, PSAFS.modelGen.customer.contract.NewCustomerContractEmployeeCertificateITOModel.metadata);

		return ito;
	},

	onCertificateDialogSave: function () {
		var me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			params = vm.get('employeeCertificateDialogMode') === BC.utils.BehaviorUtils.modes.create
				? this.createNewCustomerContractEmployeeCertificateITO()
				: this.createChangedCustomerContractEmployeeCertificateITO(),
			url = vm.get('employeeCertificateDialogMode') === BC.utils.BehaviorUtils.modes.create
				? 'customer/createCustomerContractEmployeeCertificate.json'
				: 'customer/modifyCustomerContractEmployeeCertificate.json';
		params.mandantContext = vm.get('mandantContext');

		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				tContext: vm.get('tContext'),
				method: 'POST',
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					me.savedNewcertificate = true;

					if (view.hasListener('datachanged')) {
						view.fireEvent('datachanged');
					}

					if (vm.get('employeeCertificateDialogMode') === BC.utils.BehaviorUtils.modes.create) {
						vm.set('customerContractEmployeeCertificateId', result.data.id)
					}

					me.onCertificateDialogShow();
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onCertificateDelete: function () {
		var me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			customerContractEmployeeCertificateId = vm.get('customerContractEmployeeCertificateId');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT,
			function (choice) {
				if (choice === 'yes') {

					view.setLoading();

					BC.utils.RequestUtils
						.ajax({
							url: 'customer/deleteCustomerContractEmployeeCertificate.json',
							params: {
								customerContractEmployeeCertificateId: customerContractEmployeeCertificateId,
								mandantContext: vm.get('mandantContext')
							},
							tContext: vm.get('tContext'),
							context: {
								mandantContext: vm.get('mandantContext')
							}
						})
						.then(function (result) {
							if (result.success) {
								if (view.hasListener('datachanged')) {
									view.fireEvent('datachanged');
								}

								me.onCertificateDialogClose();
							}
						}).always(view.setLoading.bind(view, false))
						.done();
				}
			}
		);
	}
});