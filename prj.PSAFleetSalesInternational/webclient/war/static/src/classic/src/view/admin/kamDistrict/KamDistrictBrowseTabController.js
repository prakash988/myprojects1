/**
 * Kam District BrowseTab Controller
 *
 * @author priyanka.khatawate
 * @since 04-02-2021
 */
Ext.define('PSAFS.view.admin.kamDistrict.KamDistrictBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsKamDistrictBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.kamdistrict.ChangedKamDistrictITOModel',
		'PSAFS.modelGen.admin.kamdistrict.KamDistrictBrowseViewOTOModel'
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
			/** @type {PSAFS.admin.kamdistrict.KamDistrictBrowseViewOTO} */
			d = data.data;
		vm.set('kamDistrictCreationPermissionLevel', d.kamDistrictCreationPermissionLevel);
		vm.set(
			PSAFS.modelGen.admin.kamdistrict.KamDistrictBrowseViewOTOModel.metadata.kamDistrictListExportPermissionLevel.name,
			d.kamDistrictListExportPermissionLevel
		);
	},

	onEdit: function () {
		const dlg = this.getView().getKamDistrictDetailDialog();

		this.getViewModel().set('kamDistrictDetailDialogMode', BC.utils.BehaviorUtils.modes.edit);
		dlg.setTitle(PSAFS.i18n.text.KAM_DISTRICTS + " - " + BC.i18n.text.common.btn.edit.LABEL);
	},

	loadDetail: function (kamDistrictId, mode) {
		const me = this,
			vm = me.getViewModel(),
			url = mode === BC.utils.BehaviorUtils.modes.create ?
				'kamDistrict/readKamDistrictDetailForNew.json' : 'kamDistrict/readKamDistrictDetailData.json',
			modeLabel = mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL;
		let params = {};

		if (mode === BC.utils.BehaviorUtils.modes.view) {
			params = {
				kamDistrictId: kamDistrictId || vm.get('kamDistrictDetailData.kamDistrictId'),
			}
		}
		vm.set('kamDistrictDetailDialogMode', mode);
		const dlg = me.getView().getKamDistrictDetailDialog();

		dlg.show();
		dlg.setTitle(PSAFS.i18n.text.KAM_DISTRICTS + " - " + modeLabel);
		dlg.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.admin.kamdistrict.KamDistrictDetailOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('kamDistrictDetailData', data);
					vm.set('kamDistrictModificationPermissionLevel', data.kamDistrictModificationPermissionLevel);
					vm.set('kamDistrictDeletionPermissionLevel', data.kamDistrictDeletionPermissionLevel);
					vm.set('marketFieldPermissionLevel', data.marketFieldPermissionLevel);
					vm.set('zipRulesPermissionLevel', data.zipRulesPermissionLevel);
					vm.set('kamDistrictId', data.kamDistrictId);
					vm.set('changeTimestamp', data.changeTimestamp);
					vm.set('marketId', data.market.id);
					if (!Ext.isEmpty(data.includedZipRuleList)) {
						vm.get('includedZipCodeStore').loadRawData(data.includedZipRuleList);
					}
					if (!Ext.isEmpty(data.excludedZipRuleList)) {
						vm.get('excludedZipCodeStore').loadRawData(data.excludedZipRuleList);
					}
					vm.notify();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	createNewKamDistrict: function () {
		const vm = this.getViewModel(),
			dlg = this.getView().getKamDistrictDetailDialog();

		dlg.getForm().reset();
		vm.set('kamDistrictId', null);
		this.loadDetail(null, BC.utils.BehaviorUtils.modes.create);
		vm.getStore('includedZipCodeStore').reload();
		vm.getStore('excludedZipCodeStore').reload();
	},

	onBtnDetail: function () {
		const vm = this.getViewModel(),
			selection = this.getViewModel().get('selectedRecord').data;

		if (selection) {
			this.loadDetail(selection.kamDistrictId, BC.utils.BehaviorUtils.modes.view);
			vm.getStore('includedZipCodeStore').reload();
			vm.getStore('excludedZipCodeStore').reload();
		}
	},


	createChangedKamDistrictITO: function () {
		const me = this,
			vm = me.getViewModel(),
			kamDistrictDetailData = vm.get('kamDistrictDetailData');
		let ito;
		/**
		 * @returns {PSAFS.admin.kamdistrict.ChangedKamDistrictITO}
		 */
		ito = BC.utils.RecordUtils.getByTOMetadata(kamDistrictDetailData, PSAFS.modelGen.admin.kamdistrict.ChangedKamDistrictITOModel.metadata);
		ito.changeTimestamp = vm.get('changeTimestamp');
		ito.kamDistrictId = vm.get('kamDistrictId');

		ito.marketId = vm.get('marketId');

		return ito;
	},

	onSave: function () {
		const me = this,
			vm = me.getViewModel(),
			view = this.getView(),
			dlg = view.getKamDistrictDetailDialog(),
			dlgMode = vm.get('kamDistrictDetailDialogMode'),
			url = dlgMode === BC.utils.BehaviorUtils.modes.edit ? 'kamDistrict/updateKamDistrictDetailData.json' : 'kamDistrict/createKamDistrict.json';
		let params = me.createChangedKamDistrictITO(dlgMode);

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
					if (dlgMode === BC.utils.BehaviorUtils.modes.edit) {
						me.loadDetail(vm.get('kamDistrictDetailData.kamDistrictId'), BC.utils.BehaviorUtils.modes.view);
					} else {
						me.loadDetail(result.data.id, BC.utils.BehaviorUtils.modes.view);
					}
					me.onRefresh();
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();

	},

	onMarketChange: function (cmp, newVal) {
		const vm = this.getViewModel();
		if (cmp.hasFocus === true) {
			vm.set('marketId', newVal);
			vm.set('kamDistrictDetailData.responsibleUser', null);
			vm.get('kamDistrictResponsibleUserStore').reload();
		}
	},

	onDelete: function () {
		const me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getKamDistrictDetailDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				dlg.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'kamDistrict/deleteKamDistrict.json',
						params: {
							kamDistrictId: vm.get('kamDistrictDetailData.kamDistrictId'),
							changeTimestamp: vm.get('kamDistrictDetailData.changeTimestamp'),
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

	onCloseDialog: function () {
		this.getView().getKamDistrictDetailDialog().hide();
	},

	onCancel: function () {
		const me = this,
			vm = this.getViewModel(),
			dialogMode = vm.get('kamDistrictDetailDialogMode');

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			me.onCloseDialog();
		} else {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.loadDetail(vm.get('kamDistrictId'), BC.utils.BehaviorUtils.modes.view);
					}
				}
			);
		}
	}
});
