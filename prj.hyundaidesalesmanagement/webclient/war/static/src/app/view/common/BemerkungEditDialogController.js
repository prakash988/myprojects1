/**
 * TODO - add description
 *
 * @author jaroslav.rulisek
 * @since 19.07.2023
 */
Ext.define('HDSM.view.common.BemerkungEditDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.hdsmBemerkungEditDialogController',

	uses: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.common.CommonCommentItemOTOModel',
		'HDSM.modelGen.common.CommonEmpfaengerItemITOModel',
		'HDSM.modelGen.common.CommonEmpfaengerItemOTOModel'
	],

	onShow: function () {
		const fileUpload = this.lookupReference('fileUpload');
		fileUpload.reset();
	},

	onBemerkungDialogClose: function () {
		const dlg = this.getView(),
			vm = this.getViewModel(),
			bemerkungGridRecord = vm.get('bemerkungSelectedGridRecord'),
			dialogMode = vm.get('bemerkungDialogMode');

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			vm.get('bemerkungenGridStore').remove(bemerkungGridRecord);
		} else if (dialogMode === BC.utils.BehaviorUtils.modes.edit) {
			bemerkungGridRecord.set(vm.get('bemerkungSelectedGridRecordBackup'));
			vm.set('bemerkungSelectedGridRecordBackup', null);
		}
		vm.set('bemerkungSelectedGridRecord', null);
		vm.set('bemerkungDialogMode', BC.utils.BehaviorUtils.modes.view);
		vm.set('isImportDialog', false);
		dlg.hide();
	},


	// getStore: function () {
	// 	return this.getView().getStore();
	// },

	/**
	 * It managed creating record to Emfänger grid
	 */
	onBemerkungDialogSave: function () {
		const me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			bemerkungGridRecord = vm.get('bemerkungSelectedGridRecord'),
			//bemerkungDialogMode = vm.get('bemerkungDialogMode'),
			empList = vm.get('empfaengerGridStore').getSimpleDataArray();

		for (let i = 0; i < empList.length; i++) {
			const item = empList[i];
			item.isRead = item.isRead || false;
		}


		// if (bemerkungDialogMode === BC.utils.BehaviorUtils.modes.create) {
		// 	this.getStore().insert(0, bemerkungGridRecord);
		// }

		bemerkungGridRecord.set(HDSM.modelGen.common.CommonCommentItemOTOModel.metadata.empfaengerList.name, empList);

		/** @type HDSM.anfrage.AnfrageCommentInfoITO */
		const recData = bemerkungGridRecord.getData();

		if (/*vm.get('empfaengerPanelBehavior.visible') &&*/ recData.recipientType &&
			(recData.recipientType.id ? recData.recipientType.id : recData.recipientType) === HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_FUER_EMPFAENGER.name &&
			(!recData.empfaengerList || recData.empfaengerList.length === 0)) {
			BC.utils.MessageUtils.showWarning(BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.bemerkung.empfaengerSaveMsg||Bitte wählen Sie mindestens eine Benutzergruppe aus der Empfänger-Liste, um eine Bemerkung erstellen zu können.##"));
			return;
		}

		me.saveBemerkung();
		dlg.hide();
	},

	saveBemerkung: function () {
		const vm = this.getViewModel(),
			bemerkungGridRecord = vm.get('bemerkungSelectedGridRecord');
		//idDokumentKlasse = vm.get('pdfBemerkungEditDokumentenklasseId') || vm.get('tabData.id');

		/** @type { HDSM.anfrage.AnfrageCommentInfoITO[]} */
		const vorgangCommentInfo = vm.get('vorgangCommentInfo');
		// 	commentIndex = vorgangCommentInfo.findIndex(x => x.get('idDokumentKlasse') === idDokumentKlasse);
		//
		// if (commentIndex >= 0) {
		// 	vorgangCommentInfo.splice(commentIndex, 1);
		// }

		//bemerkungGridRecord.set(HDSM.modelGen.anfrage.AnfrageCommentInfoITOModel.metadata.idDokumentKlasse.name, idDokumentKlasse || vm.get('tabData.id'));

		vorgangCommentInfo.push(bemerkungGridRecord);
		vm.set('vorgangCommentInfo', vorgangCommentInfo);
	},

	//for lazy loading data to "search" store
	onShowEmpfaenderListSearch: function (multiSelector) {
		const me = this,
			vm = me.getViewModel(),
			store = vm.getStore('empfaengerSearchStore'),
			searchPopup = multiSelector.searchPopup;

		if (store) { // reload everytime
			store.reload();
		}
		multiSelector.onShowSearch.call(multiSelector);

		if (!searchPopup) {
			multiSelector.searchPopup.lookupReference('searchGrid').getSelectionModel().on('beforedeselect', me.onBeforeDeselect.bind(me));
		}
	},

	onBeforeDeselect: function (model, record) {
		const empfaenger = this.getViewModel().get('empfaengerGridStore').getById(record.getId());
		if (empfaenger && empfaenger.get(HDSM.modelGen.common.CommonEmpfaengerItemOTOModel.metadata.isRead.name)) {
			BC.utils.MessageUtils.showWarning(BC.i18n.Localizator.createKey("HDSM.i18n", "$$common.msg.empfaengerItemWithGelesenTrueCantBeDeleted.TEXT||Empfänger, die eine Bemerkung bereits gelesen haben, können von der Empfängerliste nicht mehr gelöscht werden.##"));
			return false;
		}
	},

	// /*EMPFÄNGER*/
	// /**
	//  * It extending params for loading Emfänger grid
	//  */
	onEmpfaengerBeforeLoad: function (store, operation) {
		const params = operation.getParams() || {};
		params.classification = Ext.encode(this.lookupReference('werKannSehenCombo').getValue() || null);
		params.idAnfrageAnlass = this.getViewModel().get('dataAnfrage.idAnfrageAnlass');
		operation.setParams(params);
	},

	onwerKannSehenSelect: function (combo, record) {
		if (!combo.isVisible(true)) {
			return
		}

		const vm = this.getViewModel(),
			empfaengerGridStore = vm.getStore('empfaengerGridStore');

		// do nothing if empfaengerStore is empty or no selection in the combo
		if (/*!vm.get('empfaengerPanelBehavior.visible') ||*/ (record === null) || (empfaengerGridStore.getCount() === 0)) {
			return;
		}

		const v = this.getView(),
			/** @type { HDSM.common.CommentRestrictEmpfaengerRequestITO } */
			params = {
				idAnfrageAnlass: vm.get('dataAnfrage.idAnfrageAnlass'),
				empfaengerList: Ext.encode(BC.utils.RecordUtils.toJSONFromMetadata(empfaengerGridStore.getRange(), HDSM.modelGen.common.CommonEmpfaengerItemITOModel.metadata)),
				classification: Ext.encode(combo.getValue())
			};


		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readRestrictedCommentUserGroups.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				const data = result.data;

				if (result.success && data) {
					empfaengerGridStore.loadData(data);
					vm.set('bemerkungSelectedGridRecord.' + HDSM.modelGen.common.CommonCommentItemOTOModel.metadata.empfaengerList.name, data);
				}
				v.setLoading(false);
			})
			.done();
	},

	onRadioGroupChange: function (cmp, newValue) {
		const me = this,
			vm = me.getViewModel(),
			empfaengerGridStore = vm.get('empfaengerGridStore'),
			idAnfrageAnlass = vm.get('dataAnfrage.idAnfrageAnlass'),
			bemerkungDialogMode = vm.get('bemerkungDialogMode');


		if (cmp.modelValue === HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_NUR_FUER_MICH.name && newValue) {
			empfaengerGridStore.removeAll();
			vm.set('empfaengerRecord', null);
		} else if (bemerkungDialogMode !== BC.utils.BehaviorUtils.modes.view && cmp.hasFocus && newValue &&
			cmp.modelValue === HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_FUER_EMPFAENGER.name) {

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrage/readDefaultCommentUserGroups.json',
					tContext: vm.get('tContext'),
					params: idAnfrageAnlass ? { idAnfrageAnlass: idAnfrageAnlass } : undefined
				})
				.then(function (result) {
					let data = result.data;
					if (result.success && data) {
						empfaengerGridStore.loadRawData(data);
					}
				})
				.done();
		}
	},

});