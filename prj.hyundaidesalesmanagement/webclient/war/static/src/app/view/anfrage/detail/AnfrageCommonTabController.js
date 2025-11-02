/**
 * Kulanz common controller for detail and wizard tab
 *
 * @author roman.klimes
 * @since 03.11.2017
 */
Ext.define('HDSM.view.anfrage.detail.AnfrageCommonTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdmsAnfrageCommonTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.TabUtils',
		'HDSM.utils.Record'
	],

	uses: [
		'HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageFreigabeItemITOModel',
		'HDSM.modelGen.anfrage.AnfrageInfoITOModel',
		'HDSM.modelGen.anfrage.AnfrageSaveInfoITOModel'
	],

	onStatusChange: function (component) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			dialog = me.getView().getStatusDialog(),
			combo = component && component.isXType('combo'),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage');

		if (combo && !component.hasFocus) {
			return;
		}

		dialog.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readStatusInit.json',
				tContext: vm.get('tContext'),
				params: me.getKulanzStatusInfoITO(combo)
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageStatusInfoOTO */
				const data = result.data;

				if (result.success && data) {

					vm.set('dataStatus', data);

					// let paramsForReadAnfrageFahrzeuglisteErgebnisListForKulanz = {};
					//
					// paramsForReadAnfrageFahrzeuglisteErgebnisListForKulanz.idKulanz = vm.get('idKulanz');
					// paramsForReadAnfrageFahrzeuglisteErgebnisListForKulanz.idKfzList = vm.get('idKfzList');
					// paramsForReadAnfrageFahrzeuglisteErgebnisListForKulanz = BC.utils.RequestUtils.encodeRequestParams(paramsForReadAnfrageFahrzeuglisteErgebnisListForKulanz);
					//
					// if (data[HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata.istAbweichungenDesVerkaufendenTextAvailablePermission.name].permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					// 	me.readAnfrageFahrzeuglisteErgebnisListForKulanz(paramsForReadAnfrageFahrzeuglisteErgebnisListForKulanz);
					// } else {
					// 	vm.set('anfrageFahrzeuglisteErgebnisListData', null);
					// }

					if (!combo) {
						//Backup of the bearbeiter field in the header of kulanz detail
						//Used in case of cancel in the status dialog - see onStatusDialogCancel
						vm.set('bearbeiterBackup', dataAnfrage.bearbeiter);
					}

					dialog.refreshMode();

					if (!combo) {
						dialog.show();
					}
				}
			})
			.always(dialog.setLoading.bind(dialog, false))
			.done();

		//vm.set('istAnfrageKannAbweichungen', null)
	},

	onZustaendigComboBeforeload: function (store, operation) {
		const params = operation.getParams() || {},
			extraParams = this.getKulanzStatusInfoITO(true);

		Ext.apply(params, extraParams);
		operation.setParams(params);
	},

	getKulanzStatusInfoITO: function (statusFromDialog) {
		const me = this,
			vm = me.getViewModel(),
			freigabeList = HDSM.utils.Record.getDirtyRecords(vm.getStore('freigabeStore'), true, true),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.AnfrageStatusInfoOTO */
			dataStatus = vm.get('dataStatus'),
			/** @type HDSM.anfrage.AnfrageStatusInfoITO */
			params = {};

		for (let i = 0; i < freigabeList.length; i++) {
			freigabeList[i] = BC.utils.RecordUtils.getByTOMetadata(freigabeList[i], HDSM.modelGen.anfrage.AnfrageFreigabeItemITOModel.metadata);
		}

		params.idAnfrage = vm.get('idAnfrage');

		//let isEdit = vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit
		//params.idKfz = null;
		// if (isEdit) {
		// 	let bezugListForStatusDialogData = vm.get('bezugListForStatusDialogData')
		//
		//
		// 	if (vm.get('step3Loaded') && bezugListForStatusDialogData.length !== 0) {
		// 		let bezugListForStatusDialogData = vm.get('bezugListForStatusDialogData')
		// 		let firstBezugIdKfzNotNull = bezugListForStatusDialogData.find(el => el.idKfz !== null)
		// 		if (firstBezugIdKfzNotNull) {
		// 			params.idKfz = firstBezugIdKfzNotNull.idKfz
		// 		}
		// 	} else {
		// 		params.idKfz = null
		// 	}
		// }

		params.idHaendler = dataAnfrage.idHaendler;
		params.anlass = dataAnfrage.anlass;
		params.status = statusFromDialog ? dataStatus.status : /*dataAnfrage.status*/ null;
		params.freigabeList = freigabeList;

		return BC.utils.RequestUtils.encodeRequestParams(params);
	},

	onStatusDialogCancel: function () {
		const me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getStatusDialog();

		//Cancel editing
		vm.set('dataAnfrage.' + HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata.bearbeiter.name, vm.get('bearbeiterBackup'));
		vm.set('bearbeiterBackup', null);
		vm.set('dataStatus', null);
		dialog.hide();
	},

	//It manages status dialog OK button - leads to save kulanz detail
	onStatusDialogOk: function (btn) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			dialog = view.getStatusDialog(),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.AnfrageStatusInfoOTO */
			dataStatus = vm.get('dataStatus'),
			/** @type HDSM.anfrage.AnfrageSaveInfoITO */
			items = me.lookupReference('slaveTabPanel').items,
			callbackGenerator = function (item, cb) {
				return function () {
					if (item.hasListener('collectdata')) {
						item.fireEvent('collectdata', requestParams, cb);
					} else {
						cb();
					}
				}
			};
		let requestParams = { },
			i = items.getCount(),
			collectorCallback = function () {
				if (!BC.utils.TabUtils.isValid(view)) {
					view.setLoading(false);
					return;
				}
				requestParams.idAnfrage = vm.get('idAnfrage');
				requestParams.idHaendler = dataAnfrage.idHaendler;
				requestParams.changeTimestamp = dataAnfrage.changeTimestamp;
				requestParams.bearbeiter = dataAnfrage.bearbeiter;
				requestParams.istAnfrage = dataAnfrage.istAnfrage;


				//requestParams.istAktuelleAbweichungenFreigegebenChecked = !!vm.get('istAnfrageKannAbweichungen');
				//If this is invoked from the status dialog (button ok), then the 'zustaendig' and 'status' are taken from it (dataStatus)
				if (btn) {
					requestParams.zustaendig = dataStatus.zustaendig;
					requestParams.status = dataStatus.status;
				}
				//Otherwise they are taken from dataAnfrage
				else {
					requestParams.zustaendig = dataAnfrage.zustaendig;
					requestParams.status = dataAnfrage.status;

				}

				if (btn && dataStatus.displayFreigabeQuestionOnConfirmation) {
					BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.Localizator.createKey("HDSM.i18n", "$$CONFIRM_FREIGABE_CHANGE||Do you want to automatically confirm your Freigabe?##"), function (choice) {
						requestParams.isUpdateFreigabeRequired = choice === 'yes';
						requestParams = BC.utils.RequestUtils.encodeRequestParams(requestParams);
						me.checkKulanzDuplicity(requestParams);
					});
				} else {
					requestParams.isUpdateFreigabeRequired = false;
					requestParams = BC.utils.RequestUtils.encodeRequestParams(requestParams);
					me.checkKulanzDuplicity(requestParams);
				}
			};

		view.setLoading(true);
		dialog.hide();

		requestParams = BC.utils.RecordUtils.createNullTOByMetadata(HDSM.modelGen.anfrage.AnfrageSaveInfoITOModel.metadata);
		requestParams.freigabeList = requestParams.freigabeList || [];

		while (i--) {
			collectorCallback = callbackGenerator(items.getAt(i), collectorCallback);
		}

		collectorCallback();
	},

	/**
	 * @private
	 * @param {HDSM.anfrage.AnfrageSaveInfoITO} requestParams
	 */
	checkKulanzDuplicity: function (requestParams) {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView();

		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/checkKulanzDuplicity.json',
				tContext: vm.get('tContext'),
				params: requestParams,
				method: 'POST'
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageUniquenessInfoOTO */
				const data = result.data;

				if (result.success && data) {
					if (data.isAnfrageUnique) {
						me.doFinalSave(requestParams);
					} else {
						BC.Msg.confirm(
							BC.i18n.text.common.dlg.confirm.TITLE, Ext.String.format(BC.i18n.Localizator.createKey("HDSM.i18n", "$$anfrage.detail.wertigkeit.AnfrageWertigkeitSubTabController|Es gibt schon eine andere Kulanz zu dem gegebenen Händler und zu dem gleichen Bezug: <br /><br />{0}<br /><br /> Möchten Sie Ihre Datenänderungen trotzdem speichern?##"),
								data.anfrageDuplicityList.join('<br />')), function (choice) {
								if (choice === 'yes') {
									me.doFinalSave(requestParams);
								} else {
									view.setLoading(false);
								}
							});
					}
				} else {
					view.setLoading(false);
				}
			})
			.done();
	},

	/**
	 * @private
	 * @param {HDSM.anfrage.AnfrageSaveInfoITO} requestParams
	 */
	doFinalSave: function (requestParams) {
		const me = this,
			vm = me.getViewModel(),
			view = me.getView(),
			isCreate = vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.create,
			//url = isCreate ? 'kulanz/insertKulanzDetail.json' : 'kulanz/updateKulanzDetail.json';
			url = 'anfrage/updateAnfrageDetail.json';

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: requestParams,
				method: 'POST'
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
				const data = result.data;

				if (result.success && data) {
					if (view.hasListener('datachanged')) {
						const dataChangedArgs = {
							idName: HDSM.modelGen.anfrage.AnfrageInfoITOModel.metadata.idAnfrage.name,
							idValue: isCreate ? data.idAnfrage : vm.get('idAnfrage'),
							recordState: isCreate ? BC.utils.RecordUtils.recordState.INSERTED : BC.utils.RecordUtils.UPDATED
						};

						view.fireEvent('datachanged', dataChangedArgs); // to refresh browse tab
					}

					vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				} else {
					view.setLoading(false);
				}
			})
			.done();
	},

	// onIstAnfrageKannAbweichungenCheckbox: function (checkBox) {
	// 	var me = this,
	// 		vm = me.getViewModel(),
	// 		params = {};
	//
	// 	if (checkBox.value) {
	//
	// 		params.idKulanz = vm.get('idKulanz');
	//
	// 		let isEdit = vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit
	// 		params.idKfzList = null
	//
	// 		if (isEdit) {
	// 			let bezugListForStatusDialogData = vm.get('bezugListForStatusDialogData')
	// 			if (vm.get('step3Loaded') && bezugListForStatusDialogData.length !== 0) {
	// 				let idKfzNotNullListForStatusDialog = [];
	// 				for (let itm of bezugListForStatusDialogData) {
	// 					if (itm.idKfz !== null) {
	// 						idKfzNotNullListForStatusDialog.push(itm.idKfz)
	// 					}
	// 				}
	// 				params.idKfzList = idKfzNotNullListForStatusDialog
	// 			} else {
	// 				params.idKfzList = null
	// 			}
	// 		}
	//
	// 		vm.set('idKfzNotNullListForStatusDialog', params.idKfzList);
	// 		params = BC.utils.RequestUtils.encodeRequestParams(params);
	//
	// 		me.readAnfrageFahrzeuglisteErgebnisListForKulanz(params);
	//
	// 	} else {
	// 		vm.set('anfrageFahrzeuglisteErgebnisListData', null);
	// 	}
	// },
	//
	// readAnfrageFahrzeuglisteErgebnisListForKulanz: function (params) {
	// 	var me = this,
	// 		view = me.getView(),
	// 		vm = me.getViewModel();
	//
	// 	view.setLoading(true);
	//
	// 	BC.utils.RequestUtils
	// 		.ajax({
	// 			url: 'kulanz/readAnfrageFahrzeuglisteErgebnisListForKulanz.json',
	// 			tContext: vm.get('tContext'),
	// 			params: params
	// 		})
	// 		.then(function (result) {
	// 			/** @type HDSM.anfrage.AnfrageDefaultInfoOTO */
	// 			var data = result.data;
	//
	// 			if (result.success && data) {
	// 				vm.set('anfrageFahrzeuglisteErgebnisListData', data);
	// 			}
	// 			view.setLoading(false);
	// 		})
	// 		.done();
	// },
	//
	// onCarListDownload: function (ergebnis) {
	//
	// 	const me = this,
	// 		view = me.getView(),
	// 		vm = me.getViewModel(),
	// 		erg = ergebnis;
	//
	// 	/** @type HDSM.anfrage.AnfrageFahrzeugErgebnisDocumentForMultiModifyStatusITO */
	// 	let params = {};
	//
	// 	params.idKulanz = vm.get('idKulanz');
	// 	params.idKfzList = vm.get('idKfzNotNullListForStatusDialog');
	// 	params.anfrageFahrzeuglisteErgebnis = erg;
	// 	params.idKulanzAnlass = vm.get('dataAnfrage').anlass.id;
	//
	// 	BC.utils.ResourceUtils.generateAndDownloadFile({
	// 		renderTo: view.getEl(),
	// 		requestConfig: {
	// 			url: 'kulanz/readAnfrageFahrzeugErgebnisDocumentForKulanz.json',
	// 			params: BC.utils.RequestUtils.encodeRequestParams(params)
	// 		}
	// 	}, true);
	// }
});
