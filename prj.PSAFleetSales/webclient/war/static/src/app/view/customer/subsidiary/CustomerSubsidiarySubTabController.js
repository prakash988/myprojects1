/**
 * CustomerProfile SubTabController
 *
 * @author Adam.Dressler
 * @since 06.02.2018
 */
Ext.define('PSAFS.view.customer.subsidiary.CustomerSubsidiarySubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerSubsidiarySubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.modelGen.customer.ChangedCustomerSubsidiaryDataITOModel',
		'PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel'
	],

	onRefresh: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = {
				customerId: vm.get('customerId'),
				mandantContext: vm.get('mandantContext')
			};

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerSubsidiaryData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/** @type{PSAFS.customer.CustomerSubsidiaryDataOTO} data */
					var data = result.data;

					if (result.success && data) {
						vm.getStore('subsidiaryStore').setData(data.customerSubsidiaryList);
						vm.set('subsidiarySubTabRecord', data);

						vm.set(PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel.metadata.customerSubsidiaryDataModificationPermissionLevel.name,
							data.customerSubsidiaryDataModificationPermissionLevel);

						if (data.message){
							BC.utils.MessageUtils.showWarning(data.message, vm.get('mandantContext'));
						}

						vm.notify();
						view.refreshMode();
					}
				}
			).always(view.setLoading.bind(view, false))
			.done();
	},

	onEdit: function () {
		this.getViewModel().set('subsidiarySubTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onDialogOk: function () {
		var me = this,
			vm = this.getViewModel(),
			dlg = me.getView().getSubsidiaryDialog(),
			params = {
				customerId: vm.get('subsidiaryDetailRecord.customerName.id'),
				mandantContext: vm.get('mandantContext')
			};

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerSubsidyInfo.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					if (result.success) {
						if (vm.getStore('subsidiaryStore').findExact('customerId', result.data.customerId) === -1) {
							vm.getStore('subsidiaryStore').add(result.data);
						}
						dlg.hide();
					}
				}
			).always(dlg.setLoading.bind(dlg, false))
			.done()
	},

	onEditCancel: function () {
		var me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getViewModel().set('subsidiarySubTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}, {
			mandantContext: me.getViewModel().get('mandantContext')
		});
	},

	onDocumentClick: function (value) {
		var me = this;
		BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia",
			{ "docId": value.id },
			true,
			null,
			{ mandantContext: me.getViewModel().get('mandantContext') }
		);
	},

	onCancel: function () {
		this.getView().getSubsidiaryDialog().hide();
	},

	onNewSubsidiary: function () {
		this.getViewModel().set('subsidiaryDetailRecord', null);
		this.getView().getSubsidiaryDialog().show();
	},

	onRemoveSubsidiary: function () {
		var vm = this.getViewModel(),
			record = vm.get('subsidiaryGridSelection'),
			store = vm.getStore('subsidiaryStore');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
			if (choice === 'yes') {
				store.remove(record);
				record.destroy();
				vm.set('subsidiaryGridSelection', null);
			}
		});
	},

	/**
	 * @returns {PSAFS.customer.ChangedCustomerSubsidiaryDataITO}
	 */
	createChangedCustomerSubsidiaryDataITO: function (docId) {
		var vm = this.getViewModel(),
			formData = this.getViewModel().get('subsidiarySubTabRecord'),
			subsidiaryStore = vm.getStore('subsidiaryStore'),
			/** @type PSAFS.customer.ChangedCustomerSubsidiaryDataITO */
			ito;

		docId = docId || this.getViewModel().get('subsidiarySubTabRecord.externalCustomerSubsidiaryDocument.id');

		ito = BC.utils.RecordUtils.getByTOMetadata(formData, PSAFS.modelGen.customer.ChangedCustomerSubsidiaryDataITOModel.metadata);
		ito.externalCustomerSubsidiaryDocumentId = docId;
		ito.customerSubsidiaryList = [];

		subsidiaryStore.each(function (item) {
			ito.customerSubsidiaryList.push(item.get('customerId'))
		});

		ito['mandantContext'] = vm.get('mandantContext');

		return ito;
	},

	saveFn: function (docId) {
		var	me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			dlg = me.getView().getSubsidiaryDialog(),
			params = this.createChangedCustomerSubsidiaryDataITO(docId);

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/updateCustomerSubsidiaryData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					if (result.success) {
						me.getViewModel().set('subsidiarySubTabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
						view.fireEvent('dataChanged');
					}
				}
			).always(dlg.setLoading.bind(dlg, false))
			.done()
	},

	onSave: function () {
		var me = this,
			vm = this.getViewModel(),
			form = this.getView().down('bcFormPanel'),
			fileUpload = this.lookupReference('customerDocumentFileUploadField'),
			fileFieldValue = fileUpload.getFileField().getValue();

		if (fileUpload.hasFileForUpload() && !Ext.isEmpty(fileFieldValue)) {
			form.submit({
				clientValidation: true,
				url: 'system/insertDocument.upmedia',
				success: function (form, result) {
					if (result.result.success) {
						vm.set('CustomerDocumentData.document.id', result.result.data.id);
						me.saveFn(result.result.data.id);
					}
				}
			});
		} else {
			me.saveFn(null);
		}
	}
});