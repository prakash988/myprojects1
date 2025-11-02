/**
 * Customer document browse subtab controller
 *
 * @author adam.dressler
 * @since 05.02.2018
 */
Ext.define('PSAFS.view.customer.document.CustomerDocumentBrowseSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerDocumentBrowseSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.ChangedCustomerDocumentITOModel',
		'PSAFS.modelGen.customer.CustomerDocumentBrowseViewOTOModel',
		'PSAFS.modelGen.resource.DataDocumentDetailOTOModel'
	],

	onRefresh: function () {
		var store = this.getViewModel().getStore('customerDocumentBrowseStore');
		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onCustomerDocumentBrowseStoreLoad: function (store, data) {
		this.getViewModel().set(
			PSAFS.modelGen.customer.CustomerDocumentBrowseViewOTOModel.metadata.dataDocumentCreationPermissionLevel.name,
			data.data.dataDocumentCreationPermissionLevel
		);
	},

	onOpenNew: function () {
		var vm = this.getViewModel(),
			dlg = this.getView().getCustomerDocumentDialog();

		dlg.getForm().reset();
		vm.set('dealerDocumentId', null);
		this.loadDetail(null, BC.utils.BehaviorUtils.modes.create)
	},

	onOpenDetail: function () {
		/**@type {PSAFS.resource.DataDocumentItemOTO}*/
		var selection = this.getViewModel().get('selectedRecord').data;

		if (selection) {
			this.loadDetail(selection.dataDocumentId, BC.utils.BehaviorUtils.modes.view);
		}
	},

	documentColumnRenderer: function (value, metaData, record) {
		var me = this,
			/** @type {PSAFS.resource.DataDocumentItemOTO} data */
			data = record.getData();

		if (Ext.isEmpty(value) || value === 0) {
			metaData.tdStyle = '';
			return '';
		}
		else {
			return BC.utils.LinkUtils.generateLink(value, function () {
				BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia", {
					docId: data.documentId
				}, true, null, { mandantContext: me.getViewModel().get('mandantContext') });
			});
		}
	},

	onCloseDialog: function () {
		this.getView().getCustomerDocumentDialog().hide();
	},

	loadDetail: function (customerDocumentId, mode) {
		var me = this,
			vm = me.getViewModel(),
			url = mode === BC.utils.BehaviorUtils.modes.create ?
				'customer/readCustomerDocumentDetailForNewCustomerDocument.json' : 'customer/readCustomerDocumentDetail.json',
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL,
			params = {};

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params = {
				customerId: vm.get('customerId'),
				mandantContext: vm.get('mandantContext')
			}
		}
		else {
			params = {
				customerDocumentId: customerDocumentId || vm.get('customerDocumentData.dataDocumentId'),
				mandantContext: vm.get('mandantContext')
			}
		}

		vm.set('dialogMode', mode);
		var dlg = me.getView().getCustomerDocumentDialog();

		dlg.show();
		dlg.setTitle(PSAFS.i18n.text.document.title.DOCUMENT + " - " + modeLabel);
		dlg.setLoading(true);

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
				/** @type {PSAFS.resource.DataDocumentDetailOTO} data */
				var data = result.data;
				if (result.success && data) {

					if (mode !== BC.utils.BehaviorUtils.modes.create) {
						data.document = data.document || {};
					}

					vm.set('customerDocumentData', data);

					var documentModificationPermission = PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.dataDocumentModificationPermissionLevel.name,
						documentDeletePermission = PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.dataDocumentDeletionPermissionLevel.name;

					vm.set(documentModificationPermission, data.dataDocumentModificationPermissionLevel);
					vm.set(documentDeletePermission, data.dataDocumentDeletionPermissionLevel);

					vm.notify();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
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

	onEdit: function () {
		var dlg = this.getView().getCustomerDocumentDialog();

		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
		dlg.setTitle(PSAFS.i18n.text.document.title.DOCUMENT + " - " + BC.i18n.text.common.btn.edit.LABEL);
	},

	onCancel: function () {
		var me = this,
			vm = this.getViewModel(),
			dialogMode = vm.get('dialogMode');

		if(dialogMode === BC.utils.BehaviorUtils.modes.create){
			me.onCloseDialog();
		}
		else{
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.loadDetail(vm.get('dealerDocumentId'), BC.utils.BehaviorUtils.modes.view);
					}
				}, {
					mandantContext: vm.get('mandantContext')
				}
			);
		}
	},

	onDelete: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getCustomerDocumentDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, PSAFS.i18n.text.customer.document.msg.DELETEDOCUMENT, function (button) {
			if (button === 'yes') {

				dlg.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'customer/deleteCustomerDocument.json',
						params: {
							customerDocumentId: vm.get('customerDocumentData.dataDocumentId'),
							mandantContext: vm.get('mandantContext')
						},
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {
							me.onCloseDialog();
							me.onRefresh();
						}
					}).always(dlg.setLoading.bind(dlg, false))
					.done();
			}
		});
	},

	onSave: function () {
		var me = this,
			vm = me.getViewModel(),
			view = this.getView(),
			dlg = view.getCustomerDocumentDialog(),
			form = dlg.getForm(),
			dlgMode = vm.get('dialogMode'),
			url = dlgMode === BC.utils.BehaviorUtils.modes.edit ? 'customer/updateCustomerDocument.json' : 'customer/createCustomerDocument.json';

		dlg.setLoading();

		var saveFn = function (idDoc) {
			var params = me.createChangedCustomerDocumentITO(idDoc);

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
					if (result.success) {
						view.fireEvent('dataChanged');
						if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
							me.loadDetail(vm.get('customerDocumentData.dataDocumentId'), BC.utils.BehaviorUtils.modes.view);
						} else {
							me.loadDetail(result.data.id, BC.utils.BehaviorUtils.modes.view);
						}

						me.onRefresh();
					}
					else {
						BC.utils.MessageUtils.showRequestResult(result, { mandantContext: vm.get('mandantContext') });
					}

				}).always(dlg.setLoading.bind(dlg, false))
				.done();
		};

		var fileUpload = this.lookupReference('customerDocumentFileUploadField'),
			fileFieldValue = fileUpload.getFileField().getValue();

		if (fileUpload.hasFileForUpload() && !Ext.isEmpty(fileFieldValue)) {
			form.submit({
				clientValidation: true,
				url: 'system/insertDocument.upmedia',
				success: function (form, result) {
					if (result.result.success) {
						vm.set('customerDocumentData.document.id', result.result.data.id);
						saveFn(result.result.data.id);
					}
				}
			});
		} else {
			saveFn(null, dlgMode);
		}
	},

	/**
	 * @returns {PSAFS.customer.ChangedCustomerDocumentITO}
	 */
	createChangedCustomerDocumentITO: function (idDoc) {
		var me = this,
			vm = me.getViewModel(),
			customerDocumentData = vm.get('customerDocumentData'),
			/** @type {PSAFS.customer.ChangedCustomerDocumentITO} ito */
			ito;

		ito = BC.utils.RecordUtils.getByTOMetadata(customerDocumentData, PSAFS.modelGen.customer.ChangedCustomerDocumentITOModel.metadata);

		ito['mandantContext'] = vm.get('mandantContext');
		ito.documentId = idDoc || vm.get('customerDocumentData.document.id');
		ito.isInternal = customerDocumentData.isInternal || false;
		ito.dataId = vm.get('customerId');

		return ito;
	}
});