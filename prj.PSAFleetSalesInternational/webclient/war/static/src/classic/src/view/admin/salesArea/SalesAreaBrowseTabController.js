/**
 * SalesArea BrowseTab Controller
 *
 * @author jaroslav.rulisek
 * @since 06-08-2021
 */
Ext.define('PSAFS.view.admin.salesArea.SalesAreaBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsSalesAreaBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.salesarea.ChangedSalesAreaITOModel',
		'PSAFS.modelGen.admin.salesarea.NewSalesAreaITOModel',
		'PSAFS.modelGen.admin.salesarea.SalesAreaBrowseViewOTOModel',
		'PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel'
	],

	onRefresh: function () {
		if (this.getViewModel().getStore('gridStore')) {
			this.getViewModel().getStore('gridStore').reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.admin.salesarea.SalesAreaBrowseViewOTO} */
			d = data.data;
		vm.set(
			PSAFS.modelGen.admin.salesarea.SalesAreaBrowseViewOTOModel.metadata.salesAreaListExportPermissionLevel.name,
			d.salesAreaListExportPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.admin.salesarea.SalesAreaBrowseViewOTOModel.metadata.salesAreaCreationPermissionLevel.name,
			d.salesAreaCreationPermissionLevel
		);

		vm.set('salesAreaNameText', this.getSalesAreaNameText());
	},

	onEdit: function () {
		const dlg = this.getView().getSalesAreaDetailDialog();

		this.getViewModel().set('salesAreaDetailDialogMode', BC.utils.BehaviorUtils.modes.edit);
		dlg.setTitle(PSAFS.i18n.text.view.admin.salesArea.SalesAreaDetailDialog.TITLE + " - " + BC.i18n.text.common.btn.edit.LABEL);
	},

	/**
	 *
	 * @param {Ext.form.field.ComboBox} cmp,
	 * @param {null | BC.model.KeyValueModel | Ext.data.Model} value
	 */
	onMarketSelect: function (cmp, value) {
		if (cmp.mode !== BC.utils.BehaviorUtils.modes.view) {
			const vm = this.getViewModel();

			vm.set('detailData.' + PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.mandant.name, null);
		}
	},

	/**
	 *
	 * @param {Ext.form.field.ComboBox} cmp,
	 * @param {null | BC.model.KeyValueModel | Ext.data.Model} value
	 */
	onMandantSelect: function (cmp, value) {
		if (cmp.mode !== BC.utils.BehaviorUtils.modes.view) {
			const vm = this.getViewModel();

			vm.set('mandantId', BC.utils.RecordUtils.idOf(value));
			vm.notify();

			vm.set('detailData.' + PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.responsibleUser.name, null);
			vm.set('detailData.' + PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.dealerSalesAreaList.name, []);

			if (vm.getStore('selectedDealerSalesAreaStore')) {
				vm.getStore('selectedDealerSalesAreaStore').removeAll();
			}
		}
	},


	refreshDependentStores: function () {
		const me = this,
			vm = me.getViewModel();
		if (!Ext.isEmpty(vm.get('marketId')) && !Ext.isEmpty(vm.get('mandantId'))) {
			if (vm.getStore('availableDealerSalesAreaStore')) {
				vm.getStore('availableDealerSalesAreaStore').reload();
			}
			if (vm.getStore('salesAreaResponsibleUserStore')) {
				vm.getStore('salesAreaResponsibleUserStore').reload();
			}
		}
	},

	loadDetail: function (detailId, mode) {
		const me = this,
			vm = me.getViewModel(),
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'salesArea/readSalesAreaDetailForNew.json' : 'salesArea/readSalesAreaDetail.json',
			modeLabel = mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL;
		let params = {};

		if (mode === BC.utils.BehaviorUtils.modes.view) {
			params = {
				salesAreaId: detailId || vm.get('detailData.salesAreaId'),
			}
		} else {
			params = {
				salesAreaType: vm.get('salesAreaType.name'),
			}
		}
		vm.set('salesAreaDetailDialogMode', mode);
		const dlg = me.getView().getSalesAreaDetailDialog();

		dlg.show();
		dlg.setTitle(vm.get('title') + " - " + modeLabel);
		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type{PSAFS.admin.salesarea.SalesAreaDetailOTO} */
				const data = result.data;
				if (result.success && data) {
					vm.set('detailData', data);
					if (!Ext.isEmpty(data.market) && data.market.hasOwnProperty('id')) {
						vm.set('marketId', data.market.id);
					}
					if (!Ext.isEmpty(data.mandant) && data.market.hasOwnProperty('id')) {
						vm.set('mandantId', data.mandant.id);
					}
					vm.set(PSAFS.modelGen.admin.salesarea.SalesAreaDetailOTOModel.metadata.dealerSalesAreaFieldPermissionLevel.name, data.dealerSalesAreaFieldPermissionLevel);
					//me.refreshDependentStores();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onBtnDetail: function () {
		/** @type {PSAFS.admin.salesarea.SalesAreaItemOTO} */
		const selection = this.getViewModel().get('selectedRecord').data;

		if (selection) {
			this.loadDetail(selection.salesAreaId, BC.utils.BehaviorUtils.modes.view);
		}
	},

	onBtnNew: function () {
		this.loadDetail(null, BC.utils.BehaviorUtils.modes.create);
	},

	onSave: function () {
		const me = this,
			vm = me.getViewModel(),
			view = this.getView(),
			dlg = view.getSalesAreaDetailDialog(),
			dlgMode = vm.get('salesAreaDetailDialogMode'),
			url = (dlgMode === BC.utils.BehaviorUtils.modes.create)
				? 'salesArea/createSalesAreaDetailData.json'
				: 'salesArea/updateSalesAreaDetailData.json';
		let params = (dlgMode === BC.utils.BehaviorUtils.modes.create)
			? BC.utils.RecordUtils.getByTOMetadata(vm.get('detailData'), PSAFS.modelGen.admin.salesarea.NewSalesAreaITOModel.metadata)
			: BC.utils.RecordUtils.getByTOMetadata(vm.get('detailData'), PSAFS.modelGen.admin.salesarea.ChangedSalesAreaITOModel.metadata);

		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					view.fireEvent('dataChanged');
					if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
						me.loadDetail(vm.get('detailData.salesAreaId'), BC.utils.BehaviorUtils.modes.view);
					} else {
						me.loadDetail(result.data.id, BC.utils.BehaviorUtils.modes.view);
					}
					me.onRefresh();
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();

	},

	onDelete: function () {
		const me = this,
			vm = me.getViewModel(),
			view = this.getView(),
			dlg = view.getSalesAreaDetailDialog(),
			url = 'salesArea/deleteSalesArea.json',
			params = {
				salesAreaId: vm.get('detailData.salesAreaId'),
				changeTimestamp: vm.get('detailData.changeTimestamp')
			};

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				dlg.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: url,
						tContext: vm.get('tContext'),
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (result.success) {
							view.fireEvent('dataChanged');
							me.onRefresh();
							dlg.hide();
						}

					}).always(dlg.setLoading.bind(dlg, false))
					.done();
			}
		});
	},

	onCloseDialog: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		if (vm.getStore('selectedDealerSalesAreaStore')) {
			vm.getStore('selectedDealerSalesAreaStore').removeAll();
		}
		if (vm.getStore('availableDealerSalesAreaStore')) {
			vm.getStore('availableDealerSalesAreaStore').removeAll();
		}
		vm.set('detailData', null);
		v.getSalesAreaDetailDialog().hide();
	},

	onCancel: function () {
		const me = this,
			vm = this.getViewModel(),
			dialogMode = vm.get('salesAreaDetailDialogMode');

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			me.onCloseDialog();
		} else {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.loadDetail(vm.get('detailData.salesAreaId'), BC.utils.BehaviorUtils.modes.view);
					}
				}
			);
		}
	},

	onShowSearchDealerSalesAreaBox: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('availableDealerSalesAreaStore');

		multiSelector.onShowSearch.call(multiSelector);
		if (store && !store.isLoaded() && vm.get('marketId') && vm.get('mandantId')) {
			store.load();
		}
	},

	getSalesAreaCodeText: function () {
		const salesAreaType = this.getViewModel().get('salesAreaType');
		if (salesAreaType && salesAreaType.text) {
			if (salesAreaType.name === PSAFS.EnumMetadata.system.SalesAreaType.constants.F2M.name) {
				return PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.salesAreaCode.text.F2M;
			} else if (salesAreaType.name === PSAFS.EnumMetadata.system.SalesAreaType.constants.ZONE_MANAGER.name) {
				return PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.salesAreaCode.text.ZONE_MANAGER;
			} else if (salesAreaType.name === PSAFS.EnumMetadata.system.SalesAreaType.constants.DEALER.name) {
				return PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.salesAreaCode.text.DEALER;
			} else {
				return salesAreaType.text;
			}
		} else {
			return '';
		}
	},

	getSalesAreaNameText: function () {
		const salesAreaType = this.getViewModel().get('salesAreaType');
		if (salesAreaType && salesAreaType.text) {
			if (salesAreaType.name === PSAFS.EnumMetadata.system.SalesAreaType.constants.F2M.name) {
				return PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.salesAreaName.text.F2M;
			} else if (salesAreaType.name === PSAFS.EnumMetadata.system.SalesAreaType.constants.ZONE_MANAGER.name) {
				return PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.salesAreaName.text.ZONE_MANAGER;
			} else if (salesAreaType.name === PSAFS.EnumMetadata.system.SalesAreaType.constants.DEALER.name) {
				return PSAFS.i18n.text.admin.salesArea.SalesAreaBrowseTab.column.salesAreaName.text.DEALER;
			} else {
				return salesAreaType.text;
			}
		} else {
			return '';
		}
	}


});