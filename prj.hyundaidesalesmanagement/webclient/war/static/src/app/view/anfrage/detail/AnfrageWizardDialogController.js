/**
 * Anfrage wizard dialog controller
 *
 * @author roman.klimes
 * @since 13.03.2023
 */
Ext.define('HDSM.view.anfrage.detail.AnfrageWizardDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmAnfrageWizardDialogController',

	requires: [
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'HDSM.EnumMetadata'
	],

	uses: [
		'BC.i18n',
		'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel',
		'HDSM.modelGen.anfrage.AnfrageBasicInfoRequestITOModel',
		'HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel',
		'HDSM.modelGen.anfrage.AnfrageInfoITOModel',
		'HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel',
		'HDSM.modelGen.anfrage.NewAnfrageStatusInfoITOModel',
		'HDSM.modelGen.common.CommonEmpfaengerItemITOModel',
		'HDSM.utils.Record'
	],

	onFileUploadRender: function (fileUpload) {
		fileUpload.reset();
	},

	onPreviousStep: function () {
		let vm = this.getViewModel(),
			activeTab = vm.get('activeTab');

		if (activeTab > 0) {
			vm.set('activeTab', activeTab - 1);
		}
	},

	onNextStep: function () {
		let vm = this.getViewModel(),
			activeTab = vm.get('activeTab');

		if (activeTab < 1) {
			vm.set('activeTab', activeTab + 1);
		}
	},

	/**
	 * @private
	 * @returns {HDSM.anfrage.AnfrageInfoITO | null}
	 */
	getSaveData: function () {
		const me = this,
			vm = me.getViewModel(),
			met = HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata,
			/** @type HDSM.anfrage.AnfrageBemerkungInfoOTO */
			wizardData = vm.get('wizardData'),
			/** @type HDSM.anfrage.AnfrageInfoITO */
			params = BC.utils.RecordUtils.getByTOMetadata(wizardData, HDSM.modelGen.anfrage.AnfrageInfoITOModel.metadata);

		if (wizardData[met.recipientType.name] === HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_FUER_EMPFAENGER.name
			&& Ext.isEmpty(wizardData[met.empfaengerList.name])) {
			BC.utils.MessageUtils.showWarning(BC.i18n.Localizator.createKey("HDSM.i18n", "$$COMMON.BEMERKUNG.EMPFAENGERSAVEMSG||Bitte wählen Sie mindestens eine Benutzergruppe aus der Empfänger-Liste, um eine Bemerkung erstellen zu können.##"));

			return undefined;
		}

		//params.istAktuelleAbweichungenFreigegebenChecked = !!params.istAktuelleAbweichungenFreigegebenChecked;
		params.idHaendler = vm.get('wizardData.haendlerInfo.idHaendler');
		params.comment = BC.utils.RecordUtils.getByTOMetadata(wizardData, HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata);
		params.comment.empfaengerList = params.comment.empfaengerList == null
			? null
			: params.comment.empfaengerList.map(item => BC.utils.RecordUtils.getByTOMetadata(item, HDSM.modelGen.common.CommonEmpfaengerItemITOModel.metadata));

		return params;
	},

	onSave: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			isCreate = vm.get('radioValue') === 'new',
			params = this.getSaveData();

		if (params == null) {
			return;
		}

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `anfrage/saveAnfrageBemerkung.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(Ext.apply(params, vm.get('moduleSpecificData')))
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageInsertInfoOTO */
				const data = result.data;
				if (result.success && data) {

					if (view.hasListener('datachanged')) {
						let dataChangedArgs = {
							idName: HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.idAnfrage.name,
							idValue: data.idKulanz,
							recordState: isCreate ? BC.utils.RecordUtils.recordState.INSERTED : BC.utils.RecordUtils.recordState.UPDATED
						};
						view.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
					}

					HDSM.view.main.MainTabPanel.openTab(
						Ext.apply({
							viewModel: {
								data: {
									idAnfrage: data.idKulanz,
									defaultActiveTabPermissionName: 'FREIGABE_SUBTAB',
									//kulanzSubtabPermission: BC.EnumMetadata.permissionLevel.constants.DISABLED.name,
								}
							}
						}, view.getDetailConfig())
					);

					view.destroy();

				} else {
					view.setLoading(false);
				}
			})
			.done();
	},

	onClose: function () {
		this.getView().destroy();
	},

	onStep1ValidityChange: function (component, valid) {
		this.getViewModel().set('step1Valid', valid);
	},

	onStep2ValidityChange: function (component, valid) {
		this.getViewModel().set('step2Valid', valid);
	},

	onRadioGroupChange: function (component, newValue) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			metadata = HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata;

		if (newValue === 'new') {
			view.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrage/readNewAnfrage.json',
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					/** @type HDSM.anfrage.AnfrageDefaultInfoOTO */
					const data = result.data;

					if (result.success && data) {
						vm.set('permissions', data.rechte);
						//delete data.rechte;

						data.haendlerInfo = data.haendlerInfo || vm.get('preselectedHaendler');

						vm.set('wizardData', data);
					}
					view.setLoading(false);
				})
				.done();
		} else {
			vm.set('wizardData', BC.utils.RecordUtils.createNullTOByMetadata(metadata));
		}
	},

	onAnfrageChange: function (component, newValue) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel();

		if (Ext.isNumber(newValue)) {
			view.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrage/readAnfrageBemerkungInfo.json',
					tContext: vm.get('tContext'),
					params: {
						idKulanz: newValue
					}
				})
				.then(function (result) {
					/** @type HDSM.anfrage.AnfrageBemerkungInfoOTO */
					const data = result.data;
					if (result.success && data) {
						vm.set('wizardData', data);
					}
					view.setLoading(false);
				})
				.done();
		}
	},

	onDealerChange: function () {
		this.getViewModel().set('resetStatus', true);
	},

	onBereichAnfrageTypChange: function (combo) {
		const me = this,
			vm = me.getViewModel();

		if (combo.hasFocus) {
			vm.set('wizardData.' + HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass.name, null);
		}
	},

	onAnlassChange: function (component, newValue) {
		const me = this,
			vm = me.getViewModel(),
			met = HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata;

		vm.set(`wizardData.tajtrlik`, null);
		vm.set(`wizardData.${met.document.name}`, null);
		vm.set(`wizardData.${met.werKannSehen.name}`, null);
		vm.set(`wizardData.${met.recipientType.name}`, null);
		vm.set(`wizardData.${met.empfaengerList.name}`, null);

		if (newValue) {
			vm.set(`wizardData.${met.werKannSehen.name}`, HDSM.EnumMetadata.common.AdminInternAllClassification.constants.ALL.name);
			vm.set(`wizardData.${met.recipientType.name}`, HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_NUR_FUER_MICH.name);
		}

		vm.set('resetStatus', true);
	},

	onRecipientTypeChange: function (component, newValue) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			anlass = vm.get(`wizardData.${HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass.name}`);

		if (newValue === HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_FUER_EMPFAENGER.name) {

			view.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrage/readDefaultCommentUserGroups.json',
					tContext: vm.get('tContext'),
					params: {
						idAnfrageAnlass: anlass && anlass.id
					}
				})
				.then(function (result) {
					/** @type HDSM.common.CommonLongAndStringOTO[] */
					const data = result.data;
					if (result.success && data) {
						vm.set(`wizardData.${HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.empfaengerList.name}`, data);
					}
					view.setLoading(false);
				})
				.done();
		} else {
			vm.set(`wizardData.${HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.empfaengerList.name}`, null);
		}
	},

	onAnlassBeforeLoad: function (store, operation) {
		const vm = this.getViewModel(),
			params = operation.getParams() || {},
			extraParams = {},
			/** @type HDSM.anfrage.AnfrageBemerkungInfoOTO */
			wizardData = vm.get('wizardData');

		extraParams.anfrageTyp = wizardData.anfrageTyp;

		Ext.apply(params, BC.utils.RequestUtils.encodeRequestParams(extraParams));
		operation.setParams(params);
	},

	onBemerkungBeforeLoad: function (store, operation) {
		const vm = this.getViewModel(),
			params = operation.getParams() || {},
			/** @type HDSM.anfrage.AnfrageBemerkungInfoOTO */
			wizardData = vm.get('wizardData');

		params.idAnfrageAnlass = wizardData.anlass && wizardData.anlass.id;
		params.idAnfrageAnlassLoesung = wizardData.anlass.id;
		params.typ = HDSM.EnumMetadata.anfrage.AnfrageAnlassLoesungTyp.constants.BEMERKUNG.name;
		operation.setParams(params);
	},

	onBemerkungChange: function (combo, newValue, oldValue) {
		const me = this,
			vm = me.getViewModel(),
			selection = combo.getSelection(),
			commentITO = HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata,
			commentOTO = HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata;

		if (newValue !== oldValue && newValue !== '') {
			vm.set(`wizardData.${commentITO.bemerkung.name}`, selection && selection.get(commentOTO.beschreibung.name));
		}
	},

	onEmpfaengerListBeforeLoad: function (store, operation) {
		const vm = this.getViewModel(),
			params = operation.getParams() || {},
			/** @type HDSM.anfrage.AnfrageBemerkungInfoOTO */
			wizardData = vm.get('wizardData');

		params.idAnfrageAnlass = wizardData.anlass && wizardData.anlass.id;
		params.classification = wizardData[HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.werKannSehen.name];
		operation.setParams(params);
	},

	onStatusCombosBeforeload: function (store, operation) {
		let vm = this.getViewModel(),
			params = operation.getParams() || {},
			/** @type HDSM.anfrage.AnfrageBemerkungInfoOTO */
			wizardData = vm.get('wizardData'),
			/** @type HDSM.anfrage.AnfrageBasicInfoRequestITO */
			extraParams;

		extraParams = BC.utils.RecordUtils.getByTOMetadata(wizardData, HDSM.modelGen.anfrage.AnfrageBasicInfoRequestITOModel.metadata);
		extraParams.idHaendler = vm.get('wizardData.haendlerInfo.idHaendler');


		Ext.apply(params, BC.utils.RequestUtils.encodeRequestParams(extraParams));
		operation.setParams(params);
	},

	onZustaendigComboBeforeload: function (store, operation) {
		const vm = this.getViewModel(),
			params = operation.getParams() || {},
			/** @type HDSM.anfrage.AnfrageBemerkungInfoOTO */
			wizardData = vm.get('wizardData'),
			/** @type HDSM.anfrage.AnfrageStatusInfoITO */
			extraParams = BC.utils.RecordUtils.getByTOMetadata(wizardData, HDSM.modelGen.anfrage.NewAnfrageStatusInfoITOModel.metadata);

		extraParams.idHaendler = vm.get('wizardData.haendlerInfo.idHaendler');

		operation.setParams(Ext.apply(params, BC.utils.RequestUtils.encodeRequestParams(extraParams)));
	},

	onWerKannSehenChange: function (combo, newValue) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBemerkungInfoOTO */
			wizardData = vm.get('wizardData'),
			/** @type HDSM.common.CommentRestrictEmpfaengerRequestITO */
			params = {};

		let empfaengerList = wizardData[HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.empfaengerList.name];

		if (combo.hasFocus && !Ext.isEmpty(empfaengerList)) {

			params.classification = newValue;
			params.idAnfrageAnlass = wizardData.anlass && wizardData.anlass.id;
			params.empfaengerList = empfaengerList.map(item => BC.utils.RecordUtils.getByTOMetadata(item, HDSM.modelGen.common.CommonEmpfaengerItemITOModel.metadata));

			view.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrage/readRestrictedCommentUserGroups.json',
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					/** @type HDSM.common.comment.CommonEmpfaengerItemOTO[] */
					const data = result.data;
					if (result.success && data) {
						vm.set(`wizardData.${HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.empfaengerList.name}`, data);
					}
					view.setLoading(false);
				})
				.done();
		}
	},

	onStatusInit: function () {
		const vm = this.getViewModel();

		if (vm.get('resetStatus')) {
			this.onStatusChange();
			vm.set('resetStatus', false);
		}
	},

	onStatusChange: function (combo) {
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			met = HDSM.modelGen.anfrage.AnfrageStatusInfoOTOModel.metadata,
			/** @type HDSM.anfrage.AnfrageBemerkungInfoOTO */
			wizardData = vm.get('wizardData'),
			/** @type HDSM.anfrage.NewAnfrageStatusInfoITO */
			params = BC.utils.RecordUtils.getByTOMetadata(Ext.apply(wizardData, vm.get('moduleSpecificData')), HDSM.modelGen.anfrage.NewAnfrageStatusInfoITOModel.metadata);

		if (combo && !combo.hasFocus) {
			return;
		}

		params.idHaendler = vm.get('wizardData.haendlerInfo.idHaendler');

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readStatusInit.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageStatusInfoOTO */
				let data = result.data;

				if (result.success && data) {
					vm.set(`wizardData.${met.status.name}`, data.status);
					vm.set(`permissions.${met.statusChangePermission.name}`, data.statusChangePermission);
					vm.set(`permissions.${met.bearbeiterVisibilityPermission.name}`, data.bearbeiterVisibilityPermission);
					vm.set(`wizardData.${met.zustaendig.name}`, data.zustaendig);
					vm.set(`permissions.${met.zustaendigChangePermission.name}`, data.zustaendigChangePermission);
					//vm.set(`permissions.${met.istAnfrageKannAbweichungenAvailablePermission.name}`, data.istAnfrageKannAbweichungenAvailablePermission);
					//vm.set(`permissions.${met.istAbweichungenDesVerkaufendenTextAvailablePermission.name}`, data.istAbweichungenDesVerkaufendenTextAvailablePermission);

					// if (data.istAbweichungenDesVerkaufendenTextAvailablePermission.permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					// 	me.readAnfrageFahrzeuglisteErgebnisListForKfz();
					// } else {
					// 	vm.set('fahrzeuglisteErgebnisData', null);
					// }

					//vm.set(`wizardData.${ HDSM.modelGen.anfrage.AnfrageInfoITOModel.metadata.istAktuelleAbweichungenFreigegebenChecked.name}`, false);
				}
				view.setLoading(false);
			})
			.done();
	},

	// onAbweichungenChange: function (checkbox, newValue) {
	// 	let me = this,
	// 		vm = me.getViewModel();
	//
	// 	if (newValue) {
	// 		me.readAnfrageFahrzeuglisteErgebnisListForKfz();
	// 	} else {
	// 		vm.set('fahrzeuglisteErgebnisData', null);
	// 	}
	// },
	// readAnfrageFahrzeuglisteErgebnisListForKfz: function () {
	// 	let me = this,
	// 		view = me.getView(),
	// 		vm = me.getViewModel(),
	// 		moduleSpecificData = vm.get('moduleSpecificData');
	//
	// 	view.setLoading(true);
	//
	// 	BC.utils.RequestUtils
	// 		.ajax({
	// 			url: 'anfrage/readAnfrageFahrzeuglisteErgebnisListForKfz.json',
	// 			tContext: vm.get('tContext'),
	// 			params: {
	// 				idKfz: moduleSpecificData.idKfz,
	// 				anfrageTypProgramCode: vm.get('wizardData.anfrageTyp.id')
	// 			}
	// 		})
	// 		.then(function (result) {
	// 			/** @type HDSM.anfrage.AnfrageFahrzeuglisteErgebnisOTO[] */
	// 			const data = result.data;
	// 			if (result.success && data) {
	// 				vm.set('fahrzeuglisteErgebnisData', data);
	// 			}
	// 			view.setLoading(false);
	// 		})
	// 		.done();
	// },
	// /**
	//  * @param {BC.LocalizedEnumOTO|String} ergebnis
	//  */
	// onCarListDownload: function (ergebnis) {
	// 	const me = this,
	// 		view = me.getView(),
	// 		vm = me.getViewModel(),
	// 		anlass = vm.get(`wizardData.${ HDSM.modelGen.anfrage.AnfrageBemerkungInfoOTOModel.metadata.anlass.name}`),
	// 		/** @type HDSM.anfrage.AnfrageFahrzeugErgebnisDocumentForKfzITO */
	// 		params = BC.utils.RecordUtils.getByTOMetadata(Ext.apply(vm.get('wizardData'), vm.get('moduleSpecificData')),HDSM.modelGen.anfrage.AnfrageFahrzeugErgebnisDocumentForKfzITOModel.metadata);
	//
	// 	params.idAnfrageAnlass = anlass && anlass.id;
	// 	params.anfrageFahrzeuglisteErgebnis = ergebnis;
	//
	// 	BC.utils.ResourceUtils.generateAndDownloadFile({
	// 		renderTo: view.getEl(),
	// 		requestConfig: {
	// 			url: 'anfrage/readAnfrageFahrzeugErgebnisDocumentForKfz.json',
	// 			params: BC.utils.RequestUtils.encodeRequestParams(params)
	// 		}
	// 	}, true);
	// }
});