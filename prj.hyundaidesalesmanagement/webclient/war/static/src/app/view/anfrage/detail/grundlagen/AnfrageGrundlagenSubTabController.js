/**
 * Anfrage detail - Grundlegen subtab controller
 */
Ext.define('HDSM.view.anfrage.detail.grundlagen.AnfrageGrundlagenSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.hdsmAnfrageGrundlagenSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'HDSM.i18n'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageBasicInfoRequestITOModel',
		'HDSM.modelGen.common.CommonCommentInfoITOModel',
		'HDSM.modelGen.common.CommonCommentItemOTOModel',
		'HDSM.utils.Record'
	],

	onRefresh: function () {
		const me = this,
			view = me.getView();

		view.refreshMode();
		me.reloadBemerkung();
	},

	reloadBemerkung: function () {
		const me = this;
		setTimeout(function () {
			const vm = me.getViewModel();
			vm.getStore('bemerkungenGridStore').reload()
		}, 0);
	},

	onAnlassComboExpand: function () {
		const vm = this.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage');

		vm.set('anlassComboActivated', true);
		vm.set('anlassBackup', dataAnfrage.anlass);
	},

	onAnlassComboCollapse: function () {
		const vm = this.getViewModel();
		vm.set('anlassComboActivated', false);
	},

	onAnlassChange: function () {
		const me = this,
			vm = me.getViewModel(),
			itemOTO = HDSM.modelGen.anfrage.AnfrageBasicInfoOTOModel.metadata;

		if (vm.get('anlassComboActivated')) {
			BC.Msg.confirm(
				BC.i18n.text.common.dlg.confirm.TITLE,
				BC.i18n.Localizator.createKey("HDSM.i18n", "$$ANFRAGE.MSG.CONFIRMANLASSCHANGE.TEXT||Der Anlass oder der Bereich sollte geändert werden. Die Änderung würde zur Neuinitialisierung der Freigabeliste leiten. Möchten Sie fortsetzen?##"),
				function (choice) {
					if (choice === 'yes') {
						me.readDefaultFreigabe();
					} else {
						vm.set('dataAnfrage.' + itemOTO.anlass.name, vm.get('anlassBackup'));
					}
					vm.set('anlassBackup', null);
				});
		}
	},

	/** @private */
	findTab: function (tabName) {
		const tabPanel = this.getView().up('hdsmAnfrageDetailTab');
		return tabPanel.down(tabName);
	},

	readDefaultFreigabe: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.AnfrageBasicInfoRequestITO */
			params = BC.utils.RecordUtils.getByTOMetadata(dataAnfrage, HDSM.modelGen.anfrage.AnfrageBasicInfoRequestITOModel.metadata);

		params.idAnfrage = vm.get('idAnfrage');

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readDefaultFreigabe.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageFreigabeItemOTO[] */
				const data = result.data;

				if (result.success && data) {
					vm.get('freigabeStore').loadRawData(data);

					const freigabeSubtab = me.findTab('hdsmAnfrageFreigabeSubTab');
					if (freigabeSubtab) {
						freigabeSubtab.fireEvent('anlassChange');
					}
				}

			})
			.always(view.setLoading.bind(view, false))
			.done();
	},

	/**
	 * Managing permissionModification
	 * @param {Ext.selection.Model} component
	 * @param {Ext.data.Model[]} selected
	 */
	onSelectionChange: function (component, selected) {
		this.initRecordPermissions(selected[0]);
	},

	/**
	 * @param { HDSM.anfrage.AnfrageSaveInfoITO} aggregator
	 * @param callback
	 */
	onCollectData: function (aggregator, callback) {
		const vm = this.getViewModel(),
			bemerkungenGridStore = vm.get('bemerkungenGridStore'),
			//dataAggregator = aggregator,
			idAnfrage = vm.get('idAnfrage'),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			data = this.getViewModel().get('dataAnfrage');

		aggregator.anlass = data.anlass;

		let bemerkungenList = [],
			i;

		if (bemerkungenGridStore) {
			bemerkungenList = HDSM.utils.Record.getDirtyRecords(bemerkungenGridStore, true);
		}

		i = bemerkungenList && bemerkungenList.length || 0;
		if (i) {
			while (i--) {
				bemerkungenList[i][HDSM.modelGen.common.CommonCommentInfoITOModel.metadata.idParent.name] = idAnfrage;
			}
		}

		aggregator.bemerkungList = bemerkungenList;

		callback();
	},

	onFormValidityChange: function (component, valid) {
		this.getViewModel().getParent().set('step2Valid', valid);
	},

	onBemerkungenStoreBeforeLoad: function (store, operation) {
		const me = this,
			viewModel = me.getViewModel(),
			params = operation.getParams() || {};

		params.id = viewModel.get('idAnfrage');

		operation.setParams(params);
	},

	/**
	 * If is only one value in combo list so it will be auto selected.
	 */
	autoSelectWerKannSehen: function (combo, werKannSehenStore) {
		const selectValue = function () {
			const defRec = werKannSehenStore.findRecord(
				BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
				HDSM.EnumMetadata.common.AdminInternAllClassification.constants.ALL.name
			) || werKannSehenStore.findRecord(
				BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
				HDSM.EnumMetadata.common.AdminInternAllClassification.constants.INTERN.name
			) || werKannSehenStore.findRecord(
				BC.modelGen.LocalizedEnumOTOModel.metadata.id.name,
				HDSM.EnumMetadata.common.AdminInternAllClassification.constants.ADMIN.name
			);
			if (defRec) {
				combo.setValue(defRec.getData())
			}
		};

		if (werKannSehenStore.isLoaded()) {
			selectValue();
		} else {
			werKannSehenStore.reload({
				callback: function (record, operation, success) {
					if (success) {
						selectValue();
					}
				}
			});
		}
	},

	initRecordPermissions: function (rec) {
		const vm = this.getViewModel(),
			commonCommentItemOTO = HDSM.modelGen.common.CommonCommentItemOTOModel.metadata;

		//logic Bemerkung record permissions
		if (rec) {
			const modificationRight = rec.get(commonCommentItemOTO.modificationRight.name);
			if (modificationRight && modificationRight.permissionLevel === BC.EnumMetadata.permissionLevel.constants.DISABLED.name) {
				modificationRight.permissionLevel = BC.utils.BehaviorUtils.behaviors.DISABLED.name;
			}
			vm.set('permissionModification', modificationRight || BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
			vm.set('permissionEmpfaengerModification', rec.get(commonCommentItemOTO.empfaengerModificationRight.name));

		} else {
			vm.set('permissionModification', BC.EnumMetadata.permissionLevel.constants.HIDDEN.name);
			vm.set('permissionEmpfaengerModification', BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
		}
	},

	//#region Bemerkung

	//GRID BUTTONS
	/**
	 * It managed creating record of Bemerkungen grid
	 */
	onNewBemerkung: function () {
		const vm = this.getViewModel(),
			dlg = this.getView().getBemerkungEditDialog(),
			dlgVm = dlg.getViewModel(),
			idAnfrageAnlass = vm.get('dataAnfrage.idAnfrageAnlass');

		// to finish initializing vm
		dlgVm.notify();

		const empfaengerGridStore = dlgVm.getStore('empfaengerGridStore');


		//for correct setting permissions
		this.initRecordPermissions();

		//reset dialog
		vm.set('bemerkungSelectedGridRecord', null);
		empfaengerGridStore.removeAll();

		const store = vm.getStore('bemerkungenGridStore'),
			newRecord = store.getModel().create();

		if (BC.utils.CommonUtils.getPermissionValue(dlgVm.get('permissionDefineCommentRecipient')) !== BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
			newRecord.set(HDSM.modelGen.common.CommonCommentItemOTOModel.metadata.recipientType.name, dlgVm.get('bemerkungRecipientType'));
		}

		store.insert(0, newRecord);
		vm.set('bemerkungSelectedGridRecord', newRecord);

		dlg.show();

		dlgVm.set('bemerkungDialogMode', BC.utils.BehaviorUtils.modes.create);
		dlg.refreshMode();

		const werKannSehenCombo = dlg.lookupReference('werKannSehenCombo');
		this.autoSelectWerKannSehen(werKannSehenCombo, dlgVm.getStore('werKannSehenStore'));

		const quelle = dlgVm.get('pruefenBasicInfo.defaultSpeicheort');
		if (quelle) {
			vm.set('bemerkungSelectedGridRecord.quelle', quelle);
		}

		if (dlgVm.get('bemerkungRecipientType') !== HDSM.EnumMetadata.common.CommentRecipientType.constants.BEMERKUNG_NUR_FUER_MICH.name) {
			dlg.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrage/readDefaultCommentUserGroups.json',
					tContext: dlgVm.get('tContext'),
					params: idAnfrageAnlass ? { idAnfrageAnlass: idAnfrageAnlass } : undefined
				})
				.then(function (result) {
					const data = result.data;
					if (result.success && data) {
						empfaengerGridStore.loadRawData(data);
					}
					dlg.setLoading(false);
				})
				.done();

		}
	},

	/**
	 * It managed removing record of Bemerkungen grid
	 */
	onDeleteBemerkung: function () {
		const me = this,
			selectedRecord = me.getViewModel().get('bemerkungSelectedGridRecord');

		if (Ext.isObject(selectedRecord)) {
			me.doBemerkungDelete(selectedRecord);
		} else {
			BC.utils.MessageUtils.showNoRecordSelectedWarning();
		}
	},

	/**
	 * It returns object which is used for deleting request of bemerkung record
	 * @param selectedRecord
	 * @returns Object
	 */
	getParamsForDelete: function (selectedRecord) {
		const commonCommentInfoITO = HDSM.modelGen.common.CommonCommentItemOTOModel.metadata;
		return {
			idBemerkung: selectedRecord.get(commonCommentInfoITO.idBemerkung.name),
			changeTimestamp: selectedRecord.get(commonCommentInfoITO.changeTimestamp.name)
		};
	},

	/**
	 * Support fn for "onDeleteBemerkung"
	 * @private
	 * @param selectedRecord
	 */
	doBemerkungDelete: function (selectedRecord) {
		const vm = this.getViewModel();

		BC.utils.MessageUtils.showDeleteConfirmation(function (id) {
			if (id === 'yes') {
				vm.getStore('bemerkungenGridStore').remove(selectedRecord);
			}
		});
	},

	/**
	 * It managed editing record of Bemerkungen grid
	 */
	onEditBemerkung: function () {

		if (this.getView().getMode() === BC.utils.BehaviorUtils.modes.view) {
			return;
		}

		const vm = this.getViewModel(),
			record = vm.get('bemerkungSelectedGridRecord'),
			permission = vm.get('mbBemerkungModify'),
			mode = vm.get('masterTabMode'),
			isEnabled = permission[mode].name === BC.utils.BehaviorUtils.behaviors.ENABLED.name;

		if (!isEnabled) {
			return;
		}


		if (Ext.isObject(record)) {
			const dlg = this.getView().getBemerkungEditDialog(),
				dlgVm = dlg.getViewModel();

			dlgVm.notify();  // finish initializing vm
			dlgVm.get('empfaengerGridStore').loadData(record.get(HDSM.modelGen.common.CommonCommentItemOTOModel.metadata.empfaengerList.name) || []);
			dlg.show();

			vm.set('bemerkungSelectedGridRecordBackup', record.getData());

			const isGelesen = record.data[HDSM.modelGen.common.CommonCommentItemOTOModel.metadata.istGelesen.name];
			if (isGelesen === undefined) {
				this.lookupReference('istGelesen').setValue(null);
			}

			dlgVm.set('bemerkungDialogMode', BC.utils.BehaviorUtils.modes.edit);
			dlg.refreshMode();
		} else {
			BC.utils.MessageUtils.showNoRecordSelectedWarning();
		}
	},


	/**
	 * It managed showing record of Bemerkungen grid
	 */
	onViewBemerkung: function () {
		const vm = this.getViewModel(),
			record = vm.get('bemerkungSelectedGridRecord');

		if (Ext.isObject(record)) {

			const dlg = this.getView().getBemerkungEditDialog(),
				dlgVm = dlg.getViewModel();

			dlgVm.notify();  // finish initializing vm
			dlgVm.get('empfaengerGridStore').loadData(record.get(HDSM.modelGen.common.CommonCommentItemOTOModel.metadata.empfaengerList.name) || []);
			dlg.show();

			const isGelesen = record.data[HDSM.modelGen.common.CommonCommentItemOTOModel.metadata.istGelesen.name];
			if (isGelesen === undefined) {
				this.lookupReference('istGelesen').setValue(null);
			}

			dlgVm.set('bemerkungDialogMode', BC.utils.BehaviorUtils.modes.view);
			dlg.refreshMode();
		} else {
			BC.utils.MessageUtils.showNoRecordSelectedWarning();
		}
	},

	/**
	 * Renderer for document column in Bemerkungen
	 * @param {HDSM.common.CommonLongAndStringOTO} value
	 * @param metaData
	 * @param record
	 * @returns {*}
	 */
	documentColumnRenderer: function (value, metaData, record) {
		let text = value && value.text,
			/** @type HDSM.anfrage.AnfrageCommentItemOTO|HDSM.common.CommonCommentItemOTO */
			recData = record.getData();

		if (!recData.document || !recData.document.id || !BC.utils.BehaviorUtils.isEnabled(BC.utils.CommonUtils.getPermissionValue(recData.downloadDocumentRight))) {
			// do not render a link, because bemerkung record is not saved on the server yet
			// and the server would not know which document you want (idBemerkung is negative)
			return text;
		} else {
			return BC.utils.LinkUtils.generateLink(text, function () {
				BC.utils.ResourceUtils.downloadDocument('system/readDocument.downmedia', {
					docId: recData.document.id
				}, true);
			}, text);
		}
	},


	//#endregion
});