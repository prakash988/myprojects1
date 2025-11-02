/**
 * Retail-Forecasting - Kanale tab controller
 *
 * @author jakub.moravec
 * @since 19.10.2020
 */
Ext.define('HDSM.view.retailforecasting.RetailForecastingKanaleTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmRetailForecastingKanaleTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'HDSM.i18n',
		'HDSM.modelGen.retailforecast.VertriebKanalItemOTOModel',
		'HDSM.utils.Record'
	],

	init: function () {
		const me = this,
			vm = me.getViewModel();

		vm.bind('{filterData}', function (filterData) {
			vm.getStore('kanaleStore').removeAll();
			vm.set('filterDataChanged', true);

			if (filterData.year && filterData.monat) {
				vm.set('filterAnwendenDisabled', false);
			} else {
				vm.set('filterAnwendenDisabled', true);
			}
		}, this, { deep: true });

		vm.bind({
			bindTo: '{filterData}',
			single: true
		}, function () {
			me.onRefresh();
		});
	},

	//It manages Edit button
	onEdit: function () {
		const vm = this.getViewModel();
		vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	//It manages Cancel button
	onCancel: function () {
		const me = this,
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				if (vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.create) {
					me.onClose();
				} else {
					vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}
		});
	},

	onSave: function () {
		const me = this,
			view = this.getView(),
			vm = me.getViewModel(),
			kanaleStore = vm.getStore("kanaleStore"),
			/** @type HDSM.retailforecast.VertriebKanalITO */
			params = {};

		for (let item in kanaleStore.getData().items) {
			let data = kanaleStore.getData().items[item];
			if (!data.data.modellSetIdList || !data.data.typ || Ext.isEmpty(data.data.name) ) {
				BC.utils.MessageUtils.showMsgBox({
					title: 'Einige Modellsätze fehlen!',
					msg: 'Bitte füllen Sie alle Pflichtfelder eines Kanals aus!',
					type: BC.utils.MessageUtils.types.WARNING
				});
				return;
			}
		}


		params.jahr = vm.get('filterData.year');
		params.monat = vm.get('filterData.monat');
		/** @type HDSM.retailforecast.VertriebKanalItemITO */
		params.vertriebKanalList = HDSM.utils.Record.getDirtyRecords(kanaleStore, true, false);

		BC.utils.RequestUtils
			.ajax({
				url: `retailforecasting/modifyVertriebKanalList.json`,
				tContext: vm.get('tContext'),
				method: "POST",
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				view.setLoading(false);
				vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
				vm.set('selectedKanaleRecord', null);

				setTimeout(me.onRefresh.bind(me), 100);
			})
			.done();
	},

	onRender: function () {
		const me = this,
			view = this.getView(),
			vm = me.getViewModel();

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `retailforecasting/readDefaultVertriebKanalFilterData.json`,
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				const data = result.data;
				if (result.success && data) {
					vm.set('filterData', data);
					vm.getStore('modellSearchStore').reload();
				}
				view.setLoading(false);
			})
			.done();
	},

	onRefresh: function () {
		const me = this,
			view = this.getView(),
			vm = me.getViewModel();
		let kanaleList = [],
			/** @type HDSM.retailforecast.VertriebKanalFilterDataOTO */
			filterData = vm.get('filterData'),
			params = {
				jahr: filterData.year,
				monat: filterData.monat
			};

		view.setLoading(true);

		vm.getStore('modellSearchStore').reload().then(
			BC.utils.RequestUtils
				.ajax({
					url: `retailforecasting/readVertriebKanalList.json`,
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					/** @type HDSM.retailforecast.VertriebKanalOTO */
					const vertriebKanal = result.data;
					if (result.success && vertriebKanal) {
						kanaleList = vertriebKanal.vertriebKanalList;

						vm.set('filterDataChanged', false);
						vm.set('vertriebKanalCopierenPermission', vertriebKanal.vetriebKanalCopieren);
						vm.set('vertriebKanalBearbeitenPermission', vertriebKanal.vetriebKanalBearbeiten);
						vm.getStore('kanaleStore').loadRawData(kanaleList);
					}
					view.setLoading(false);
				})
				.done()
		);
	},

	onKanaleKopieren: function () {
		const me = this,
			view = me.getView();
		let dlg = view.getKanaleKopierenDialog();
		this.getViewModel().set('monatDialogValue', null);
		dlg.show();
	},

	onKanaleKopierenDialogSave: function (button) {
		const me = this,
			vm = me.getViewModel(),
			dlg = button.up('bcDialogWindow'),
			filterData = vm.get('filterData'),
			/** @type HDSM.retailforecast.VertriebKanalCopyParamsITO */
			params = {};

		params.sourceJahr = filterData.year;
		params.sourceMonat = vm.get('monatDialogValue').data;
		params.targetJahr = filterData.year;
		params.targetMonat = filterData.monat;
		params.copyOptional = vm.get('copyOptional');
		params.copyStandard = vm.get('copyStandard');
		params.override = vm.get('override');

		if (!params.copyOptional && !params.copyStandard) {
			BC.utils.MessageUtils.showMsgBox({
				msg: HDSM.i18n.text.NO_KANAL_CHOSEN_TEXT,
				type: BC.utils.MessageUtils.types.WARNING
			});
			return;
		}

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: `retailforecasting/copyVertriebKanalList.json`,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				dlg.setLoading(false);
				dlg.hide();
				me.onRefresh();
			})
			.done();
	},

	onKanaleKopierenDialogCancel: function (button) {
		button.up('bcDialogWindow').hide();
	},

	onKanaleSelect: function (cell, record) {
		var grid = cell.up('grid');
		if (grid && grid.findPlugin('bcCellEditingPlugin')) {
			grid.findPlugin('bcCellEditingPlugin').completeEdit();
		}
	},

	onKanaleRender: function (value, metadata, record) {
		if (!Ext.isObject(value) || record.id < 0) {
			metadata.tdCls = 'rf-kanale-editable-cell';
		}

		if (Ext.isArray(value)) {
			let names = [],
				store = this.getViewModel().getStore('modellSearchStore');
			value.forEach(function (id) {
				names.push(store.getById(id).data.text);
			});

			return names;
		}

		if (Ext.isObject(value)) {
			return value.text;
		}

		return value;
	},

	/**
	 * @param {Ext.grid.plugin.CellEditing} editor
	 * @param {Object} context
	 */
	onBeforeKanaleEdit: function (editor, context) {
		const vm = this.getViewModel(),
			data = context.record.getData();
		if (context.field === 'typ' && data.idVertriebKanal > 0) {
			return false;
		}

		return vm.get('masterTabMode') === BC.utils.BehaviorUtils.modes.edit;
	},

	/**
	 * It extending params for loading Emfänger grid
	 */
	onModellSearchBeforeLoad: function (store, operation) {
		var params = operation.getParams() || {};
		params.jahr = this.getViewModel().get('filterData').year;
		operation.setParams(params);
	},

	onMonatKopierenBeforeLoad: function (store, operation) {
		var params = operation.getParams() || {};
		params.month = this.getViewModel().get('filterData').monat.id ? this.getViewModel().get('filterData').monat.id : this.getViewModel().get('filterData').monat;
		operation.setParams(params);
	},

	onRecordUp: function() {
		let vm = this.getViewModel(),
			store = vm.getStore('kanaleStore'),
			selectedRecord = vm.get('selectedKanaleRecord'),
			index = store.indexOf(selectedRecord),
			items = store.getData().items,
			sortierungIndex1 = items[index].data.sortierungIndex,
			sortierungIndex2 = items[index - 1].data.sortierungIndex;

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			store.removeAt(index);
			store.insert(index - 1, selectedRecord);
			store.getData().items[index].set(HDSM.modelGen.retailforecast.VertriebKanalItemOTOModel.metadata.sortierungIndex.name, sortierungIndex1);
			store.getData().items[index - 1].set(HDSM.modelGen.retailforecast.VertriebKanalItemOTOModel.metadata.sortierungIndex.name, sortierungIndex2);
			vm.set('selectedKanaleRecord', store.getData().items[index - 1]);
			vm.notify();
		});
	},

	onRecordDown: function() {
		let vm = this.getViewModel(),
			store = vm.getStore('kanaleStore'),
			selectedRecord = vm.get('selectedKanaleRecord'),
			index = store.indexOf(selectedRecord),
			items = store.getData().items,
			sortierungIndex1 = items[index].data.sortierungIndex,
			sortierungIndex2 = items[index + 1].data.sortierungIndex;

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			store.removeAt(index);
			store.insert(index + 1, selectedRecord);
			store.getData().items[index].set(HDSM.modelGen.retailforecast.VertriebKanalItemOTOModel.metadata.sortierungIndex.name, sortierungIndex1);
			store.getData().items[index + 1].set(HDSM.modelGen.retailforecast.VertriebKanalItemOTOModel.metadata.sortierungIndex.name, sortierungIndex2);
			vm.set('selectedKanaleRecord', store.getData().items[index + 1]);
			vm.notify();
		});
	},

	idKanal: 0,

	onNewRecord: function () {
		let me = this,
			vm = me.getViewModel(),
			/** @type HDSM.retailforecast.VertriebKanalItemITO */
			vertriebKanal = {},
			store = vm.getStore('kanaleStore'),
			record = store.getModel().create();

		vertriebKanal.idVertriebKanal = --me.idKanal;
		vertriebKanal.sortierungIndex = 100;
		if (store.getData().items.length > 0) {
			vertriebKanal.sortierungIndex = store.getData().items[store.getData().items.length - 1].data.sortierungIndex + 100;
		}

		record.set(vertriebKanal);

		store.insert(store.getData().items.length, record);

		vm.set('selectedKanaleRecord', record);
	},

	onDeleteRecord: function () {
		let vm = this.getViewModel(),
			view = this.getView(),
			selectedRecord = vm.get('selectedKanaleRecord');

		if (selectedRecord) {
			view.getDeleteDialog().show();
		}
	},

	onDeleteDialogSave: function () {
		let vm = this.getViewModel(),
			view = this.getView(),
			store = vm.getStore('kanaleStore'),
			selectedRecord = vm.get('selectedKanaleRecord');

		store.remove(selectedRecord);
		vm.set('selectedKanaleRecord', null);

		view.getDeleteDialog().hide();
	},

	onDeleteDialogCancel: function () {
		this.getView().getDeleteDialog().hide();
	},

	onYearChange: function (component) {
		if (component.hasFocus) {
			this.getViewModel().set('filterData.monat', null);
		}
	}
});
