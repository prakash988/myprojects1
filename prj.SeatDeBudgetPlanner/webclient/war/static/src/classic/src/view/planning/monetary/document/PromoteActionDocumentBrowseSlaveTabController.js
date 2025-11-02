/**
 * PromoteAction Documnent
 *
 * @author priyanka.khatawate
 * @since 03-08-2019
 */
Ext.define('SDBP.view.planning.monetary.document.PromoteActionDocumentBrowseSlaveTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPromoteActionDocumentBrowseSlaveTabController',

	requires: [
		'SDBP.i18n'
	],


	uses: [
		'BC.utils.RecordUtils',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('promoteActionDocumentBrowseStore').reload();
	},

	loadDetail: function (promoteActionDocumentId) {

		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			dlg = view.getDocumentDialog(),
			form = dlg.getForm();

		dlg.setTitle(SDBP.i18n.text.BEMERKUNGEN_DOKUMENTE + " - " + BC.i18n.text.common.btn.details.LABEL);
		dlg.setLoading(true);
		dlg.show();
		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/readPromoteActionDocumentDetail.json',
				params: {
					promoteActionDocumentId: promoteActionDocumentId
				}
			})
			.then(function (result) {

				/**
				 * @type{SDBP.planning.monetary.action.document.PromoteActionDocumentDetailOTO}
				 */
				var data = result.data;

				if (result.success && data) {

					form.setValues(data);

					vm.set('dataDocumentId', data.dataDocumentId);
					vm.set('changeTimestamp', data.changeTimestamp);
					vm.set('documentDescription', data.description);
					vm.set('promoteActionVersion', data.promoteActionVersion);
					vm.set('document', data.document);

					var modificationPermissionLevelName = SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.dataDocumentModificationPermissionLevel.name,
						deletionPermissionLevelName = SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.dataDocumentDeletionPermissionLevel.name;

					vm.set(modificationPermissionLevelName, data.dataDocumentModificationPermissionLevel);
					vm.set(deletionPermissionLevelName, data.dataDocumentDeletionPermissionLevel);
					vm.notify();
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onOpenDetail: function () {
		var me = this,
			dlg = me.getView().getDocumentDialog(),
			/**
			 * @type {SDBP.planning.monetary.action.PromoteActionDocumentItemOTO}
			 */
			selection = me.getViewModel().get('selectedRecord').data;

		dlg.setLoading();

		if (selection) {

			me.loadDetail(selection.dataDocumentId);
		}

		dlg.setLoading(false);
	},

	onEdit: function () {
		var me = this,
			vm = me.getViewModel();

		me.getView().getDocumentDialog().setTitle(SDBP.i18n.text.BEMERKUNGEN_DOKUMENTE + " - " + BC.i18n.text.common.btn.edit.LABEL);

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getDocumentDialog(),
			form = dlg.getForm(),
			dlgMode = dlg.getMode();

		if (!form.isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return; // submit canceled
		}

		dlg.setLoading(true);

		var failureFn = function () {
			dlg.setLoading(false);
		};

		var saveFn = function (idDoc) {
			/**
			 *
			 * @type {SDBP.resource.ChangedDataDocumentITO} params
			 */
			var params = {};

			if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {


				params.changeTimestamp = vm.get('changeTimestamp');
				params.dataDocumentId = vm.get('dataDocumentId');
				params.description = vm.get('documentDescription');
				params.documentId = idDoc;
				params.promoteActionVersionId = BC.utils.RecordUtils.idOf(vm.get('promoteActionVersion'));

				BC.utils.RequestUtils
					.ajax({
						url: 'promoteAction/updatePromoteActionDocument.json',
						params: params
					})
					.then(function (result) {
						if (result.success) {
							me.onRefresh();
							me.loadDetail(vm.get('dataDocumentId'));
						} else {
							dlg.setLoading(false);
							BC.utils.MessageUtils.showRequestResult(result);
						}
					}, dlg.setLoading.bind(dlg, false))
					.done();
			} else if (dlgMode === BC.utils.BehaviorUtils.modes.create) {

				/**
				 * @type {SDBP.resource.NewDataDocumentITO} params
				 */
				var newParams = {};
				newParams.dataId = BC.utils.RecordUtils.idOf(vm.get('promoteActionVersion'));
				newParams.description = vm.get('documentDescription');
				newParams.documentId = idDoc;

				BC.utils.RequestUtils
					.ajax({
						url: 'promoteAction/createPromoteActionDocument.json',
						params: newParams
					})
					.then(function (result) {
						if (result.success) {
							me.onRefresh();
							me.loadDetail(result.data.id);
						} else {
							dlg.setLoading(false);
						}
					}, dlg.setLoading.bind(dlg, false))
					.done();
			}
		};

		var document = vm.get('document');

		if (dlgMode !== BC.utils.BehaviorUtils.modes.view) {
			if (!Ext.isEmpty(document) && document.hasOwnProperty('id')) {
				saveFn(document.id);
			} else {
				saveFn(null);
			}
		}

	},

	onOpenNew: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			dlg = view.getDocumentDialog(),
			form = dlg.getForm();

		dlg.setTitle(SDBP.i18n.text.BEMERKUNGEN_DOKUMENTE + " - " + (BC.i18n.text.common.btn.neu.LABEL));
		dlg.setLoading(true);
		dlg.show();

		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/readPromoteActionDocumentDetailForNewDocument.json',
				params: {
					promoteActionVersionId: vm.get('promoteActionVersionId')
				}
			})
			.then(function (result) {

				/**
				 * @type{SDBP.planning.monetary.action.document.PromoteActionDocumentDetailOTO}
				 */

				var data = result.data;
				if (result.success && data) {
					form.setValues(data);

					vm.set('dataDocumentId', data.dataDocumentId);
					vm.set('changeTimestamp', data.changeTimestamp);
					vm.set('promoteActionVersion', data.promoteActionVersion);

					var modificationPermissionLevelName = SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.dataDocumentModificationPermissionLevel.name,
						deletionPermissionLevelName = SDBP.modelGen.planning.monetary.action.document.PromoteActionDocumentDetailOTOModel.metadata.dataDocumentDeletionPermissionLevel.name;

					vm.set(modificationPermissionLevelName, data.dataDocumentModificationPermissionLevel);
					vm.set(deletionPermissionLevelName, data.dataDocumentDeletionPermissionLevel);
					// Synchronously evaluate the permission formulae before mode binding
					vm.notify();
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	dateRendererColumn: function (val) {
		return val;
	},

	onCancel: function () {
		var me = this,
			vm = me.getViewModel(),
			dataDocumentId = vm.get('dataDocumentId');

		me.loadDetail(dataDocumentId);
	},

	onCloseDialog: function () {
		this.getView().getDocumentDialog().hide();
	},

	onDelete: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getDocumentDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {

				dlg.setLoading(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'promoteAction/deletePromoteActionDocument.json',
						params: {
							promoteActionDocumentId: vm.get('dataDocumentId'),
							changeTimestamp: vm.get('changeTimestamp')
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

	documentColumnRenderer: function (value, metaData, record) {
		/**
		 * @type {SDBP.planning.monetary.action.PromoteActionDocumentItemOTO} data
		 */
		var data = record.getData();

		if (Ext.isEmpty(value) || value === 0) {
			metaData.tdStyle = '';

			return '';
		} else {

			return BC.utils.LinkUtils.generateLink(value, function () {
				BC.utils.ResourceUtils.downloadDocument('system/readDocument.downmedia', {
					docId: data.documentId
				}, true);
			});
		}
	},

	onDocumentClick: function (value) {
		BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia",
			{ "docId": value.id },
			true);
	}
});
