/**
 * Anfrage detail - Bezüge subtab controller
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.freigabe.AnfrageFreigabeSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.hdsmAnfrageFreigabeSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'HDSM.utils.Record'
	],

	uses: [
		'HDSM.modelGen.anfrage.AnfrageBezugInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageBezugItemITOModel',
		'HDSM.modelGen.anfrage.AnfrageBezugRequestITOModel',
		'HDSM.modelGen.anfrage.AnfrageFreigabeItemITOModel'
	],

	bezugNodeId: 0,
	freigabeNodeId: 0,

	onRefresh: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.AnfrageBasicInfoRequestITO */
			params = {};

		if (!vm.get('anfrageButton')) {

			params.idAnfrage = vm.get('idAnfrage');
			params.idHaendler = dataAnfrage.idHaendler;
			params.anlass = dataAnfrage.anlass;
			params.istAnfrage = dataAnfrage.istAnfrage;

			params = BC.utils.RequestUtils.encodeRequestParams(params);

			view.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrage/readBezug.json',
					tContext: vm.get('tContext'),
					params: params
				})
				.then(function (result) {
					/** @type HDSM.anfrage.AnfrageBezugInfoOTO */
					var data = result.data;

					if (result.success && data) {
						vm.set('selectedCheckcolumn', []);
						vm.set('isNotCheckedAuswahl', true);
						vm.set('permissions.' + HDSM.modelGen.anfrage.AnfrageBezugInfoOTOModel.metadata.importPermission.name, data.importPermission);
						vm.set('permissions.bezugemodifyPermission', data.modifyPermission);


						vm.get('bezugStore').loadData(data.bezugList);
						vm.set('selectedFreigabeRecord', null);
						view.refreshMode();
					}
				})
				.always(view.setLoading.bind(view,false))
				.done();
		}

		vm.set('anfrageButton', false);
	},

	onAnlassChange: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.AnfrageBasicInfoRequestITO */
			params = {};

		params.idAnfrage = vm.get('idAnfrage');
		params.idHaendler = dataAnfrage.idHaendler;
		params.anlass = dataAnfrage.anlass;

		params = BC.utils.RequestUtils.encodeRequestParams(params);

		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readDefaultFreigabe.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageFreigabeItemOTO[] */
				var data = result.data;

				if (result.success && data) {
					for (var i = 0; i < data.length; i++) {
						data[i].idAnfrageEinzelfreigabe = --me.freigabeNodeId;
					}
					vm.get('freigabeStore').removeAll();
					vm.get('freigabeStore').loadData(data, true);
					vm.get('freigabeStore').getData().each(function (r) {
						r.phantom = true;
					});
					vm.set('selectedFreigabeRecord', null);

					view.refreshMode();
				}
			})
			.always(view.setLoading.bind(view,false))
			.done();
	},

	onDblBezugClick: function () {
		var me = this,
			vm = me.getViewModel();

		if (vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.view) {
			this.onOpenBezugDetail();
		} else /*if (!vm.get('bezugEditButtonBehavior.hidden') && !vm.get('bezugEditButtonBehavior.disabled'))*/ {
			this.onEditBezugDetail();
		}
	},

	onOpenBezugDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getBezugDialog();

		vm.set('bezugDialogMode', BC.utils.BehaviorUtils.modes.view);
		vm.set('bezugDialogTitleSuffix', BC.i18n.text.common.btn.details.LABEL);

		dialog.show();
	},

	onNewBezugDetail: function (btn) {
		let me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getBezugDialog(),
			/** @type HDSM.anfrage.AnfrageBezugItemOTO */
			defaults = {};

		// Generate an id < 0
		defaults.idAnfrageBezug = --me.bezugNodeId;
		defaults.bezugType = {};

		this.createEntry('selectedBezugRecord', 'bezugStore', defaults, btn);

		vm.set('bezugDialogMode', BC.utils.BehaviorUtils.modes.create);
		vm.set('bezugDialogTitleSuffix', BC.i18n.text.common.btn.neu.LABEL);
		dialog.show();
	},

	createEntry: function (recordName, storeName, defaults, cmp) {
		var vm = this.getViewModel(),
			store = vm.get(storeName),
			record = store.getModel().create();

		record.set(defaults);

		store.insert(0, record);
		vm.set(recordName, record);
		cmp.up('grid').getView().scrollRowIntoView(0);
	},

	onEditBezugDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedBezugRecord'),
			dialog = me.getView().getBezugDialog();

		vm.set('bezugDialogMode', BC.utils.BehaviorUtils.modes.edit);
		vm.set('bezugDialogTitleSuffix', BC.i18n.text.common.btn.edit.LABEL);

		// the backup of edited record in case of cancel editing (onBezugDialogCancel)
		// it is not possible to use record function beginEdit() here because that causes
		// malfunction of radio groups bindings and appropriate setting of bezug dialog
		vm.set('selectedBezugRecordBackup', selectedRecord.getData());

		dialog.show();
	},

	onDeleteBezugDetail: function () {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedBezugRecord');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
			if (choice === 'yes') {
				vm.get('bezugStore').remove(selectedRecord);
				vm.set('selectedBezugRecord', null);
				if (vm.get('wizard')) {
					view.fireEvent('bezugchange', true);
				} else {
					me.refreshWertigkeitSubTab();
				}
			}
		});
	},

	onBezugDialogOkAndNew: function () {
		this.onBezugDialogOk('next');
	},

	onBezugDialogOk: function (next) {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBezugItemOTO */
			selectedRecord = vm.get('selectedBezugRecord').getData(),
			dialog = me.getView().getBezugDialog(),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.AnfrageBezugRequestITO */
			bezugRequest = BC.utils.RecordUtils.getByTOMetadata(selectedRecord, HDSM.modelGen.anfrage.AnfrageBezugRequestITOModel.metadata);


		if (vm.get('bezugDialogMode') === BC.utils.BehaviorUtils.modes.view) {
			dialog.hide();
		} else {
			bezugRequest.idAnfrage = vm.get('idAnfrage');
			bezugRequest.idHaendler = dataAnfrage.idHaendler;
			bezugRequest.anlass = dataAnfrage.anlass;

			bezugRequest = BC.utils.RequestUtils.encodeRequestParams(bezugRequest);

			view.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrage/checkBezugItem.json',
					tContext: vm.get('tContext'),
					params: bezugRequest
				})
				.then(function (result) {
					/** @type HDSM.anfrage.AnfrageBezugItemOTO */
					let data = result.data;

					if (result.success && data) {
						data.hNummer = data.hnummer;
						vm.get('selectedBezugRecord').set(data);

						if (vm.get('wizard')) {
							view.fireEvent('bezugchange', true);
						} else if (view.up('hdsmAnfrageDetailTab').down('hdsmAnfrageWertigkeitSubTab')) {
							me.refreshWertigkeitSubTab();
						}
						if (next === 'next') {
							// create next one Bezug
							me.onNewBezugDetail(view.lookupReference('newBezugButton'));
						} else {
							dialog.hide();
						}
					}
				})
				.always(view.setLoading.bind(view,false))
				.done();
		}
	},

	onBezugDialogCancel: function () {
		var me = this,
			vm = me.getViewModel(),
			backup = vm.get('selectedBezugRecordBackup'), // backup of edited record - see the onEditBezugDetail
			dialog = me.getView().getBezugDialog();

		if (vm.get('bezugDialogMode') === BC.utils.BehaviorUtils.modes.create) {
			vm.get('bezugStore').remove(vm.get('selectedBezugRecord'));
			vm.set('selectedBezugRecord', null);
		} else if (vm.get('bezugDialogMode') === BC.utils.BehaviorUtils.modes.edit) {
			vm.get('selectedBezugRecord').set(backup);
			vm.set('selectedBezugRecordBackup', null);
		}
		dialog.hide();
	},

	onBezugTypeRender: function (value) {
		if (Ext.isObject(value)) {
			if (value.text) {
				return value.text
			}
		}
		return '';
	},

	onBezugDetailRender: function (value, metaData, record) {
		//console.log('onBezugDetailRender', arguments);
		/** @type HDSM.anfrage.AnfrageBezugItemOTO */
		const recData = record.getData();
		const //bezugTypeEnum = HDSM.EnumMetadata.anfrage.AnfrageBezugType.constants,
			bezugType = recData.bezugType,
			bezugDetail = recData.bezugDetail || '';

		if (record && bezugType) {
			return BC.utils.LinkUtils.generateLink(bezugDetail, function () {
				BC.utils.MessageUtils.showNotYetImplementedWarning();
			}, bezugDetail);

		}
	},

	// onFormDownload: function () {
	// 	this.downloadDocument('anfrage/readFormularDocument.downmedia');
	// },

	onBezugImport: function () {
		let me = this,
			dialog = me.getView().getBezugImportDialog();
		dialog.show();
	},

	onInZwischenablagekopieren: function () {
		const me = this,
			vm = me.getViewModel(),
			selectedCheckcolumn = vm.get('selectedCheckcolumn');

		var copyText = [];
		for (let i = 0; i < selectedCheckcolumn.length; i++) {
			if (selectedCheckcolumn[i].data.kommNr && selectedCheckcolumn[i].data.kommNrJahr) {
				copyText += selectedCheckcolumn[i].data.kommNr + '-' + selectedCheckcolumn[i].data.kommNrJahr + '-' + selectedCheckcolumn[i].data.bid + '\n';
			}
		}

		let textArea = document.createElement("textarea");
		textArea.value = copyText;
		document.body.appendChild(textArea);
		textArea.focus();
		textArea.select();
		try {
			document.execCommand('copy');
		} catch (err) {
			Ext.log.error('Unable to copy', err);
		}
	},

	onHelpClick: function () {
		this.downloadDocument('anfrage/readSampleDocument4Import.downmedia');
	},

	onBezugImportDialogOk: function () {
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			dlg = view.getBezugImportDialog(),
			uploadValue = vm.get('uploadValue'),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.AnfrageBezugImportRequestITO */
			params = {};

		params.idAnfrage = vm.get('idAnfrage');
		params.idHaendler = dataAnfrage.idHaendler;
		params.anlass = dataAnfrage.anlass;
		params.idDocument = uploadValue && uploadValue.id;

		params = BC.utils.RequestUtils.encodeRequestParams(params);

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/importBezuege.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageBezugImportInfoOTO */
				let data = result.data;

				if (result.success && data) {
					if (!Ext.isEmpty(data.infoMessageList)) {
						BC.utils.MessageUtils.showMsgBox({
							msg: data.infoMessageList.join('<br>'),
							type: BC.utils.MessageUtils.types.INFO
						});
					}
					for (let i = 0; i < data.bezugList.length; i++) {
						data.bezugList[i].idAnfrageBezug = --me.bezugNodeId;
					}
					vm.get('bezugStore').loadData(data.bezugList, true);
					vm.get('bezugStore').getData().each(function (r) {
						if (r.getId() < 0) {
							r.phantom = true;
						}
					});
					if (vm.get('wizard')) {
						view.fireEvent('bezugchange', true);
					} else {
						me.refreshWertigkeitSubTab();
					}
				}
				dlg.hide();
			})
			.always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	refreshWertigkeitSubTab: function () {
		let me = this,
			view = me.getView(),
			wertigkeitSubTab = view.up('hdsmAnfrageDetailTab').down('hdsmAnfrageWertigkeitSubTab');

		if (wertigkeitSubTab) {
			wertigkeitSubTab.fireEvent('refresh', true);
		}
	},

	onBezugImportDialogCancel: function () {
		var me = this,
			dialog = me.getView().getBezugImportDialog();
		dialog.hide();
	},

	// onFreigabeDownload: function () {
	// 	this.downloadDocument('anfrage/readFreigabeDocument.downmedia');
	// },

	// onKalkulationDownload: function () {
	// 	this.downloadDocument('anfrage/readKalkulationDocument.downmedia');
	// },

	downloadDocument: function (url) {
		const vm = this.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.AnfrageBasicInfoRequestITO */
			params = {};

		params.idAnfrage = vm.get('idAnfrage');
		params.idHaendler = dataAnfrage.idHaendler;
		params.anlass = dataAnfrage.anlass;

		BC.utils.ResourceUtils.downloadDocument(url, BC.utils.RequestUtils.encodeRequestParams(params), true);
	},

	/**
	 * @param { HDSM.anfrage.AnfrageSaveInfoITO} aggregator
	 * @param callback
	 */
	onCollectData: function (aggregator, callback) {
		let me = this,
			vm = me.getViewModel();

		aggregator.bezugList = HDSM.utils.Record.getDirtyRecords(vm.get('bezugStore'), true, true);

		for (let i = 0; i < aggregator.bezugList.length; i++) {
			// ITO tranformation
			aggregator.bezugList[i] = BC.utils.RecordUtils.getByTOMetadata(aggregator.bezugList[i], HDSM.modelGen.anfrage.AnfrageBezugItemITOModel.metadata);
		}

		aggregator.freigabeList = HDSM.utils.Record.getDirtyRecords(vm.get('freigabeStore'), true, false);
		for (let i = 0; i < aggregator.freigabeList.length; i++) {
			// ITO tranformation
			aggregator.freigabeList[i] = BC.utils.RecordUtils.getByTOMetadata(aggregator.freigabeList[i], HDSM.modelGen.anfrage.AnfrageFreigabeItemITOModel.metadata);
		}

		callback();
	},

	onFileUploadRender: function (fileUpload) {
		fileUpload.reset();
	},
});