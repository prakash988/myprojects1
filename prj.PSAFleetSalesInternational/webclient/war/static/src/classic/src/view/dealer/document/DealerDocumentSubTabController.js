/**
 * DealerDocumentSubTab Controller
 *
 * @author Sreeraj Rajappan
 * @since 11-12-2017
 */
Ext.define('PSAFS.view.dealer.document.DealerDocumentSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsDealerDocumentSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.dealer.DealerDocumentBrowseViewOTOModel',
		'PSAFS.modelGen.resource.DataDocumentDetailOTOModel',
		'PSAFS.modelGen.resource.ChangedDataDocumentITOModel',
		'PSAFS.modelGen.resource.NewDataDocumentITOModel'
	],

	uses: [
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils'
	],


	onRefresh: function () {
		var vm = this.getViewModel();

		if (vm.getStore('dealerDocumentBrowseStore')) {
			vm.getStore('dealerDocumentBrowseStore').reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		var vm = this.getViewModel(),
			/** @type {PSAFS.dealer.DealerDocumentBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.dealer.DealerDocumentBrowseViewOTOModel.metadata.dataDocumentCreationPermissionLevel.name,
			d.dataDocumentCreationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.dealer.DealerDocumentBrowseViewOTOModel.metadata.dataDocumentListExportPermissionLevel.name,
			d.dataDocumentListExportPermissionLevel
		);
	},

	documentColumnRenderer: function (value, metaData, record) {
		var me = this,
			/** @type {PSAFS.resource.DataDocumentItemOTO} data */
			data = record.getData();

		if (Ext.isEmpty(value) || value === 0) {
			metaData.tdStyle = '';
			return '';
		} else {
			return BC.utils.LinkUtils.generateLink(value, function () {
				BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", {
					docId: data.documentId
				}, true, { mandantContext: me.getViewModel().get('mandantContext') });
			});
		}
	},

	onOpenNew: function () {
		var me = this,
			vm = me.getViewModel();

		vm.set('dealerDocumentId', null);
		vm.set('documentName', null);
		vm.set('fileUploadFieldValue', null);
		me.loadDetail(null, BC.utils.BehaviorUtils.modes.create)
	},

	onOpenDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.resource.DataDocumentItemOTO}
			 */
			selection = vm.get('selectedRecord').data;

		if (selection) {
			vm.set('dealerDocumentId', selection.dataDocumentId);
			me.loadDetail(selection.dataDocumentId, BC.utils.BehaviorUtils.modes.view);
		}
	},

	loadDetail: function (dealerDocumentId, mode) {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getDocumentDialog(),
			form = dlg.getForm(),
			url = mode === BC.utils.BehaviorUtils.modes.create ?
				'dealer/readDealerDocumentDetailForNewDealerDocument.json' : 'dealer/readDealerDocumentDetail.json',
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL,
			params = {};

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params = {
				dealerId: vm.get('dealerId'),
				mandantContext: vm.get('mandantContext')
			}
		} else {
			params = {
				dealerDocumentId: dealerDocumentId || vm.get('dealerDocumentId'),
				mandantContext: vm.get('mandantContext')
			}
		}

		vm.set('dealerDocumentId', dealerDocumentId);

		dlg.setTitle(PSAFS.i18n.text.document.title.DOCUMENT + " - " + modeLabel);
		dlg.show();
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
				/**
				 * @type {PSAFS.resource.DataDocumentDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {

					form.setValues(data);
					vm.set('dialogData', data);
					vm.set('dialogMode', mode);

					if (mode === BC.utils.BehaviorUtils.modes.create) {
						vm.set('dealerDocumentId', data.dataDocumentId);
					} else {
						if (Ext.isObject(data.document)) {
							vm.set('documentName', data.document.text);
							vm.set('documentId', data.document.id);
						} else {
							vm.set('documentName', null);
							vm.set('documentId', null);
							vm.set('fileUploadFieldValue', null);
						}
					}

					var documentModificationPermission = PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.dataDocumentModificationPermissionLevel.name,
						documentDeletePermission = PSAFS.modelGen.resource.DataDocumentDetailOTOModel.metadata.dataDocumentDeletionPermissionLevel.name;

					vm.set(documentModificationPermission, data.dataDocumentModificationPermissionLevel);
					vm.set(documentDeletePermission, data.dataDocumentDeletionPermissionLevel);

					vm.notify();
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCancel: function () {
		var me = this,
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode');

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			me.onCloseDialog();
		} else {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.loadDetail(vm.get('dealerDocumentId'), BC.utils.BehaviorUtils.modes.view);
					}
				}, {
					mandantContext: me.getViewModel().get('mandantContext')
				}
			);
		}
	},

	onSave: function () {
		var view = this.getView(),
			me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getDocumentDialog(),
			dlgMode = vm.get('dialogMode'),
			params = me.createDealerDocumentRequestParams(),
			url = dlgMode === BC.utils.BehaviorUtils.modes.edit ?
				'dealer/updateDealerDocument.json' : 'dealer/createDealerDocument.json';

		dlg.setLoading();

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

					if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
						me.loadDetail(vm.get('dealerDocumentId'), BC.utils.BehaviorUtils.modes.view);
					} else {
						me.loadDetail(result.data.id, BC.utils.BehaviorUtils.modes.view);
					}
					if (view.hasListener('datachanged')) {
						view.fireEvent('datachanged');
					}
				} else {
					BC.utils.MessageUtils.showRequestResult(result, { mandantContext: vm.get('mandantContext') });
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();

	},

	createDealerDocumentRequestParams: function () {
		var me = this,
			vm = me.getViewModel(),
			dlgMode = vm.get('dialogMode'),
			/**
			 * @type {PSAFS.resource.ChangedDataDocumentITO|PSAFS.resource.NewDataDocumentITO} params
			 */
			r,
			/**
			 * @type {PSAFS.resource.DataDocumentDetailOTO} dialogData
			 */
			dialogData = vm.get('dialogData');

		if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
			r = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.resource.ChangedDataDocumentITOModel.metadata);

		} else {
			r = BC.utils.RecordUtils.getByTOMetadata(dialogData, PSAFS.modelGen.resource.NewDataDocumentITOModel.metadata);
			r.dataId = vm.get('dealerId');
		}
		r['mandantContext'] = vm.get('mandantContext');
		return r;
	},

	onEdit: function () {
		var me = this,
			vm = me.getViewModel(),
			documentName = vm.get('documentName'),
			dlg = me.getView().getDocumentDialog();

		if (!Ext.isEmpty(documentName)) {
			vm.set('fileUploadFieldValue', documentName);
		}

		vm.set('documentOriginalName', documentName);
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);

		dlg.setTitle(PSAFS.i18n.text.document.title.DOCUMENT + " - " + BC.i18n.text.common.btn.edit.LABEL);
	},

	onDelete: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getDocumentDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				dlg.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'dealer/deleteDealerDocument.json',
						params: {
							dealerDocumentId: vm.get('dealerDocumentId'),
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

	onUploadDisplayFieldRender: function (value) {
		var me = this;
		if (value) {
			return BC.utils.LinkUtils.generateLink(value, BC.utils.ResourceUtils.downloadFile.bind(null,
				'system/readDocument.downmedia',
				{ docId: this.getViewModel().get('documentId') },
				true, { mandantContext: me.getViewModel().get('mandantContext') }
			));
		}

		return BC.i18n.text.common.msg.noAttachedDocument.TEXT;
	},

	onCloseDialog: function () {
		this.getView().getDocumentDialog().hide();
	}
});