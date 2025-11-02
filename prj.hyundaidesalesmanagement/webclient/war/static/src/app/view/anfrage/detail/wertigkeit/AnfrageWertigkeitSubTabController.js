/**
 * Anfrage detail - Anfrage subtab controller
 *
 * @author roman.klimes
 * @since 02.08.2016
 */
Ext.define('HDSM.view.anfrage.detail.wertigkeit.AnfrageWertigkeitSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.hdsmAnfrageWertigkeitSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'HDSM.EnumMetadata',
		'HDSM.i18n',
		'HDSM.utils.Record'
	],

	uses: [
		'HDSM.IconClassMap',
		'HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel',
		'HDSM.modelGen.anfrage.AnfrageFreigabeItemITOModel',
		'HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel',
		'HDSM.modelGen.anfrage.KulanzTabInfoOTOModel'
	],

	freigabeNodeId: 0,

	onRefresh: function (/*bezugChanged*/) {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.KulanzTabInfoITO */
			params = {};

		view.setLoading(true);

		params.idAnfrage = vm.get('idAnfrage');
		params.idHaendler = dataAnfrage.idHaendler;
		params.istAnfrage = dataAnfrage.istAnfrage;
		//params.jahr = null;
		// noinspection JSValidateTypes
		params.anlass = dataAnfrage.anlass;

		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readKulanz.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				method: 'POST'
			})
			.then(function (result) {

				/** @type HDSM.anfrage.KulanzTabInfoOTO */
				const data = result.data;

				if (result.success && data) {
					vm.set('kulanzAnlassLoesung', data.kulanzAnlassLoesung);
					vm.set('loesung', data.loesung);

					const freigabeList = data.freigabeList;
					for (let i = 0; i < freigabeList.length; i++) {
						freigabeList[i].idAnfrageEinzelfreigabe = freigabeList[i].idAnfrageEinzelfreigabe || --me.freigabeNodeId;
					}

					vm.get('freigabeStore').loadData(data.freigabeList);
					vm.get('freigabeStore').getData().each(function (r) {
						if (r.getId() < 0) {
							r.phantom = true;
						}
					});
				}
				view.refreshMode();
				view.setLoading(false);
			})
			.done();
	},

	/**
	 * @param { HDSM.anfrage.AnfrageSaveInfoITO} aggregator
	 * @param callback
	 */
	onCollectData: function (aggregator, callback) {
		const me = this,
			vm = me.getViewModel();
		aggregator.loesung = vm.get('loesung');
		aggregator.kulanzAnlassLoesung = vm.get('kulanzAnlassLoesung');

		aggregator.freigabeList = HDSM.utils.Record.getDirtyRecords(vm.get('freigabeStore'), true, false);

		for (let i = 0; i < aggregator.freigabeList.length; i++) {
			// ITO tranformation
			aggregator.freigabeList[i] = BC.utils.RecordUtils.getByTOMetadata(aggregator.freigabeList[i], HDSM.modelGen.anfrage.AnfrageFreigabeItemITOModel.metadata);
		}

		callback();
	},

	onNewFreigabeDetail: function (btn) {
		const me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getFreigabeDialog(),
			/** @type HDSM.anfrage.AnfrageFreigabeItemOTO */
			defaults = {};

		// Generate an id < 0
		defaults.idAnfrageEinzelfreigabe = --me.freigabeNodeId;
		defaults.benutzerGrp = {};
		defaults.deleteEditEinzelfreigabeRight = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
		defaults.einzelfreigabe = {
			id: HDSM.EnumMetadata.common.TrueFalseUndefined.constants.UNDEFINED.name,
			text: BC.i18n.Localizator.createKey("HDSM.i18n", "$$ANFRAGE.ITEM.OFFEN.TEXT||Offen##")

		};

		this.createEntry('selectedFreigabeRecord', 'freigabeStore', defaults, btn);

		vm.set('freigabeDialogMode', BC.utils.BehaviorUtils.modes.create);
		vm.set('freigabeDialogTitleSuffix', BC.i18n.text.common.btn.neu.LABEL);
		dialog.show();
	},

	createEntry: function (recordName, storeName, defaults, cmp) {
		const vm = this.getViewModel(),
			store = vm.get(storeName),
			/** @type HDSM.anfrage.AnfrageFreigabeItemOTO */
			record = store.getModel().create();

		record.set(defaults);

		store.insert(0, record);
		vm.set(recordName, record);
		cmp.up('grid').getView().scrollRowIntoView(0);
	},

	onDeleteFreigabeDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedFreigabeRecord');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
			if (choice === 'yes') {
				vm.get('freigabeStore').remove(selectedRecord);
				vm.set('selectedFreigabeRecord', null);
			}
		});
	},

	onEditFreigabeDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getFreigabeDialog();

		vm.set('freigabeDialogMode', BC.utils.BehaviorUtils.modes.edit);
		vm.set('freigabeDialogTitleSuffix', BC.i18n.text.common.btn.edit.LABEL);
		vm.get('selectedFreigabeRecord').beginEdit();

		dialog.show();
	},

	onFreigabeDialogOk: function () {
		const me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getFreigabeDialog();

		if (vm.get('freigabeDialogMode') === BC.utils.BehaviorUtils.modes.edit) {
			vm.get('selectedFreigabeRecord').endEdit();
		}
		dialog.hide();
	},

	onFreigabeDialogCancel: function () {
		const me = this,
			vm = me.getViewModel(),
			dialog = me.getView().getFreigabeDialog();

		if (vm.get('freigabeDialogMode') === BC.utils.BehaviorUtils.modes.create) {
			vm.get('freigabeStore').remove(vm.get('selectedFreigabeRecord'));
			vm.set('selectedFreigabeRecord', null);
		} else {
			vm.get('selectedFreigabeRecord').cancelEdit();
		}
		dialog.hide();
	},

	onBeforeEntscheidungEdit: function (editor, context) {
		let modifyDecisionRight = context.record.get(HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel.metadata.modifyDecisionRight.name);
		return modifyDecisionRight === BC.EnumMetadata.permissionLevel.constants.ENABLED.name;
	},

	onEntscheidungEdit: function () {
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedFreigabeRecord'),
			/** @type HDSM.anfrage.AnfrageFreigabeItemITO */
			params = {};

		if (vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.view) {
			view.setLoading(true);
			params = BC.utils.RecordUtils.getByTOMetadata(selectedRecord, HDSM.modelGen.anfrage.AnfrageFreigabeItemITOModel.metadata);
			params.objectState = BC.EnumMetadata.listItemState.constants.UPDATED.name;

			params = BC.utils.RequestUtils.encodeRequestParams(params);

			BC.utils.RequestUtils
				.ajax({
					url: 'anfrage/updateEinzelfreigabe.json',
					tContext: vm.get('tContext'),
					params: params
				})
				.then(function (result) {
					const data = result.data;
					if (result.success && data) {
						// it is needed to reload all detail
						view.up('hdsmAnfrageDetailTab').fireEvent('render');
					}
				})
				.always(view.setLoading.bind(view,false))
				.done();
		}
	},

	onDblFreigabeClick: function () {
		const me = this,
			vm = me.getViewModel();

		if (vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit &&
			!vm.get('freigabenButtonsBehavior.hidden') && !vm.get('freigabenButtonsBehavior.disabled')) {
			this.onEditFreigabeDetail();
		}
	},

	onEntscheidungSelect: function (combo) {
		const grid = combo.up('grid');
		if (grid && grid.findPlugin('bcCellEditingPlugin')) {
			grid.findPlugin('bcCellEditingPlugin').completeEdit();
		}
	},

	onEntscheidungRender: function (value, metadata, record) {
		const iconClass = HDSM.IconClassMap.BCnTrueFalseUndefined.items[value.id].iconClass,
			modifyDecisionRight = record.get(HDSM.modelGen.anfrage.AnfrageFreigabeItemOTOModel.metadata.modifyDecisionRight.name);

		if (modifyDecisionRight === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			metadata.tdCls = 'freigabe-editable-cell';
		}
		return '<div class="' + iconClass + '"></div>';
	},

	onAnlassChange: function () {
		let me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type HDSM.anfrage.AnfrageBasicInfoOTO */
			dataAnfrage = vm.get('dataAnfrage'),
			/** @type HDSM.anfrage.AnfrageBasicInfoRequestITO */
			params = {};

		view.setLoading(true);

		params.idAnfrage = vm.get('idAnfrage');
		params.idHaendler = dataAnfrage.idHaendler;
		params.anlass = dataAnfrage.anlass;

		params = BC.utils.RequestUtils.encodeRequestParams(params);

		BC.utils.RequestUtils
			.ajax({
				url: 'anfrage/readDefaultFreigabe.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				/** @type HDSM.anfrage.AnfrageFreigabeItemOTO[] */
				const data = result.data;

				if (result.success && data) {
					for (let i = 0; i < data.length; i++) {
						data[i].idAnfrageEinzelfreigabe = --me.freigabeNodeId;
					}
					vm.get('freigabeStore').removeAll();
					vm.get('freigabeStore').loadData(data, true);
					vm.get('freigabeStore').getData().each(function (r) {
						r.phantom = true;
					});
					vm.set('selectedFreigabeRecord', null);

					view.refreshMode();
					view.setLoading(false);
				}
			})
			.done();
	},

	onTextbausteineChange: function (component) {
		const me = this,
			vm = me.getViewModel(),
			selection = component.getSelection(),
			anfrageOTO = HDSM.modelGen.anfrage.KulanzTabInfoOTOModel.metadata,
			loesungOTO = HDSM.modelGen.anfrage.AnfrageAnlassLoesungItemOTOModel.metadata;

		if (component.hasFocus) {
			vm.set(anfrageOTO.loesung.name, selection ? selection.get(loesungOTO.beschreibung.name) : null);
		}
	},
});