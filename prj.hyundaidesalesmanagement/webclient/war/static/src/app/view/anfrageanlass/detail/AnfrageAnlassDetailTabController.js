/**
 * AnfrageAnlass detail tab controller
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 */
Ext.define('HDSM.view.anfrageanlass.detail.AnfrageAnlassDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmAnfrageAnlassDetailTabController',

	requires: [
		'BC.utils.RequestUtils'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.data.LocalGridStore',
		'BC.i18n',
		'BC.modelGen.LocalizedEnumOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'HDSM.modelGen.anfrage.AnfrageAnlassInfoITOModel',
		'HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel',
		'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemITOModel',
		'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel',
		'HDSM.modelGen.common.CommonLongAndStringOTOModel'
	],

	loesungId: 0,

	/**
	 *
	 * @param {string} referenceName
	 * @param {[]} data
	 */
	fillTagField: function (referenceName, data) {
		const store = Ext.create('BC.data.LocalGridStore', {
				model: 'HDSM.modelGen.common.CommonLongAndStringOTOModel'
			}),
			tagField = this.lookupReference(referenceName);

		store.loadRawData(data);
		tagField.setSelection(store.getData().items);
	},

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			isCopy = vm.get('isCopy'),
			url = isCopy ? 'anfrageanlass/readAnfrageAnlassTemplate.json' : 'anfrageanlass/readFullInfo.json',
			params = {
				idAnfrageAnlass: isCopy ? vm.get('idAnfrageAnlass') : vm.get('anfrageDetailData.' + HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.idAnfrageAnlass.name) || vm.get('idAnfrageAnlass'),
				anfrageTypProgramCode: isCopy ? vm.get('anfrageTypBezeichnung') : vm.get('anfrageDetailData.' + HDSM.modelGen.anfrage.AnfrageAnlassInfoOTOModel.metadata.anfrageTypProgramCode.name)
			};

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {HDSM.anfrage.AnfrageAnlassInfoOTO} */
				const data = result.data;
				if (result.success && data) {

					// HMDSMS-726 1) : In Anfrage-Anlass combobox "Sichtbarkeit" (see screenshot 01) please make it for now not editable an "INT" by default. Since there are currently no dealers involved
					if(!data.sichtbarkeit) {
						data.sichtbarkeit = { id: "INTERN", text: "Common enum hyundai internal classification internal" };
					}

					vm.set('anfrageDetailData', data);

					me.fillTagField('erstellungList', data.erstellungList);
					me.fillTagField('bearbeitungList', data.bearbeitungList);
					me.fillTagField('einzelfreigabeList', data.einzelfreigabeList);

					Ext.Array.forEach(data.loesungList,
						/** @param {HDSM.anfrage.AnfrageAnlassLoesungItemOTO} item */
						function (item) {
							if (!item.idAnfrageAnlassLoesung) {
								item.idAnfrageAnlassLoesung = --me.loesungId;
							}
						});
					vm.getStore('loesungGridStore').loadRawData(data.loesungList);

					if (isCopy) {
						vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.create);
						view.down('bcFormPanel').validate();
					}
				}


			})
			.always(view.setLoading.bind(view, false))
			.done();
	},

	onEdit: function () {
		let vm = this.getViewModel(),
			view = this.getView();

		vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.edit);
		view.down('bcFormPanel').validate();
	},

	onCancel: function () {
		const vm = this.getViewModel(),
			isCopy = vm.get('isCopy');

		if(isCopy) {
			this.getView().destroy();
		} else {
			vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();
		}
	},

	onSaveBtn: function () {
		const me = this,
			vm = me.getViewModel(),
			view = this.getView(),
			data = me.getParams(),
			isInsert = data.idAnfrageAnlass == null;

		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: isInsert ? 'anfrageanlass/insertAnfrageAnlassDetail.json' : 'anfrageanlass/updateAnfrageAnlassDetail.json',
				method: "POST",
				tContext: vm.get('tContext'),
				params: data
			})
			.then(function (result) {
				if (result.success) {
					if(isInsert && result.data) {
						vm.set('anfrageDetailData.idAnfrageAnlass', result.data.id);
					}
					vm.set('isCopy', false);
					vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
					setTimeout(function () {
						me.onRefresh();
					}, 0);
				}
			})
			.always(view.setLoading.bind(view, false))
			.done();
	},

	/**
	 *
	 * @param {string} referenceName
	 * @returns {Array}
	 */
	getDataFromTagfield: function (referenceName) {
		const tagField = this.lookupReference(referenceName);
		return tagField.getValueRecords().map(function (x) {
			return x.isModel ? x.getData() : x;
		})
	},

	/** @return {HDSM.anfrage.AnfrageAnlassInfoITO} */
	getParams: function () {
		const vm = this.getViewModel(),

			/** @type {HDSM.anfrage.AnfrageAnlassInfoITO} */
			data = BC.utils.RecordUtils.getByTOMetadata(vm.get('anfrageDetailData'), HDSM.modelGen.anfrage.AnfrageAnlassInfoITOModel.metadata);

		data.erstellungList = this.getDataFromTagfield('erstellungList');
		data.bearbeitungList = this.getDataFromTagfield('bearbeitungList');
		data.einzelfreigabeList = this.getDataFromTagfield('einzelfreigabeList');

		const loesungList = vm.getStore('loesungGridStore').getRange(),
		loesungListResult = [];

		for (let i = 0; i < loesungList.length; i++) {
			loesungListResult[i] = BC.utils.RecordUtils.getByTOMetadata(loesungList[i], HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemITOModel.metadata);
		}
		data.loesungList = loesungListResult;

		return BC.utils.RequestUtils.encodeRequestParams(data);
	},


	onNewLoesung: function (btn) {
		let me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getLoesungDialog();

		/** @type HDSM.anfrage.AnfrageAnlassLoesungItemOTO */
		var defaults = {};

		// Generate an id < 0
		defaults.idAnfrageAnlassLoesung = --me.loesungId;
		defaults.deletePermissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
		// Solve checkboxes (mustn't be null)
		defaults.aktiv = true;
		defaults.istDefault = false;

		me.createEntry('selectedLoesung', 'loesungGridStore', defaults, btn);
		vm.set('loesungDialogMode', BC.utils.BehaviorUtils.modes.create);
		vm.set('loesungDialogTitleSuffix', BC.i18n.text.common.btn.neu.LABEL);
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

	onDeleteLoesung: function () {
		var vm = this.getViewModel();
		vm.getStore('loesungGridStore').remove(vm.get('selectedLoesung'));
		vm.set('selectedLoesung', null);
	},

	onLoesungDialogCancel: function () {
		var me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getLoesungDialog();

		if (vm.get('loesungDialogMode') === BC.utils.BehaviorUtils.modes.create) {
			vm.getStore('loesungGridStore').remove(vm.get('selectedLoesung'));
		} else {
			vm.get('selectedLoesung').cancelEdit();
		}

		vm.set('selectedLoesung', null);
		dialog.hide();
	},

	onLoesungDialogOk: function () {
		const me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getLoesungDialog(),
			loesungGridStore = vm.get('loesungGridStore'),
			selectedLoesung = vm.get('selectedLoesung'),
			istDefault = HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.istDefault.name,
			getTypId = function (item) {
				const typ = item.get(HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.typ.name);
				if (typ && typ.id) {
					return typ.id;
				}
				return undefined;
			};

//			typId = HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.typ.name + '.' + BC.modelGen.LocalizedEnumOTOModel.metadata.id.name;


		//let typ = HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.typ.name;
		var records = loesungGridStore.getRange();

		let defaultRecIndex = -1;
		let itmId = -1;


		if (vm.get('loesungDialogMode') === BC.utils.BehaviorUtils.modes.edit) {
			selectedLoesung.endEdit();

			const selectedLoesungTyp = getTypId(selectedLoesung);
			Ext.each(records, function (item, id) {
				if (getTypId(item) === selectedLoesungTyp) {
					if (item.get(istDefault) && selectedLoesung.get(istDefault)) {
						itmId = item.getId();
						defaultRecIndex = loesungGridStore.findExact(HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.idAnfrageAnlassLoesung.name, itmId);

						if (itmId !== selectedLoesung.getId()) {
							loesungGridStore.getAt(defaultRecIndex).set(istDefault, false);
						}
					}
				}
			});
		} else {
			selectedLoesung.endEdit();
			const selectedLoesungTyp = getTypId(selectedLoesung);

			Ext.each(records, function (item, id) {
				if (getTypId(item) === selectedLoesungTyp) {
					if (item.get(istDefault) && selectedLoesung.get(istDefault)) {
						itmId = item.getId();
						defaultRecIndex = loesungGridStore.findExact(HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata.idAnfrageAnlassLoesung.name, itmId);

						if (defaultRecIndex !== -1 && defaultRecIndex !== 0) {
							loesungGridStore.getAt(defaultRecIndex).set(istDefault, false);
						}
					}
				}
			});
		}

		dialog.hide();
	},

	onEditLoesung: function () {
		var me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getLoesungDialog();

		vm.set('loesungDialogMode', BC.utils.BehaviorUtils.modes.edit);
		vm.set('loesungDialogTitleSuffix', BC.i18n.text.common.btn.edit.LABEL);
		vm.get('selectedLoesung').beginEdit();
		dialog.show();
	},

	// disableCbDependingOnModeBehavior: function (cb) {
	// 	var me = this,
	// 		vm = me.getViewModel();
	//
	// 	if (vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit || vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.create) {
	// 		cb.setValue(false);
	// 	}
	//
	// },

	onLoesungDialogRender: function () {
		var vm = this.getViewModel(),
			itemOTO = HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata;

		vm.bind('{selectedLoesung}', function (selectedRecord) {
			if (selectedRecord) {
				vm.set('modifyAktivPermissionLevel', selectedRecord.get(itemOTO.modifyAktivPermissionLevel.name));
				vm.set('modifyTextsPermissionLevel', selectedRecord.get(itemOTO.modifyTextsPermissionLevel.name));
			}
		});
	},
});
